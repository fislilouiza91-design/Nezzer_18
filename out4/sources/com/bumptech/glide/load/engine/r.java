package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r<Z> implements s<Z>, vf1.a.d {
    public static final vf1.a.c e = vf1.a.a(20, new a());
    public final vf1.d.a a = new vf1.d.a();
    public s<Z> b;
    public boolean c;
    public boolean d;

    public class a implements vf1.a.b<r<?>> {
        @Override // vf1.a.b
        public final r<?> a() {
            return new r<>();
        }
    }

    @Override // vf1.a.d
    @NonNull
    public final vf1.d.a a() {
        return this.a;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<Z> b() {
        return this.b.b();
    }

    public final synchronized void c() {
        this.a.a();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Z get() {
        return this.b.get();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return this.b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final synchronized void recycle() {
        this.a.a();
        this.d = true;
        if (!this.c) {
            this.b.recycle();
            this.b = null;
            e.a(this);
        }
    }
}
