package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyJavaPackageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaPackageFragment.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1617#2,9:97\n1869#2:106\n1870#2:109\n1626#2:110\n1563#2:111\n1634#2,3:112\n1#3:107\n1#3:108\n*S KotlinDebug\n*F\n+ 1 LazyJavaPackageFragment.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageFragment\n*L\n46#1:97,9\n46#1:106\n46#1:109\n46#1:110\n55#1:111\n55#1:112,3\n46#1:108\n*E\n"})
public final class w extends tv1.j0 {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] n;

    @NotNull
    public final cw1.t g;

    @NotNull
    public final zv1.k h;

    @NotNull
    public final gw1.c i;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i j;

    @NotNull
    public final e k;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<List<kotlin.reflect.jvm.internal.impl.name.c>> l;

    @NotNull
    public final rv1.g m;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(w.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        n = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(w.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0, mVar)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w(@NotNull zv1.k outerContext, @NotNull cw1.t tVar) {
        kotlin.jvm.internal.i.f(outerContext, "outerContext");
        zv1.d dVar = outerContext.a;
        super(dVar.o, tVar.c());
        this.g = tVar;
        zv1.k kVarA = zv1.c.a(outerContext, this, null, 6);
        this.h = kVarA;
        dVar.d.c().c.getClass();
        this.i = gw1.c.g;
        zv1.d dVar2 = kVarA.a;
        LockBasedStorageManager lockBasedStorageManager = dVar2.a;
        kotlin.reflect.jvm.internal.t tVar2 = new kotlin.reflect.jvm.internal.t(this, 1);
        lockBasedStorageManager.getClass();
        this.j = new LockBasedStorageManager.h(lockBasedStorageManager, tVar2);
        this.k = new e(kVarA, tVar, this);
        this.l = lockBasedStorageManager.g(new kotlin.reflect.jvm.internal.u(this, 1), EmptyList.INSTANCE);
        this.m = dVar2.v.c ? rv1.g.a.a : zv1.h.a(kVarA, tVar);
        lockBasedStorageManager.b(new kotlin.reflect.jvm.internal.v(this, 1));
    }

    @Override // tv1.j0, tv1.p, kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public final u0 f() {
        return new kotlin.reflect.jvm.internal.impl.load.kotlin.w(this);
    }

    @Override // rv1.b, rv1.a
    @NotNull
    public final rv1.g getAnnotations() {
        return this.m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d0
    public final nw1.j l() {
        return this.k;
    }

    @Override // tv1.j0, tv1.o
    @NotNull
    public final String toString() {
        return "Lazy Java package fragment: " + this.e + " of module " + this.h.a.o;
    }
}
