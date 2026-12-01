package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j extends p implements kotlin.reflect.jvm.internal.impl.descriptors.z0 {
    public final Variance e;
    public final boolean f;
    public final int g;
    public final kotlin.reflect.jvm.internal.impl.storage.i<e1> h;
    public final kotlin.reflect.jvm.internal.impl.storage.i<kotlin.reflect.jvm.internal.impl.types.n0> i;
    public final kotlin.reflect.jvm.internal.impl.storage.n j;

    public class a extends kotlin.reflect.jvm.internal.impl.types.h {
        public final kotlin.reflect.jvm.internal.impl.descriptors.x0.a c;
        public final /* synthetic */ j d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull j jVar, kotlin.reflect.jvm.internal.impl.storage.n nVar, kotlin.reflect.jvm.internal.impl.descriptors.x0.a aVar) {
            super(nVar);
            if (nVar == null) {
                m(0);
                throw null;
            }
            this.d = jVar;
            this.c = aVar;
        }

        public static /* synthetic */ void m(int i) {
            String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? 2 : 3];
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i == 2) {
                objArr[1] = "getParameters";
            } else if (i == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.f b() {
            j jVar = this.d;
            if (jVar != null) {
                return jVar;
            }
            m(3);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        public final boolean c() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.m
        public final boolean d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar) {
            if (!(fVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0)) {
                return false;
            }
            j a = this.d;
            kotlin.jvm.internal.i.f(a, "a");
            return kotlin.reflect.jvm.internal.impl.resolve.a.a.b(a, (kotlin.reflect.jvm.internal.impl.descriptors.z0) fVar, true, iw1.d.a);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final Collection<kotlin.reflect.jvm.internal.impl.types.e0> e() {
            List<kotlin.reflect.jvm.internal.impl.types.e0> listE0 = this.d.E0();
            if (listE0 != null) {
                return listE0;
            }
            m(1);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @Nullable
        public final kotlin.reflect.jvm.internal.impl.types.e0 f() {
            return qw1.i.c(ErrorTypeKind.CYCLIC_UPPER_BOUNDS, new String[0]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> getParameters() {
            List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = Collections.EMPTY_LIST;
            if (list != null) {
                return list;
            }
            m(2);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.x0 h() {
            kotlin.reflect.jvm.internal.impl.descriptors.x0.a aVar = this.c;
            if (aVar != null) {
                return aVar;
            }
            m(5);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.e1
        @NotNull
        public final qv1.l j() {
            qv1.l lVarE = DescriptorUtilsKt.e(this.d);
            if (lVarE != null) {
                return lVarE;
            }
            m(4);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.types.e0> k(@NotNull List<kotlin.reflect.jvm.internal.impl.types.e0> list) {
            if (list == null) {
                m(7);
                throw null;
            }
            List<kotlin.reflect.jvm.internal.impl.types.e0> listZ0 = this.d.z0(list);
            if (listZ0 != null) {
                return listZ0;
            }
            m(8);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.h
        public final void l(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
            if (e0Var != null) {
                this.d.D0(e0Var);
            } else {
                m(6);
                throw null;
            }
        }

        public final String toString() {
            return this.d.getName().a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(@NotNull kotlin.reflect.jvm.internal.impl.storage.n nVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Variance variance, boolean z, int i, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.x0.a aVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.u0.a aVar2 = kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
        if (nVar == null) {
            Z(0);
            throw null;
        }
        if (iVar == null) {
            Z(1);
            throw null;
        }
        if (gVar == null) {
            Z(2);
            throw null;
        }
        if (fVar == null) {
            Z(3);
            throw null;
        }
        if (variance == null) {
            Z(4);
            throw null;
        }
        if (aVar == null) {
            Z(6);
            throw null;
        }
        super(iVar, gVar, fVar, aVar2);
        this.e = variance;
        this.f = z;
        this.g = i;
        this.h = nVar.b(new g(this, nVar, aVar));
        this.i = nVar.b(new i(this, fVar));
        this.j = nVar;
    }

    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i2 = 2;
                break;
            case 12:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public abstract void D0(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var);

    @NotNull
    public abstract List<kotlin.reflect.jvm.internal.impl.types.e0> E0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.n H() {
        kotlin.reflect.jvm.internal.impl.storage.n nVar = this.j;
        if (nVar != null) {
            return nVar;
        }
        Z(14);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public final boolean L() {
        return false;
    }

    @Override // tv1.p, tv1.o, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.f z0() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0, kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final e1 g() {
        e1 e1VarInvoke = this.h.invoke();
        if (e1VarInvoke != null) {
            return e1VarInvoke;
        }
        Z(9);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public final int getIndex() {
        return this.g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.types.e0> getUpperBounds() {
        List<kotlin.reflect.jvm.internal.impl.types.e0> supertypes = ((a) g()).getSupertypes();
        if (supertypes != null) {
            return supertypes;
        }
        Z(8);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    @NotNull
    public final Variance i() {
        Variance variance = this.e;
        if (variance != null) {
            return variance;
        }
        Z(7);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 n() {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarInvoke = this.i.invoke();
        if (n0VarInvoke != null) {
            return n0VarInvoke;
        }
        Z(10);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public final boolean t() {
        return this.f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.j(this, d);
    }

    @NotNull
    public List<kotlin.reflect.jvm.internal.impl.types.e0> z0(@NotNull List<kotlin.reflect.jvm.internal.impl.types.e0> list) {
        if (list == null) {
            Z(12);
            throw null;
        }
        if (list != null) {
            return list;
        }
        Z(13);
        throw null;
    }

    @Override // tv1.p, tv1.o, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.i z0() {
        return this;
    }

    @Override // tv1.p, tv1.o, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.z0 z0() {
        return this;
    }

    @Override // tv1.p
    @NotNull
    /* JADX INFO: renamed from: w0 */
    public final kotlin.reflect.jvm.internal.impl.descriptors.l z0() {
        return this;
    }
}
