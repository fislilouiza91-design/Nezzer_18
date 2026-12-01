package com.taobao.android.launcher.common.api.switches;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LaunchSwitchProvider {
    private static final LaunchSwitchProvider ourInstance = new LaunchSwitchProvider();
    private ILauncherSwitch mLaunchSwitch;

    private LaunchSwitchProvider() {
    }

    public static LaunchSwitchProvider getInstance() {
        return ourInstance;
    }

    public ILauncherSwitch getLaunchSwitch() {
        ILauncherSwitch iLauncherSwitch = this.mLaunchSwitch;
        if (iLauncherSwitch != null) {
            return iLauncherSwitch;
        }
        throw new NullPointerException("Trying to get LaunchSwitch before it's set in provider");
    }

    public void setLaunchSwitch(ILauncherSwitch iLauncherSwitch) {
        if (this.mLaunchSwitch != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.mLaunchSwitch == null) {
                    this.mLaunchSwitch = iLauncherSwitch;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
