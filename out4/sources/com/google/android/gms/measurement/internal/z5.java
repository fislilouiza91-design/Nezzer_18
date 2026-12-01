package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z5 implements tj1.c {
    public final Object a;

    public /* synthetic */ z5(Object obj) {
        this.a = obj;
    }

    public boolean a() {
        x4 x4Var = (x4) this.a;
        if (!TextUtils.isEmpty(x4Var.b)) {
            return false;
        }
        p3 p3Var = x4Var.i;
        x4.k(p3Var);
        return Log.isLoggable(p3Var.r(), 3);
    }

    @Override // tj1.c
    public Object zza() {
        com.google.android.play.core.appupdate.g gVar = (com.google.android.play.core.appupdate.g) ((tj1.c) this.a).zza();
        if (gVar != null) {
            return gVar;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
