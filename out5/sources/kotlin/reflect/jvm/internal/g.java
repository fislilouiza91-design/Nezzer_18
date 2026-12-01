package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\ncaches.kt\nKotlin\n*S Kotlin\n*F\n+ 1 caches.kt\nkotlin/reflect/jvm/internal/CachesKt\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n72#2,2:75\n1#3:77\n*S KotlinDebug\n*F\n+ 1 caches.kt\nkotlin/reflect/jvm/internal/CachesKt\n*L\n68#1:75,2\n68#1:77\n*E\n"})
public final class g {

    @NotNull
    public static final h a;

    @NotNull
    public static final h b;

    @NotNull
    public static final h c;

    @NotNull
    public static final h d;

    @NotNull
    public static final h e;

    static {
        b bVar = b.a;
        int i = a.a;
        a = new h(bVar);
        b = new h(c.a);
        c = new h(d.a);
        d = new h(e.a);
        e = new h(f.a);
    }

    @NotNull
    public static final <T> KClassImpl<T> a(@NotNull Class<T> jClass) {
        kotlin.jvm.internal.i.f(jClass, "jClass");
        Object objA = a.a(jClass);
        kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (KClassImpl) objA;
    }
}
