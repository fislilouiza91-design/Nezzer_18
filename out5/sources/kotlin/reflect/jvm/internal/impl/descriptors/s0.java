package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import nw1.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s0<T extends nw1.j> {

    @NotNull
    public final tv1.a a;

    @NotNull
    public final kv1.l<kotlin.reflect.jvm.internal.impl.types.checker.f, T> b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.checker.f c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i d;
    public static final /* synthetic */ kotlin.reflect.l<Object>[] f = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(s0.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    @NotNull
    public static final a e = new a();

    public static final class a {
    }

    public s0() {
        throw null;
    }

    public s0(tv1.a aVar, LockBasedStorageManager lockBasedStorageManager, kv1.l lVar, kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
        this.a = aVar;
        this.b = lVar;
        this.c = fVar;
        r0 r0Var = new r0(this, 0);
        lockBasedStorageManager.getClass();
        this.d = new LockBasedStorageManager.h(lockBasedStorageManager, r0Var);
    }

    @NotNull
    public final T a(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.c(DescriptorUtilsKt.j(this.a));
        return (T) kotlin.reflect.jvm.internal.impl.storage.m.a(this.d, f[0]);
    }
}
