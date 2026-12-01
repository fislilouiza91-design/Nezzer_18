package com.taobao.rxm.common;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RxModel4Phenix {
    private static boolean mIsUseNewThread = true;
    private static boolean mIsUseRecycle = false;

    public static boolean isUseNewThread() {
        return mIsUseNewThread;
    }

    public static boolean isUseRecycle() {
        return mIsUseRecycle;
    }

    public static void setUseNewThread(boolean z) {
        mIsUseNewThread = z;
    }

    public static void setUseRecycle(boolean z) {
        mIsUseRecycle = z;
    }
}
