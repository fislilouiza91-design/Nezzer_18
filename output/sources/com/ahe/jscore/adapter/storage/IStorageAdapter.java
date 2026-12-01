package com.ahe.jscore.adapter.storage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface IStorageAdapter {
    boolean exist(String str);

    Object get(String str);

    void remove(String str);

    void set(String str, Object obj);
}
