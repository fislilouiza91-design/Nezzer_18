package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import dw1.h0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.h1;
import kotlin.reflect.jvm.internal.impl.descriptors.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nReflectJavaClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaClass.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClass\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,209:1\n183#2,2:210\n1#3:212\n1563#4:213\n1634#4,3:214\n11228#5:217\n11563#5,3:218\n11228#5:221\n11563#5,3:222\n11228#5:225\n11563#5,3:226\n*S KotlinDebug\n*F\n+ 1 ReflectJavaClass.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClass\n*L\n51#1:210,2\n64#1:213\n64#1:214,3\n118#1:217\n118#1:218,3\n131#1:221\n131#1:222,3\n138#1:225\n138#1:226,3\n*E\n"})
public final class o extends s implements cw1.d, cw1.r, cw1.g {

    @NotNull
    public final Class<?> a;

    public o(@NotNull Class<?> klass) {
        kotlin.jvm.internal.i.f(klass, "klass");
        this.a = klass;
    }

    @Override // cw1.g
    public final boolean C() {
        return this.a.isInterface();
    }

    @Override // cw1.g
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        return f.a(this.a).a();
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof o) {
            return kotlin.jvm.internal.i.a(this.a, ((o) obj).a);
        }
        return false;
    }

    @Override // cw1.d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class<?> cls = this.a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? EmptyList.INSTANCE : j.b(declaredAnnotations);
    }

    @Override // cw1.g
    public final Collection getFields() {
        Field[] declaredFields = this.a.getDeclaredFields();
        kotlin.jvm.internal.i.e(declaredFields, "getDeclaredFields(...)");
        return kotlin.sequences.v.l(kotlin.sequences.v.j(kotlin.sequences.v.g(kotlin.collections.o.i(declaredFields), ReflectJavaClass$fields$1.INSTANCE), ReflectJavaClass$fields$2.INSTANCE));
    }

    @Override // cw1.s
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        Class<?> cls = this.a;
        return cls.isAnonymousClass() ? kotlin.reflect.jvm.internal.impl.name.f.i(kotlin.text.w.R(cls.getName())) : kotlin.reflect.jvm.internal.impl.name.f.i(cls.getSimpleName());
    }

    @Override // cw1.g
    @NotNull
    public final Collection<cw1.j> getSupertypes() {
        Class<?> cls = this.a;
        if (kotlin.jvm.internal.i.a(cls, Object.class)) {
            return EmptyList.INSTANCE;
        }
        kotlin.jvm.internal.n nVar = new kotlin.jvm.internal.n(2);
        Type genericSuperclass = cls.getGenericSuperclass();
        nVar.a(genericSuperclass != null ? genericSuperclass : Object.class);
        nVar.b(cls.getGenericInterfaces());
        ArrayList<Object> arrayList = nVar.a;
        List listG = kotlin.collections.r.g(arrayList.toArray(new Type[arrayList.size()]));
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(listG));
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            arrayList2.add(new q((Type) it.next()));
        }
        return arrayList2;
    }

    @Override // cw1.y
    @NotNull
    public final ArrayList getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.a.getTypeParameters();
        kotlin.jvm.internal.i.e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new c0(typeVariable));
        }
        return arrayList;
    }

    @Override // cw1.r
    @NotNull
    public final i1 getVisibility() {
        int modifiers = this.a.getModifiers();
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

    @Override // cw1.g
    public final Collection h() {
        Constructor<?>[] declaredConstructors = this.a.getDeclaredConstructors();
        kotlin.jvm.internal.i.e(declaredConstructors, "getDeclaredConstructors(...)");
        return kotlin.sequences.v.l(kotlin.sequences.v.j(kotlin.sequences.v.g(kotlin.collections.o.i(declaredConstructors), ReflectJavaClass$constructors$1.INSTANCE), ReflectJavaClass$constructors$2.INSTANCE));
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // cw1.d
    public final cw1.a i(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Annotation[] declaredAnnotations;
        kotlin.jvm.internal.i.f(fqName, "fqName");
        Class<?> cls = this.a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return j.a(declaredAnnotations, fqName);
    }

    @Override // cw1.r
    public final boolean isAbstract() {
        return Modifier.isAbstract(this.a.getModifiers());
    }

    @Override // cw1.r
    public final boolean isFinal() {
        return Modifier.isFinal(this.a.getModifiers());
    }

    @Override // cw1.r
    public final boolean isStatic() {
        return Modifier.isStatic(this.a.getModifiers());
    }

    @Override // cw1.g
    @NotNull
    public final ArrayList j() {
        Class<?> clazz = this.a;
        kotlin.jvm.internal.i.f(clazz, "clazz");
        Method method = b.a().d;
        Object[] objArr = method == null ? null : (Object[]) method.invoke(clazz, new Object[0]);
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new a0(obj));
        }
        return arrayList;
    }

    @Override // cw1.g
    public final boolean k() {
        return this.a.isAnnotation();
    }

    @Override // cw1.g
    public final o l() {
        Class<?> declaringClass = this.a.getDeclaringClass();
        if (declaringClass != null) {
            return new o(declaringClass);
        }
        return null;
    }

    @Override // cw1.g
    public final boolean m() throws IllegalAccessException, InvocationTargetException {
        Boolean bool;
        Class<?> clazz = this.a;
        kotlin.jvm.internal.i.f(clazz, "clazz");
        Method method = b.a().c;
        if (method == null) {
            bool = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // cw1.g
    public final boolean p() {
        return this.a.isEnum();
    }

    @Override // cw1.g
    public final boolean r() throws IllegalAccessException, InvocationTargetException {
        Boolean bool;
        Class<?> clazz = this.a;
        kotlin.jvm.internal.i.f(clazz, "clazz");
        Method method = b.a().a;
        if (method == null) {
            bool = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // cw1.g
    public final Collection t() {
        Class<?>[] declaredClasses = this.a.getDeclaredClasses();
        kotlin.jvm.internal.i.e(declaredClasses, "getDeclaredClasses(...)");
        return kotlin.sequences.v.l(kotlin.sequences.v.k(kotlin.sequences.v.g(kotlin.collections.o.i(declaredClasses), m.a), n.a));
    }

    @NotNull
    public final String toString() {
        return o.class.getName() + ": " + this.a;
    }

    @Override // cw1.g
    public final Collection w() {
        Method[] declaredMethods = this.a.getDeclaredMethods();
        kotlin.jvm.internal.i.e(declaredMethods, "getDeclaredMethods(...)");
        return kotlin.sequences.v.l(kotlin.sequences.v.j(kotlin.sequences.v.f(kotlin.collections.o.i(declaredMethods), new h0(this, 1)), ReflectJavaClass$methods$2.INSTANCE));
    }

    @Override // cw1.g
    @NotNull
    public final kotlin.sequences.i<cw1.j> x() throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        Class<?> clazz = this.a;
        kotlin.jvm.internal.i.f(clazz, "clazz");
        Method method = b.a().b;
        if (method == null) {
            clsArr = null;
        } else {
            Object objInvoke = method.invoke(clazz, new Object[0]);
            kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) objInvoke;
        }
        if (clsArr == null) {
            return kotlin.sequences.d.a;
        }
        ArrayList arrayList = new ArrayList(clsArr.length);
        for (Class cls : clsArr) {
            arrayList.add(new q(cls));
        }
        return kotlin.collections.y.y(arrayList);
    }
}
