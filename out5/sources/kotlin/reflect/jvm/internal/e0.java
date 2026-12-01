package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ e0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                KClassImpl kClassImpl = (KClassImpl) this.b;
                return kClassImpl.getMembers(kClassImpl.getStaticScope$kotlin_reflection(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
            default:
                return new nw1.g(((tv1.a) this.b).Q());
        }
    }
}
