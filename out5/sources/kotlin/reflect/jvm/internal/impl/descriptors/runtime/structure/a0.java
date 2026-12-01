package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nReflectJavaRecordComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaRecordComponent.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaRecordComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class a0 extends w implements cw1.v {

    @NotNull
    public final Object a;

    public a0(@NotNull Object recordComponent) {
        kotlin.jvm.internal.i.f(recordComponent, "recordComponent");
        this.a = recordComponent;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w
    @NotNull
    public final Member F() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.a;
        kotlin.jvm.internal.i.f(recordComponent, "recordComponent");
        a.C0094a c0094a = a.a;
        Method method = null;
        if (c0094a == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                c0094a = new a.C0094a(cls.getMethod("getType", new Class[0]), cls.getMethod("getAccessor", new Class[0]));
            } catch (NoSuchMethodException unused) {
                c0094a = new a.C0094a(null, null);
            }
            a.a = c0094a;
        }
        Method method2 = c0094a.b;
        if (method2 != null) {
            Object objInvoke = method2.invoke(recordComponent, new Object[0]);
            kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // cw1.v
    @NotNull
    public final cw1.w getType() throws IllegalAccessException, InvocationTargetException {
        Object recordComponent = this.a;
        kotlin.jvm.internal.i.f(recordComponent, "recordComponent");
        a.C0094a c0094a = a.a;
        Class cls = null;
        if (c0094a == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                c0094a = new a.C0094a(cls2.getMethod("getType", new Class[0]), cls2.getMethod("getAccessor", new Class[0]));
            } catch (NoSuchMethodException unused) {
                c0094a = new a.C0094a(null, null);
            }
            a.a = c0094a;
        }
        Method method = c0094a.a;
        if (method != null) {
            Object objInvoke = method.invoke(recordComponent, new Object[0]);
            kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new q(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
