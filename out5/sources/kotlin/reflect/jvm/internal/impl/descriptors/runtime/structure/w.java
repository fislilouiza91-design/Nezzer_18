package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.h1;
import kotlin.reflect.jvm.internal.impl.descriptors.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nReflectJavaMember.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaMember.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaMember\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,105:1\n1#2:106\n*E\n"})
public abstract class w extends s implements cw1.d, cw1.r, cw1.p {
    @NotNull
    public abstract Member F();

    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    @NotNull
    public final ArrayList G(@NotNull Type[] typeArr, @NotNull Annotation[][] annotationArr, boolean z) throws IllegalAccessException, InvocationTargetException {
        Method method;
        ArrayList arrayList;
        b0 lVar;
        b0 zVar;
        String str;
        boolean z2;
        c.a aVar;
        ArrayList arrayList2 = new ArrayList(typeArr.length);
        c cVar = c.a;
        Member member = F();
        kotlin.jvm.internal.i.f(member, "member");
        c.a aVar2 = c.b;
        if (aVar2 == null) {
            synchronized (cVar) {
                aVar2 = c.b;
                if (aVar2 == null) {
                    Class<?> cls = member.getClass();
                    try {
                        aVar = new c.a(cls.getMethod("getParameters", new Class[0]), f.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", new Class[0]));
                    } catch (NoSuchMethodException unused) {
                        aVar = new c.a(null, null);
                    }
                    c.b = aVar;
                    aVar2 = aVar;
                }
            }
        }
        Method method2 = aVar2.a;
        if (method2 == null || (method = aVar2.b) == null) {
            arrayList = null;
        } else {
            Object objInvoke = method2.invoke(member, new Object[0]);
            kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) objInvoke;
            arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                Object objInvoke2 = method.invoke(obj, new Object[0]);
                kotlin.jvm.internal.i.d(objInvoke2, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) objInvoke2);
            }
        }
        int size = arrayList != null ? arrayList.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i = 0; i < length; i++) {
            Type type = typeArr[i];
            kotlin.jvm.internal.i.f(type, "type");
            boolean z3 = type instanceof Class;
            if (z3) {
                Class cls2 = (Class) type;
                if (cls2.isPrimitive()) {
                    zVar = new z(cls2);
                } else {
                    if (!(type instanceof GenericArrayType) || (z3 && ((Class) type).isArray())) {
                        lVar = new l(type);
                    } else {
                        lVar = type instanceof WildcardType ? new e0((WildcardType) type) : new q(type);
                    }
                    zVar = lVar;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    lVar = new l(type);
                } else {
                    lVar = new l(type);
                }
                zVar = lVar;
            }
            if (arrayList != null) {
                str = (String) kotlin.collections.y.J(i + size, arrayList);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i + '+' + size + " (name=" + getName() + " type=" + zVar + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            if (z) {
                z2 = true;
                if (i != typeArr.length - 1) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            arrayList2.add(new d0(zVar, annotationArr[i], str, z2));
        }
        return arrayList2;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof w) && kotlin.jvm.internal.i.a(F(), ((w) obj).F());
    }

    @Override // cw1.p
    public final o f() {
        Class<?> declaringClass = F().getDeclaringClass();
        kotlin.jvm.internal.i.e(declaringClass, "getDeclaringClass(...)");
        return new o(declaringClass);
    }

    @Override // cw1.d
    public final Collection getAnnotations() {
        Member memberF = F();
        kotlin.jvm.internal.i.d(memberF, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberF).getDeclaredAnnotations();
        return declaredAnnotations != null ? j.b(declaredAnnotations) : EmptyList.INSTANCE;
    }

    @Override // cw1.s
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        String name = F().getName();
        return name != null ? kotlin.reflect.jvm.internal.impl.name.f.i(name) : kotlin.reflect.jvm.internal.impl.name.h.a;
    }

    @Override // cw1.r
    @NotNull
    public final i1 getVisibility() {
        int modifiers = F().getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return h1.h.c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return h1.e.c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? uv1.c.c : uv1.b.c;
        }
        return uv1.a.c;
    }

    public final int hashCode() {
        return F().hashCode();
    }

    @Override // cw1.d
    public final cw1.a i(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        Member memberF = F();
        kotlin.jvm.internal.i.d(memberF, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberF).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return j.a(declaredAnnotations, fqName);
        }
        return null;
    }

    @Override // cw1.r
    public final boolean isAbstract() {
        return Modifier.isAbstract(F().getModifiers());
    }

    @Override // cw1.r
    public final boolean isFinal() {
        return Modifier.isFinal(F().getModifiers());
    }

    @Override // cw1.r
    public final boolean isStatic() {
        return Modifier.isStatic(F().getModifiers());
    }

    @NotNull
    public final String toString() {
        return getClass().getName() + ": " + F();
    }
}
