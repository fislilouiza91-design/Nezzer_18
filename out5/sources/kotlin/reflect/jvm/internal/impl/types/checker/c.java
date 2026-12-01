package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.n0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends TypeCheckerState.a.AbstractC0109a {
    public final /* synthetic */ b a;
    public final /* synthetic */ TypeSubstitutor b;

    public c(b bVar, TypeSubstitutor typeSubstitutor) {
        this.a = bVar;
        this.b = typeSubstitutor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.a
    public final rw1.e a(TypeCheckerState state, rw1.d type) {
        kotlin.jvm.internal.i.f(state, "state");
        kotlin.jvm.internal.i.f(type, "type");
        b bVar = this.a;
        n0 n0VarS = bVar.s(this.b.h(bVar.z(type), Variance.INVARIANT));
        kotlin.jvm.internal.i.c(n0VarS);
        return n0VarS;
    }
}
