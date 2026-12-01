package com.taobao.analysis.flow;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.taobao.analysis.FlowCenter;
import com.taobao.analysis.stat.DayFlowStatistic;
import com.taobao.analysis.util.NetAnalyUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import u3.i;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DayFlowReport {
    private static final String BACKGROUND_FLOW = "bgFlow";
    private static final String BASE_FLOW_FILE = "NetDayFlows";
    private static final long COMMIT_INTERVAL = 3600000;
    private static final String DAYFLOW_INTENT_FILTER = "netAnalysis.day.flow.collect";
    private static final String DOMAIN_FLOW_MAP = "domain_flow_map";
    private static final String FOREGROUND_FLOW = "fgFlow";
    private static final String NETTYPE_FLOW_ARRAY = "nettype_flow_array";
    public static final int NET_TYPE_SIZE = 12;
    private static final String REFER_FLOW_MAP = "refer_flow_map";
    private static final long SAVE_INTERVAL = 300000;
    private static final String TAG = "NWAnalysis.DayFlow";
    private static volatile DayFlowReport flowReport;
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
    private long lastRecordTime;
    private long[] netFlows = new long[12];
    private long fgFlow = 0;
    private long bgFlow = 0;
    private HashMap<String, Long> referFlowMap = new HashMap<>();
    private HashMap<String, Long> domainFlowMap = new HashMap<>();

    public class FlowCollectBroadcast extends BroadcastReceiver {
        public FlowCollectBroadcast() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            try {
                if (DayFlowReport.DAYFLOW_INTENT_FILTER.equals(intent.getAction())) {
                    long[] longArrayExtra = intent.getLongArrayExtra(DayFlowReport.NETTYPE_FLOW_ARRAY);
                    long longExtra = intent.getLongExtra(DayFlowReport.BACKGROUND_FLOW, 0L);
                    long longExtra2 = intent.getLongExtra(DayFlowReport.FOREGROUND_FLOW, 0L);
                    Map map = (Map) intent.getSerializableExtra(DayFlowReport.REFER_FLOW_MAP);
                    Map map2 = (Map) intent.getSerializableExtra(DayFlowReport.DOMAIN_FLOW_MAP);
                    synchronized (FlowCenter.class) {
                        if (longArrayExtra != null) {
                            try {
                                if (longArrayExtra.length == 12) {
                                    for (int i = 0; i < DayFlowReport.this.netFlows.length; i++) {
                                        long[] jArr = DayFlowReport.this.netFlows;
                                        jArr[i] = jArr[i] + longArrayExtra[i];
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        DayFlowReport.this.fgFlow += longExtra2;
                        DayFlowReport.this.bgFlow += longExtra;
                        DayFlowReport.this.referFlowMap.putAll(map);
                        DayFlowReport.this.domainFlowMap.putAll(map2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private DayFlowReport() throws Throwable {
        if (FlowCenter.isMainProcess) {
            NetAnalyUtils.context.registerReceiver(new FlowCollectBroadcast(), new IntentFilter(DAYFLOW_INTENT_FILTER));
        }
        NetAnalyUtils.checkNetworkStatus();
        initFlows();
    }

    private void clearStat() {
        int i = 0;
        while (true) {
            long[] jArr = this.netFlows;
            if (i >= jArr.length) {
                this.fgFlow = 0L;
                this.bgFlow = 0L;
                this.referFlowMap.clear();
                this.domainFlowMap.clear();
                return;
            }
            jArr[i] = 0;
            i++;
        }
    }

    public static DayFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (DayFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new DayFlowReport();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return flowReport;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    @TargetApi(8)
    private void initFlows() throws Throwable {
        DataInputStream dataInputStream;
        Throwable th;
        if (FlowCenter.isMainProcess) {
            DataInputStream dataInputStream2 = null;
            try {
                File file = new File(NetAnalyUtils.context.getFilesDir(), BASE_FLOW_FILE);
                if (file.exists()) {
                    dataInputStream = new DataInputStream(new FileInputStream(file));
                    try {
                        if (dataInputStream.readBoolean()) {
                            try {
                                dataInputStream.close();
                            } catch (IOException unused) {
                            }
                            if (this.lastRecordTime != 0) {
                                return;
                            }
                        } else {
                            this.lastRecordTime = dataInputStream.readLong();
                            int i = 0;
                            while (true) {
                                long[] jArr = this.netFlows;
                                if (i >= jArr.length) {
                                    break;
                                }
                                jArr[i] = dataInputStream.readLong();
                                i++;
                            }
                            this.fgFlow = dataInputStream.readLong();
                            this.bgFlow = dataInputStream.readLong();
                            for (int i2 = dataInputStream.readInt(); i2 > 0; i2--) {
                                this.referFlowMap.put(dataInputStream.readUTF(), Long.valueOf(dataInputStream.readLong()));
                            }
                            for (int i3 = dataInputStream.readInt(); i3 > 0; i3--) {
                                this.domainFlowMap.put(dataInputStream.readUTF(), Long.valueOf(dataInputStream.readLong()));
                            }
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                try {
                                    dataInputStream2.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (this.lastRecordTime != 0) {
                                return;
                            }
                        }
                    } catch (Exception unused3) {
                        dataInputStream2 = dataInputStream;
                        if (dataInputStream2 != null) {
                            try {
                                dataInputStream2.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (this.lastRecordTime != 0) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (dataInputStream != null) {
                            try {
                                dataInputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (this.lastRecordTime != 0) {
                            throw th;
                        }
                        this.lastRecordTime = System.currentTimeMillis();
                        throw th;
                    }
                } else {
                    if (dataInputStream2 != null) {
                        dataInputStream2.close();
                    }
                    if (this.lastRecordTime != 0) {
                        return;
                    }
                }
            } catch (Exception unused6) {
            } catch (Throwable th3) {
                dataInputStream = null;
                th = th3;
            }
            this.lastRecordTime = System.currentTimeMillis();
        }
    }

    @TargetApi(8)
    private void writeFlowsToNative(boolean z) throws Throwable {
        DataOutputStream dataOutputStream = null;
        try {
            try {
                File file = new File(NetAnalyUtils.context.getFilesDir(), BASE_FLOW_FILE);
                if (!file.exists()) {
                    file.createNewFile();
                }
                DataOutputStream dataOutputStream2 = new DataOutputStream(new FileOutputStream(file));
                try {
                    dataOutputStream2.writeBoolean(z);
                    if (!z) {
                        dataOutputStream2.writeLong(this.lastRecordTime);
                        int i = 0;
                        while (true) {
                            long[] jArr = this.netFlows;
                            if (i >= jArr.length) {
                                break;
                            }
                            dataOutputStream2.writeLong(jArr[i]);
                            i++;
                        }
                        dataOutputStream2.writeLong(this.fgFlow);
                        dataOutputStream2.writeLong(this.bgFlow);
                        writeMap(dataOutputStream2, this.referFlowMap);
                        writeMap(dataOutputStream2, this.domainFlowMap);
                    }
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                } catch (Exception unused) {
                    dataOutputStream = dataOutputStream2;
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void writeMap(DataOutputStream dataOutputStream, Map<String, Long> map) throws IOException {
        int size = map.size();
        dataOutputStream.writeInt(size);
        Iterator<Map.Entry<String, Long>> it = map.entrySet().iterator();
        while (it.hasNext() && size > 0) {
            Map.Entry<String, Long> next = it.next();
            dataOutputStream.writeUTF(next.getKey());
            dataOutputStream.writeLong(next.getValue().longValue());
            size--;
        }
    }

    public synchronized void commitFlow(String str, boolean z, String str2, long j, long j2) {
        if (j == 0 && j2 == 0) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                str = "other";
            }
            tryCommitDayFlow(false);
            long[] jArr = this.netFlows;
            int i = NetAnalyUtils.curNetType;
            int i2 = i * 2;
            jArr[i2] = jArr[i2] + j;
            int i3 = (i * 2) + 1;
            jArr[i3] = jArr[i3] + j2;
            long j3 = j + j2;
            if (z) {
                this.bgFlow += j3;
            } else {
                this.fgFlow += j3;
            }
            Long l = this.referFlowMap.get(str);
            if (l == null) {
                this.referFlowMap.put(str, Long.valueOf(j3));
            } else {
                this.referFlowMap.put(str, Long.valueOf(l.longValue() + j3));
            }
            i iVarB = i.b(str2);
            String str3 = iVarB != null ? iVarB.b : "other";
            Long l2 = this.domainFlowMap.get(str3);
            if (l2 == null) {
                this.domainFlowMap.put(str3, Long.valueOf(j3));
            } else {
                this.domainFlowMap.put(str3, Long.valueOf(l2.longValue() + j3));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void tryCommitDayFlow(boolean z) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (FlowCenter.isMainProcess) {
                long j = this.lastRecordTime;
                if (j / COMMIT_INTERVAL < jCurrentTimeMillis / COMMIT_INTERVAL) {
                    DayFlowStatistic dayFlowStatistic = new DayFlowStatistic(this.netFlows, this.fgFlow, this.bgFlow, this.referFlowMap, this.domainFlowMap);
                    Date date = new Date(this.lastRecordTime);
                    dayFlowStatistic.date = sdf.format(date);
                    dayFlowStatistic.hour = date.getHours();
                    a.a.commitStat(dayFlowStatistic);
                    clearStat();
                    this.lastRecordTime = jCurrentTimeMillis;
                    writeFlowsToNative(true);
                } else if (j < jCurrentTimeMillis - SAVE_INTERVAL || z) {
                    this.lastRecordTime = jCurrentTimeMillis;
                    writeFlowsToNative(false);
                }
            } else if (this.lastRecordTime < jCurrentTimeMillis - SAVE_INTERVAL) {
                Intent intent = new Intent(DAYFLOW_INTENT_FILTER);
                intent.putExtra(NETTYPE_FLOW_ARRAY, this.netFlows);
                intent.putExtra(FOREGROUND_FLOW, this.fgFlow);
                intent.putExtra(BACKGROUND_FLOW, this.bgFlow);
                intent.putExtra(REFER_FLOW_MAP, this.referFlowMap);
                intent.putExtra(DOMAIN_FLOW_MAP, this.domainFlowMap);
                NetAnalyUtils.context.sendBroadcast(intent);
                clearStat();
                this.lastRecordTime = jCurrentTimeMillis;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
