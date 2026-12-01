package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nReflectJavaAnnotation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaAnnotation.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaAnnotation\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,43:1\n11228#2:44\n11563#2,3:45\n*S KotlinDebug\n*F\n+ 1 ReflectJavaAnnotation.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaAnnotation\n*L\n26#1:44\n26#1:45,3\n*E\n"})
public final class g extends s implements cw1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Annotation f58368a;

    public g(@NotNull Annotation annotation) {
        kotlin.jvm.internal.i.f(annotation, "annotation");
        this.f58368a = annotation;
    }

    @Override // cw1.a
    @NotNull
    public final ArrayList b() throws IllegalAccessException, InvocationTargetException {
        h pVar;
        Annotation annotation = this.f58368a;
        Method[] declaredMethods = jv1.a.b(jv1.a.a(annotation)).getDeclaredMethods();
        kotlin.jvm.internal.i.e(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, new Object[0]);
            kotlin.jvm.internal.i.e(objInvoke, "invoke(...)");
            kotlin.reflect.jvm.internal.impl.name.f fVarI = kotlin.reflect.jvm.internal.impl.name.f.i(method.getName());
            Class<?> cls = objInvoke.getClass();
            List<kotlin.reflect.d<? extends Object>> list = f.f58364a;
            if (Enum.class.isAssignableFrom(cls)) {
                pVar = new t(fVarI, (Enum) objInvoke);
            } else if (objInvoke instanceof Annotation) {
                pVar = new i(fVarI, (Annotation) objInvoke);
            } else if (objInvoke instanceof Object[]) {
                pVar = new k(fVarI, (Object[]) objInvoke);
            } else {
                pVar = objInvoke instanceof Class ? new p(fVarI, (Class) objInvoke) : new v(fVarI, objInvoke);
            }
            arrayList.add(pVar);
        }
        return arrayList;
    }

    @Override // cw1.a
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.b d() {
        return f.a(jv1.a.b(jv1.a.a(this.f58368a)));
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof g) {
            return this.f58368a == ((g) obj).f58368a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f58368a);
    }

    @Override // cw1.a
    public final o q() {
        return new o(jv1.a.b(jv1.a.a(this.f58368a)));
    }

    @NotNull
    public final String toString() {
        return g.class.getName() + ": " + this.f58368a;
    }
}
