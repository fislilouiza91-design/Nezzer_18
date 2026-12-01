package iw1;

import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.e1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements kotlin.reflect.jvm.internal.impl.types.checker.d.a {
    public final boolean a;
    public final kotlin.reflect.jvm.internal.impl.descriptors.a b;
    public final kotlin.reflect.jvm.internal.impl.descriptors.a c;

    public e(kotlin.reflect.jvm.internal.impl.descriptors.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, boolean z) {
        this.a = z;
        this.b = aVar;
        this.c = aVar2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.d.a
    public final boolean a(e1 c1, e1 c2) {
        kotlin.jvm.internal.i.f(c1, "c1");
        kotlin.jvm.internal.i.f(c2, "c2");
        if (c1.equals(c2)) {
            return true;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = c1.b();
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2 = c2.b();
        if (!(fVarB instanceof z0) || !(fVarB2 instanceof z0)) {
            return false;
        }
        return kotlin.reflect.jvm.internal.impl.resolve.a.a.b((z0) fVarB, (z0) fVarB2, this.a, new f(this.b, this.c));
    }
}
