package com.taobao.application.common.data;

import android.content.SharedPreferences;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.processor.launcher.LauncherProcessor;
import com.taobao.monitor.storage.ProcedureStorage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AppLaunchHelper extends AbstractHelper {
    private static void setLastLaunchTime(long j12) {
        SharedPreferences.Editor editorEdit = Global.instance().context().getSharedPreferences(ProcedureStorage.DEFAULT_SAVE_DIR, 0).edit();
        editorEdit.putLong("lastStartProcessTime", j12);
        editorEdit.apply();
    }

    public void setIsFirstLaunch(boolean z12) {
        this.preferences.putBoolean("isFirstLaunch", z12);
    }

    public void setIsFullNewInstall(boolean z12) {
        this.preferences.putBoolean("isFullNewInstall", z12);
    }

    public void setLastProcessTime(long j12) {
        this.preferences.putLong("lastStartProcessTime", j12);
    }

    public void setLaunchType(String str) {
        if (LauncherProcessor.WARM.equals(str)) {
            str = LauncherProcessor.HOT;
        }
        this.preferences.putString("launchType", str);
    }

    public void setStartAppOnCreateSystemClockTime(long j12) {
        this.preferences.putLong("startAppOnCreateSystemClockTime", j12);
    }

    public void setStartAppOnCreateSystemTime(long j12) {
        this.preferences.putLong("startAppOnCreateSystemTime", j12);
    }

    public void setStartProcessSystemClockTime(long j12) {
        this.preferences.putLong("startProcessSystemClockTime", j12);
    }

    public void setStartProcessSystemTime(long j12) {
        this.preferences.putLong("startProcessSystemTime", j12);
        setLastLaunchTime(j12);
    }
}
