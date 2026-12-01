package nw1;

import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.l1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements kv1.a {
    public final TypeSubstitutor a;

    public p(TypeSubstitutor typeSubstitutor) {
        this.a = typeSubstitutor;
    }

    @Override // kv1.a
    public final Object invoke() {
        l1 l1VarG = this.a.g();
        l1VarG.getClass();
        return TypeSubstitutor.e(l1VarG);
    }
}
