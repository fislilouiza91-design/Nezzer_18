package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAnnotationsTypeAttribute.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationsTypeAttribute.kt\norg/jetbrains/kotlin/types/AnnotationsTypeAttributeKt\n+ 2 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes$Companion\n*L\n1#1,40:1\n42#2:41\n*S KotlinDebug\n*F\n+ 1 AnnotationsTypeAttribute.kt\norg/jetbrains/kotlin/types/AnnotationsTypeAttributeKt\n*L\n37#1:41\n*E\n"})
public final class k {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] a;

    @NotNull
    public static final uw1.q b;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(k.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        a = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl)};
        c1.a aVar = c1.b;
        kotlin.reflect.d kClass = mVar.getOrCreateKotlinClass(j.class);
        aVar.getClass();
        kotlin.jvm.internal.i.f(kClass, "kClass");
        String qualifiedName = kClass.getQualifiedName();
        kotlin.jvm.internal.i.c(qualifiedName);
        b = new uw1.q(aVar.b(aVar.a, qualifiedName, new uw1.b0(aVar)));
    }

    @NotNull
    public static final rv1.g a(@NotNull c1 c1Var) {
        rv1.g gVar;
        kotlin.jvm.internal.i.f(c1Var, "<this>");
        j jVar = (j) b.b(c1Var, a[0]);
        return (jVar == null || (gVar = jVar.a) == null) ? rv1.g.a.a : gVar;
    }
}
