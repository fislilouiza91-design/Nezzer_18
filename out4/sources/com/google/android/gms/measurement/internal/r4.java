package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r4 {
    public static String a(Context context) {
        try {
            return context.getResources().getResourcePackageName(2131887308);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }
}
