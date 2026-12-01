package com.taobao.android.launcher.common.api.params;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LaunchParamProvider {
    private static final LaunchParamProvider INSTANCE = new LaunchParamProvider();
    private ILauncherParamFactory mParamFactory;

    private LaunchParamProvider() {
    }

    public static LaunchParamProvider getInstance() {
        return INSTANCE;
    }

    public ILauncherParamFactory getParamFactory() {
        ILauncherParamFactory iLauncherParamFactory = this.mParamFactory;
        if (iLauncherParamFactory != null) {
            return iLauncherParamFactory;
        }
        throw new NullPointerException("Trying to get paramFactory without setting it first");
    }

    public void setParamFactory(ILauncherParamFactory iLauncherParamFactory) {
        if (this.mParamFactory != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.mParamFactory == null) {
                    this.mParamFactory = iLauncherParamFactory;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
