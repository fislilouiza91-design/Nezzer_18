package com.google.android.gms.auth;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.auth.zze;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements h {
    public final /* synthetic */ String a;
    public final /* synthetic */ Bundle b;

    public g(String str, Bundle bundle) {
        this.a = str;
        this.b = bundle;
    }

    @Override // com.google.android.gms.auth.h
    public final Object a(IBinder iBinder) throws RemoteException, GoogleAuthException, IOException {
        Bundle bundleZzd = zze.zzb(iBinder).zzd(this.a, this.b);
        if (bundleZzd == null) {
            i.c.a("Service call returned null.", new Object[0]);
            throw new IOException("Service unavailable.");
        }
        String string = bundleZzd.getString("Error");
        if (bundleZzd.getBoolean("booleanResult")) {
            return null;
        }
        throw new GoogleAuthException(string);
    }
}
