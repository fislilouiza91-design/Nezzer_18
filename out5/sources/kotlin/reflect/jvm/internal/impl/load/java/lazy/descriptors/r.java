package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.List;
import kotlin.collections.builders.ListBuilder;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r implements kv1.l {
    public final v a;
    public final zv1.k b;

    public r(v vVar, zv1.k kVar) {
        this.a = vVar;
        this.b = kVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.name.f name = (kotlin.reflect.jvm.internal.impl.name.f) obj;
        kotlin.jvm.internal.i.f(name, "name");
        v vVar = this.a;
        boolean zContains = vVar.r.invoke().contains(name);
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = vVar.n;
        zv1.k kVar = this.b;
        if (zContains) {
            zv1.d dVar2 = kVar.a;
            kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f(dVar);
            kotlin.jvm.internal.i.c(bVarF);
            kotlin.reflect.jvm.internal.impl.name.b bVarD = bVarF.d(name);
            vv1.d dVar3 = dVar2.b;
            dVar3.getClass();
            String strQ = kotlin.text.t.q(bVarD.b.a.a, '.', '$');
            kotlin.reflect.jvm.internal.impl.name.c cVar = bVarD.a;
            if (!cVar.a.c()) {
                strQ = cVar.a.a + '.' + strQ;
            }
            Class<?> clsA = vv1.e.a(dVar3.a, strQ);
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o oVar = clsA != null ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o(clsA) : null;
            if (oVar != null) {
                m mVar = new m(kVar, dVar, oVar, null);
                kVar.a.s.getClass();
                return mVar;
            }
        } else if (vVar.s.invoke().contains(name)) {
            ListBuilder listBuilderA = kotlin.collections.q.a();
            kVar.a.x.d(dVar, name, listBuilderA, kVar);
            List listBuild = listBuilderA.build();
            int size = listBuild.size();
            if (size != 0) {
                if (size == 1) {
                    return (kotlin.reflect.jvm.internal.impl.descriptors.d) kotlin.collections.y.Z(listBuild);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + listBuild).toString());
            }
        } else {
            cw1.n nVar = vVar.t.invoke().get(name);
            if (nVar != null) {
                LockBasedStorageManager lockBasedStorageManager = kVar.a.a;
                kotlin.reflect.jvm.internal.s sVar = new kotlin.reflect.jvm.internal.s(vVar, 1);
                lockBasedStorageManager.getClass();
                LockBasedStorageManager.h hVar = new LockBasedStorageManager.h(lockBasedStorageManager, sVar);
                zv1.d dVar4 = kVar.a;
                return tv1.v.D0(dVar4.a, vVar.n, name, hVar, zv1.h.a(kVar, nVar), dVar4.j.a(nVar));
            }
        }
        return null;
    }
}
