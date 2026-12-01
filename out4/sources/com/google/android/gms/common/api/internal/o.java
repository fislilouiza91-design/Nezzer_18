package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public abstract class o<A extends com.google.android.gms.common.api.a.b, ResultT> {

    @Nullable
    public final Feature[] a;
    public final boolean b;
    public final int c;

    @KeepForSdk
    public static class a<A extends com.google.android.gms.common.api.a.b, ResultT> {
        public m a;
        public boolean b;
        public Feature[] c;
        public int d;

        @NonNull
        @KeepForSdk
        public final q0 a() {
            com.google.android.gms.common.internal.g.a("execute parameter required", this.a != null);
            return new q0(this, this.c, this.b, this.d);
        }
    }

    @KeepForSdk
    @Deprecated
    public o() {
        this.a = null;
        this.b = false;
        this.c = 0;
    }

    @NonNull
    @KeepForSdk
    public static <A extends com.google.android.gms.common.api.a.b, ResultT> a<A, ResultT> a() {
        a<A, ResultT> aVar = new a<>();
        aVar.b = true;
        aVar.d = 0;
        return aVar;
    }

    @KeepForSdk
    public abstract void b(@NonNull A a2, @NonNull xi1.h<ResultT> hVar) throws RemoteException;

    @KeepForSdk
    public o(@Nullable Feature[] featureArr, boolean z, int i) {
        this.a = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }
}
