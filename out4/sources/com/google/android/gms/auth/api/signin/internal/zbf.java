package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zbf extends zba {
    final /* synthetic */ Context zba;
    final /* synthetic */ GoogleSignInOptions zbb;
    final /* synthetic */ f zbc;

    public zbf(f fVar, Context context, GoogleSignInOptions googleSignInOptions) {
        this.zba = context;
        this.zbb = googleSignInOptions;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zba, com.google.android.gms.auth.api.signin.internal.zbr
    public final void zbd(GoogleSignInAccount googleSignInAccount, Status status) throws RemoteException {
        if (googleSignInAccount != null) {
            Context context = this.zba;
            GoogleSignInOptions googleSignInOptions = this.zbb;
            k kVarA = k.a(context);
            synchronized (kVarA) {
                a aVar = kVarA.a;
                aVar.getClass();
                com.google.android.gms.common.internal.g.i(googleSignInOptions);
                aVar.d("defaultGoogleSignInAccount", googleSignInAccount.zac());
                String strZac = googleSignInAccount.zac();
                aVar.d(a.e("googleSignInAccount", strZac), googleSignInAccount.zad());
                aVar.d(a.e("googleSignInOptions", strZac), googleSignInOptions.zaf());
            }
        }
        throw null;
    }
}
