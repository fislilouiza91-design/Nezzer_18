package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l implements kv1.a {
    public final JvmBuiltInsCustomizer a;

    public l(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.a = jvmBuiltInsCustomizer;
    }

    @Override // kv1.a
    public final Object invoke() {
        List listB = kotlin.collections.q.b(rv1.f.a(this.a.a.d, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
        return listB.isEmpty() ? rv1.g.a.a : new rv1.h(listB);
    }
}
