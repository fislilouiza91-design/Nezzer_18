package com.aliexpress.module.shippingaddress.form.component.vm;

import com.aliexpress.module.shippingaddress.form.component.event.KycResultEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f36042a;

    static {
        int[] iArr = new int[KycResultEvent.Result.values().length];
        f36042a = iArr;
        iArr[KycResultEvent.Result.VERIFIED.ordinal()] = 1;
        iArr[KycResultEvent.Result.FAILED.ordinal()] = 2;
        iArr[KycResultEvent.Result.CANCELLED.ordinal()] = 3;
    }
}
