package com.taobao.analysis.flow;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtFlowReport {
    private static final String TAG = "NWAnalysis.UtFlow";
    private static volatile UtFlowReport flowReport;
    private long ut_downstream;
    private long ut_upstream;

    private UtFlowReport() {
    }

    public static UtFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (UtFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new UtFlowReport();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return flowReport;
    }

    public synchronized void commitUtFlow(long j12, long j13) {
        this.ut_upstream += j12;
        this.ut_downstream += j13;
    }

    public synchronized void tryCommitUtFlow() {
        SingleFlowReport.getInstance().commitFlow("ut", true, null, null, null, null, this.ut_upstream, this.ut_downstream);
        this.ut_upstream = 0L;
        this.ut_downstream = 0L;
    }
}
