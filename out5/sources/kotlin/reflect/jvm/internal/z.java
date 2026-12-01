package kotlin.reflect.jvm.internal;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ z(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return KClassImpl.data$lambda$0((KClassImpl) this.b);
            default:
                nw1.d kindFilter = nw1.d.m;
                nw1.j.a.getClass();
                nw1.i iVar = nw1.i.a;
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0 h0Var = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0) this.b;
                h0Var.getClass();
                kotlin.jvm.internal.i.f(kindFilter, "kindFilter");
                NoLookupLocation noLookupLocation = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (kindFilter.a(nw1.d.l)) {
                    for (kotlin.reflect.jvm.internal.impl.name.f fVar : h0Var.h(kindFilter, iVar)) {
                        iVar.invoke(fVar);
                        xw1.a.a(linkedHashSet, h0Var.e(fVar, noLookupLocation));
                    }
                }
                boolean zA = kindFilter.a(nw1.d.i);
                List<nw1.c> list = kindFilter.a;
                if (zA && !list.contains(nw1.c.a.a)) {
                    for (kotlin.reflect.jvm.internal.impl.name.f fVar2 : h0Var.i(kindFilter, iVar)) {
                        iVar.invoke(fVar2);
                        linkedHashSet.addAll(h0Var.g(fVar2, noLookupLocation));
                    }
                }
                if (kindFilter.a(nw1.d.j) && !list.contains(nw1.c.a.a)) {
                    for (kotlin.reflect.jvm.internal.impl.name.f fVar3 : h0Var.o(kindFilter)) {
                        iVar.invoke(fVar3);
                        linkedHashSet.addAll(h0Var.b(fVar3, noLookupLocation));
                    }
                }
                return kotlin.collections.y.i0(linkedHashSet);
        }
    }
}
