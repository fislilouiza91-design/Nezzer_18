package com.taobao.android.tlog.protocol.model.reply.base;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class StorageInfo extends LinkedHashMap<String, String> {
    private static final long serialVersionUID = 1;

    public StorageInfo set(String str, String str2) {
        put(str, str2);
        return this;
    }
}
