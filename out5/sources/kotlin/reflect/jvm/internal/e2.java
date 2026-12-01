package kotlin.reflect.jvm.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.reflect.full.IllegalPropertyDelegateAccessException;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKPropertyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPropertyImpl.kt\nkotlin/reflect/jvm/internal/KPropertyImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
public abstract class e2<V> extends y<V> implements kotlin.reflect.l<V> {

    @NotNull
    public static final Object m = new Object();

    @NotNull
    public final KDeclarationContainerImpl g;

    @NotNull
    public final String h;

    @NotNull
    public final String i;

    @Nullable
    public final Object j;

    @NotNull
    public final Object k;

    @NotNull
    public final t2.a<kotlin.reflect.jvm.internal.impl.descriptors.n0> l;

    public static abstract class a<PropertyType, ReturnType> extends y<ReturnType> implements KFunction<ReturnType> {
        @Override // kotlin.reflect.jvm.internal.y
        @NotNull
        public final KDeclarationContainerImpl g() {
            return n().g;
        }

        @Override // kotlin.reflect.jvm.internal.y
        @Nullable
        public final kotlin.reflect.jvm.internal.calls.f<?> h() {
            return null;
        }

        @Override // kotlin.reflect.KFunction
        public final boolean isExternal() {
            return m().isExternal();
        }

        @Override // kotlin.reflect.KFunction
        public final boolean isInfix() {
            return m().isInfix();
        }

        @Override // kotlin.reflect.KFunction
        public final boolean isInline() {
            return m().isInline();
        }

        @Override // kotlin.reflect.KFunction
        public final boolean isOperator() {
            return m().isOperator();
        }

        @Override // kotlin.reflect.c
        public final boolean isSuspend() {
            return m().isSuspend();
        }

        @Override // kotlin.reflect.jvm.internal.y
        public final boolean l() {
            return n().l();
        }

        @NotNull
        public abstract kotlin.reflect.jvm.internal.impl.descriptors.m0 m();

        @NotNull
        public abstract e2<PropertyType> n();
    }

    public static abstract class b<V> extends a<V, V> implements kotlin.reflect.l.a<V> {
        public static final /* synthetic */ kotlin.reflect.l<Object>[] i = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(b.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

        @NotNull
        public final t2.a g = t2.a(null, new f2(this));

        @NotNull
        public final Object h = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new g2(this));

        public final boolean equals(@Nullable Object obj) {
            return (obj instanceof b) && kotlin.jvm.internal.i.a(n(), ((b) obj).n());
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
        @Override // kotlin.reflect.jvm.internal.y
        @NotNull
        public final kotlin.reflect.jvm.internal.calls.f<?> f() {
            return (kotlin.reflect.jvm.internal.calls.f) this.h.getValue();
        }

        @Override // kotlin.reflect.c
        @NotNull
        public final String getName() {
            return aa0.z0.b(new StringBuilder("<get-"), n().h, '>');
        }

        public final int hashCode() {
            return n().hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.y
        public final CallableMemberDescriptor i() {
            kotlin.reflect.l<Object> lVar = i[0];
            Object objInvoke = this.g.invoke();
            kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
            return (kotlin.reflect.jvm.internal.impl.descriptors.o0) objInvoke;
        }

        @Override // kotlin.reflect.jvm.internal.e2.a
        public final kotlin.reflect.jvm.internal.impl.descriptors.m0 m() {
            kotlin.reflect.l<Object> lVar = i[0];
            Object objInvoke = this.g.invoke();
            kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
            return (kotlin.reflect.jvm.internal.impl.descriptors.o0) objInvoke;
        }

        @NotNull
        public final String toString() {
            return "getter of " + n();
        }
    }

    public static abstract class c<V> extends a<V, kotlin.l> implements kotlin.reflect.h.a<V> {
        public static final /* synthetic */ kotlin.reflect.l<Object>[] i = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(c.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

        @NotNull
        public final t2.a g = t2.a(null, new h2(this, 0));

        @NotNull
        public final Object h = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new i2(this));

        public final boolean equals(@Nullable Object obj) {
            return (obj instanceof c) && kotlin.jvm.internal.i.a(n(), ((c) obj).n());
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
        @Override // kotlin.reflect.jvm.internal.y
        @NotNull
        public final kotlin.reflect.jvm.internal.calls.f<?> f() {
            return (kotlin.reflect.jvm.internal.calls.f) this.h.getValue();
        }

        @Override // kotlin.reflect.c
        @NotNull
        public final String getName() {
            return aa0.z0.b(new StringBuilder("<set-"), n().h, '>');
        }

        public final int hashCode() {
            return n().hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.y
        public final CallableMemberDescriptor i() {
            kotlin.reflect.l<Object> lVar = i[0];
            Object objInvoke = this.g.invoke();
            kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
            return (kotlin.reflect.jvm.internal.impl.descriptors.p0) objInvoke;
        }

        @Override // kotlin.reflect.jvm.internal.e2.a
        public final kotlin.reflect.jvm.internal.impl.descriptors.m0 m() {
            kotlin.reflect.l<Object> lVar = i[0];
            Object objInvoke = this.g.invoke();
            kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
            return (kotlin.reflect.jvm.internal.impl.descriptors.p0) objInvoke;
        }

        @NotNull
        public final String toString() {
            return "setter of " + n();
        }
    }

    public e2(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, tv1.m0 m0Var, Object obj) {
        this.g = kDeclarationContainerImpl;
        this.h = str;
        this.i = str2;
        this.j = obj;
        this.k = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new c2(this));
        this.l = t2.a(m0Var, new d2(this));
    }

    public final boolean equals(@Nullable Object obj) {
        e2<?> e2VarC = z2.c(obj);
        return e2VarC != null && kotlin.jvm.internal.i.a(this.g, e2VarC.g) && kotlin.jvm.internal.i.a(this.h, e2VarC.h) && kotlin.jvm.internal.i.a(this.i, e2VarC.i) && kotlin.jvm.internal.i.a(this.j, e2VarC.j);
    }

    @Override // kotlin.reflect.jvm.internal.y
    @NotNull
    public final kotlin.reflect.jvm.internal.calls.f<?> f() {
        return p().f();
    }

    @Override // kotlin.reflect.jvm.internal.y
    @NotNull
    public final KDeclarationContainerImpl g() {
        return this.g;
    }

    @Override // kotlin.reflect.c
    @NotNull
    public final String getName() {
        return this.h;
    }

    @Override // kotlin.reflect.jvm.internal.y
    @Nullable
    public final kotlin.reflect.jvm.internal.calls.f<?> h() {
        p().getClass();
        return null;
    }

    public final int hashCode() {
        return this.i.hashCode() + androidx.credentials.d1.a(this.g.hashCode() * 31, 31, this.h);
    }

    @Override // kotlin.reflect.l
    public final boolean isConst() {
        return i().isConst();
    }

    @Override // kotlin.reflect.l
    public final boolean isLateinit() {
        return i().r0();
    }

    @Override // kotlin.reflect.c
    public final boolean isSuspend() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.y
    public final boolean l() {
        return this.j != CallableReference.NO_RECEIVER;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.e] */
    @Nullable
    public final Member m() {
        if (!i().x()) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.name.b bVar = x2.a;
        n nVarB = x2.b(i());
        if (nVarB instanceof n.c) {
            n.c cVar = (n.c) nVarB;
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = cVar.c;
            if (jvmPropertySignature.hasDelegateMethod()) {
                JvmProtoBuf.JvmMethodSignature delegateMethod = jvmPropertySignature.getDelegateMethod();
                if (!delegateMethod.hasName() || !delegateMethod.hasDesc()) {
                    return null;
                }
                int name = delegateMethod.getName();
                gw1.d dVar = cVar.d;
                return this.g.findMethodBySignature(dVar.getString(name), dVar.getString(delegateMethod.getDesc()));
            }
        }
        return (Field) this.k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object n(@Nullable Member member, @Nullable Object obj, @Nullable Object obj2) throws IllegalPropertyDelegateAccessException {
        try {
            Object obj3 = m;
            if ((obj == obj3 || obj2 == obj3) && i().J() == null) {
                throw new RuntimeException("'" + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objA = l() ? kotlin.reflect.jvm.internal.calls.l.a(this.j, i()) : obj;
            if (objA == obj3) {
                objA = null;
            }
            if (!l()) {
                obj = obj2;
            }
            if (obj == obj3) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(kotlin.reflect.jvm.a.a(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objA);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, new Object[0]);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objA == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    kotlin.jvm.internal.i.e(cls, "get(...)");
                    objA = z2.e(cls);
                }
                return method.invoke(null, objA);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                kotlin.jvm.internal.i.e(cls2, "get(...)");
                obj = z2.e(cls2);
            }
            return method2.invoke(null, objA, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalPropertyDelegateAccessException(e);
        }
    }

    @Override // kotlin.reflect.jvm.internal.y
    @NotNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final kotlin.reflect.jvm.internal.impl.descriptors.n0 i() {
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0VarInvoke = this.l.invoke();
        kotlin.jvm.internal.i.e(n0VarInvoke, "invoke(...)");
        return n0VarInvoke;
    }

    @NotNull
    public abstract b<V> p();

    @NotNull
    public final String toString() {
        kotlin.reflect.jvm.internal.impl.renderer.s sVar = w2.a;
        return w2.c(i());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e2(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, @Nullable Object obj) {
        this(container, name, signature, null, obj);
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e2(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl, @NotNull tv1.m0 descriptor) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        String strB = descriptor.getName().b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        this(kDeclarationContainerImpl, strB, x2.b(descriptor).a(), descriptor, CallableReference.NO_RECEIVER);
    }
}
