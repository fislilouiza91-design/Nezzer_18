package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k1 implements kv1.a {
    public final KPackageImpl a;

    public k1(KPackageImpl kPackageImpl) {
        this.a = kPackageImpl;
    }

    @Override // kv1.a
    public final Object invoke() {
        return new KPackageImpl.a(this.a);
    }
}
