package aw1;

import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.h1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements kv1.a {
    public final d a;
    public final z0 b;
    public final a c;
    public final e1 d;
    public final cw1.j e;

    public c(d dVar, z0 z0Var, a aVar, e1 e1Var, cw1.j jVar) {
        this.a = dVar;
        this.b = z0Var;
        this.c = aVar;
        this.d = e1Var;
        this.e = jVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        h1 h1Var = this.a.d;
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = this.d.b();
        return h1Var.b(this.b, a.a(a.a(this.c, null, false, null, fVarB != null ? fVarB.n() : null, 31), null, this.e.n(), null, null, 59));
    }
}
