package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import dw1.h1;
import dw1.j1;
import dw1.l1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLazyJavaTypeParameterDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaTypeParameterDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1563#2:76\n1634#2,3:77\n*S KotlinDebug\n*F\n+ 1 LazyJavaTypeParameterDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaTypeParameterDescriptor\n*L\n62#1:76\n62#1:77,3\n*E\n"})
public final class q0 extends tv1.b {

    @NotNull
    public final zv1.k k;

    @NotNull
    public final cw1.x l;

    /* JADX WARN: Illegal instructions before constructor call */
    public q0(@NotNull zv1.k kVar, @NotNull cw1.x javaTypeParameter, int i, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.j jVar) {
        kotlin.jvm.internal.i.f(javaTypeParameter, "javaTypeParameter");
        zv1.d dVar = kVar.a;
        super(dVar.a, jVar, new zv1.g(kVar, javaTypeParameter, false), javaTypeParameter.getName(), Variance.INVARIANT, false, i, dVar.m);
        this.k = kVar;
        this.l = javaTypeParameter;
    }

    @Override // tv1.j
    public final void D0(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 type) {
        kotlin.jvm.internal.i.f(type, "type");
    }

    @Override // tv1.j
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.types.e0> E0() {
        Collection<cw1.j> upperBounds = this.l.getUpperBounds();
        boolean zIsEmpty = upperBounds.isEmpty();
        zv1.k kVar = this.k;
        if (zIsEmpty) {
            return kotlin.collections.q.b(kotlin.reflect.jvm.internal.impl.types.h0.a(kVar.a.o.d.e(), kVar.a.o.d.o()));
        }
        Collection<cw1.j> collection = upperBounds;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(collection));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(kVar.d.d((cw1.j) it.next(), aw1.b.a(TypeUsage.COMMON, false, this, 3)));
        }
        return arrayList;
    }

    @Override // tv1.j
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.types.e0> z0(@NotNull List<? extends kotlin.reflect.jvm.internal.impl.types.e0> bounds) {
        j1 j1Var;
        kotlin.jvm.internal.i.f(bounds, "bounds");
        zv1.k kVar = this.k;
        j1 j1Var2 = kVar.a.r;
        j1Var2.getClass();
        List<? extends kotlin.reflect.jvm.internal.impl.types.e0> list = bounds;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        for (kotlin.reflect.jvm.internal.impl.types.e0 e0Var : list) {
            h1 h1Var = h1.a;
            kotlin.jvm.internal.i.f(e0Var, "<this>");
            if (p1.c(e0Var, h1Var, null)) {
                j1Var = j1Var2;
            } else {
                j1Var = j1Var2;
                kotlin.reflect.jvm.internal.impl.types.e0 e0VarA = j1Var.a(new l1(this, false, kVar, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false), e0Var, EmptyList.INSTANCE, null, false);
                if (e0VarA != null) {
                    e0Var = e0VarA;
                }
            }
            arrayList.add(e0Var);
            j1Var2 = j1Var;
        }
        return arrayList;
    }
}
