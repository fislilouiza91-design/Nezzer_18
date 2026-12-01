package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xi1.h<T> f43199b = new xi1.h<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f43201d;

    public p(int i12, int i13, Bundle bundle) {
        this.f43198a = i12;
        this.f43200c = i13;
        this.f43201d = bundle;
    }

    public abstract void a(Bundle bundle);

    public abstract boolean b();

    public final void c(zzq zzqVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(zzqVar);
            new StringBuilder(strValueOf.length() + 14 + strValueOf2.length());
        }
        this.f43199b.a(zzqVar);
    }

    public final void d(Bundle bundle) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(bundle);
            new StringBuilder(strValueOf.length() + 16 + strValueOf2.length());
        }
        this.f43199b.b(bundle);
    }

    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(55, "Request { what=");
        sbA.append(this.f43200c);
        sbA.append(" id=");
        sbA.append(this.f43198a);
        sbA.append(" oneWay=");
        sbA.append(b());
        sbA.append("}");
        return sbA.toString();
    }
}
