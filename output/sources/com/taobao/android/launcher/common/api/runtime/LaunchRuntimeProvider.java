package com.taobao.android.launcher.common.api.runtime;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LaunchRuntimeProvider {
    private static final LaunchRuntimeProvider ourInstance = new LaunchRuntimeProvider();
    private ILaunchRuntime mLaunchRuntime;

    private LaunchRuntimeProvider() {
    }

    public static LaunchRuntimeProvider getInstance() {
        return ourInstance;
    }

    public ILaunchRuntime getLaunchRuntime() {
        ILaunchRuntime iLaunchRuntime = this.mLaunchRuntime;
        if (iLaunchRuntime != null) {
            return iLaunchRuntime;
        }
        throw new NullPointerException("Trying to get Launch Runtime before initialize it first");
    }

    public void setLaunchRuntime(ILaunchRuntime iLaunchRuntime) {
        if (this.mLaunchRuntime != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.mLaunchRuntime == null) {
                    this.mLaunchRuntime = iLaunchRuntime;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
