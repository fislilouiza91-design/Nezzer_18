package com.google.android.gms.internal.wallet;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.d0;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.p;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends com.google.android.gms.common.internal.d<zzt> {
    public final Context B;
    public final int C;
    public final String D;
    public final int E;
    public final boolean F;

    public a(Context context, Looper looper, com.google.android.gms.common.internal.c cVar, d0 d0Var, d0 d0Var2, int i, int i2, boolean z) {
        super(context, looper, 4, cVar, d0Var, d0Var2);
        this.B = context;
        this.C = i;
        Account account = cVar.a;
        this.D = account != null ? account.name : null;
        this.E = i2;
        this.F = z;
    }

    public final void B(IsReadyToPayRequest isReadyToPayRequest, h<Boolean> hVar) throws RemoteException {
        zzab zzabVar = new zzab(hVar);
        try {
            ((zzt) s()).zza(isReadyToPayRequest, D(), zzabVar);
        } catch (RemoteException unused) {
            zzabVar.zza(Status.RESULT_INTERNAL_ERROR, false, Bundle.EMPTY);
        }
    }

    public final void C(PaymentDataRequest paymentDataRequest, h<PaymentData> hVar) {
        Bundle bundleD = D();
        bundleD.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
        zzad zzadVar = new zzad(hVar);
        try {
            ((zzt) s()).zza(paymentDataRequest, bundleD, zzadVar);
        } catch (RemoteException unused) {
            zzadVar.zza(Status.RESULT_INTERNAL_ERROR, (PaymentData) null, Bundle.EMPTY);
        }
    }

    public final Bundle D() {
        String packageName = this.B.getPackageName();
        Bundle bundle = new Bundle();
        bundle.putInt("com.google.android.gms.wallet.EXTRA_ENVIRONMENT", this.C);
        bundle.putBoolean("com.google.android.gms.wallet.EXTRA_USING_ANDROID_PAY_BRAND", this.F);
        bundle.putString("androidPackageName", packageName);
        String str = this.D;
        if (!TextUtils.isEmpty(str)) {
            bundle.putParcelable("com.google.android.gms.wallet.EXTRA_BUYER_ACCOUNT", new Account(str, "com.google"));
        }
        bundle.putInt("com.google.android.gms.wallet.EXTRA_THEME", this.E);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final int j() {
        return 12600000;
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* synthetic */ IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wallet.internal.IOwService");
        return iInterfaceQueryLocalInterface instanceof zzt ? (zzt) iInterfaceQueryLocalInterface : new zzw(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Feature[] p() {
        return p.b;
    }

    @Override // com.google.android.gms.common.internal.b
    public final String t() {
        return "com.google.android.gms.wallet.internal.IOwService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String u() {
        return "com.google.android.gms.wallet.service.BIND";
    }
}
