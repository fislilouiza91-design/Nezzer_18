package com.taobao.android.riverlogger.inspector;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum MessagePriority {
    Normal(0),
    Low(1);

    public final int value;

    MessagePriority(int i12) {
        this.value = i12;
    }

    public static MessagePriority valueOf(int i12) {
        return i12 == 1 ? Low : Normal;
    }
}
