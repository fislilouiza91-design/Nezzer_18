package com.taobao.message.ripple.udm.condition;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum OperatorEnum {
    GREATER("greater"),
    EQUAL("equal"),
    NOT_EQUAL("not_equal"),
    IN("in"),
    LESS("less"),
    BETWEEN("between");

    private final String value;

    OperatorEnum(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
