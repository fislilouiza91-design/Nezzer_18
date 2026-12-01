package com.google.android.gms.measurement.internal;

import android.os.Looper;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzby;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x8 extends v3 {
    public zzby c;
    public boolean d;
    public final w8 e;
    public final v8 f;
    public final t8 g;

    public x8(x4 x4Var) {
        super(x4Var);
        this.d = true;
        this.e = new w8(this);
        this.f = new v8(this);
        this.g = new t8(this);
    }

    @Override // com.google.android.gms.measurement.internal.v3
    public final boolean j() {
        return false;
    }

    @WorkerThread
    public final void k() {
        g();
        if (this.c == null) {
            this.c = new zzby(Looper.getMainLooper());
        }
    }
}
