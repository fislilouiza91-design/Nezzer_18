package oj1;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f64373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f64374b;

    public k(@NonNull i iVar, float f12) {
        this.f64373a = iVar;
        this.f64374b = f12;
    }

    @Override // oj1.f
    public final boolean a() {
        this.f64373a.getClass();
        return true;
    }

    @Override // oj1.f
    public final void b(float f12, float f13, float f14, @NonNull com.google.android.material.shape.c cVar) {
        this.f64373a.b(f12, f13 - this.f64374b, f14, cVar);
    }
}
