package com.google.android.gms.common.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class g0 {

    @Nullable
    public Boolean a;
    public boolean b;
    public final /* synthetic */ b c;

    public g0(b bVar) {
        Boolean bool = Boolean.TRUE;
        this.c = bVar;
        this.a = bool;
        this.b = false;
    }

    public abstract void a();

    public final void b() {
        synchronized (this) {
            this.a = null;
        }
    }

    public final void c() {
        b();
        synchronized (this.c.l) {
            this.c.l.remove(this);
        }
    }
}
