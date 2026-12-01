package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ n(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m mVar = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m) this.b;
                zv1.k kVar = mVar.j;
                zv1.d dVar = kVar.a;
                zv1.k kVar2 = new zv1.k(new zv1.d(dVar.a, dVar.b, dVar.c, dVar.d, dVar.e, dVar.f, dVar.h, dVar.i, dVar.j, dVar.k, dVar.l, dVar.m, dVar.n, dVar.o, dVar.p, dVar.q, dVar.r, dVar.s, dVar.t, dVar.u, dVar.v, dVar.w), kVar.b, kVar.c);
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = mVar.d();
                kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
                return new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m(kVar2, iVarD, mVar.h, (kotlin.reflect.jvm.internal.impl.descriptors.d) this.c);
            default:
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = ((TypeDeserializer) this.b).a;
                return oVar.a.e.j((ProtoBuf$Type) this.c, oVar.b);
        }
    }
}
