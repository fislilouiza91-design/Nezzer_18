package com.aliexpress.android.moduleaisku.ui;

import android.os.Parcel;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class t {
    public static IObjectWrapper a(Parcel parcel) {
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
        parcel.recycle();
        return iObjectWrapperAsInterface;
    }

    public static String b(GalaxySKUInfo galaxySKUInfo) {
        return Long.valueOf(galaxySKUInfo.getSkuId()).toString();
    }
}
