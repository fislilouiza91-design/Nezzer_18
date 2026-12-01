package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p1 implements kv1.a {
    public final KPackageImpl a;
    public final KPackageImpl.a b;

    public p1(KPackageImpl.a aVar, KPackageImpl kPackageImpl) {
        this.a = kPackageImpl;
        this.b = aVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        KPackageImpl.a aVar = this.b;
        aVar.getClass();
        kotlin.reflect.l<Object> lVar = KPackageImpl.a.g[1];
        Object objInvoke = aVar.d.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        KDeclarationContainerImpl.MemberBelonginess memberBelonginess = KDeclarationContainerImpl.MemberBelonginess.DECLARED;
        return this.a.getMembers((nw1.j) objInvoke, memberBelonginess);
    }
}
