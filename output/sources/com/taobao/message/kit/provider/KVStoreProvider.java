package com.taobao.message.kit.provider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface KVStoreProvider {
    boolean addStringKV(String str, String str2);

    void addStringKVByApply(String str, String str2);

    String getStringKV(String str);
}
