package tv1;

import kotlin.reflect.jvm.internal.impl.types.s1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements kv1.l {
    public final f a;

    public d(f fVar) {
        this.a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean z;
        s1 s1Var = (s1) obj;
        kotlin.jvm.internal.i.c(s1Var);
        if (kotlin.reflect.jvm.internal.impl.types.i0.a(s1Var)) {
            z = false;
        } else {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = s1Var.F0().b();
            if (!(fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0) || kotlin.jvm.internal.i.a(((kotlin.reflect.jvm.internal.impl.descriptors.z0) fVarB).d(), this.a)) {
                z = false;
            } else {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
