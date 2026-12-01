package kotlin.reflect.jvm.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCacheByClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/ConcurrentHashMapCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n72#2,2:99\n1#3:101\n*S KotlinDebug\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/ConcurrentHashMapCache\n*L\n92#1:99,2\n92#1:101\n*E\n"})
public final class h<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kv1.l<Class<?>, V> f58186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<Class<?>, V> f58187b = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull kv1.l<? super Class<?>, ? extends V> lVar) {
        this.f58186a = lVar;
    }

    public final V a(@NotNull Class<?> key) {
        kotlin.jvm.internal.i.f(key, "key");
        ConcurrentHashMap<Class<?>, V> concurrentHashMap = this.f58187b;
        V v12 = (V) concurrentHashMap.get(key);
        if (v12 != null) {
            return v12;
        }
        V vInvoke = this.f58186a.invoke(key);
        V v13 = (V) concurrentHashMap.putIfAbsent(key, vInvoke);
        return v13 == null ? vInvoke : v13;
    }
}
