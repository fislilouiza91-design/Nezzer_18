package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s0 implements kv1.a {
    public final KClassImpl.a a;
    public final KClassImpl b;

    public s0(KClassImpl.a aVar, KClassImpl kClassImpl) {
        this.a = aVar;
        this.b = kClassImpl;
    }

    @Override // kv1.a
    public final Object invoke() {
        KClassImpl.a aVar = this.a;
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> supertypes = aVar.a().g().getSupertypes();
        kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList(supertypes.size());
        for (kotlin.reflect.jvm.internal.impl.types.e0 e0Var : supertypes) {
            kotlin.jvm.internal.i.c(e0Var);
            arrayList.add(new o2(e0Var, new j0(e0Var, aVar, this.b)));
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarA = aVar.a();
        kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
        if (!qv1.l.b(dVarA, qv1.n.a.a) && !qv1.l.b(dVarA, qv1.n.a.b)) {
            if (arrayList.isEmpty()) {
                arrayList.add(new o2(DescriptorUtilsKt.e(aVar.a()).e(), k0.a));
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ClassKind kind = iw1.h.c(((o2) it.next()).a).getKind();
                    kotlin.jvm.internal.i.e(kind, "getKind(...)");
                    if (kind == ClassKind.INTERFACE || kind == ClassKind.ANNOTATION_CLASS) {
                    }
                }
                arrayList.add(new o2(DescriptorUtilsKt.e(aVar.a()).e(), k0.a));
            }
        }
        return xw1.a.b(arrayList);
    }
}
