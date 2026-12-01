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

    public static void setUseNewThread(boolean z12) {
        mIsUseNewThread = z12;
    }

    public static void setUseRecycle(boolean z12) {
        mIsUseRecycle = z12;
    }
}
