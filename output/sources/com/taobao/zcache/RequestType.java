package com.taobao.zcache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum RequestType {
    Normal(0),
    UniApp(1),
    Weex(2),
    Web(3);

    public final int value;

    RequestType(int i12) {
        this.value = i12;
    }
}
