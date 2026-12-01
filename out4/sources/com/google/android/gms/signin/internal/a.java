package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.internal.zat;
import com.huawei.hms.api.HuaweiApiClientImpl;
import vi1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class a extends com.google.android.gms.common.internal.d<zaf> implements f {
    public final boolean B;
    public final com.google.android.gms.common.internal.c C;
    public final Bundle D;

    @Nullable
    public final Integer E;

    public a(@NonNull Context context, @NonNull Looper looper, @NonNull com.google.android.gms.common.internal.c cVar, @NonNull Bundle bundle, @NonNull com.google.android.gms.common.api.e.a aVar, @NonNull com.google.android.gms.common.api.e.b bVar) {
        super(context, looper, 44, cVar, aVar, bVar);
        this.B = true;
        this.C = cVar;
        this.D = bundle;
        this.E = cVar.h;
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final boolean e() {
        return this.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vi1.f
    public final void f(zact zactVar) {
        try {
            try {
                Account account = this.C.a;
                if (account == null) {
                    account = new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
                }
                GoogleSignInAccount googleSignInAccountB = HuaweiApiClientImpl.DEFAULT_ACCOUNT.equals(account.name) ? com.google.android.gms.auth.api.signin.internal.a.a(this.c).b() : null;
                Integer num = this.E;
                g.i(num);
                ((zaf) s()).zag(new zai(1, new zat(account, num.intValue(), googleSignInAccountB)), zactVar);
            } catch (RemoteException unused) {
                zactVar.zab(new zak(1, new ConnectionResult(8, null), null));
            }
        } catch (RemoteException unused2) {
        }
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final int j() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    public final /* synthetic */ IInterface n(@NonNull IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof zaf ? (zaf) iInterfaceQueryLocalInterface : new zaf(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    public final Bundle q() {
        com.google.android.gms.common.internal.c cVar = this.C;
        boolean zEquals = this.c.getPackageName().equals(cVar.e);
        Bundle bundle = this.D;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", cVar.e);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    public final String t() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    public final String u() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // vi1.f
    public final void zab() {
        c(new com.google.android.gms.common.internal.b.d());
    }
}
