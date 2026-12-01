package kotlin.reflect.jvm.internal.impl.types;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f1 extends g1 {
    public final /* synthetic */ Map<e1, i1> c;

    public f1(Map map) {
        this.c = map;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean a() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean e() {
        return this.c.isEmpty();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.g1
    public final i1 g(e1 key) {
        kotlin.jvm.internal.i.f(key, "key");
        return this.c.get(key);
    }
}
