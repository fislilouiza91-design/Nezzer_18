package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import tv1.x0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements kv1.a {
    public final v a;
    public final zv1.k b;

    public n(v vVar, zv1.k kVar) {
        this.a = vVar;
        this.b = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.lang.Object, kotlin.e] */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.v] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [kotlin.reflect.jvm.internal.impl.load.java.descriptors.b] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.reflect.jvm.internal.impl.load.java.descriptors.b, tv1.k, tv1.z] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kv1.a
    public final Object invoke() {
        zv1.k kVar;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar;
        zv1.k kVar2;
        boolean z;
        List listH;
        ?? r3;
        String str;
        ?? arrayList;
        ?? r21;
        cw1.q qVar;
        Pair pair;
        ?? r1 = this.a;
        Collection<cw1.k> collectionH = r1.o.h();
        ArrayList arrayList2 = new ArrayList(collectionH.size());
        Iterator<cw1.k> it = collectionH.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            kVar = r1.b;
            dVar = r1.n;
            if (!zHasNext) {
                break;
            }
            cw1.k next = it.next();
            zv1.g gVarA = zv1.h.a(kVar, next);
            zv1.d dVar2 = kVar.a;
            kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVarQ0 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.Q0(dVar, gVarA, false, dVar2.j.a(next));
            zv1.k kVar3 = new zv1.k(dVar2, new zv1.m(kVar, bVarQ0, next, dVar.o().size()), kVar.c);
            h0.b bVarU = h0.u(kVar3, bVarQ0, next.e());
            List<z0> listO = dVar.o();
            kotlin.jvm.internal.i.e(listO, "getDeclaredTypeParameters(...)");
            List<z0> list = listO;
            ArrayList typeParameters = next.getTypeParameters();
            ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(typeParameters));
            Iterator it2 = typeParameters.iterator();
            while (it2.hasNext()) {
                z0 z0VarA = kVar3.b.a((cw1.x) it2.next());
                kotlin.jvm.internal.i.c(z0VarA);
                arrayList3.add(z0VarA);
            }
            bVarQ0.P0(bVarU.a, kotlin.reflect.jvm.internal.impl.load.java.j0.a(next.getVisibility()), kotlin.collections.y.V(list, arrayList3));
            bVarQ0.J0(false);
            bVarQ0.K0(bVarU.b);
            bVarQ0.L0(dVar.n());
            kVar3.a.g.getClass();
            arrayList2.add(bVarQ0);
        }
        cw1.g gVar = r1.o;
        boolean zM = gVar.m();
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        String str2 = "PROTECTED_AND_PACKAGE";
        zv1.k kVar4 = this.b;
        if (zM) {
            kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVarQ1 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.Q0(dVar, c0153a, true, kVar.a.j.a(gVar));
            ArrayList<cw1.v> arrayListJ = gVar.j();
            zv1.k kVar5 = kVar4;
            ArrayList arrayList4 = new ArrayList(arrayListJ.size());
            aw1.a aVarA = aw1.b.a(TypeUsage.COMMON, false, null, 6);
            int i = 0;
            for (cw1.v vVar : arrayListJ) {
                ArrayList arrayList5 = arrayList4;
                aw1.a aVar = aVarA;
                kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVar = bVarQ1;
                arrayList5.add(new x0(bVar, null, i, c0153a, vVar.getName(), kVar.d.d(vVar.getType(), aVarA), false, false, false, null, kVar.a.j.a(vVar)));
                arrayList4 = arrayList5;
                kVar5 = kVar5;
                bVarQ1 = bVar;
                i++;
                aVarA = aVar;
            }
            tv1.k kVar6 = bVarQ1;
            ArrayList arrayList6 = arrayList4;
            kVar2 = kVar5;
            z = true;
            kVar6.K0(false);
            kotlin.reflect.jvm.internal.impl.descriptors.q PROTECTED_AND_PACKAGE = dVar.getVisibility();
            kotlin.jvm.internal.i.e(PROTECTED_AND_PACKAGE, "getVisibility(...)");
            if (PROTECTED_AND_PACKAGE.equals(kotlin.reflect.jvm.internal.impl.load.java.s.b)) {
                PROTECTED_AND_PACKAGE = kotlin.reflect.jvm.internal.impl.load.java.s.c;
                kotlin.jvm.internal.i.e(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
            }
            kVar6.O0(arrayList6, PROTECTED_AND_PACKAGE);
            kVar6.J0(false);
            kVar6.L0(dVar.n());
            String strA = kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a(kVar6, 2);
            if (arrayList2.isEmpty()) {
                arrayList2.add(kVar6);
                kVar2.a.g.getClass();
                break;
            }
            Iterator it3 = arrayList2.iterator();
            do {
                if (!it3.hasNext()) {
                    arrayList2.add(kVar6);
                    kVar2.a.g.getClass();
                    break;
                }
            } while (!kotlin.jvm.internal.i.a(kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a((kotlin.reflect.jvm.internal.impl.descriptors.c) it3.next(), 2), strA));
        } else {
            kVar2 = kVar4;
            z = true;
        }
        kVar2.a.x.a(dVar, arrayList2, kVar2);
        zv1.d dVar3 = kVar2.a;
        if (arrayList2.isEmpty()) {
            boolean zK = gVar.k();
            gVar.C();
            if (zK) {
                kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVarQ2 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.b.Q0(dVar, c0153a, z, kVar.a.j.a(gVar));
                if (zK) {
                    Collection<cw1.q> collectionW = gVar.w();
                    arrayList = new ArrayList(collectionW.size());
                    aw1.a aVarA2 = aw1.b.a(TypeUsage.COMMON, z, null, 6);
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj : collectionW) {
                        if (kotlin.jvm.internal.i.a(((cw1.q) obj).getName(), kotlin.reflect.jvm.internal.impl.load.java.a0.b)) {
                            arrayList7.add(obj);
                        } else {
                            arrayList8.add(obj);
                        }
                    }
                    Pair pair2 = new Pair(arrayList7, arrayList8);
                    List list2 = (List) pair2.component1();
                    List<cw1.q> list3 = (List) pair2.component2();
                    list2.size();
                    cw1.q qVar2 = (cw1.q) kotlin.collections.y.I(list2);
                    aw1.d dVar4 = kVar.d;
                    if (qVar2 != null) {
                        cw1.w wVarY = qVar2.y();
                        if (wVarY instanceof cw1.f) {
                            cw1.f fVar = (cw1.f) wVarY;
                            pair = new Pair(dVar4.c(fVar, aVarA2, true), dVar4.d(fVar.u(), aVarA2));
                        } else {
                            pair = new Pair(dVar4.d(wVarY, aVarA2), null);
                        }
                        qVar = qVar2;
                        kotlin.reflect.jvm.internal.impl.load.java.descriptors.b bVar2 = bVarQ2;
                        str = "getVisibility(...)";
                        r1.v(arrayList, bVar2, 0, qVar, (kotlin.reflect.jvm.internal.impl.types.e0) pair.component1(), (kotlin.reflect.jvm.internal.impl.types.e0) pair.component2());
                        r3 = bVar2;
                    } else {
                        list3 = list3;
                        str = "getVisibility(...)";
                        qVar = qVar2;
                        r3 = bVarQ2;
                    }
                    int i2 = qVar != null ? 1 : 0;
                    int i3 = 0;
                    for (cw1.q qVar3 : list3) {
                        r1.v(arrayList, r3, i3 + i2, qVar3, dVar4.d(qVar3.y(), aVarA2), null);
                        i3++;
                    }
                } else {
                    r3 = bVarQ2;
                    str2 = "PROTECTED_AND_PACKAGE";
                    str = "getVisibility(...)";
                    kVar2 = kVar2;
                    arrayList = Collections.EMPTY_LIST;
                }
                r3.K0(false);
                kotlin.reflect.jvm.internal.impl.descriptors.q visibility = dVar.getVisibility();
                kotlin.jvm.internal.i.e(visibility, str);
                if (visibility.equals(kotlin.reflect.jvm.internal.impl.load.java.s.b)) {
                    visibility = kotlin.reflect.jvm.internal.impl.load.java.s.c;
                    kotlin.jvm.internal.i.e(visibility, str2);
                }
                r3.O0(arrayList, visibility);
                r3.J0(true);
                r3.L0(dVar.n());
                kVar.a.g.getClass();
                r21 = r3;
            } else {
                kVar2 = kVar2;
                r21 = 0;
            }
            listH = kotlin.collections.r.h(r21);
        } else {
            kVar2 = kVar2;
            listH = arrayList2;
        }
        return kotlin.collections.y.i0(dVar3.r.c(kVar2, listH));
    }
}
