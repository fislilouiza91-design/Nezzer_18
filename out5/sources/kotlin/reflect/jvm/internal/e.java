package kotlin.reflect.jvm.internal;

import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements kv1.l {
    public static final e a = new e();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Class it = (Class) obj;
        h hVar = g.a;
        kotlin.jvm.internal.i.f(it, "it");
        KClassImpl kClassImplA = g.a(it);
        EmptyList emptyList = EmptyList.INSTANCE;
        return kotlin.reflect.full.b.a(kClassImplA, emptyList, true, emptyList);
    }
}
