package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z0 implements kv1.a {
    public final KDeclarationContainerImpl a;

    public z0(KDeclarationContainerImpl kDeclarationContainerImpl) {
        this.a = kDeclarationContainerImpl;
    }

    @Override // kv1.a
    public final Object invoke() {
        return s2.a(this.a.getJClass());
    }
}
