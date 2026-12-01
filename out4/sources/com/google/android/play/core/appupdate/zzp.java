package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.install.InstallException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzp extends zzo {
    public zzp(m mVar, xi1.h hVar) {
        super(mVar, new tj1.i("OnCompleteUpdateCallback"), hVar);
    }

    @Override // com.google.android.play.core.appupdate.zzo, com.google.android.play.core.appupdate.internal.zzh
    public final void zzb(Bundle bundle) throws RemoteException {
        super.zzb(bundle);
        tj1.i iVar = m.e;
        if (bundle.getInt("error.code", -2) != 0) {
            this.zzb.c(new InstallException(bundle.getInt("error.code", -2)));
        } else {
            this.zzb.d(null);
        }
    }
}
