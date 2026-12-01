package com.taobao.message.ripple.udm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum MessageTypeEnum {
    IM(0),
    NOTIFY(1);

    private final int value;

    MessageTypeEnum(int i12) {
        this.value = i12;
    }

    public int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "I am MessageTypeEnum " + this.value;
    }
}
