package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKParameterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KParameterImpl.kt\nkotlin/reflect/jvm/internal/KParameterImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,113:1\n1#2:114\n37#3:115\n36#3,3:116\n37#3:119\n36#3,3:120\n*S KotlinDebug\n*F\n+ 1 KParameterImpl.kt\nkotlin/reflect/jvm/internal/KParameterImpl\n*L\n89#1:115\n89#1:116,3\n92#1:119\n92#1:120,3\n*E\n"})
public final class s1 implements KParameter {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] f;

    @NotNull
    public final y<?> a;
    public final int b;

    @NotNull
    public final KParameter.Kind c;

    @NotNull
    public final t2.a d;

    @NotNull
    public final t2.a e;

    public static final class a implements Type {

        @NotNull
        public final Type[] a;
        public final int b;

        public a(@NotNull Type[] types) {
            kotlin.jvm.internal.i.f(types, "types");
            this.a = types;
            this.b = Arrays.hashCode(types);
        }

        public final boolean equals(@Nullable Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(this.a, ((a) obj).a);
            }
            return false;
        }

        @Override // java.lang.reflect.Type
        @NotNull
        public final String getTypeName() {
            return kotlin.collections.o.t(this.a, ", ", "[", "]", null, 56);
        }

        public final int hashCode() {
            return this.b;
        }

        @NotNull
        public final String toString() {
            return getTypeName();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(s1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        f = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(s1.class, "annotations", "getAnnotations()Ljava/util/List;", 0, mVar)};
    }

    public s1(@NotNull y<?> yVar, int i, @NotNull KParameter.Kind kind, @NotNull kv1.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.k0> aVar) {
        kotlin.jvm.internal.i.f(kind, "kind");
        this.a = yVar;
        this.b = i;
        this.c = kind;
        this.d = t2.a(null, aVar);
        this.e = t2.a(null, new q1(this));
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.k0 e() {
        kotlin.reflect.l<Object> lVar = f[0];
        Object objInvoke = this.d.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (kotlin.reflect.jvm.internal.impl.descriptors.k0) objInvoke;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        if (kotlin.jvm.internal.i.a(this.a, s1Var.a)) {
            return this.b == s1Var.b;
        }
        return false;
    }

    @Override // kotlin.reflect.KParameter, kotlin.reflect.b
    @NotNull
    public final List<Annotation> getAnnotations() {
        kotlin.reflect.l<Object> lVar = f[1];
        Object objInvoke = this.e.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.KParameter
    public final int getIndex() {
        return this.b;
    }

    @Override // kotlin.reflect.KParameter
    @NotNull
    public final KParameter.Kind getKind() {
        return this.c;
    }

    @Override // kotlin.reflect.KParameter
    @Nullable
    public final String getName() {
        kotlin.reflect.jvm.internal.impl.descriptors.k0 k0VarE = e();
        kotlin.reflect.jvm.internal.impl.descriptors.f1 f1Var = k0VarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.f1 ? (kotlin.reflect.jvm.internal.impl.descriptors.f1) k0VarE : null;
        if (f1Var != null && !f1Var.d().Y()) {
            kotlin.reflect.jvm.internal.impl.name.f name = f1Var.getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            if (!name.b) {
                return name.b();
            }
        }
        return null;
    }

    @Override // kotlin.reflect.KParameter
    @NotNull
    public final kotlin.reflect.p getType() {
        kotlin.reflect.jvm.internal.impl.types.e0 type = e().getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        return new o2(type, new r1(this));
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @Override // kotlin.reflect.KParameter
    public final boolean isOptional() {
        kotlin.reflect.jvm.internal.impl.descriptors.k0 k0VarE = e();
        kotlin.reflect.jvm.internal.impl.descriptors.f1 f1Var = k0VarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.f1 ? (kotlin.reflect.jvm.internal.impl.descriptors.f1) k0VarE : null;
        if (f1Var != null) {
            return DescriptorUtilsKt.a(f1Var);
        }
        return false;
    }

    @Override // kotlin.reflect.KParameter
    public final boolean isVararg() {
        kotlin.reflect.jvm.internal.impl.descriptors.k0 k0VarE = e();
        return (k0VarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.f1) && ((kotlin.reflect.jvm.internal.impl.descriptors.f1) k0VarE).n0() != null;
    }

    @NotNull
    public final String toString() {
        String strB;
        kotlin.reflect.jvm.internal.impl.renderer.s sVar = w2.a;
        StringBuilder sb = new StringBuilder();
        int i = w2.a.a[this.c.ordinal()];
        if (i == 1) {
            sb.append("extension receiver parameter");
        } else if (i == 2) {
            sb.append("instance parameter");
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            sb.append("parameter #" + this.b + ' ' + getName());
        }
        sb.append(" of ");
        CallableMemberDescriptor callableMemberDescriptorI = this.a.i();
        if (callableMemberDescriptorI instanceof kotlin.reflect.jvm.internal.impl.descriptors.n0) {
            strB = w2.c((kotlin.reflect.jvm.internal.impl.descriptors.n0) callableMemberDescriptorI);
        } else {
            if (!(callableMemberDescriptorI instanceof kotlin.reflect.jvm.internal.impl.descriptors.t)) {
                throw new IllegalStateException(("Illegal callable: " + callableMemberDescriptorI).toString());
            }
            strB = w2.b((kotlin.reflect.jvm.internal.impl.descriptors.t) callableMemberDescriptorI);
        }
        sb.append(strB);
        return sb.toString();
    }
}
