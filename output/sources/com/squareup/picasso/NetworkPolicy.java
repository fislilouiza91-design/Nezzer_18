package com.squareup.picasso;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum NetworkPolicy {
    NO_CACHE(1),
    NO_STORE(2),
    OFFLINE(4);

    final int index;

    NetworkPolicy(int i12) {
        this.index = i12;
    }

    public static boolean isOfflineOnly(int i12) {
        return (i12 & OFFLINE.index) != 0;
    }

    public static boolean shouldReadFromDiskCache(int i12) {
        return (i12 & NO_CACHE.index) == 0;
    }

    public static boolean shouldWriteToDiskCache(int i12) {
        return (i12 & NO_STORE.index) == 0;
    }
}
