package com.iap.ac.android.common.data;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IDataStorage {
    boolean clear();

    boolean delete(String str);

    String get(String str);

    boolean save(String str, String str2);
}
