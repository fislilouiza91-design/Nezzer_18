package dw1;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nsignatureEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureParts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,296:1\n1#2:297\n*E\n"})
public final class l1 extends d<rv1.c> {

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.j a;
    public final boolean b;

    @NotNull
    public final zv1.k c;

    @NotNull
    public final AnnotationQualifierApplicabilityType d;
    public final boolean e;

    public l1(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.j jVar, boolean z, @NotNull zv1.k containerContext, @NotNull AnnotationQualifierApplicabilityType containerApplicabilityType, boolean z2) {
        kotlin.jvm.internal.i.f(containerContext, "containerContext");
        kotlin.jvm.internal.i.f(containerApplicabilityType, "containerApplicabilityType");
        this.a = jVar;
        this.b = z;
        this.c = containerContext;
        this.d = containerApplicabilityType;
        this.e = z2;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.load.java.b e() {
        return this.c.a.q;
    }

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.d f(@NotNull kotlin.reflect.jvm.internal.impl.types.n0 n0Var) {
        qw1.g gVar = p1.a;
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = n0Var.F0().b();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB : null;
        if (dVar != null) {
            return iw1.h.g(dVar);
        }
        return null;
    }
}
