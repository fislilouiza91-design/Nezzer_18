package com.taobao.android.riverlogger.inspector;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum MessagePriority {
    Normal(0),
    Low(1);

    public final int value;

    MessagePriority(int i) {
        this.value = i;
    }

    public static MessagePriority valueOf(int i) {
        return i == 1 ? Low : Normal;
    }
}
