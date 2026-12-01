package com.google.android.gms.measurement.internal;

import android.os.Looper;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzby;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x8 extends v3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public zzby f44658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f44659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w8 f44660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v8 f44661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t8 f44662g;

    public x8(x4 x4Var) {
        super(x4Var);
        this.f44659d = true;
        this.f44660e = new w8(this);
        this.f44661f = new v8(this);
        this.f44662g = new t8(this);
    }

    @Override // com.google.android.gms.measurement.internal.v3
    public final boolean j() {
        return false;
    }

    @WorkerThread
    public final void k() {
        g();
        if (this.f44658c == null) {
            this.f44658c = new zzby(Looper.getMainLooper());
        }
    }
}
