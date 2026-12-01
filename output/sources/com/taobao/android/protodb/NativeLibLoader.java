package com.taobao.android.protodb;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NativeLibLoader {
    private static final int PROTODB_VERSION_5 = 5;
    private static volatile int sNativeLibraryVersion = -1;

    public static boolean isNativeLibraryLoaded() {
        return sNativeLibraryVersion > 0;
    }

    public static int loadNativeLibrary() {
        if (sNativeLibraryVersion > 0) {
            return sNativeLibraryVersion;
        }
        try {
            System.loadLibrary("ProtoDB2");
            sNativeLibraryVersion = 5;
        } catch (Throwable unused) {
        }
        return sNativeLibraryVersion;
    }
}
