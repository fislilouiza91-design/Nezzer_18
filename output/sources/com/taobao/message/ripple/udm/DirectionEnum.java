package com.taobao.message.ripple.udm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum DirectionEnum {
    OLD("old"),
    NEW("new");

    private final String value;

    DirectionEnum(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "I am DirectionEnum " + this.value;
    }
}
