package oj1;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k extends f {
    public final i a;
    public final float b;

    public k(@NonNull i iVar, float f) {
        this.a = iVar;
        this.b = f;
    }

    @Override // oj1.f
    public final boolean a() {
        this.a.getClass();
        return true;
    }

    @Override // oj1.f
    public final void b(float f, float f2, float f3, @NonNull com.google.android.material.shape.c cVar) {
        this.a.b(f, f2 - this.b, f3, cVar);
    }
}
