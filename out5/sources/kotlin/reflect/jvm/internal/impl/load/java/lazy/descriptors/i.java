package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyJavaAnnotationDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaAnnotationDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1563#2:125\n1634#2,3:126\n1617#2,9:130\n1869#2:139\n1870#2:141\n1626#2:142\n1#3:129\n1#3:140\n*S KotlinDebug\n*F\n+ 1 LazyJavaAnnotationDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor\n*L\n94#1:125\n94#1:126,3\n62#1:130,9\n62#1:139\n62#1:141\n62#1:142\n62#1:140\n*E\n"})
public final class i implements kotlin.reflect.jvm.internal.impl.load.java.descriptors.f {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] i;

    @NotNull
    public final zv1.k a;

    @NotNull
    public final cw1.a b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.j c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i d;

    @NotNull
    public final bw1.a e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i f;
    public final boolean g;
    public final boolean h;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(i.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        i = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(i.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, mVar), androidx.core.app.q.c(i.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0, mVar)};
    }

    public i(@NotNull cw1.a javaAnnotation, @NotNull zv1.k c, boolean z) {
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.jvm.internal.i.f(javaAnnotation, "javaAnnotation");
        this.a = c;
        this.b = javaAnnotation;
        zv1.d dVar = c.a;
        LockBasedStorageManager lockBasedStorageManager = dVar.a;
        f fVar = new f(this);
        lockBasedStorageManager.getClass();
        this.c = new LockBasedStorageManager.f(lockBasedStorageManager, fVar);
        g gVar = new g(this);
        lockBasedStorageManager.getClass();
        this.d = new LockBasedStorageManager.h(lockBasedStorageManager, gVar);
        this.e = dVar.j.a(javaAnnotation);
        h hVar = new h(this);
        lockBasedStorageManager.getClass();
        this.f = new LockBasedStorageManager.h(lockBasedStorageManager, hVar);
        this.g = false;
        this.h = z;
    }

    @Override // rv1.c
    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        return (Map) kotlin.reflect.jvm.internal.impl.storage.m.a(this.f, i[2]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.f
    public final boolean b() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rv1.c
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        kotlin.reflect.l<Object> p = i[0];
        kotlin.reflect.jvm.internal.impl.storage.j jVar = this.c;
        kotlin.jvm.internal.i.f(jVar, "<this>");
        kotlin.jvm.internal.i.f(p, "p");
        return (kotlin.reflect.jvm.internal.impl.name.c) jVar.invoke();
    }

    public final kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> d(cw1.b bVar) {
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarI;
        if (bVar instanceof cw1.o) {
            return kotlin.reflect.jvm.internal.impl.resolve.constants.i.a.b(((cw1.o) bVar).getValue(), null);
        }
        if (bVar instanceof cw1.m) {
            cw1.m mVar = (cw1.m) bVar;
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.k(mVar.d(), mVar.e());
        }
        boolean z = bVar instanceof cw1.e;
        zv1.k kVar = this.a;
        if (z) {
            cw1.e eVar = (cw1.e) bVar;
            kotlin.reflect.jvm.internal.impl.name.f name = eVar.getName();
            if (name == null) {
                name = kotlin.reflect.jvm.internal.impl.load.java.a0.b;
            }
            kotlin.jvm.internal.i.c(name);
            ArrayList arrayListC = eVar.c();
            if (!kotlin.reflect.jvm.internal.impl.types.i0.a((kotlin.reflect.jvm.internal.impl.types.n0) kotlin.reflect.jvm.internal.impl.storage.m.a(this.d, i[1]))) {
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarD = DescriptorUtilsKt.d(this);
                kotlin.jvm.internal.i.c(dVarD);
                f1 f1VarB = yv1.b.b(name, dVarD);
                if (f1VarB == null || (e0VarI = f1VarB.getType()) == null) {
                    e0VarI = kVar.a.o.d.i(Variance.INVARIANT, qw1.i.c(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
                }
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(arrayListC));
                Iterator it = arrayListC.iterator();
                while (it.hasNext()) {
                    kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVarD = d((cw1.b) it.next());
                    if (gVarD == null) {
                        gVarD = new kotlin.reflect.jvm.internal.impl.resolve.constants.t(null);
                    }
                    arrayList.add(gVarD);
                }
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.x(arrayList, e0VarI);
            }
        } else {
            if (bVar instanceof cw1.c) {
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.a(new i(((cw1.c) bVar).a(), kVar, false));
            }
            if (bVar instanceof cw1.h) {
                kotlin.reflect.jvm.internal.impl.types.e0 e0VarD = kVar.d.d(((cw1.h) bVar).b(), aw1.b.a(TypeUsage.COMMON, false, null, 7));
                if (!kotlin.reflect.jvm.internal.impl.types.i0.a(e0VarD)) {
                    kotlin.reflect.jvm.internal.impl.types.e0 type = e0VarD;
                    int i2 = 0;
                    while (qv1.l.y(type)) {
                        type = ((i1) kotlin.collections.y.Z(type.D0())).getType();
                        kotlin.jvm.internal.i.e(type, "getType(...)");
                        i2++;
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = type.F0().b();
                    if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                        kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f(fVarB);
                        return bVarF == null ? new kotlin.reflect.jvm.internal.impl.resolve.constants.r(new kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.C0107a(e0VarD)) : new kotlin.reflect.jvm.internal.impl.resolve.constants.r(bVarF, i2);
                    }
                    if (fVarB instanceof z0) {
                        kotlin.reflect.jvm.internal.impl.name.c cVarG = qv1.n.a.a.g();
                        return new kotlin.reflect.jvm.internal.impl.resolve.constants.r(new kotlin.reflect.jvm.internal.impl.name.b(cVarG.b(), cVarG.a.f()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // rv1.c
    public final u0 f() {
        return this.e;
    }

    @Override // rv1.c
    public final kotlin.reflect.jvm.internal.impl.types.e0 getType() {
        return (kotlin.reflect.jvm.internal.impl.types.n0) kotlin.reflect.jvm.internal.impl.storage.m.a(this.d, i[1]);
    }

    @NotNull
    public final String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.m.a.x(this, null);
    }
}
