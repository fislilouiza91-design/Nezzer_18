package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKFunctionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KFunctionImpl.kt\nkotlin/reflect/jvm/internal/KFunctionImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,235:1\n2746#2,3:236\n1761#2,3:240\n1563#2:244\n1634#2,3:245\n1563#2:249\n1634#2,3:250\n1563#2:253\n1634#2,3:254\n1563#2:257\n1634#2,3:258\n183#3:239\n184#3:243\n1#4:248\n*S KotlinDebug\n*F\n+ 1 KFunctionImpl.kt\nkotlin/reflect/jvm/internal/KFunctionImpl\n*L\n157#1:236,3\n164#1:240,3\n72#1:244\n72#1:245,3\n87#1:249\n87#1:250,3\n123#1:253\n123#1:254,3\n128#1:257\n128#1:258,3\n164#1:239\n164#1:243\n*E\n"})
public final class d1 extends y<Object> implements kotlin.jvm.internal.g<Object>, KFunction<Object>, kv1.a, kv1.l, kv1.b, kv1.c, kv1.d, kv1.e, kv1.f, kv1.g, kv1.h, kv1.i, kv1.j, kv1.k, kv1.p, kv1.m, kv1.n, kv1.o, kv1.q, kv1.r, kv1.s, kv1.t, kv1.u, kv1.v, kv1.w {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] m = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(d1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    @NotNull
    public final KDeclarationContainerImpl g;

    @NotNull
    public final String h;

    @Nullable
    public final Object i;

    @NotNull
    public final t2.a j;

    @NotNull
    public final Object k;

    @NotNull
    public final Object l;

    public d1(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, kotlin.reflect.jvm.internal.impl.descriptors.t tVar, Object obj) {
        this.g = kDeclarationContainerImpl;
        this.h = str2;
        this.i = obj;
        this.j = t2.a(tVar, new a1(this, str));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.k = kotlin.f.a(lazyThreadSafetyMode, new b1(this));
        this.l = kotlin.f.a(lazyThreadSafetyMode, new c1(this));
    }

    public final boolean equals(@Nullable Object obj) {
        d1 d1VarB = z2.b(obj);
        return d1VarB != null && kotlin.jvm.internal.i.a(this.g, d1VarB.g) && getName().equals(d1VarB.getName()) && kotlin.jvm.internal.i.a(this.h, d1VarB.h) && kotlin.jvm.internal.i.a(this.i, d1VarB.i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.y
    @NotNull
    public final kotlin.reflect.jvm.internal.calls.f<?> f() {
        return (kotlin.reflect.jvm.internal.calls.f) this.k.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.y
    @NotNull
    public final KDeclarationContainerImpl g() {
        return this.g;
    }

    @Override // kotlin.jvm.internal.g
    public final int getArity() {
        return kotlin.reflect.jvm.internal.calls.h.a(f());
    }

    @Override // kotlin.reflect.c
    @NotNull
    public final String getName() {
        String strB = i().getName().b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        return strB;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.y
    @Nullable
    public final kotlin.reflect.jvm.internal.calls.f<?> h() {
        return (kotlin.reflect.jvm.internal.calls.f) this.l.getValue();
    }

    public final int hashCode() {
        return this.h.hashCode() + ((getName().hashCode() + (this.g.hashCode() * 31)) * 31);
    }

    @Override // kv1.a
    @Nullable
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // kotlin.reflect.KFunction
    public final boolean isExternal() {
        return i().isExternal();
    }

    @Override // kotlin.reflect.KFunction
    public final boolean isInfix() {
        return i().isInfix();
    }

    @Override // kotlin.reflect.KFunction
    public final boolean isInline() {
        return i().isInline();
    }

    @Override // kotlin.reflect.KFunction
    public final boolean isOperator() {
        return i().isOperator();
    }

    @Override // kotlin.reflect.c
    public final boolean isSuspend() {
        return i().isSuspend();
    }

    @Override // kotlin.reflect.jvm.internal.y
    public final boolean l() {
        return this.i != CallableReference.NO_RECEIVER;
    }

    public final kotlin.reflect.jvm.internal.calls.g<Constructor<?>> m(Constructor<?> constructor, kotlin.reflect.jvm.internal.impl.descriptors.t tVar, boolean z) {
        Object obj = this.i;
        Class<?> cls = null;
        if (!z) {
            kotlin.reflect.jvm.internal.impl.descriptors.c cVar = tVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.c ? (kotlin.reflect.jvm.internal.impl.descriptors.c) tVar : null;
            if (cVar != null && !kotlin.reflect.jvm.internal.impl.descriptors.p.e(cVar.getVisibility())) {
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarV = cVar.V();
                kotlin.jvm.internal.i.e(dVarV, "getConstructedClass(...)");
                if (!iw1.i.f(dVarV) && !iw1.h.q(cVar.V())) {
                    List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE = cVar.e();
                    kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                    List<kotlin.reflect.jvm.internal.impl.descriptors.f1> list = listE;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            kotlin.reflect.jvm.internal.impl.types.e0 type = ((kotlin.reflect.jvm.internal.impl.descriptors.f1) it.next()).getType();
                            kotlin.jvm.internal.i.e(type, "getType(...)");
                            if (lw1.b.a(type)) {
                                if (l()) {
                                    return new kotlin.reflect.jvm.internal.calls.g.a(constructor, kotlin.reflect.jvm.internal.calls.l.a(obj, i()));
                                }
                                kotlin.jvm.internal.i.f(constructor, "constructor");
                                Class<?> declaringClass = constructor.getDeclaringClass();
                                kotlin.jvm.internal.i.e(declaringClass, "getDeclaringClass(...)");
                                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                kotlin.jvm.internal.i.e(genericParameterTypes, "getGenericParameterTypes(...)");
                                return new kotlin.reflect.jvm.internal.calls.g.b(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : kotlin.collections.l.e(0, genericParameterTypes.length - 1, genericParameterTypes)));
                            }
                        }
                    }
                }
            }
        }
        if (l()) {
            return new kotlin.reflect.jvm.internal.calls.g.c(constructor, kotlin.reflect.jvm.internal.calls.l.a(obj, i()));
        }
        kotlin.jvm.internal.i.f(constructor, "constructor");
        Class<?> declaringClass2 = constructor.getDeclaringClass();
        kotlin.jvm.internal.i.e(declaringClass2, "getDeclaringClass(...)");
        Class<?> declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        if (declaringClass4 != null && !Modifier.isStatic(declaringClass3.getModifiers())) {
            cls = declaringClass4;
        }
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        kotlin.jvm.internal.i.e(genericParameterTypes2, "getGenericParameterTypes(...)");
        return new kotlin.reflect.jvm.internal.calls.g.d(constructor, declaringClass2, cls, genericParameterTypes2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public final kotlin.reflect.jvm.internal.calls.g.AbstractC0091g n(Method method, boolean z) {
        kotlin.reflect.jvm.internal.impl.types.e0 type;
        if (!l()) {
            return new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.C0092g(method);
        }
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarG = i().G();
        Object objA = this.i;
        if (q0VarG == null || (type = q0VarG.getType()) == null || !iw1.i.c(type)) {
            objA = kotlin.reflect.jvm.internal.calls.l.a(objA, i());
        } else {
            Class<?>[] parameterTypes = method.getParameterTypes();
            kotlin.jvm.internal.i.e(parameterTypes, "getParameterTypes(...)");
            Class cls = (Class) kotlin.collections.o.n(parameterTypes);
            if (cls == null || !cls.isInterface()) {
                objA = kotlin.reflect.jvm.internal.calls.l.a(objA, i());
            }
        }
        return new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.c(method, z, objA);
    }

    @Override // kotlin.reflect.jvm.internal.y
    @NotNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final kotlin.reflect.jvm.internal.impl.descriptors.t i() {
        kotlin.reflect.l<Object> lVar = m[0];
        Object objInvoke = this.j.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (kotlin.reflect.jvm.internal.impl.descriptors.t) objInvoke;
    }

    @NotNull
    public final String toString() {
        kotlin.reflect.jvm.internal.impl.renderer.s sVar = w2.a;
        return w2.b(i());
    }

    @Override // kv1.l
    @Nullable
    public final Object invoke(@Nullable Object obj) {
        return call(obj);
    }

    @Override // kv1.p
    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable Object obj2) {
        return call(obj, obj2);
    }

    @Override // kv1.q
    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // kv1.r
    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    @Override // kv1.s
    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5) {
        return call(obj, obj2, obj3, obj4, obj5);
    }

    @Override // kv1.t
    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6) {
        return call(obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d1(@NotNull KDeclarationContainerImpl container, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.t descriptor) {
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        String strB = descriptor.getName().b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        this(container, strB, x2.c(descriptor).a(), descriptor, CallableReference.NO_RECEIVER);
    }

    @Override // kv1.u
    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable Object obj2, @Nullable Object obj3, @Nullable Object obj4, @Nullable Object obj5, @Nullable Object obj6, @Nullable Object obj7) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }
}
