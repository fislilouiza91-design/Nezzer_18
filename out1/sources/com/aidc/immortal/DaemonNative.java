package com.aidc.immortal;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
class DaemonNative {
    private static final String TAG = "DaemonNative";

    static {
        try {
            System.loadLibrary("core_daemon");
        } catch (Exception e10) {
            KLog.d(TAG, "load core daemon so fail", e10, new Object[0]);
        }
    }

    public static native int nativeHoldFileLock(String str);

    public static native int nativeSetSid();

    public static native int nativeWaitOneFileLock(String str);
}
