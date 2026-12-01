package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzff;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n4 extends androidx.collection.f {
    public final /* synthetic */ q4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(q4 q4Var) {
        super(20);
        this.a = q4Var;
    }

    public final Object create(Object obj) {
        String str = (String) obj;
        com.google.android.gms.common.internal.g.e(str);
        q4 q4Var = this.a;
        q4Var.h();
        com.google.android.gms.common.internal.g.e(str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        androidx.collection.a aVar = q4Var.h;
        zzff zzffVar = (zzff) aVar.get(str);
        if (zzffVar == null || zzffVar.zza() == 0) {
            return null;
        }
        if (!aVar.containsKey(str) || aVar.get(str) == null) {
            q4Var.m(str);
        } else {
            q4Var.n(str, (zzff) aVar.get(str));
        }
        return (zzc) q4Var.j.snapshot().get(str);
    }
}
