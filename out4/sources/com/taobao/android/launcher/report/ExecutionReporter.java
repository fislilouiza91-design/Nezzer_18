package com.taobao.android.launcher.report;

import android.content.Context;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.common.api.switches.LaunchSwitchProvider;
import com.taobao.android.launcher.statistics.DAGRuntime;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ExecutionReporter {
    private static Printer printer;

    public interface Printer {
        void onPrint(DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary);
    }

    public static void reportDAGStage(Context context, DAGStage<String, Void> dAGStage, ExecutionSummary executionSummary) {
        Printer printer2 = printer;
        if (printer2 != null) {
            printer2.onPrint(dAGStage, executionSummary);
        }
        if (LaunchSwitchProvider.getInstance().getLaunchSwitch().isDAGReportEnable()) {
            DAGRuntime.reportDAGStage(context, dAGStage, executionSummary);
        }
    }

    public static void setPrinter(Printer printer2) {
        printer = printer2;
    }
}
