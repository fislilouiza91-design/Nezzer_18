package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class q0 extends z implements kotlin.reflect.jvm.internal.impl.descriptors.t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.t0 t0Var, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var) {
        super(kind, iVar, t0Var, u0Var, fVar, gVar);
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
        if (u0Var != null) {
        } else {
            Z(4);
            throw null;
        }
    }

    @NotNull
    public static q0 N0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var) {
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        if (dVar == null) {
            Z(5);
            throw null;
        }
        if (fVar == null) {
            Z(7);
            throw null;
        }
        if (kind == null) {
            Z(8);
            throw null;
        }
        if (u0Var != null) {
            return new q0(dVar, null, c0153a, fVar, kind, u0Var);
        }
        Z(9);
        throw null;
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? 2 : 3];
        switch (i) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 13 || i == 18 || i == 23) {
            objArr[1] = "initialize";
        } else if (i == 24) {
            objArr[1] = "getOriginal";
        } else if (i == 29) {
            objArr[1] = "copy";
        } else if (i != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 23 && i != 24 && i != 29 && i != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // tv1.z
    @NotNull
    public z D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g gVar) {
        if (iVar == null) {
            Z(25);
            throw null;
        }
        if (kind == null) {
            Z(26);
            throw null;
        }
        if (gVar == null) {
            Z(27);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.t0 t0Var = (kotlin.reflect.jvm.internal.impl.descriptors.t0) tVar;
        if (fVar == null) {
            fVar = getName();
        }
        return new q0(iVar, t0Var, gVar, fVar, kind, u0Var);
    }

    @Override // tv1.z
    @NotNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public kotlin.reflect.jvm.internal.impl.descriptors.t0 k0(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, Modality modality, kotlin.reflect.jvm.internal.impl.descriptors.n nVar, CallableMemberDescriptor.Kind kind) {
        return (kotlin.reflect.jvm.internal.impl.descriptors.t0) super.k0(dVar, modality, nVar, kind);
    }

    @Override // tv1.z, tv1.p
    @NotNull
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public final kotlin.reflect.jvm.internal.impl.descriptors.t0 z0() {
        kotlin.reflect.jvm.internal.impl.descriptors.t0 t0Var = (kotlin.reflect.jvm.internal.impl.descriptors.t0) super.z0();
        if (t0Var != null) {
            return t0Var;
        }
        Z(24);
        throw null;
    }

    @Override // tv1.z
    @NotNull
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public final q0 G0(@Nullable p0 p0Var, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var, @NotNull List list, @NotNull List list2, @NotNull List list3, @Nullable kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @Nullable Modality modality, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar) {
        if (list == null) {
            Z(14);
            throw null;
        }
        if (list2 == null) {
            Z(15);
            throw null;
        }
        if (list3 == null) {
            Z(16);
            throw null;
        }
        if (qVar != null) {
            return Q0(p0Var, q0Var, list, list2, list3, e0Var, modality, qVar, null);
        }
        Z(17);
        throw null;
    }

    @NotNull
    public q0 Q0(@Nullable p0 p0Var, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var, @NotNull List list, @NotNull List list2, @NotNull List list3, @Nullable kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @Nullable Modality modality, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar, @Nullable Map map) {
        if (list == null) {
            Z(19);
            throw null;
        }
        if (list2 == null) {
            Z(20);
            throw null;
        }
        if (list3 == null) {
            Z(21);
            throw null;
        }
        if (qVar == null) {
            Z(22);
            throw null;
        }
        super.G0(p0Var, q0Var, list, list2, list3, e0Var, modality, qVar);
        if (map != null && !map.isEmpty()) {
            this.D = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t
    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.t.a<? extends kotlin.reflect.jvm.internal.impl.descriptors.t0> y0() {
        return H0(TypeSubstitutor.b);
    }
}
