package aw1;

import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements l {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public g(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, h hVar, n0 n0Var, a aVar) {
        this.b = dVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner = (kotlin.reflect.jvm.internal.impl.types.checker.f) obj;
                kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
                kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f((kotlin.reflect.jvm.internal.impl.descriptors.d) this.b);
                if (bVarF == null) {
                    return null;
                }
                kotlinTypeRefiner.b(bVarF);
                return null;
            default:
                kotlin.jvm.internal.i.c(obj);
                ((xw1.g) this.b).add(obj);
                return kotlin.l.a;
        }
    }

    public g(xw1.g gVar) {
        this.b = gVar;
    }
}
