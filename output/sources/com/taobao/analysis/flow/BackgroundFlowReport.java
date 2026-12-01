package com.taobao.analysis.flow;

import anet.channel.util.ALog;
import com.taobao.analysis.stat.BgFlowReportStatistic;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BackgroundFlowReport {
    private static final String TAG = "anet.BackgroundFlowReport";
    private static volatile int backgroundFlowMaxMinuteValue = 60;
    private static volatile BackgroundFlowReport backgroundFlowReportInstance = null;
    private static boolean isBackgroundFlowReportMonitor = true;
    private final ThreadPoolExecutor backgroundFlowExecutor;
    private final HashMap<String, Integer> connectCountList = new HashMap<>();
    private double flowSize = 0.0d;
    private long flowTime = 0;
    private final AtomicInteger timePeriod = new AtomicInteger(0);
    private final AtomicInteger flowCount = new AtomicInteger(0);
    private long flowStartTime = -1;
    private long flowEndTime = -1;
    private long firstTime = System.currentTimeMillis();
    private double durationFlowSize = 0.0d;
    private final AtomicInteger durationFlowCount = new AtomicInteger(0);
    private final HashMap<String, String> durationList = new HashMap<>();
    private final HashMap<String, Double> ipList = new HashMap<>();

    private BackgroundFlowReport() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactory() { // from class: com.taobao.analysis.flow.BackgroundFlowReport.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, BackgroundFlowReport.TAG);
            }
        });
        this.backgroundFlowExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clear() {
        this.connectCountList.clear();
        this.flowSize = 0.0d;
        this.flowCount.set(0);
        this.durationFlowSize = 0.0d;
        this.durationFlowCount.set(0);
        this.flowStartTime = -1L;
        this.flowEndTime = -1L;
        this.firstTime = System.currentTimeMillis();
        this.durationList.clear();
        this.ipList.clear();
        this.flowTime = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getConnectCount() {
        Iterator<Map.Entry<String, Integer>> it = this.connectCountList.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().getValue().intValue();
        }
        return iIntValue;
    }

    private String getDate(long j12) {
        return new SimpleDateFormat("HH:mm:ss").format(new Date(j12 * 1000));
    }

    public static BackgroundFlowReport getInstance() {
        if (backgroundFlowReportInstance == null) {
            synchronized (BackgroundFlowReport.class) {
                try {
                    if (backgroundFlowReportInstance == null) {
                        backgroundFlowReportInstance = new BackgroundFlowReport();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return backgroundFlowReportInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x017a  */
    /* JADX WARN: Code duplicated, block: B:34:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:27:0x0174->B:45:?, LOOP_END, SYNTHETIC] */
    public void handerBgFlow(boolean z12, String str, long j12, long j13, long j14, long j15) throws URISyntaxException, ParseException {
        boolean z13;
        double d12;
        double d13;
        AtomicInteger atomicInteger;
        boolean z14 = ((System.currentTimeMillis() - this.firstTime) / 1000) / 60 >= ((long) backgroundFlowMaxMinuteValue);
        if (z12) {
            double d14 = (((j12 + j13) * 1.0d) / 1024.0d) / 1024.0d;
            this.flowSize += d14;
            this.durationFlowSize += d14;
            this.durationFlowCount.getAndIncrement();
            this.flowCount.getAndIncrement();
            long j16 = this.flowStartTime;
            if (j16 == -1) {
                z13 = z14;
                d12 = d14;
                if (this.flowEndTime == -1) {
                    this.flowStartTime = j15;
                    this.flowEndTime = j14;
                    this.flowTime = (j14 - j15) + this.flowTime;
                    StringBuilder sb2 = new StringBuilder(" (");
                    String date = getDate(this.flowStartTime);
                    sb2.append(date);
                    sb2.append("~");
                    sb2.append(getDate(this.flowEndTime));
                    sb2.append(" | durationFlowSize: ");
                    sb2.append(this.durationFlowSize);
                    sb2.append(" | durationFlowCount: ");
                    sb2.append(this.durationFlowCount);
                    sb2.append(") ");
                    this.durationList.put(date, sb2.toString());
                }
                d13 = d12;
                atomicInteger = new AtomicInteger(0);
                for (Map.Entry<String, Double> entry : this.ipList.entrySet()) {
                    if (entry.getKey().equals(new URI(str).getHost())) {
                        entry.setValue(Double.valueOf(entry.getValue().doubleValue() + d13));
                        atomicInteger.set(1);
                        break;
                    }
                }
                if (atomicInteger.get() == 0) {
                    this.ipList.put(new URI(str).getHost(), Double.valueOf(d13));
                }
            } else {
                z13 = z14;
                d12 = d14;
            }
            if (this.flowEndTime >= j15) {
                this.durationList.remove(getDate(j16));
                long j17 = this.flowStartTime;
                long j18 = j17 < j15 ? j15 - j17 : 0L;
                long j19 = this.flowEndTime;
                long j22 = j19 > j14 ? j19 - j14 : 0L;
                this.flowStartTime = Math.min(j17, j15);
                this.flowEndTime = Math.max(this.flowEndTime, j14);
                this.flowTime = j18 + j22 + this.flowTime;
                StringBuilder sb3 = new StringBuilder(" (");
                String date2 = getDate(this.flowStartTime);
                sb3.append(date2);
                sb3.append("~");
                sb3.append(getDate(this.flowEndTime));
                sb3.append(" | durationFlowSize: ");
                sb3.append(this.durationFlowSize);
                sb3.append(" | durationFlowCount: ");
                sb3.append(this.durationFlowCount);
                sb3.append(") ");
                this.durationList.put(date2, sb3.toString());
                d13 = d12;
            } else {
                this.durationFlowCount.set(1);
                d13 = d12;
                this.durationFlowSize = d13;
                this.flowStartTime = j15;
                this.flowEndTime = j14;
                StringBuilder sb4 = new StringBuilder(" (");
                String date3 = getDate(this.flowStartTime);
                sb4.append(date3);
                sb4.append("~");
                sb4.append(getDate(this.flowEndTime));
                sb4.append(" | durationFlowSize: ");
                sb4.append(this.durationFlowSize);
                sb4.append(" | durationFlowCount: ");
                sb4.append(this.durationFlowCount);
                sb4.append(") ");
                this.durationList.put(date3, sb4.toString());
                this.flowTime = (this.flowEndTime - this.flowStartTime) + this.flowTime;
            }
            atomicInteger = new AtomicInteger(0);
            while (r3.hasNext()) {
                if (entry.getKey().equals(new URI(str).getHost())) {
                    entry.setValue(Double.valueOf(entry.getValue().doubleValue() + d13));
                    atomicInteger.set(1);
                    break;
                }
            }
            if (atomicInteger.get() == 0) {
                this.ipList.put(new URI(str).getHost(), Double.valueOf(d13));
            }
        } else {
            z13 = z14;
        }
        if (z13 || getConnectCount() >= 20) {
            commitNetworkInfoBg();
        }
    }

    public static boolean isBackgroundFlowReportMonitor() {
        return isBackgroundFlowReportMonitor;
    }

    public static void setBackgroundFlowMaxMinuteValue(int i12) {
        backgroundFlowMaxMinuteValue = i12;
    }

    public static void setBackgroundFlowReportMonitor(boolean z12) {
        isBackgroundFlowReportMonitor = z12;
    }

    public void commitBackgroundFlowReport(final boolean z12, final String str, final long j12, final long j13, final long j14, final long j15) {
        ThreadPoolExecutor threadPoolExecutor = this.backgroundFlowExecutor;
        if (threadPoolExecutor == null) {
            return;
        }
        threadPoolExecutor.submit(new Runnable() { // from class: com.taobao.analysis.flow.BackgroundFlowReport.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BackgroundFlowReport.this.handerBgFlow(z12, str, j12, j13, j14, j15);
                } catch (Throwable th2) {
                    ALog.d(BackgroundFlowReport.TAG, "run commitBackgroundFlowReport failed", null, th2, new Object[0]);
                }
            }
        });
    }

    public void commitNetworkInfoBg() {
        this.backgroundFlowExecutor.submit(new Runnable() { // from class: com.taobao.analysis.flow.BackgroundFlowReport.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (BackgroundFlowReport.this.ipList.isEmpty() && BackgroundFlowReport.this.connectCountList.isEmpty() && BackgroundFlowReport.this.durationList.isEmpty() && BackgroundFlowReport.this.flowCount.get() == 0) {
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (Map.Entry entry : BackgroundFlowReport.this.ipList.entrySet()) {
                        sb2.append("[");
                        sb2.append((String) entry.getKey());
                        sb2.append(": ");
                        sb2.append(entry.getValue());
                        sb2.append("] ");
                    }
                    StringBuilder sb3 = new StringBuilder();
                    for (Map.Entry entry2 : BackgroundFlowReport.this.connectCountList.entrySet()) {
                        sb3.append("[");
                        sb3.append((String) entry2.getKey());
                        sb3.append(": ");
                        sb3.append(entry2.getValue());
                        sb3.append("] ");
                    }
                    StringBuilder sb4 = new StringBuilder();
                    Iterator it = BackgroundFlowReport.this.durationList.entrySet().iterator();
                    while (it.hasNext()) {
                        sb4.append((String) ((Map.Entry) it.next()).getValue());
                    }
                    BackgroundFlowReport.this.timePeriod.set(((int) ((((System.currentTimeMillis() / 1000) / 60) / 60) % 24)) + 8);
                    a.f73674a.commitStat(new BgFlowReportStatistic(sb3.toString(), sb4.toString(), sb2.toString(), BackgroundFlowReport.this.flowSize, (BackgroundFlowReport.this.flowTime * 1.0d) / 1000.0d, BackgroundFlowReport.this.flowCount.get(), BackgroundFlowReport.this.timePeriod.get(), BackgroundFlowReport.this.getConnectCount()));
                    BackgroundFlowReport.this.clear();
                } catch (Throwable th2) {
                    ALog.d(BackgroundFlowReport.TAG, "run commitNetworkInfoBg failed", null, th2, new Object[0]);
                }
            }
        });
    }

    public void createConnectCount(String str, String str2, final String str3) {
        this.backgroundFlowExecutor.submit(new Runnable() { // from class: com.taobao.analysis.flow.BackgroundFlowReport.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AtomicInteger atomicInteger = new AtomicInteger(0);
                    for (Map.Entry entry : BackgroundFlowReport.this.connectCountList.entrySet()) {
                        if (((String) entry.getKey()).equals(str3)) {
                            entry.setValue(Integer.valueOf(((Integer) entry.getValue()).intValue() + 1));
                            atomicInteger.set(1);
                            break;
                        }
                    }
                    if (atomicInteger.get() == 0) {
                        BackgroundFlowReport.this.connectCountList.put(str3, 1);
                    }
                } catch (Throwable th2) {
                    ALog.d(BackgroundFlowReport.TAG, "createConnectCount failed", null, th2, new Object[0]);
                }
            }
        });
    }
}
