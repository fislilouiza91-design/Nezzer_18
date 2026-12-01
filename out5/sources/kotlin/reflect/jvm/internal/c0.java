package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 implements kv1.a {
    public final KClassImpl a;

    public c0(KClassImpl kClassImpl) {
        this.a = kClassImpl;
    }

    @Override // kv1.a
    public final Object invoke() {
        KClassImpl kClassImpl = this.a;
        return kClassImpl.getMembers(kClassImpl.getStaticScope$kotlin_reflection(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
    }
}
