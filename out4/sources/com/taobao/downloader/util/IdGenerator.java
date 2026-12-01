package com.taobao.downloader.util;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IdGenerator {
    private static int id;

    public static synchronized int nextId() {
        int i;
        try {
            if (id >= Integer.MAX_VALUE) {
                id = 0;
            }
            i = id;
            id = i + 1;
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }
}
