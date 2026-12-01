package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ b0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                KClassImpl kClassImpl = (KClassImpl) this.b;
                return kClassImpl.getMembers(kClassImpl.getMemberScope$kotlin_reflection(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
            default:
                return ((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0) this.b).k();
        }
    }
}
