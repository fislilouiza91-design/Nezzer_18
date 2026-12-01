package com.taobao.analysis.monitor;

import android.text.TextUtils;
import anet.channel.g;
import anet.channel.util.ALog;
import com.taobao.analysis.flow.AbnormalReferFlow;
import com.taobao.analysis.flow.Flow;
import com.taobao.analysis.stat.AbnormalFlowStatistic;
import com.taobao.analysis.util.NetAnalyUtils;
import com.taobao.orange.OrangeConfig;
import java.net.URI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AbnormalFlowMonitor {
    private static final String MULTI_PATH_FLOW_THREAD_NAME = "[network_multi_path_flow]";
    private static volatile AbnormalFlowMonitor abnormalFlowMonitorInstance;
    private static LinkedHashMap<Long, AbnormalFlowStat> dataMap = new LinkedHashMap<>();
    private static double maxUnitTimeMultiPathBgFlow = 0.8d;
    private static double maxUnitTimeMultiPathFgFlow = 0.8d;
    private ThreadPoolExecutor multiPathFlowExecutor;
    private long startAppTime;
    private boolean firstInit = true;
    private double allBgStream = 0.0d;
    private double allFgStream = 0.0d;
    private HashMap<String, AbnormalReferFlow> abnormalFlowMap = new HashMap<>();
    private HashMap<String, AbnormalReferFlow> abnormalFlowMpQuicMap = new HashMap<>();
    private int flag = 0;

    public static class AbnormalFlowStat {
        public volatile Double bgDataSize;
        public volatile Double fgDataSize;
        public volatile Flow flow;
        public volatile int flowType;
        public volatile String host;

        public AbnormalFlowStat(Flow flow, String str, int i12) {
            Double dValueOf = Double.valueOf(0.0d);
            this.bgDataSize = dValueOf;
            this.fgDataSize = dValueOf;
            this.flow = flow;
            this.host = str;
            if (flow.isBackground) {
                this.bgDataSize = Double.valueOf((((flow.downstream + flow.upstream) * 1.0d) / 1024.0d) / 1024.0d);
            } else {
                this.fgDataSize = Double.valueOf((((flow.downstream + flow.upstream) * 1.0d) / 1024.0d) / 1024.0d);
            }
            this.flowType = i12;
        }
    }

    private AbnormalFlowMonitor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactory() { // from class: com.taobao.analysis.monitor.AbnormalFlowMonitor.3
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, AbnormalFlowMonitor.MULTI_PATH_FLOW_THREAD_NAME);
            }
        });
        this.multiPathFlowExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    private void commitAbnormalFlow(long j12, double d12, int i12) {
        Iterator<Map.Entry<Long, AbnormalFlowStat>> it = dataMap.entrySet().iterator();
        while (it.hasNext()) {
            AbnormalFlowStat value = it.next().getValue();
            if (value.flowType == 1) {
                AbnormalReferFlow abnormalReferFlow = this.abnormalFlowMap.get(value.flow.refer);
                if (abnormalReferFlow == null) {
                    abnormalReferFlow = new AbnormalReferFlow();
                }
                abnormalReferFlow.update(value, abnormalReferFlow.abnormalReferFlowMap);
                this.abnormalFlowMap.put(value.flow.refer, abnormalReferFlow);
            }
            if (value.flowType == 2) {
                AbnormalReferFlow abnormalReferFlow2 = this.abnormalFlowMpQuicMap.get(value.flow.refer);
                if (abnormalReferFlow2 == null) {
                    abnormalReferFlow2 = new AbnormalReferFlow();
                }
                abnormalReferFlow2.update(value, abnormalReferFlow2.abnormalReferFlowMap);
                this.abnormalFlowMpQuicMap.put(value.flow.refer, abnormalReferFlow2);
            }
        }
        commitFlow(j12, d12, 1, this.abnormalFlowMap);
        commitFlow(j12, d12, 2, this.abnormalFlowMpQuicMap);
        dataMap.clear();
    }

    private void commitFlow(long j12, double d12, int i12, HashMap<String, AbnormalReferFlow> map) {
        for (Map.Entry<String, AbnormalReferFlow> entry : map.entrySet()) {
            for (Map.Entry<String, AbnormalReferFlow.AbnormalFlow> entry2 : entry.getValue().abnormalReferFlowMap.entrySet()) {
                AbnormalFlowStatistic abnormalFlowStatistic = new AbnormalFlowStatistic(entry.getKey(), entry2.getKey(), entry2.getValue(), j12, i12, d12);
                ALog.c("AbnormalFlowMonitor", "handle abnormal flow, refer = [%s] , activityName = [%s]", entry.getKey(), entry2.getKey());
                a.f73674a.commitStat(abnormalFlowStatistic);
            }
        }
        map.clear();
    }

    private boolean diffTime(long j12, long j13) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String str = simpleDateFormat.format(Long.valueOf(j13));
        String str2 = simpleDateFormat.format(Long.valueOf(j12));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            long time = simpleDateFormat2.parse(str).getTime() - simpleDateFormat2.parse(str2).getTime();
            long j14 = time / 86400000;
            return ((time / 60000) - (j14 * 1440)) - (((time / 3600000) - (24 * j14)) * 60) <= 5;
        } catch (ParseException e12) {
            e12.printStackTrace();
            return false;
        }
    }

    public static void getAbnormalFlowConfig(String str) {
        maxUnitTimeMultiPathBgFlow = Double.parseDouble(OrangeConfig.getInstance().getConfig(str, "maxUnitTimeMultiPathBgFlow", "0.5"));
        maxUnitTimeMultiPathFgFlow = Double.parseDouble(OrangeConfig.getInstance().getConfig(str, "maxUnitTimeMultiPathFgFlow", "0.5"));
    }

    public static AbnormalFlowMonitor getMonitorInstance() {
        if (abnormalFlowMonitorInstance == null) {
            synchronized (AbnormalFlowMonitor.class) {
                try {
                    if (abnormalFlowMonitorInstance == null) {
                        abnormalFlowMonitorInstance = new AbnormalFlowMonitor();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return abnormalFlowMonitorInstance;
    }

    public synchronized void handleAbnormal(AbnormalFlowStat abnormalFlowStat) {
        boolean z12;
        if (abnormalFlowStat == null) {
            return;
        }
        try {
            if (this.firstInit) {
                setStartAppTime();
                this.firstInit = false;
            }
            double dDoubleValue = abnormalFlowStat.bgDataSize.doubleValue() + abnormalFlowStat.fgDataSize.doubleValue();
            if (abnormalFlowStat.host == null) {
                abnormalFlowStat.host = "null";
            }
            MultiPathFlowDb.getInstance().updateData(dDoubleValue, abnormalFlowStat.host, abnormalFlowStat.flowType);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.allFgStream += abnormalFlowStat.fgDataSize.doubleValue();
            this.allBgStream += abnormalFlowStat.bgDataSize.doubleValue();
            double d12 = ((jCurrentTimeMillis - this.startAppTime) * 1.0d) / 1000.0d;
            if (dataMap.isEmpty()) {
                dataMap.put(Long.valueOf(jCurrentTimeMillis), abnormalFlowStat);
            }
            Iterator<Map.Entry<Long, AbnormalFlowStat>> it = dataMap.entrySet().iterator();
            if (this.allBgStream >= maxUnitTimeMultiPathBgFlow * d12 || this.allFgStream >= maxUnitTimeMultiPathFgFlow * d12) {
                ALog.c("AbnormalFlowMonitor", "flow abnormal!", null, new Object[0]);
                z12 = false;
                while (it.hasNext()) {
                    Map.Entry<Long, AbnormalFlowStat> next = it.next();
                    Long key = next.getKey();
                    if (diffTime(key.longValue(), jCurrentTimeMillis)) {
                        this.flag = 1;
                    } else {
                        dataMap.remove(key);
                    }
                    if (!it.hasNext()) {
                        z12 = next.getValue().flow.isBackground != abnormalFlowStat.flow.isBackground;
                    }
                }
            } else {
                z12 = false;
                while (it.hasNext()) {
                    Map.Entry<Long, AbnormalFlowStat> next2 = it.next();
                    Long key2 = next2.getKey();
                    boolean z13 = z12;
                    if (!diffTime(key2.longValue(), System.currentTimeMillis())) {
                        dataMap.remove(key2);
                    }
                    if (it.hasNext()) {
                        z12 = z13;
                    } else {
                        z12 = next2.getValue().flow.isBackground != abnormalFlowStat.flow.isBackground;
                    }
                }
            }
            dataMap.put(Long.valueOf(jCurrentTimeMillis), abnormalFlowStat);
            if (this.flag == 1) {
                commitAbnormalFlow(jCurrentTimeMillis, d12, abnormalFlowStat.flowType);
                this.flag = 0;
            }
            if (z12) {
                this.startAppTime = jCurrentTimeMillis;
                double d13 = 0.0d;
                if (abnormalFlowStat.flow.isBackground) {
                    double d14 = this.allFgStream;
                    if (d14 <= 0.0d) {
                        d13 = d14;
                    }
                    this.allFgStream = d13;
                } else {
                    double d15 = this.allBgStream;
                    if (d15 <= 0.0d) {
                        d13 = d15;
                    }
                    this.allBgStream = d13;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void init() {
        ThreadPoolExecutor threadPoolExecutor = this.multiPathFlowExecutor;
        if (threadPoolExecutor == null) {
            return;
        }
        threadPoolExecutor.submit(new Runnable() { // from class: com.taobao.analysis.monitor.AbnormalFlowMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                MultiPathFlowDb.getInstance().initialize(g.d());
            }
        });
    }

    public void putData(final String str, final String str2, final String str3, final boolean z12, final long j12, final long j13, final int i12) {
        ThreadPoolExecutor threadPoolExecutor = this.multiPathFlowExecutor;
        if (threadPoolExecutor == null) {
            return;
        }
        threadPoolExecutor.submit(new Runnable() { // from class: com.taobao.analysis.monitor.AbnormalFlowMonitor.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbnormalFlowMonitor.this.handleAbnormal(new AbnormalFlowStat(new Flow(str, str2, (TextUtils.isEmpty(str3) || str3.length() <= 128) ? str3 : NetAnalyUtils.convertUrl(str3), z12, j12, j13), new URI(str3).getHost(), i12));
                } catch (Throwable th2) {
                    ALog.d("AbnormalFlowMonitor", "run putData failed", null, th2, new Object[0]);
                }
            }
        });
    }

    public void setStartAppTime() {
        this.startAppTime = System.currentTimeMillis();
    }
}
