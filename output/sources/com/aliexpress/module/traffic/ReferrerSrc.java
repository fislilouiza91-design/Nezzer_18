package com.aliexpress.module.traffic;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public enum ReferrerSrc {
    AIDL("aidl"),
    BROADCAST("broadcast"),
    UNKNOWN("unknown");

    private String mText;

    ReferrerSrc(String str) {
        this.mText = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mText;
    }
}
