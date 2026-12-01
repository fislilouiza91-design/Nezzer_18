package kotlin.reflect.jvm.internal.impl.types;

import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.taobao.phenix.loader.file.FileLoader;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class TypeSubstitutor {
    public static final TypeSubstitutor b = e(l1.a);

    @NotNull
    public final l1 a;

    public static final class SubstitutionException extends Exception {
        public SubstitutionException(String str) {
            super(str);
        }
    }

    public enum VarianceConflictType {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VarianceConflictType.values().length];
            a = iArr;
            try {
                iArr[VarianceConflictType.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VarianceConflictType.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[VarianceConflictType.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TypeSubstitutor(@NotNull l1 l1Var) {
        if (l1Var != null) {
            this.a = l1Var;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:24:0x003b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i2 = 2;
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i2 = 2;
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    i2 = 2;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case FileLoader.LOCAL_RES /* 36 */:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i == 8) {
            objArr[1] = "getSubstitution";
        } else if (i == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i != 37) {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case FileLoader.LOCAL_RES /* 36 */:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static Variance b(@NotNull Variance variance, @NotNull Variance variance2) {
        if (variance == null) {
            a(38);
            throw null;
        }
        if (variance2 == null) {
            a(39);
            throw null;
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 != null) {
                return variance2;
            }
            a(40);
            throw null;
        }
        if (variance2 == variance3) {
            if (variance != null) {
                return variance;
            }
            a(41);
            throw null;
        }
        if (variance == variance2) {
            if (variance2 != null) {
                return variance2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    public static VarianceConflictType c(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        if (variance == variance3 && variance2 == Variance.OUT_VARIANCE) {
            return VarianceConflictType.OUT_IN_IN_POSITION;
        }
        return (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? VarianceConflictType.IN_IN_OUT_POSITION : VarianceConflictType.NO_CONFLICT;
    }

    @NotNull
    public static TypeSubstitutor d(@NotNull e0 e0Var) {
        if (e0Var == null) {
            a(6);
            throw null;
        }
        return e(g1.b.a(e0Var.F0(), e0Var.D0()));
    }

    @NotNull
    public static TypeSubstitutor e(@NotNull l1 l1Var) {
        if (l1Var != null) {
            return new TypeSubstitutor(l1Var);
        }
        a(0);
        throw null;
    }

    @NotNull
    public static TypeSubstitutor f(@NotNull l1 l1Var, @NotNull l1 l1Var2) {
        if (l1Var == null) {
            a(3);
            throw null;
        }
        if (l1Var2 == null) {
            a(4);
            throw null;
        }
        int i = t.d;
        if (l1Var.e()) {
            l1Var = l1Var2;
        } else if (!l1Var2.e()) {
            l1Var = new t(l1Var, l1Var2);
        }
        return e(l1Var);
    }

    public static String i(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (xw1.c.a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    @NotNull
    public final l1 g() {
        l1 l1Var = this.a;
        if (l1Var != null) {
            return l1Var;
        }
        a(8);
        throw null;
    }

    @NotNull
    public final e0 h(@NotNull e0 e0Var, @NotNull Variance variance) {
        if (e0Var == null) {
            a(9);
            throw null;
        }
        if (variance == null) {
            a(10);
            throw null;
        }
        if (this.a.e()) {
            return e0Var;
        }
        try {
            e0 type = k(new k1(e0Var, variance), null, 0).getType();
            if (type != null) {
                return type;
            }
            a(12);
            throw null;
        } catch (SubstitutionException e) {
            return qw1.i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e.getMessage());
        }
    }

    @Nullable
    public final e0 j(@NotNull e0 e0Var, @NotNull Variance variance) {
        if (e0Var == null) {
            a(14);
            throw null;
        }
        if (variance == null) {
            a(15);
            throw null;
        }
        i1 k1Var = new k1(g().f(e0Var, variance), variance);
        l1 l1Var = this.a;
        if (!l1Var.e()) {
            try {
                k1Var = k(k1Var, null, 0);
            } catch (SubstitutionException unused) {
                k1Var = null;
            }
        }
        if (l1Var.a() || l1Var.b()) {
            boolean zB = l1Var.b();
            if (k1Var == null) {
                k1Var = null;
            } else if (!k1Var.a()) {
                e0 type = k1Var.getType();
                kotlin.jvm.internal.i.e(type, "getType(...)");
                if (p1.c(type, tw1.b.a, null)) {
                    Variance varianceB = k1Var.b();
                    kotlin.jvm.internal.i.e(varianceB, "getProjectionKind(...)");
                    if (varianceB == Variance.OUT_VARIANCE) {
                        k1Var = new k1(tw1.c.a(type).b, varianceB);
                    } else if (zB) {
                        k1Var = new k1(tw1.c.a(type).a, varianceB);
                    } else {
                        TypeSubstitutor typeSubstitutorE = e(new tw1.d());
                        if (!typeSubstitutorE.a.e()) {
                            try {
                                k1Var = typeSubstitutorE.k(k1Var, null, 0);
                            } catch (SubstitutionException unused2) {
                                k1Var = null;
                            }
                        }
                    }
                }
            }
        }
        if (k1Var == null) {
            return null;
        }
        return k1Var.getType();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:104:0x0205  */
    /* JADX WARN: Code duplicated, block: B:107:0x021b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0223  */
    /* JADX WARN: Code duplicated, block: B:110:0x0226  */
    /* JADX WARN: Code duplicated, block: B:112:0x0229  */
    /* JADX WARN: Code duplicated, block: B:113:0x022c  */
    /* JADX WARN: Code duplicated, block: B:115:0x022f  */
    /* JADX WARN: Code duplicated, block: B:121:0x024c  */
    /* JADX WARN: Code duplicated, block: B:126:0x026f  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:140:0x02be  */
    /* JADX WARN: Code duplicated, block: B:144:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:159:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x015d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:76:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x018e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0195 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0198  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final i1 k(@NotNull i1 i1Var, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var, int i) throws SubstitutionException {
        e0 type;
        Variance varianceB;
        s1 s1VarI0;
        kotlin.reflect.jvm.internal.impl.types.a aVar;
        n0 n0Var;
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters;
        List<i1> newArguments;
        ArrayList arrayList;
        boolean z;
        e0 e0VarC;
        kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var2;
        i1 i1Var2;
        i1 i1VarK;
        int i2;
        TypeSubstitutor typeSubstitutor;
        VarianceConflictType varianceConflictTypeC;
        Object objI0;
        n nVar;
        e0 e0VarH;
        rv1.g gVarC;
        int i3;
        e0 e0VarJ = null;
        if (i1Var == null) {
            a(18);
            throw null;
        }
        l1 l1Var = this.a;
        if (i > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + i(i1Var) + "; substitution: " + i(l1Var));
        }
        if (!i1Var.a()) {
            e0 type2 = i1Var.getType();
            if (type2 instanceof q1) {
                q1 q1Var = (q1) type2;
                s1 s1VarZ0 = q1Var.z0();
                e0 e0VarZ = q1Var.Z();
                i1 i1VarK2 = k(new k1(s1VarZ0, i1Var.b()), z0Var, i + 1);
                return i1VarK2.a() ? i1VarK2 : new k1(r1.c(i1VarK2.getType().I0(), j(e0VarZ, i1Var.b())), i1VarK2.b());
            }
            if (!v.a(type2) && !(type2.I0() instanceof aw1.j)) {
                i1 i1VarD = l1Var.d(type2);
                if (i1VarD == null) {
                    i1VarD = null;
                } else if (type2.getAnnotations().S(qv1.n.a.y)) {
                    e1 e1VarF0 = i1VarD.getType().F0();
                    if (e1VarF0 instanceof kotlin.reflect.jvm.internal.impl.types.checker.k) {
                        i1 i1Var3 = ((kotlin.reflect.jvm.internal.impl.types.checker.k) e1VarF0).a;
                        Variance varianceB2 = i1Var3.b();
                        VarianceConflictType varianceConflictTypeC2 = c(i1Var.b(), varianceB2);
                        VarianceConflictType varianceConflictType = VarianceConflictType.OUT_IN_IN_POSITION;
                        if (varianceConflictTypeC2 == varianceConflictType) {
                            i1VarD = new k1(i1Var3.getType());
                        } else if (z0Var != null && c(z0Var.i(), varianceB2) == varianceConflictType) {
                            i1VarD = new k1(i1Var3.getType());
                        }
                    }
                }
                Variance varianceB3 = i1Var.b();
                if (i1VarD == null && a0.a(type2)) {
                    Object objI1 = type2.I0();
                    n nVar2 = objI1 instanceof n ? (n) objI1 : null;
                    if (!(nVar2 != null ? nVar2.w0() : false)) {
                        x xVar = (x) type2.I0();
                        n0 n0Var2 = xVar.b;
                        int i4 = i + 1;
                        i1 i1VarK3 = k(new k1(n0Var2, varianceB3), z0Var, i4);
                        n0 n0Var3 = xVar.c;
                        i1 i1VarK4 = k(new k1(n0Var3, varianceB3), z0Var, i4);
                        Variance varianceB4 = i1VarK3.b();
                        if (i1VarK3.getType() != n0Var2 || i1VarK4.getType() != n0Var3) {
                            return new k1(h0.a(n1.a(i1VarK3.getType()), n1.a(i1VarK4.getType())), varianceB4);
                        }
                    } else if (!qv1.l.E(type2)) {
                        if (i1VarD != null) {
                            varianceConflictTypeC = c(varianceB3, i1VarD.b());
                            if (!(type2.F0() instanceof jw1.b)) {
                                i3 = a.a[varianceConflictTypeC.ordinal()];
                                if (i3 != 1) {
                                    throw new SubstitutionException("Out-projection in in-position");
                                }
                                if (i3 == 2) {
                                    return new k1(type2.F0().j().o(), Variance.OUT_VARIANCE);
                                }
                            }
                            objI0 = type2.I0();
                            if (objI0 instanceof n) {
                                nVar = (n) objI0;
                            } else {
                                nVar = null;
                            }
                            if (nVar != null) {
                                nVar = null;
                            } else {
                                nVar = null;
                            }
                            if (i1VarD.a()) {
                                return i1VarD;
                            }
                            if (nVar != null) {
                                e0VarH = nVar.a0(i1VarD.getType());
                            } else {
                                e0VarH = p1.h(i1VarD.getType(), type2.G0());
                            }
                            if (!type2.getAnnotations().isEmpty()) {
                                gVarC = l1Var.c(type2.getAnnotations());
                                if (gVarC != null) {
                                    a(33);
                                    throw null;
                                }
                                if (gVarC.S(qv1.n.a.y)) {
                                    gVarC = new rv1.o(gVarC, new o1());
                                }
                                e0VarH = sw1.c.k(e0VarH, new rv1.n(kotlin.collections.o.z(new rv1.g[]{e0VarH.getAnnotations(), gVarC})));
                            }
                            if (varianceConflictTypeC == VarianceConflictType.NO_CONFLICT) {
                                varianceB3 = b(varianceB3, i1VarD.b());
                            }
                            return new k1(e0VarH, varianceB3);
                        }
                        type = i1Var.getType();
                        varianceB = i1Var.b();
                        if (!(type.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0)) {
                            s1VarI0 = type.I0();
                            if (s1VarI0 instanceof kotlin.reflect.jvm.internal.impl.types.a) {
                                aVar = (kotlin.reflect.jvm.internal.impl.types.a) s1VarI0;
                            } else {
                                aVar = null;
                            }
                            if (aVar != null) {
                                n0Var = aVar.c;
                            } else {
                                n0Var = null;
                            }
                            if (n0Var != null) {
                                if (l1Var instanceof b0) {
                                    typeSubstitutor = this;
                                } else {
                                    typeSubstitutor = this;
                                }
                                e0VarJ = typeSubstitutor.j(n0Var, Variance.INVARIANT);
                            }
                            parameters = type.F0().getParameters();
                            newArguments = type.D0();
                            arrayList = new ArrayList(parameters.size());
                            z = false;
                            for (int i5 = 0; i5 < parameters.size(); i5++) {
                                z0Var2 = parameters.get(i5);
                                i1Var2 = newArguments.get(i5);
                                i1VarK = k(i1Var2, z0Var2, i + 1);
                                i2 = a.a[c(z0Var2.i(), i1VarK.b()).ordinal()];
                                if (i2 != 1) {
                                    i1VarK = p1.j(z0Var2);
                                } else {
                                    i1VarK = p1.j(z0Var2);
                                }
                                if (i1VarK != i1Var2) {
                                    z = true;
                                }
                                arrayList.add(i1VarK);
                            }
                            if (z) {
                                newArguments = arrayList;
                            }
                            rv1.g newAnnotations = l1Var.c(type.getAnnotations());
                            kotlin.jvm.internal.i.f(newArguments, "newArguments");
                            kotlin.jvm.internal.i.f(newAnnotations, "newAnnotations");
                            e0VarC = n1.c(type, newArguments, newAnnotations, 4);
                            if (e0VarC instanceof n0) {
                                e0VarC = r0.c((n0) e0VarC, (n0) e0VarJ);
                            }
                            return new k1(e0VarC, varianceB);
                        }
                    }
                } else if (!qv1.l.E(type2) && !i0.a(type2)) {
                    if (i1VarD != null) {
                        varianceConflictTypeC = c(varianceB3, i1VarD.b());
                        if (!(type2.F0() instanceof jw1.b)) {
                            i3 = a.a[varianceConflictTypeC.ordinal()];
                            if (i3 != 1) {
                                throw new SubstitutionException("Out-projection in in-position");
                            }
                            if (i3 == 2) {
                                return new k1(type2.F0().j().o(), Variance.OUT_VARIANCE);
                            }
                        }
                        objI0 = type2.I0();
                        if (objI0 instanceof n) {
                            nVar = (n) objI0;
                        } else {
                            nVar = null;
                        }
                        if (nVar != null || !nVar.w0()) {
                            nVar = null;
                        }
                        if (i1VarD.a()) {
                            return i1VarD;
                        }
                        if (nVar != null) {
                            e0VarH = nVar.a0(i1VarD.getType());
                        } else {
                            e0VarH = p1.h(i1VarD.getType(), type2.G0());
                        }
                        if (!type2.getAnnotations().isEmpty()) {
                            gVarC = l1Var.c(type2.getAnnotations());
                            if (gVarC != null) {
                                a(33);
                                throw null;
                            }
                            if (gVarC.S(qv1.n.a.y)) {
                                gVarC = new rv1.o(gVarC, new o1());
                            }
                            e0VarH = sw1.c.k(e0VarH, new rv1.n(kotlin.collections.o.z(new rv1.g[]{e0VarH.getAnnotations(), gVarC})));
                        }
                        if (varianceConflictTypeC == VarianceConflictType.NO_CONFLICT) {
                            varianceB3 = b(varianceB3, i1VarD.b());
                        }
                        return new k1(e0VarH, varianceB3);
                    }
                    type = i1Var.getType();
                    varianceB = i1Var.b();
                    if (!(type.F0().b() instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0)) {
                        s1VarI0 = type.I0();
                        if (s1VarI0 instanceof kotlin.reflect.jvm.internal.impl.types.a) {
                            aVar = (kotlin.reflect.jvm.internal.impl.types.a) s1VarI0;
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            n0Var = aVar.c;
                        } else {
                            n0Var = null;
                        }
                        if (n0Var != null) {
                            if ((l1Var instanceof b0) || !l1Var.b()) {
                                typeSubstitutor = this;
                            } else {
                                b0 b0Var = (b0) l1Var;
                                typeSubstitutor = new TypeSubstitutor(new b0(b0Var.b, b0Var.c, false));
                            }
                            e0VarJ = typeSubstitutor.j(n0Var, Variance.INVARIANT);
                        }
                        parameters = type.F0().getParameters();
                        newArguments = type.D0();
                        arrayList = new ArrayList(parameters.size());
                        z = false;
                        while (i5 < parameters.size()) {
                            z0Var2 = parameters.get(i5);
                            i1Var2 = newArguments.get(i5);
                            i1VarK = k(i1Var2, z0Var2, i + 1);
                            i2 = a.a[c(z0Var2.i(), i1VarK.b()).ordinal()];
                            if (i2 != 1 || i2 == 2) {
                                i1VarK = p1.j(z0Var2);
                            } else if (i2 == 3) {
                                Variance varianceI = z0Var2.i();
                                Variance variance = Variance.INVARIANT;
                                if (varianceI != variance && !i1VarK.a()) {
                                    i1VarK = new k1(i1VarK.getType(), variance);
                                }
                            }
                            if (i1VarK != i1Var2) {
                                z = true;
                            }
                            arrayList.add(i1VarK);
                        }
                        if (z) {
                            newArguments = arrayList;
                        }
                        rv1.g newAnnotations2 = l1Var.c(type.getAnnotations());
                        kotlin.jvm.internal.i.f(newArguments, "newArguments");
                        kotlin.jvm.internal.i.f(newAnnotations2, "newAnnotations");
                        e0VarC = n1.c(type, newArguments, newAnnotations2, 4);
                        if ((e0VarC instanceof n0) && (e0VarJ instanceof n0)) {
                            e0VarC = r0.c((n0) e0VarC, (n0) e0VarJ);
                        }
                        return new k1(e0VarC, varianceB);
                    }
                }
            }
        }
        return i1Var;
    }
}
