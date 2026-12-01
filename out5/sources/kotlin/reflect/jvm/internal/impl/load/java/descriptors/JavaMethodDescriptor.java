package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.i;
import kotlin.reflect.jvm.internal.impl.descriptors.q;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.p0;
import tv1.q0;
import tv1.z;
import uw1.k;
import uw1.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class JavaMethodDescriptor extends q0 implements kotlin.reflect.jvm.internal.impl.load.java.descriptors.a {
    public static final a G = new a();
    public static final b H = new b();
    public ParameterNamesStatus E;
    public final boolean F;

    public enum ParameterNamesStatus {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);

        public final boolean isStable;
        public final boolean isSynthesized;

        private static /* synthetic */ void $$$reportNull$$$0(int i) {
            throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null");
        }

        ParameterNamesStatus(boolean z, boolean z2) {
            this.isStable = z;
            this.isSynthesized = z2;
        }

        @NotNull
        public static ParameterNamesStatus get(boolean z, boolean z2) {
            ParameterNamesStatus parameterNamesStatus;
            if (z) {
                parameterNamesStatus = z2 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
            } else {
                parameterNamesStatus = z2 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            }
            if (parameterNamesStatus == null) {
                $$$reportNull$$$0(0);
            }
            return parameterNamesStatus;
        }
    }

    public static class a implements kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<f1> {
    }

    public static class b implements kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<Boolean> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaMethodDescriptor(@NotNull i iVar, @Nullable t0 t0Var, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull u0 u0Var, boolean z) {
        super(iVar, t0Var, gVar, fVar, kind, u0Var);
        if (iVar == null) {
            Z(0);
            throw null;
        }
        if (gVar == null) {
            Z(1);
            throw null;
        }
        if (fVar == null) {
            Z(2);
            throw null;
        }
        if (kind == null) {
            Z(3);
            throw null;
        }
        if (u0Var == null) {
            Z(4);
            throw null;
        }
        this.E = null;
        this.F = z;
    }

    @NotNull
    public static JavaMethodDescriptor R0(@NotNull i iVar, @NotNull zv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull bw1.a aVar, boolean z) {
        if (iVar == null) {
            Z(5);
            throw null;
        }
        if (fVar == null) {
            Z(7);
            throw null;
        }
        if (aVar != null) {
            return new JavaMethodDescriptor(iVar, null, gVar, fVar, CallableMemberDescriptor.Kind.DECLARATION, aVar, z);
        }
        Z(8);
        throw null;
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 13 || i == 18 || i == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 21) ? 2 : 3];
        switch (i) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 13) {
            objArr[1] = "initialize";
        } else if (i == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // tv1.q0, tv1.z
    @NotNull
    public final z D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull i iVar, @Nullable t tVar, @NotNull u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g gVar) {
        if (iVar == null) {
            Z(14);
            throw null;
        }
        if (kind == null) {
            Z(15);
            throw null;
        }
        if (gVar == null) {
            Z(16);
            throw null;
        }
        t0 t0Var = (t0) tVar;
        if (fVar == null) {
            fVar = getName();
        }
        JavaMethodDescriptor javaMethodDescriptor = new JavaMethodDescriptor(iVar, t0Var, gVar, fVar, kind, u0Var, this.F);
        ParameterNamesStatus parameterNamesStatus = this.E;
        javaMethodDescriptor.S0(parameterNamesStatus.isStable, parameterNamesStatus.isSynthesized);
        return javaMethodDescriptor;
    }

    @Override // tv1.q0
    @NotNull
    public final q0 Q0(@Nullable p0 p0Var, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var, @NotNull List list, @NotNull List list2, @NotNull List list3, @Nullable e0 e0Var, @Nullable Modality modality, @NotNull q qVar, @Nullable Map map) {
        uw1.g bVar;
        if (list == null) {
            Z(9);
            throw null;
        }
        if (list2 == null) {
            Z(10);
            throw null;
        }
        if (list3 == null) {
            Z(11);
            throw null;
        }
        if (qVar == null) {
            Z(12);
            throw null;
        }
        super.Q0(p0Var, q0Var, list, list2, list3, e0Var, modality, qVar, map);
        v.a.getClass();
        for (k kVar : v.b) {
            kVar.getClass();
            kotlin.reflect.jvm.internal.impl.name.f fVar = kVar.a;
            if (fVar == null || kotlin.jvm.internal.i.a(getName(), fVar)) {
                Regex regex = kVar.b;
                if (regex != null) {
                    String strB = getName().b();
                    kotlin.jvm.internal.i.e(strB, "asString(...)");
                    if (!regex.matches(strB)) {
                        continue;
                    }
                }
                Collection<kotlin.reflect.jvm.internal.impl.name.f> collection = kVar.c;
                if (collection == null || collection.contains(getName())) {
                    for (uw1.f fVar2 : kVar.e) {
                        if (fVar2.b(this) != null) {
                            bVar = new uw1.g.b(false);
                            this.m = bVar.a;
                            return this;
                        }
                    }
                    bVar = kVar.d.invoke(this) != null ? new uw1.g.b(false) : uw1.g.c.b;
                    this.m = bVar.a;
                    return this;
                }
            }
        }
        bVar = uw1.g.a.b;
        this.m = bVar.a;
        return this;
    }

    public final void S0(boolean z, boolean z2) {
        this.E = ParameterNamesStatus.get(z, z2);
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean Y() {
        return this.E.isSynthesized;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.load.java.descriptors.a o0(@Nullable e0 e0Var, @NotNull ArrayList arrayList, @NotNull e0 e0Var2, @Nullable Pair pair) {
        ArrayList arrayListA = g.a(arrayList, e(), this);
        p0 p0VarH = e0Var == null ? null : iw1.g.h(this, e0Var, rv1.g.a.a);
        z.a aVarH0 = H0(TypeSubstitutor.b);
        aVarH0.g = arrayListA;
        aVarH0.k = e0Var2;
        aVarH0.i = p0VarH;
        aVarH0.p = true;
        aVarH0.o = true;
        JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) aVarH0.x.E0(aVarH0);
        if (pair != null) {
            javaMethodDescriptor.I0((kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a) pair.getFirst(), pair.getSecond());
        }
        if (javaMethodDescriptor != null) {
            return javaMethodDescriptor;
        }
        Z(21);
        throw null;
    }
}
