package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.EmptySet;
import kotlin.collections.o0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJvmBuiltInClassDescriptorFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltInClassDescriptorFactory.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInClassDescriptorFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n808#2,11:58\n*S KotlinDebug\n*F\n+ 1 JvmBuiltInClassDescriptorFactory.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInClassDescriptorFactory\n*L\n23#1:58,11\n*E\n"})
public final class g implements sv1.b {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f g;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b h;

    @NotNull
    public final h0 a;

    @NotNull
    public final kv1.l<z, kotlin.reflect.jvm.internal.impl.descriptors.i> b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i c;
    public static final /* synthetic */ kotlin.reflect.l<Object>[] e = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    @NotNull
    public static final a d = new a();

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c f = qv1.n.l;

    public static final class a {
    }

    static {
        kotlin.reflect.jvm.internal.impl.name.d dVar = qv1.n.a.c;
        g = dVar.f();
        kotlin.reflect.jvm.internal.impl.name.c cVarG = dVar.g();
        h = new kotlin.reflect.jvm.internal.impl.name.b(cVarG.b(), cVarG.a.f());
    }

    public g() {
        throw null;
    }

    public g(LockBasedStorageManager lockBasedStorageManager, h0 h0Var) {
        f fVar = f.a;
        this.a = h0Var;
        this.b = fVar;
        this.c = new LockBasedStorageManager.h(lockBasedStorageManager, new e(this, lockBasedStorageManager));
    }

    @Override // sv1.b
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> a(@NotNull kotlin.reflect.jvm.internal.impl.name.c packageFqName) {
        kotlin.jvm.internal.i.f(packageFqName, "packageFqName");
        if (!packageFqName.equals(f)) {
            return EmptySet.INSTANCE;
        }
        return o0.e((tv1.m) kotlin.reflect.jvm.internal.impl.storage.m.a(this.c, e[0]));
    }

    @Override // sv1.b
    public final boolean b(@NotNull kotlin.reflect.jvm.internal.impl.name.c packageFqName, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(packageFqName, "packageFqName");
        kotlin.jvm.internal.i.f(name, "name");
        return name.equals(g) && packageFqName.equals(f);
    }

    @Override // sv1.b
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d c(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.i.f(classId, "classId");
        if (!classId.equals(h)) {
            return null;
        }
        return (tv1.m) kotlin.reflect.jvm.internal.impl.storage.m.a(this.c, e[0]);
    }
}
