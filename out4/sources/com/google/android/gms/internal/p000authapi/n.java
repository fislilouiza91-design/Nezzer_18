package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.d0;
import com.google.android.gms.common.internal.c;
import com.google.android.gms.common.internal.d;
import yh1.f;
import yh1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends d {
    public final g B;

    public n(Context context, Looper looper, c cVar, g gVar, d0 d0Var, d0 d0Var2) {
        super(context, looper, 68, cVar, d0Var, d0Var2);
        gVar = gVar == null ? g.c : gVar;
        f fVar = new f();
        fVar.a = Boolean.FALSE;
        g gVar2 = g.c;
        gVar.getClass();
        fVar.a = Boolean.valueOf(gVar.a);
        fVar.b = gVar.b;
        fVar.b = l.a();
        this.B = new g(fVar);
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final int j() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* synthetic */ IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof zbe ? (zbe) iInterfaceQueryLocalInterface : new zbe(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Bundle q() {
        g gVar = this.B;
        gVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", gVar.a);
        bundle.putString("log_session_id", gVar.b);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.b
    public final String t() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String u() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
