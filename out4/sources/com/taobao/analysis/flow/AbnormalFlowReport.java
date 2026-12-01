package com.taobao.analysis.flow;

import android.annotation.TargetApi;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.analysis.util.NetAnalyUtils;
import com.taobao.orange.OrangeConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AbnormalFlowReport {
    private static final String TAG = "NWAnalysis.AbnormalFlow";
    private static volatile AbnormalFlowReport flowReport = null;
    private static long maxFileSize = 0;
    private static long maxMemoryRecord = 0;
    private static long maxUnitTimeFlow = 0;
    private static boolean needMonitor = false;
    private long enterAppPoint;
    final List<Flow> pageFLowList = new ArrayList();
    private boolean firstInit = true;

    private AbnormalFlowReport() {
    }

    public static void getAbnormalFlowConfig(String str) {
        needMonitor = o.b(str, "needMonitor", "false");
        maxUnitTimeFlow = Long.parseLong(OrangeConfig.getInstance().getConfig(str, "maxUnitTimeFlow", "100"));
        maxMemoryRecord = Long.parseLong(OrangeConfig.getInstance().getConfig(str, "maxMemoryRecord", "50"));
        maxFileSize = Long.parseLong(OrangeConfig.getInstance().getConfig(str, "maxFileSize", "2000"));
    }

    public static AbnormalFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (AbnormalFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new AbnormalFlowReport();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return flowReport;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ab A[Catch: all -> 0x002a, Exception -> 0x002d, TryCatch #4 {Exception -> 0x002d, all -> 0x002a, blocks: (B:5:0x0005, B:7:0x0013, B:9:0x0019, B:11:0x0026, B:15:0x0030, B:17:0x0040, B:20:0x0057, B:21:0x0062, B:23:0x0068, B:32:0x0090, B:36:0x00ad, B:40:0x00be, B:39:0x00bc, B:35:0x00ab, B:28:0x007c, B:30:0x0088, B:41:0x00ed, B:19:0x004c), top: B:53:0x0005, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc A[Catch: all -> 0x002a, Exception -> 0x002d, TryCatch #4 {Exception -> 0x002d, all -> 0x002a, blocks: (B:5:0x0005, B:7:0x0013, B:9:0x0019, B:11:0x0026, B:15:0x0030, B:17:0x0040, B:20:0x0057, B:21:0x0062, B:23:0x0068, B:32:0x0090, B:36:0x00ad, B:40:0x00be, B:39:0x00bc, B:35:0x00ab, B:28:0x007c, B:30:0x0088, B:41:0x00ed, B:19:0x004c), top: B:53:0x0005, outer: #1 }] */
    @TargetApi(8)
    private void writeToTlogAbnormalFile(List<Flow> list) {
        String str;
        String str2;
        String str3;
        if (list == null) {
            return;
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                File externalFilesDir = NetAnalyUtils.context.getExternalFilesDir("logs");
                if (externalFilesDir.exists() && externalFilesDir.isDirectory()) {
                    File file = new File(externalFilesDir, "abnormalFlowLog.log");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    bufferedWriter = file.length() > maxFileSize * 1000 ? new BufferedWriter(new FileWriter(file, false)) : new BufferedWriter(new FileWriter(file, true));
                    StringBuilder sb = new StringBuilder();
                    for (Flow flow : this.pageFLowList) {
                        String str4 = "";
                        if (TextUtils.isEmpty(flow.refer)) {
                            str = "other";
                        } else {
                            String[] strArrSplitRefer = NetAnalyUtils.splitRefer(flow.refer);
                            String str5 = strArrSplitRefer[0];
                            if (strArrSplitRefer.length >= 2) {
                                str2 = strArrSplitRefer[1];
                                str = str5;
                            } else {
                                str = str5;
                            }
                            sb.setLength(0);
                            sb.append(str);
                            sb.append(',');
                            sb.append(str2);
                            sb.append(',');
                            if (TextUtils.isEmpty(flow.activityName)) {
                                str3 = "";
                            } else {
                                str3 = flow.activityName;
                            }
                            sb.append(str3);
                            sb.append(',');
                            if (TextUtils.isEmpty(flow.url)) {
                                str4 = flow.url;
                            }
                            sb.append(str4);
                            sb.append(',');
                            sb.append(flow.isBackground ? 1 : 0);
                            sb.append(',');
                            sb.append(flow.netType);
                            sb.append(',');
                            sb.append(flow.upstream);
                            sb.append(',');
                            sb.append(flow.downstream);
                            bufferedWriter.write(sb.toString());
                            bufferedWriter.newLine();
                        }
                        str2 = "";
                        sb.setLength(0);
                        sb.append(str);
                        sb.append(',');
                        sb.append(str2);
                        sb.append(',');
                        if (TextUtils.isEmpty(flow.activityName)) {
                            str3 = "";
                        } else {
                            str3 = flow.activityName;
                        }
                        sb.append(str3);
                        sb.append(',');
                        if (TextUtils.isEmpty(flow.url)) {
                            str4 = flow.url;
                        }
                        sb.append(str4);
                        sb.append(',');
                        sb.append(flow.isBackground ? 1 : 0);
                        sb.append(',');
                        sb.append(flow.netType);
                        sb.append(',');
                        sb.append(flow.upstream);
                        sb.append(',');
                        sb.append(flow.downstream);
                        bufferedWriter.write(sb.toString());
                        bufferedWriter.newLine();
                    }
                    bufferedWriter.flush();
                }
                if (bufferedWriter != null) {
                    bufferedWriter.close();
                }
            } catch (IOException unused) {
            }
        } catch (Exception unused2) {
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
        } catch (Throwable th) {
            if (bufferedWriter != null) {
                try {
                    bufferedWriter.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    public synchronized void commitAbnormalFlow(String str, String str2, String str3, boolean z, long j, long j2) {
        try {
            if (needMonitor && maxUnitTimeFlow != 0 && maxMemoryRecord != 0 && maxFileSize != 0) {
                if (this.firstInit) {
                    setEnterAppPoint();
                    this.firstInit = false;
                }
                if (!TextUtils.isEmpty(str3) && str3.length() > 128) {
                    str3 = NetAnalyUtils.convertUrl(str3);
                }
                String str4 = str3;
                if (this.pageFLowList.size() <= maxMemoryRecord) {
                    this.pageFLowList.add(new Flow(str, str2, str4, z, NetAnalyUtils.curNetType, j, j2));
                } else {
                    tryCommitAbnormalFlow(false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setEnterAppPoint() {
        this.enterAppPoint = System.currentTimeMillis();
    }

    public synchronized void tryCommitAbnormalFlow(boolean z) {
        try {
            if (this.enterAppPoint != 0 && needMonitor && maxUnitTimeFlow != 0 && maxMemoryRecord != 0 && maxFileSize != 0) {
                long j = 0;
                for (Flow flow : this.pageFLowList) {
                    j += flow.upstream + flow.downstream;
                }
                if (j > (System.currentTimeMillis() - this.enterAppPoint) * maxUnitTimeFlow) {
                    writeToTlogAbnormalFile(this.pageFLowList);
                    AppMonitor.Counter.commit("networkPrefer", "invalidFlow", (String) null, this.pageFLowList.size());
                }
                if (z) {
                    this.enterAppPoint = 0L;
                } else {
                    this.enterAppPoint = System.currentTimeMillis();
                }
                this.pageFLowList.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
