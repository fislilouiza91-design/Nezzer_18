package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r<Z> implements s<Z>, vf1.a.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final vf1.a.c f41660e = vf1.a.a(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vf1.d.a f41661a = new vf1.d.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s<Z> f41662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41664d;

    public class a implements vf1.a.b<r<?>> {
        @Override // vf1.a.b
        public final r<?> a() {
            return new r<>();
        }
    }

    @Override // vf1.a.d
    @NonNull
    public final vf1.d.a a() {
        return this.f41661a;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<Z> b() {
        return this.f41662b.b();
    }

    public final synchronized void c() {
        this.f41661a.a();
        if (!this.f41663c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f41663c = false;
        if (this.f41664d) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Z get() {
        return this.f41662b.get();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return this.f41662b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final synchronized void recycle() {
        this.f41661a.a();
        this.f41664d = true;
        if (!this.f41663c) {
            this.f41662b.recycle();
            this.f41662b = null;
            f41660e.a(this);
        }
    }
}
