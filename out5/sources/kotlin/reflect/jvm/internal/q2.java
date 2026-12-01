package kotlin.reflect.jvm.internal;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKTypeParameterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypeParameterImpl.kt\nkotlin/reflect/jvm/internal/KTypeParameterImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1563#2:92\n1634#2,3:93\n*S KotlinDebug\n*F\n+ 1 KTypeParameterImpl.kt\nkotlin/reflect/jvm/internal/KTypeParameterImpl\n*L\n38#1:92\n38#1:93,3\n*E\n"})
public final class q2 implements kotlin.reflect.q, u0 {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] d = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(q2.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.z0 a;

    @NotNull
    public final t2.a b;

    @NotNull
    public final r2 c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public q2(@Nullable r2 r2Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0 descriptor) {
        Class<?> cls;
        KClassImpl kClassImplA;
        Object objV;
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        this.a = descriptor;
        this.b = t2.a(null, new p2(this));
        if (r2Var == null) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = descriptor.d();
            kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
            if (iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                objV = a((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD);
            } else {
                if (!(iVarD instanceof CallableMemberDescriptor)) {
                    throw new KotlinReflectionInternalError("Unknown type parameter container: " + iVarD);
                }
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = ((CallableMemberDescriptor) iVarD).d();
                kotlin.jvm.internal.i.e(iVarD2, "getContainingDeclaration(...)");
                if (iVarD2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                    kClassImplA = a((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD2);
                } else {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q qVar = iVarD instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q ? (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q) iVarD : null;
                    if (qVar == null) {
                        throw new KotlinReflectionInternalError("Non-class callable descriptor must be deserialized: " + iVarD);
                    }
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p pVarE = qVar.E();
                    kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar2 = pVarE instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.q ? (kotlin.reflect.jvm.internal.impl.load.kotlin.q) pVarE : null;
                    kotlin.reflect.jvm.internal.impl.load.kotlin.v vVar = qVar2 != null ? qVar2.d : null;
                    vv1.f fVar = vVar instanceof vv1.f ? (vv1.f) vVar : null;
                    if (fVar == null || (cls = fVar.a) == null) {
                        throw new KotlinReflectionInternalError("Container of deserialized member is not resolved: " + qVar);
                    }
                    kotlin.reflect.d dVarE = jv1.a.e(cls);
                    kotlin.jvm.internal.i.d(dVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    kClassImplA = (KClassImpl) dVarE;
                }
                objV = iVarD.v(new i(kClassImplA), kotlin.l.a);
            }
            r2Var = (r2) objV;
        }
        this.c = r2Var;
    }

    public static KClassImpl a(kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        Class<?> clsK = z2.k(dVar);
        KClassImpl kClassImpl = (KClassImpl) (clsK != null ? jv1.a.e(clsK) : null);
        if (kClassImpl != null) {
            return kClassImpl;
        }
        throw new KotlinReflectionInternalError("Type parameter container is not resolved: " + dVar.d());
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) obj;
        return kotlin.jvm.internal.i.a(this.c, q2Var.c) && getName().equals(q2Var.getName());
    }

    @Override // kotlin.reflect.jvm.internal.u0
    public final kotlin.reflect.jvm.internal.impl.descriptors.f getDescriptor() {
        return this.a;
    }

    @Override // kotlin.reflect.q
    @NotNull
    public final String getName() {
        String strB = this.a.getName().b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        return strB;
    }

    @Override // kotlin.reflect.q
    @NotNull
    public final List<kotlin.reflect.p> getUpperBounds() {
        kotlin.reflect.l<Object> lVar = d[0];
        Object objInvoke = this.b.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        return getName().hashCode() + (this.c.hashCode() * 31);
    }

    @Override // kotlin.reflect.q
    @NotNull
    public final KVariance i() {
        int i = a.a[this.a.i().ordinal()];
        if (i == 1) {
            return KVariance.INVARIANT;
        }
        if (i == 2) {
            return KVariance.IN;
        }
        if (i == 3) {
            return KVariance.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = kotlin.jvm.internal.q.a[i().ordinal()];
        if (i == 1) {
            kotlin.l lVar = kotlin.l.a;
        } else if (i == 2) {
            sb.append("in ");
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            sb.append("out ");
        }
        sb.append(getName());
        return sb.toString();
    }
}
