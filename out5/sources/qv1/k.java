package qv1;

import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements kv1.l<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.descriptors.d> {
    public final /* synthetic */ l a;

    public k(l lVar) {
        this.a = lVar;
    }

    @Override // kv1.l
    public final kotlin.reflect.jvm.internal.impl.descriptors.d invoke(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        kotlin.reflect.jvm.internal.impl.name.f fVar2 = fVar;
        h0 h0VarL = this.a.l();
        kotlin.reflect.jvm.internal.impl.name.c cVar = n.l;
        nw1.j jVarL = h0VarL.c0(cVar).l();
        if (jVarL == null) {
            l.a(11);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarE = ((nw1.a) jVarL).e(fVar2, NoLookupLocation.FROM_BUILTINS);
        if (fVarE == null) {
            throw new AssertionError("Built-in class " + cVar.a(fVar2) + " is not found");
        }
        if (fVarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarE;
        }
        throw new AssertionError("Must be a class descriptor " + fVar2 + ", but was " + fVarE);
    }
}
