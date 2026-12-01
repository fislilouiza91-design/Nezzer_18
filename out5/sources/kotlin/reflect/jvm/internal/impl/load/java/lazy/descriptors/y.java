package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y implements kv1.l {
    public final z a;
    public final zv1.k b;

    public y(z zVar, zv1.k kVar) {
        this.a = zVar;
        this.b = kVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.load.kotlin.t.a.b bVarA;
        z.b aVar;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarA;
        z.a request = (z.a) obj;
        kotlin.jvm.internal.i.f(request, "request");
        z zVar = this.a;
        kotlin.reflect.jvm.internal.impl.name.b bVar = new kotlin.reflect.jvm.internal.impl.name.b(zVar.o.e, request.a);
        zv1.k kVar = this.b;
        zv1.d dVar = kVar.a;
        cw1.g javaClass = request.b;
        if (javaClass != null) {
            bVarA = dVar.c.b(javaClass, zVar.w());
        } else {
            bVarA = dVar.c.a(bVar, zVar.w());
        }
        vv1.f fVar = bVarA != null ? bVarA.a : null;
        kotlin.reflect.jvm.internal.impl.name.b bVarA2 = fVar != null ? kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(fVar.a) : null;
        if (bVarA2 == null || (!bVarA2.g() && !bVarA2.c)) {
            if (fVar == null) {
                aVar = z.b.C0096b.a;
            } else if (fVar.b.a == KotlinClassHeader.Kind.CLASS) {
                kotlin.reflect.jvm.internal.impl.load.kotlin.n nVar = zVar.b.a.d;
                nVar.getClass();
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.h hVarF = nVar.f(fVar);
                if (hVarF == null) {
                    dVarA = null;
                } else {
                    dVarA = nVar.c().t.a(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(fVar.a), hVarF);
                }
                aVar = dVarA != null ? new z.b.a(dVarA) : z.b.C0096b.a;
            } else {
                aVar = z.b.c.a;
            }
            if (aVar instanceof z.b.a) {
                return ((z.b.a) aVar).a;
            }
            if (!(aVar instanceof z.b.c)) {
                if (!(aVar instanceof z.b.C0096b)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (javaClass == null) {
                    vv1.d dVar2 = dVar.b;
                    dVar2.getClass();
                    String strQ = kotlin.text.t.q(bVar.b.a.a, '.', '$');
                    kotlin.reflect.jvm.internal.impl.name.c cVar = bVar.a;
                    if (!cVar.a.c()) {
                        strQ = cVar.a.a + '.' + strQ;
                    }
                    Class<?> clsA = vv1.e.a(dVar2.a, strQ);
                    javaClass = clsA != null ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o(clsA) : null;
                }
                if (LightClassOriginKind.BINARY == null) {
                    StringBuilder sb = new StringBuilder("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
                    sb.append(javaClass);
                    sb.append("\nClassId: ");
                    sb.append(bVar);
                    sb.append("\nfindKotlinClass(JavaClass) = ");
                    gw1.c metadataVersion = zVar.w();
                    vv1.g gVar = dVar.c;
                    kotlin.jvm.internal.i.f(gVar, "<this>");
                    kotlin.jvm.internal.i.f(javaClass, "javaClass");
                    kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
                    kotlin.reflect.jvm.internal.impl.load.kotlin.t.a.b bVarB = gVar.b(javaClass, metadataVersion);
                    sb.append(bVarB != null ? bVarB.a : null);
                    sb.append("\nfindKotlinClass(ClassId) = ");
                    sb.append(kotlin.reflect.jvm.internal.impl.load.kotlin.u.a(dVar.c, bVar, zVar.w()));
                    sb.append('\n');
                    throw new IllegalStateException(sb.toString());
                }
                kotlin.reflect.jvm.internal.impl.name.c cVarC = javaClass != null ? javaClass.c() : null;
                if (cVarC != null && !cVarC.a.c()) {
                    kotlin.reflect.jvm.internal.impl.name.c cVarB = cVarC.b();
                    w wVar = zVar.o;
                    if (cVarB.equals(wVar.e)) {
                        m mVar = new m(kVar, wVar, javaClass, null);
                        dVar.s.getClass();
                        return mVar;
                    }
                }
            }
        }
        return null;
    }
}
