package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nReflectJavaAnnotationArguments.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaAnnotationArguments.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaArrayAnnotationArgument\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,79:1\n11228#2:80\n11563#2,3:81\n*S KotlinDebug\n*F\n+ 1 ReflectJavaAnnotationArguments.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaArrayAnnotationArgument\n*L\n48#1:80\n48#1:81,3\n*E\n"})
public final class k extends h implements cw1.e {

    @NotNull
    public final Object[] b;

    public k(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Object[] objArr) {
        super(fVar);
        this.b = objArr;
    }

    @Override // cw1.e
    @NotNull
    public final ArrayList c() {
        h pVar;
        Object[] objArr = this.b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            kotlin.jvm.internal.i.c(obj);
            Class<?> cls = obj.getClass();
            List<kotlin.reflect.d<? extends Object>> list = f.a;
            if (Enum.class.isAssignableFrom(cls)) {
                pVar = new t(null, (Enum) obj);
            } else if (obj instanceof Annotation) {
                pVar = new i(null, (Annotation) obj);
            } else if (obj instanceof Object[]) {
                pVar = new k(null, (Object[]) obj);
            } else {
                pVar = obj instanceof Class ? new p(null, (Class) obj) : new v(null, obj);
            }
            arrayList.add(pVar);
        }
        return arrayList;
    }
}
