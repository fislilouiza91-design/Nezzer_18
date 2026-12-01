package kotlin.reflect.jvm.internal;

import kotlin.Pair;
import kotlin.Triple;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o1 implements kv1.a {
    public final KPackageImpl.a a;

    public o1(KPackageImpl.a aVar) {
        this.a = aVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        KotlinClassHeader kotlinClassHeader;
        String[] strArr;
        String[] strArr2;
        KPackageImpl.a aVar = this.a;
        aVar.getClass();
        kotlin.reflect.l<Object> lVar = KPackageImpl.a.g[0];
        vv1.f fVar = (vv1.f) aVar.c.invoke();
        if (fVar == null || (kotlinClassHeader = fVar.b) == null || (strArr = kotlinClassHeader.c) == null || (strArr2 = kotlinClassHeader.e) == null) {
            return null;
        }
        Pair<hw1.e, ProtoBuf$Package> pairH = hw1.g.h(strArr, strArr2);
        return new Triple(pairH.component1(), pairH.component2(), kotlinClassHeader.b);
    }
}
