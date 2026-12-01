package com.taobao.message.uicommon.type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum BusinessMessageType {
    FEED("n_"),
    CHAT_FLOW("c_"),
    ALL("a_");

    private String prefix;

    BusinessMessageType(String str) {
        this.prefix = str;
    }

    public String getPrefix() {
        return this.prefix;
    }
}
