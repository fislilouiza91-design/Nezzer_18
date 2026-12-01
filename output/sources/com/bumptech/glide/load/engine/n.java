package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n<Z> implements s<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f41648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f41649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s<Z> f41650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Engine f41651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ef1.c f41652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41654g;

    public interface a {
        void onResourceReleased(ef1.c cVar, n<?> nVar);
    }

    public n(s sVar, boolean z12, boolean z13, ef1.c cVar, Engine engine) {
        uf1.l.c(sVar, "Argument must not be null");
        this.f41650c = sVar;
        this.f41648a = z12;
        this.f41649b = z13;
        this.f41652e = cVar;
        uf1.l.c(engine, "Argument must not be null");
        this.f41651d = engine;
    }

    public final synchronized void a() {
        if (this.f41654g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f41653f++;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<Z> b() {
        return this.f41650c.b();
    }

    public final void c() {
        boolean z12;
        synchronized (this) {
            int i12 = this.f41653f;
            if (i12 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z12 = true;
            int i13 = i12 - 1;
            this.f41653f = i13;
            if (i13 != 0) {
                z12 = false;
            }
        }
        if (z12) {
            this.f41651d.onResourceReleased(this.f41652e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Z get() {
        return this.f41650c.get();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return this.f41650c.getSize();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final synchronized void recycle() {
        if (this.f41653f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f41654g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f41654g = true;
        if (this.f41649b) {
            this.f41650c.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f41648a + ", listener=" + this.f41651d + ", key=" + this.f41652e + ", acquired=" + this.f41653f + ", isRecycled=" + this.f41654g + ", resource=" + this.f41650c + '}';
    }
}
