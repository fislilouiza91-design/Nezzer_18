package com.taobao.monitor.adapter.network;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ILiteDb {
    void delete();

    void insert(String str);

    List<String> select();
}
