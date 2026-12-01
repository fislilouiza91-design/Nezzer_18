package com.aliexpress.module.shippingaddress.form.component.vm;

import com.aliexpress.module.shippingaddress.form.component.utils.TipMode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f36029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f36030b;

    static {
        int[] iArr = new int[TipMode.values().length];
        f36029a = iArr;
        TipMode tipMode = TipMode.INIT;
        iArr[tipMode.ordinal()] = 1;
        iArr[TipMode.FOCUS.ordinal()] = 2;
        iArr[TipMode.TEXT_CHANGE.ordinal()] = 3;
        iArr[TipMode.LOSE_FOCUS.ordinal()] = 4;
        int[] iArr2 = new int[TipMode.values().length];
        f36030b = iArr2;
        iArr2[tipMode.ordinal()] = 1;
    }
}
