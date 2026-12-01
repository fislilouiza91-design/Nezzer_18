package com.aliexpress.module.shippingaddress.exception;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressLocalException extends Exception {

    @NonNull
    public String code;

    public AddressLocalException(String str, String str2, String str3) {
        super(str2);
        this.code = str;
    }
}
