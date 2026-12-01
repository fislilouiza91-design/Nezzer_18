package com.alibaba.sdk.android.media.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum NetState {
    NET_NO("no", 0),
    NET_2G("2g", 102400),
    NET_3G("3g", 524288),
    NET_4G("4g", 1048576),
    NET_WIFI("wifi", 4194304);

    private String format;
    private int length;

    NetState(String str, int i) {
        this.format = str;
        this.length = i;
    }

    public String getFormat() {
        return this.format;
    }

    public int getLength() {
        return this.length;
    }
}
