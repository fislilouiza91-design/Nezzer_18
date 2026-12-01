package yv1;

import java.util.Map;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJavaAnnotationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaAnnotationDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public class d implements kotlin.reflect.jvm.internal.impl.load.java.descriptors.f {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] f = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(d.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c a;

    @NotNull
    public final u0 b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i c;

    @Nullable
    public final cw1.b d;
    public final boolean e;

    public d(@NotNull zv1.k c, @Nullable cw1.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.a = fqName;
        zv1.d dVar = c.a;
        this.b = aVar != null ? dVar.j.a(aVar) : u0.a;
        LockBasedStorageManager lockBasedStorageManager = dVar.a;
        c cVar = new c(c, this);
        lockBasedStorageManager.getClass();
        this.c = new LockBasedStorageManager.h(lockBasedStorageManager, cVar);
        this.d = aVar != null ? (cw1.b) y.H(aVar.b()) : null;
        this.e = false;
    }

    @Override // rv1.c
    @NotNull
    public Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        return i0.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.f
    public final boolean b() {
        return this.e;
    }

    @Override // rv1.c
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        return this.a;
    }

    @Override // rv1.c
    @NotNull
    public final u0 f() {
        return this.b;
    }

    @Override // rv1.c
    public final e0 getType() {
        return (n0) kotlin.reflect.jvm.internal.impl.storage.m.a(this.c, f[0]);
    }
}
