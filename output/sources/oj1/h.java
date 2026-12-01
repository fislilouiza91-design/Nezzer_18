package oj1;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f64370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f64371b;

    public h(@NonNull f fVar, float f12) {
        this.f64370a = fVar;
        this.f64371b = f12;
    }

    @Override // oj1.f
    public final boolean a() {
        return this.f64370a.a();
    }

    @Override // oj1.f
    public final void b(float f12, float f13, float f14, @NonNull com.google.android.material.shape.c cVar) {
        this.f64370a.b(f12, f13 - this.f64371b, f14, cVar);
    }
}
