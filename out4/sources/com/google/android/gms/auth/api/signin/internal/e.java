package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends com.google.android.gms.common.internal.d {
    public final GoogleSignInOptions B;

    public e(Context context, Looper looper, com.google.android.gms.common.internal.c cVar, @Nullable GoogleSignInOptions googleSignInOptions, d0 d0Var, d0 d0Var2) {
        GoogleSignInOptions.a aVar;
        super(context, looper, 91, cVar, d0Var, d0Var2);
        if (googleSignInOptions != null) {
            aVar = new GoogleSignInOptions.a();
            aVar.a = new HashSet();
            aVar.h = new HashMap();
            aVar.a = new HashSet(googleSignInOptions.zah);
            aVar.b = googleSignInOptions.zak;
            aVar.c = googleSignInOptions.zal;
            aVar.d = googleSignInOptions.zaj;
            aVar.e = googleSignInOptions.zam;
            aVar.f = googleSignInOptions.zai;
            aVar.g = googleSignInOptions.zan;
            aVar.h = GoogleSignInOptions.zam(googleSignInOptions.zao);
            aVar.i = googleSignInOptions.zap;
        } else {
            aVar = new GoogleSignInOptions.a();
            aVar.a = new HashSet();
            aVar.h = new HashMap();
        }
        aVar.i = com.google.android.gms.internal.p000authapi.l.a();
        Set<Scope> set = cVar.c;
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = aVar.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        Scope scope2 = GoogleSignInOptions.zae;
        HashSet hashSet2 = aVar.a;
        if (hashSet2.contains(scope2)) {
            Scope scope3 = GoogleSignInOptions.zad;
            if (hashSet2.contains(scope3)) {
                hashSet2.remove(scope3);
            }
        }
        if (aVar.d && (aVar.f == null || !hashSet2.isEmpty())) {
            aVar.a.add(GoogleSignInOptions.zac);
        }
        this.B = new GoogleSignInOptions(new ArrayList(hashSet2), aVar.f, aVar.d, aVar.b, aVar.c, aVar.e, aVar.g, aVar.h, aVar.i);
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final int j() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* synthetic */ IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof zbs ? (zbs) iInterfaceQueryLocalInterface : new zbs(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final String t() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String u() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
