package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 implements kv1.a {
    public final h0 a;
    public final ProtoBuf$Property b;
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y c;

    public f0(h0 h0Var, ProtoBuf$Property protoBuf$Property, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y yVar) {
        this.a = h0Var;
        this.b = protoBuf$Property;
        this.c = yVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        h0 h0Var = this.a;
        k0 k0VarA = h0Var.a(h0Var.a.c);
        kotlin.jvm.internal.i.c(k0VarA);
        d<rv1.c, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> dVar = h0Var.a.a.e;
        kotlin.reflect.jvm.internal.impl.types.e0 returnType = this.c.getReturnType();
        kotlin.jvm.internal.i.e(returnType, "getReturnType(...)");
        return dVar.f(k0VarA, this.b, returnType);
    }
}
