package com.aliexpress.sky.user.interf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum ISkyUserModule$Command {
    LOGIN("LOGIN"),
    REGISTER("REGISTER");

    private String mText;

    ISkyUserModule$Command(String str) {
        this.mText = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mText;
    }
}
