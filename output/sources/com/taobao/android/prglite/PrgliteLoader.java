package com.taobao.android.prglite;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PrgliteLoader {
    public static void init() {
        try {
            System.loadLibrary("prglite.3.0");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
