package com.google.android.gms.auth.api.phone;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Target({ElementType.TYPE_PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.SOURCE)
public @interface SmsCodeAutofillClient$PermissionState {
    public static final int DENIED = 2;
    public static final int GRANTED = 1;
    public static final int NONE = 0;
}
