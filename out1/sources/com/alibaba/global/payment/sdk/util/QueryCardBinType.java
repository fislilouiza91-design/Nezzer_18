package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum QueryCardBinType {
    LOCAL("local"),
    SERVER("default");

    private String value;

    QueryCardBinType(String str) {
        this.value = str;
    }

    @NonNull
    public static QueryCardBinType parse(String str) {
        QueryCardBinType queryCardBinType = LOCAL;
        return TextUtils.equals(str, queryCardBinType.value) ? queryCardBinType : SERVER;
    }
}
