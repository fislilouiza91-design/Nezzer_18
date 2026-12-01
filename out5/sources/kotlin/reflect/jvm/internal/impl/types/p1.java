package kotlin.reflect.jvm.internal.impl.types;

import com.taobao.metrickit.event.EventCenter;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.taobao.phenix.loader.file.FileLoader;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p1 {
    public static final qw1.g a = qw1.i.c(ErrorTypeKind.DONT_CARE, new String[0]);
    public static final qw1.g b = qw1.i.c(ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    @NotNull
    public static final a c = new a("NO_EXPECTED_TYPE");
    public static final a d = new a("UNIT_EXPECTED_TYPE");

    public static class a extends q {
        public final String b;

        public a(String str) {
            this.b = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        public static /* synthetic */ void R0(int i) {
            String str = (i == 1 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i == 1 || i == 4) ? 2 : 3];
            if (i == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i == 2) {
                objArr[0] = "delegate";
            } else if (i == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i == 1) {
                objArr[1] = "toString";
            } else if (i != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i != 1) {
                if (i == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i == 3) {
                    objArr[2] = "refine";
                } else if (i != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i != 1 && i != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.q, kotlin.reflect.jvm.internal.impl.types.e0
        @NotNull
        public final e0 H0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
            if (fVar != null) {
                return this;
            }
            R0(3);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.n0, kotlin.reflect.jvm.internal.impl.types.s1
        @NotNull
        public final /* bridge */ /* synthetic */ s1 J0(boolean z) {
            J0(z);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.q, kotlin.reflect.jvm.internal.impl.types.s1
        @NotNull
        /* JADX INFO: renamed from: K0 */
        public final s1 H0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
            if (fVar != null) {
                return this;
            }
            R0(3);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.n0, kotlin.reflect.jvm.internal.impl.types.s1
        @NotNull
        public final /* bridge */ /* synthetic */ s1 L0(@NotNull c1 c1Var) {
            L0(c1Var);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.n0
        @NotNull
        /* JADX INFO: renamed from: M0 */
        public final n0 J0(boolean z) {
            throw new IllegalStateException(this.b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.n0
        @NotNull
        /* JADX INFO: renamed from: N0 */
        public final n0 L0(@NotNull c1 c1Var) {
            if (c1Var != null) {
                throw new IllegalStateException(this.b);
            }
            R0(0);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.q
        @NotNull
        public final n0 O0() {
            throw new IllegalStateException(this.b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.q
        @NotNull
        /* JADX INFO: renamed from: P0 */
        public final n0 H0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
            if (fVar != null) {
                return this;
            }
            R0(3);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.q
        @NotNull
        public final q Q0(@NotNull n0 n0Var) {
            throw new IllegalStateException(this.b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.n0
        @NotNull
        public final String toString() {
            String str = this.b;
            if (str != null) {
                return str;
            }
            R0(1);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                case 58:
                case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                case 58:
                case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
            case 58:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = MtopConnection.KEY_RESULT;
                break;
            case 31:
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case FileLoader.LOCAL_RES /* 36 */:
                objArr[0] = "a";
                break;
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
                objArr[0] = "isSpecialType";
                break;
            case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
            case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                objArr[0] = "parameterDescriptor";
                break;
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i == 11 || i == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i != 53) {
            if (i != 6 && i != 7) {
                switch (i) {
                    case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                    case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                    case 58:
                    case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
            case 58:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case FileLoader.LOCAL_FILE /* 33 */:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case FileLoader.LOCAL_RES /* 36 */:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
                objArr[2] = "contains";
                break;
            case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
            case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                objArr[2] = "makeStarProjection";
                break;
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                case 58:
                case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(@NotNull e0 e0Var) {
        if (e0Var == null) {
            a(28);
            throw null;
        }
        if (e0Var.G0()) {
            return true;
        }
        return a0.a(e0Var) && b(((x) e0Var.I0()).c);
    }

    public static boolean c(@Nullable e0 e0Var, @NotNull kv1.l<s1, Boolean> lVar, xw1.g<e0> gVar) {
        if (e0Var == null) {
            return false;
        }
        s1 s1VarI0 = e0Var.I0();
        if (m(e0Var)) {
            return lVar.invoke(s1VarI0).booleanValue();
        }
        if (gVar != null && gVar.contains(e0Var)) {
            return false;
        }
        if (lVar.invoke(s1VarI0).booleanValue()) {
            return true;
        }
        if (gVar == null) {
            gVar = new xw1.g<>();
        }
        gVar.add(e0Var);
        x xVar = s1VarI0 instanceof x ? (x) s1VarI0 : null;
        if (xVar != null && (c(xVar.b, lVar, gVar) || c(xVar.c, lVar, gVar))) {
            return true;
        }
        if ((s1VarI0 instanceof p) && c(((p) s1VarI0).b, lVar, gVar)) {
            return true;
        }
        e1 e1VarF0 = e0Var.F0();
        if (e1VarF0 instanceof d0) {
            Iterator<e0> it = ((d0) e1VarF0).b.iterator();
            while (it.hasNext()) {
                if (c(it.next(), lVar, gVar)) {
                    return true;
                }
            }
            return false;
        }
        for (i1 i1Var : e0Var.D0()) {
            if (!i1Var.a()) {
                if (c(i1Var.getType(), lVar, gVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public static List<i1> d(@NotNull List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<kotlin.reflect.jvm.internal.impl.descriptors.z0> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new k1(it.next().n()));
        }
        List<i1> listI0 = kotlin.collections.y.i0(arrayList);
        if (listI0 != null) {
            return listI0;
        }
        a(17);
        throw null;
    }

    public static boolean e(@NotNull e0 e0Var) {
        if (e0Var == null) {
            a(27);
            throw null;
        }
        if (e0Var.G0()) {
            return true;
        }
        if (a0.a(e0Var) && e(((x) e0Var.I0()).c)) {
            return true;
        }
        if (e0Var.I0() instanceof p) {
            return false;
        }
        if (!f(e0Var)) {
            if (e0Var instanceof e) {
                throw null;
            }
            e1 e1VarF0 = e0Var.F0();
            if (!(e1VarF0 instanceof d0)) {
                return false;
            }
            Iterator<e0> it = ((d0) e1VarF0).b.iterator();
            while (it.hasNext()) {
                if (e(it.next())) {
                    return true;
                }
            }
            return false;
        }
        if (e0Var == null) {
            a(29);
            throw null;
        }
        if (!(e0Var.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.d)) {
            TypeSubstitutor typeSubstitutorD = TypeSubstitutor.d(e0Var);
            Collection<e0> supertypes = e0Var.F0().getSupertypes();
            ArrayList arrayList = new ArrayList(supertypes.size());
            for (e0 e0Var2 : supertypes) {
                if (e0Var2 == null) {
                    a(21);
                    throw null;
                }
                e0 e0VarJ = typeSubstitutorD.j(e0Var2, Variance.INVARIANT);
                e0 e0VarH = e0VarJ != null ? h(e0VarJ, e0Var.G0()) : null;
                if (e0VarH != null) {
                    arrayList.add(e0VarH);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (e((e0) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean f(@NotNull e0 e0Var) {
        if (e0Var != null) {
            return (e0Var.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0 ? (kotlin.reflect.jvm.internal.impl.descriptors.z0) e0Var.F0().b() : null) != null || (e0Var.F0() instanceof kotlin.reflect.jvm.internal.impl.types.checker.n);
        }
        a(60);
        throw null;
    }

    @NotNull
    public static s1 g(@NotNull e0 e0Var, boolean z) {
        if (e0Var == null) {
            a(3);
            throw null;
        }
        s1 s1VarJ0 = e0Var.I0().J0(z);
        if (s1VarJ0 != null) {
            return s1VarJ0;
        }
        a(4);
        throw null;
    }

    @NotNull
    public static e0 h(@NotNull e0 e0Var, boolean z) {
        if (e0Var != null) {
            return z ? g(e0Var, true) : e0Var;
        }
        a(8);
        throw null;
    }

    @NotNull
    public static n0 i(@NotNull n0 n0Var, boolean z) {
        if (n0Var == null) {
            a(5);
            throw null;
        }
        if (!z) {
            return n0Var;
        }
        n0 n0VarJ0 = n0Var.J0(true);
        if (n0VarJ0 != null) {
            return n0VarJ0;
        }
        a(6);
        throw null;
    }

    @NotNull
    public static u0 j(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var) {
        if (z0Var != null) {
            return new u0(z0Var);
        }
        a(45);
        throw null;
    }

    @NotNull
    public static j1 k(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var, aw1.a aVar) {
        if (z0Var != null) {
            return aVar.a == TypeUsage.SUPERTYPE ? new k1(w0.b(z0Var)) : new u0(z0Var);
        }
        a(46);
        throw null;
    }

    @NotNull
    public static n0 l(@NotNull e1 e1Var, @NotNull nw1.j jVar, @NotNull kv1.l<kotlin.reflect.jvm.internal.impl.types.checker.f, n0> lVar) {
        if (e1Var == null) {
            a(12);
            throw null;
        }
        if (jVar == null) {
            a(13);
            throw null;
        }
        List<i1> listD = d(e1Var.getParameters());
        c1.b.getClass();
        return h0.f(c1.c, e1Var, listD, false, jVar, lVar);
    }

    public static boolean m(@NotNull e0 e0Var) {
        if (e0Var != null) {
            return e0Var == c || e0Var == d;
        }
        a(0);
        throw null;
    }
}
