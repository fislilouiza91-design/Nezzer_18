package kotlin.reflect.jvm.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKTypeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1#2:137\n1573#3:138\n1604#3,4:139\n*S KotlinDebug\n*F\n+ 1 KTypeImpl.kt\nkotlin/reflect/jvm/internal/KTypeImpl\n*L\n81#1:138\n81#1:139,4\n*E\n"})
public final class o2 implements kotlin.jvm.internal.j {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.e0 a;

    @Nullable
    public final t2.a<Type> b;

    @NotNull
    public final t2.a c;

    @NotNull
    public final t2.a d;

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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(o2.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        e = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(o2.class, "arguments", "getArguments()Ljava/util/List;", 0, mVar)};
    }

    public o2(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 type, @Nullable kv1.a<? extends Type> aVar) {
        kotlin.jvm.internal.i.f(type, "type");
        this.a = type;
        t2.a<Type> aVar2 = aVar instanceof t2.a ? (t2.a) aVar : null;
        this.b = aVar2 == null ? aVar != null ? t2.a(null, aVar) : null : aVar2;
        this.c = t2.a(null, new k2(this));
        this.d = t2.a(null, new l2(this, aVar));
    }

    @Override // kotlin.reflect.p
    @Nullable
    public final kotlin.reflect.f a() {
        kotlin.reflect.l<Object> lVar = e[0];
        return (kotlin.reflect.f) this.c.invoke();
    }

    @Override // kotlin.reflect.p
    @NotNull
    public final List<kotlin.reflect.r> b() {
        kotlin.reflect.l<Object> lVar = e[1];
        Object objInvoke = this.d.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.p
    public final boolean c() {
        return this.a.G0();
    }

    @Override // kotlin.jvm.internal.j
    @Nullable
    public final Type d() {
        t2.a<Type> aVar = this.b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public final kotlin.reflect.f e(kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
        kotlin.reflect.jvm.internal.impl.types.e0 type;
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            Class<?> clsK = z2.k((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB);
            if (clsK != null) {
                if (!clsK.isArray()) {
                    if (kotlin.reflect.jvm.internal.impl.types.p1.e(e0Var)) {
                        return new KClassImpl(clsK);
                    }
                    Class<? extends Object> cls = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b.get(clsK);
                    if (cls != null) {
                        clsK = cls;
                    }
                    return new KClassImpl(clsK);
                }
                kotlin.reflect.jvm.internal.impl.types.i1 i1Var = (kotlin.reflect.jvm.internal.impl.types.i1) kotlin.collections.y.b0(e0Var.D0());
                if (i1Var == null || (type = i1Var.getType()) == null) {
                    return new KClassImpl(clsK);
                }
                kotlin.reflect.f fVarE = e(type);
                if (fVarE != null) {
                    return new KClassImpl(Array.newInstance((Class<?>) jv1.a.b(kotlin.reflect.jvm.b.a(fVarE)), 0).getClass());
                }
                throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
            }
        } else {
            if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0) {
                return new q2(null, (kotlin.reflect.jvm.internal.impl.descriptors.z0) fVarB);
            }
            if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.y0) {
                throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
            }
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        return kotlin.jvm.internal.i.a(this.a, o2Var.a) && kotlin.jvm.internal.i.a(a(), o2Var.a()) && b().equals(o2Var.b());
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        kotlin.reflect.f fVarA = a();
        return b().hashCode() + ((iHashCode + (fVarA != null ? fVarA.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        kotlin.reflect.jvm.internal.impl.renderer.s sVar = w2.a;
        return w2.d(this.a);
    }
}
