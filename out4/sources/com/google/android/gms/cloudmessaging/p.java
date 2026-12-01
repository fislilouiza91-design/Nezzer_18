package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class p<T> {
    public final int a;
    public final xi1.h<T> b = new xi1.h<>();
    public final int c;
    public final Bundle d;

    public p(int i, int i2, Bundle bundle) {
        this.a = i;
        this.c = i2;
        this.d = bundle;
    }

    public abstract void a(Bundle bundle);

    public abstract boolean b();

    public final void c(zzq zzqVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(zzqVar);
            new StringBuilder(strValueOf.length() + 14 + strValueOf2.length());
        }
        this.b.a(zzqVar);
    }

    public final void d(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(bundle);
            new StringBuilder(strValueOf.length() + 16 + strValueOf2.length());
        }
        this.b.b(bundle);
    }

    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(55, "Request { what=");
        sbA.append(this.c);
        sbA.append(" id=");
        sbA.append(this.a);
        sbA.append(" oneWay=");
        sbA.append(b());
        sbA.append("}");
        return sbA.toString();
    }
}
