package tv1;

import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ h(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Map] */
    @Override // kv1.a
    public final Object invoke() {
        kotlin.reflect.jvm.internal.impl.resolve.constants.k kVar;
        KotlinRetention kotlinRetention;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("Scope for type parameter ");
                i iVar = (i) obj;
                sb.append(iVar.a.b());
                return nw1.u.a.a(sb.toString(), iVar.b.getUpperBounds());
            default:
                Object obj2 = yv1.g.a;
                cw1.b bVar = ((yv1.l) obj).d;
                cw1.m mVar = bVar instanceof cw1.m ? (cw1.m) bVar : null;
                if (mVar == null || (kotlinRetention = (KotlinRetention) yv1.g.b.get(mVar.e().b())) == null) {
                    kVar = null;
                } else {
                    kotlin.reflect.jvm.internal.impl.name.c topLevelFqName = qv1.n.a.v;
                    kotlin.jvm.internal.i.f(topLevelFqName, "topLevelFqName");
                    kVar = new kotlin.reflect.jvm.internal.impl.resolve.constants.k(new kotlin.reflect.jvm.internal.impl.name.b(topLevelFqName.b(), topLevelFqName.a.f()), kotlin.reflect.jvm.internal.impl.name.f.i(kotlinRetention.name()));
                }
                Map mapB = kVar != null ? kotlin.collections.h0.b(new Pair(yv1.e.c, kVar)) : null;
                return mapB == null ? kotlin.collections.i0.e() : mapB;
        }
    }
}
