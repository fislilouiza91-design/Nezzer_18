package com.ahe.android.hybridengine.widget;

import android.app.Application;
import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o {
    public static Application a() {
        return za0.k.c().a();
    }

    public static float b(Context context, int i10, float f10) {
        return TypedValue.applyDimension(i10, f10, context.getResources().getDisplayMetrics());
    }

    public static String c(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(s71.a.c(str2, str3));
        sb2.append(str4);
        return sb2.toString();
    }
}
