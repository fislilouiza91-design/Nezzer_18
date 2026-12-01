package kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m2 implements kv1.a {
    public final o2 a;

    public m2(o2 o2Var) {
        this.a = o2Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        Type typeD = this.a.d();
        kotlin.jvm.internal.i.c(typeD);
        return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.c(typeD);
    }
}
