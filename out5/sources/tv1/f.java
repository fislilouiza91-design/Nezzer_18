package tv1;

import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeAliasDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeAliasDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/AbstractTypeAliasDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1617#2,9:130\n1869#2:139\n1870#2:141\n1626#2:142\n1#3:140\n*S KotlinDebug\n*F\n+ 1 AbstractTypeAliasDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/AbstractTypeAliasDescriptor\n*L\n69#1:130,9\n69#1:139\n69#1:141\n69#1:142\n69#1:140\n*E\n"})
public abstract class f extends p implements kotlin.reflect.jvm.internal.impl.descriptors.y0 {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] i = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(f.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    @NotNull
    public final LockBasedStorageManager e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.n f;
    public List<? extends kotlin.reflect.jvm.internal.impl.descriptors.z0> g;

    @NotNull
    public final e h;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(@NotNull LockBasedStorageManager storageManager, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i containingDeclaration, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.n visibilityImpl) {
        kotlin.reflect.jvm.internal.impl.descriptors.u0.a aVar = kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        kotlin.jvm.internal.i.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.i.f(visibilityImpl, "visibilityImpl");
        super(containingDeclaration, gVar, fVar, aVar);
        this.e = storageManager;
        this.f = visibilityImpl;
        storageManager.b(new kotlin.reflect.jvm.internal.g0(this, 2));
        this.h = new e(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean R() {
        return false;
    }

    @Override // tv1.p, tv1.o, kotlin.reflect.jvm.internal.impl.descriptors.i
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.f z0() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean b0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final e1 g() {
        return this.h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x, kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        return this.f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> o() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.i.o("declaredTypeParametersImpl");
        throw null;
    }

    @Override // tv1.o
    @NotNull
    public final String toString() {
        return "typealias " + getName().b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.m(this, d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g
    public final boolean w() {
        return p1.c(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a0) this).l0(), new d(this), null);
    }

    @NotNull
    public abstract List<kotlin.reflect.jvm.internal.impl.descriptors.z0> z0();

    @Override // tv1.p, tv1.o, kotlin.reflect.jvm.internal.impl.descriptors.i
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.i z0() {
        return this;
    }

    @Override // tv1.p
    /* JADX INFO: renamed from: w0 */
    public final kotlin.reflect.jvm.internal.impl.descriptors.l z0() {
        return this;
    }
}
