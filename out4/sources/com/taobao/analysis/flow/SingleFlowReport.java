package com.taobao.analysis.flow;

import android.text.TextUtils;
import com.taobao.analysis.stat.SingleFlowStatistic;
import com.taobao.analysis.util.NetAnalyUtils;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SingleFlowReport {
    private static final String TAG = "NWAnalysis.SingleFlow";
    private static volatile SingleFlowReport flowReport;

    private SingleFlowReport() {
    }

    public static SingleFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (SingleFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new SingleFlowReport();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return flowReport;
    }

    public void commitFlow(String str, boolean z, String str2, String str3, String str4, String str5, long j, long j2) {
        String str6;
        String str7;
        String strConvertUrl;
        if (j == 0 && j2 == 0) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str7 = "other";
            str6 = null;
        } else {
            String[] strArrSplitRefer = NetAnalyUtils.splitRefer(str);
            String str8 = strArrSplitRefer[0];
            str6 = strArrSplitRefer.length >= 2 ? strArrSplitRefer[1] : null;
            str7 = str8;
        }
        if (TextUtils.isEmpty(str3)) {
            strConvertUrl = null;
        } else {
            strConvertUrl = str3.length() >= 128 ? NetAnalyUtils.convertUrl(str3) : str3;
        }
        a.a.commitStat(new SingleFlowStatistic(str7, str6, z, str2, strConvertUrl, TextUtils.isEmpty(str4) ? str7 : str4, str5, j, j2));
    }
}
