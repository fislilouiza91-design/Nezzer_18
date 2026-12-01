package kotlin.reflect.jvm.internal.impl.builtins.jvm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements kv1.a {
    public final JvmBuiltInsCustomizer a;

    public m(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.a = jvmBuiltInsCustomizer;
    }

    @Override // kv1.a
    public final Object invoke() {
        return this.a.a.d.e();
    }
}
