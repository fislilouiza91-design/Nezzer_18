package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m1 implements kv1.a {
    public final KPackageImpl.a a;

    public m1(KPackageImpl.a aVar) {
        this.a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // kv1.a
    public final Object invoke() {
        ?? B;
        KPackageImpl.a aVar = this.a;
        aVar.getClass();
        kotlin.reflect.l<Object> lVar = KPackageImpl.a.g[0];
        vv1.f fVar = (vv1.f) aVar.c.invoke();
        if (fVar == null) {
            return nw1.j.b.b;
        }
        kotlin.reflect.l<Object> lVar2 = KDeclarationContainerImpl.b.b[0];
        Object objInvoke = aVar.a.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        vv1.a aVar2 = ((vv1.j) objInvoke).b;
        ConcurrentHashMap<kotlin.reflect.jvm.internal.impl.name.b, nw1.j> concurrentHashMap = aVar2.c;
        Class<?> cls = fVar.a;
        kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(cls);
        nw1.j jVar = concurrentHashMap.get(bVarA);
        if (jVar == null) {
            kotlin.reflect.jvm.internal.impl.name.b bVarA2 = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(cls);
            KotlinClassHeader kotlinClassHeader = fVar.b;
            KotlinClassHeader.Kind kind = kotlinClassHeader.a;
            KotlinClassHeader.Kind kind2 = KotlinClassHeader.Kind.MULTIFILE_CLASS;
            kotlin.reflect.jvm.internal.impl.load.kotlin.n nVar = aVar2.a;
            if (kind == kind2) {
                String[] strArr = kind == kind2 ? kotlinClassHeader.c : null;
                List listA = strArr != null ? kotlin.collections.l.a(strArr) : null;
                if (listA == null) {
                    listA = EmptyList.INSTANCE;
                }
                B = new ArrayList();
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(lw1.d.c((String) it.next()).a.replace('/', '.'));
                    kotlin.reflect.jvm.internal.impl.name.b bVar = new kotlin.reflect.jvm.internal.impl.name.b(cVar.b(), cVar.a.f());
                    nVar.c().c.getClass();
                    kotlin.reflect.jvm.internal.impl.load.kotlin.v vVarA = kotlin.reflect.jvm.internal.impl.load.kotlin.u.a(aVar2.b, bVar, gw1.c.g);
                    if (vVarA != null) {
                        B.add(vVarA);
                    }
                }
            } else {
                B = kotlin.collections.q.b(fVar);
            }
            kotlin.reflect.jvm.internal.impl.descriptors.z zVar = nVar.c().b;
            kotlin.reflect.jvm.internal.impl.name.c cVar2 = bVarA2.a;
            tv1.q qVar = new tv1.q(zVar, cVar2);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((Iterable) B).iterator();
            while (it2.hasNext()) {
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.x xVarA = nVar.a(qVar, (kotlin.reflect.jvm.internal.impl.load.kotlin.v) it2.next());
                if (xVarA != null) {
                    arrayList.add(xVarA);
                }
            }
            nw1.j jVarA = nw1.b.a.a("package " + cVar2 + " (" + fVar + ')', kotlin.collections.y.i0(arrayList));
            nw1.j jVarPutIfAbsent = concurrentHashMap.putIfAbsent(bVarA, jVarA);
            jVar = jVarPutIfAbsent == null ? jVarA : jVarPutIfAbsent;
        }
        kotlin.jvm.internal.i.e(jVar, "getOrPut(...)");
        return jVar;
    }
}
