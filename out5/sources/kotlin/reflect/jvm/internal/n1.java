package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n1 implements kv1.a {
    public final KPackageImpl.a a;
    public final KPackageImpl b;

    public n1(KPackageImpl.a aVar, KPackageImpl kPackageImpl) {
        this.a = aVar;
        this.b = kPackageImpl;
    }

    @Override // kv1.a
    public final Object invoke() {
        KotlinClassHeader kotlinClassHeader;
        KPackageImpl.a aVar = this.a;
        aVar.getClass();
        kotlin.reflect.l<Object> lVar = KPackageImpl.a.g[0];
        vv1.f fVar = (vv1.f) aVar.c.invoke();
        String str = (fVar == null || (kotlinClassHeader = fVar.b) == null || kotlinClassHeader.a != KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) ? null : kotlinClassHeader.f;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return this.b.a.getClassLoader().loadClass(kotlin.text.t.q(str, '/', '.'));
    }
}
