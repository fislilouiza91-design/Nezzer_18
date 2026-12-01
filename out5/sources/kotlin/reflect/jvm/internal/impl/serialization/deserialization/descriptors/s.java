package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Set;
import kotlin.collections.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s implements kv1.a {
    public final t a;

    public s(t tVar) {
        this.a = tVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        t tVar = this.a;
        Set<kotlin.reflect.jvm.internal.impl.name.f> setN = tVar.n();
        if (setN == null) {
            return null;
        }
        return o0.c(o0.c(tVar.m(), tVar.c.d()), setN);
    }
}
