package com.taobao.phenix.cache.disk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CacheUnavailableException extends Exception {
    public CacheUnavailableException(DiskCache diskCache, String str) {
        super("disk cache=" + diskCache + " open failed, url=" + str);
    }
}
