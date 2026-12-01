package com.alibaba.aliexpress.gundam.ocean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum GdmNetworkProtocol {
    https("0"),
    spdy("1"),
    accs("2"),
    mtop("3");

    private String flag;

    GdmNetworkProtocol(String str) {
        this.flag = str;
    }

    public String getFlag() {
        return this.flag;
    }
}
