package com.taobao.analysis.flow;

import android.text.TextUtils;
import com.taobao.analysis.stat.PageFlowStatistic;
import com.taobao.analysis.util.NetAnalyUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PageFlowReport {
    private static final int MAX_PAGE_ENTRIES = 20;
    private static final String TAG = "NWAnalysis.PageFlow";
    private static volatile PageFlowReport flowReport;
    final Map<String, Flow> pageFLowMap = new LinkedHashMap<String, Flow>(21, 0.75f, false) { // from class: com.taobao.analysis.flow.PageFlowReport.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, Flow> entry) {
            return size() > 20;
        }
    };

    private PageFlowReport() {
    }

    public static PageFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (PageFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new PageFlowReport();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return flowReport;
    }

    public synchronized void commitPageFlow(String str, long j12, long j13) {
        try {
            if (!TextUtils.isEmpty(str) && (j12 != 0 || j13 != 0)) {
                Flow flow = this.pageFLowMap.get(str);
                if (flow == null) {
                    flow = new Flow();
                    this.pageFLowMap.put(str, flow);
                }
                flow.reqCount++;
                flow.upstream += j12;
                flow.downstream += j13;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void tryCommitPageFlow() {
        try {
            for (Map.Entry<String, Flow> entry : this.pageFLowMap.entrySet()) {
                Flow value = entry.getValue();
                if (value != null) {
                    long j12 = value.pageStayTimes / 1000;
                    long j13 = value.upstream;
                    long j14 = value.downstream;
                    if (j12 != 0 && (j13 != 0 || j14 != 0)) {
                        if (NetAnalyUtils.isLogger) {
                            entry.getKey();
                            long j15 = (j13 + j14) / j12;
                            long j16 = j13 / j12;
                            long j17 = j14 / j12;
                        }
                        a.f73674a.commitStat(new PageFlowStatistic(entry.getKey(), j13, j14, value.reqCount, j12));
                    }
                }
            }
            this.pageFLowMap.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void updatePageEnterPoint(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Flow flow = this.pageFLowMap.get(str);
            if (flow == null) {
                flow = new Flow();
                this.pageFLowMap.put(str, flow);
            }
            flow.enterPagePoint = System.currentTimeMillis();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void updatePageExitPoint(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Flow flow = this.pageFLowMap.get(str);
            if (flow != null) {
                if (flow.enterPagePoint != 0) {
                    flow.pageStayTimes = (System.currentTimeMillis() - flow.enterPagePoint) + flow.pageStayTimes;
                }
                flow.enterPagePoint = 0L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
