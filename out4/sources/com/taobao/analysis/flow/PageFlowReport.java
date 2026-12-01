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
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return flowReport;
    }

    public synchronized void commitPageFlow(String str, long j, long j2) {
        try {
            if (!TextUtils.isEmpty(str) && (j != 0 || j2 != 0)) {
                Flow flow = this.pageFLowMap.get(str);
                if (flow == null) {
                    flow = new Flow();
                    this.pageFLowMap.put(str, flow);
                }
                flow.reqCount++;
                flow.upstream += j;
                flow.downstream += j2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void tryCommitPageFlow() {
        try {
            for (Map.Entry<String, Flow> entry : this.pageFLowMap.entrySet()) {
                Flow value = entry.getValue();
                if (value != null) {
                    long j = value.pageStayTimes / 1000;
                    long j2 = value.upstream;
                    long j3 = value.downstream;
                    if (j != 0 && (j2 != 0 || j3 != 0)) {
                        if (NetAnalyUtils.isLogger) {
                            entry.getKey();
                            long j4 = (j2 + j3) / j;
                            long j5 = j2 / j;
                            long j6 = j3 / j;
                        }
                        a.a.commitStat(new PageFlowStatistic(entry.getKey(), j2, j3, value.reqCount, j));
                    }
                }
            }
            this.pageFLowMap.clear();
        } catch (Throwable th) {
            throw th;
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
        } catch (Throwable th) {
            throw th;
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
        } catch (Throwable th) {
            throw th;
        }
    }
}
