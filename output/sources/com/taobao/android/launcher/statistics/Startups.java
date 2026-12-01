package com.taobao.android.launcher.statistics;

import android.content.Context;
import com.taobao.android.job.core.base.Log;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.common.api.switches.LaunchSwitchProvider;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Startups {
    private static final String SWITCH_REPORT_STARTUP = ".report_startup_data";
    public static final String TAG = "Startups";

    public static void addJank(int i12, long j12) {
        Startup.Lazy.getInstance().addJank(i12, j12);
    }

    public static void addStage(String str, ExecutionSummary executionSummary, Map<String, ExecutionSummary> map) {
        Startup.Lazy.getInstance().addStage(str, executionSummary, map);
    }

    public static void dump(Context context) {
        Startup.Lazy.getInstance().dump(context);
    }

    public static boolean isEnabled() {
        return LaunchSwitchProvider.getInstance().getLaunchSwitch().isSwitchOn(SWITCH_REPORT_STARTUP);
    }

    public static void start() {
        Startup.Lazy.getInstance().start();
    }

    public static void submit(final Context context) {
        Log.e(TAG, "[Startup][commit] submit", new Object[0]);
        LazyExecutor.Startup.EXECUTOR.submit(new Runnable() { // from class: com.taobao.android.launcher.statistics.Startups.1
            @Override // java.lang.Runnable
            public void run() {
                Startup.Lazy.getInstance().submit(context);
                Startup.Lazy.getInstance().teardown();
            }
        });
    }

    public static void teardown() {
        Startup.Lazy.getInstance().teardown();
    }
}
