package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ f0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                kotlin.reflect.jvm.internal.impl.name.f name = (kotlin.reflect.jvm.internal.impl.name.f) obj;
                kotlin.jvm.internal.i.f(name, "name");
                ArrayList arrayList = new ArrayList();
                h0 h0Var = (h0) obj2;
                xw1.a.a(arrayList, h0Var.g.invoke(name));
                h0Var.n(arrayList, name);
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarQ = h0Var.q();
                int i = iw1.h.a;
                if (iw1.h.n(iVarQ, ClassKind.ANNOTATION_CLASS)) {
                    return kotlin.collections.y.i0(arrayList);
                }
                zv1.k kVar = h0Var.b;
                return kotlin.collections.y.i0(kVar.a.r.c(kVar, arrayList));
            default:
                ((kotlin.reflect.jvm.internal.impl.types.checker.f) obj).d((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a0) obj2);
                return null;
        }
    }
}
