package com.uc.webview.internal.interfaces;

import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface IPlatformPort extends IExtender {

    @Interface
    public static final class Instance {
        private static volatile IPlatformPort sInstance;

        public static IPlatformPort get() {
            return sInstance;
        }

        public static void set(IPlatformPort iPlatformPort) {
            sInstance = iPlatformPort;
        }
    }

    void onDestroy();

    void onLowMemory();

    void onOrientationChanged();

    void onPause();

    void onResume();

    void onScreenLock();

    void onScreenUnLock();

    void onTrimMemory(int i12);

    void onWindowSizeChanged();
}
