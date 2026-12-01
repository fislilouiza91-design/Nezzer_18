package kotlin.reflect.jvm.internal.impl.builtins.jvm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements kv1.a {
    public final JvmBuiltIns a;

    public j(JvmBuiltIns jvmBuiltIns) {
        this.a = jvmBuiltIns;
    }

    @Override // kv1.a
    public final Object invoke() {
        JvmBuiltIns jvmBuiltIns = this.a;
        i iVar = jvmBuiltIns.f;
        if (iVar == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        JvmBuiltIns.a aVar = (JvmBuiltIns.a) iVar.invoke();
        jvmBuiltIns.f = null;
        return aVar;
    }
}
