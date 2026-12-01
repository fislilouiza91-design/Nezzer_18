package com.taobao.downloader.util;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IdGenerator {
    private static int id;

    public static synchronized int nextId() {
        int i12;
        try {
            if (id >= Integer.MAX_VALUE) {
                id = 0;
            }
            i12 = id;
            id = i12 + 1;
        } catch (Throwable th2) {
            throw th2;
        }
        return i12;
    }
}
