package tv1;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class k extends z implements kotlin.reflect.jvm.internal.impl.descriptors.c {
    public final boolean E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.h hVar, @NotNull rv1.g gVar, boolean z, @NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var) {
        super(kind, dVar, hVar, u0Var, kotlin.reflect.jvm.internal.impl.name.h.e, gVar);
        if (dVar == null) {
            Z(0);
            throw null;
        }
        if (gVar == null) {
            Z(1);
            throw null;
        }
        if (kind == null) {
            Z(2);
            throw null;
        }
        if (u0Var == null) {
            Z(3);
            throw null;
        }
        this.E = z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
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
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 27) {
            switch (i) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // tv1.z
    @NotNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public k D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g gVar) {
        if (iVar == null) {
            Z(23);
            throw null;
        }
        if (kind == null) {
            Z(24);
            throw null;
        }
        if (gVar == null) {
            Z(25);
            throw null;
        }
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind == kind2 || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            return new k((kotlin.reflect.jvm.internal.impl.descriptors.d) iVar, this, gVar, this.E, kind2, u0Var);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + iVar + "\nkind: " + kind);
    }

    @Override // tv1.p, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public final kotlin.reflect.jvm.internal.impl.descriptors.d d() {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) super.d();
        if (dVar != null) {
            return dVar;
        }
        Z(17);
        throw null;
    }

    public final void O0(@NotNull List list, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar) {
        if (list == null) {
            Z(13);
            throw null;
        }
        if (qVar != null) {
            P0(list, qVar, d().o());
        } else {
            Z(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void P0(@NotNull List list, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar, @NotNull List list2) {
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarC0;
        List<kotlin.reflect.jvm.internal.impl.descriptors.q0> listS;
        if (list == null) {
            Z(10);
            throw null;
        }
        if (qVar == null) {
            Z(11);
            throw null;
        }
        if (list2 == null) {
            Z(12);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarD = d();
        if (dVarD.w()) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = dVarD.d();
            if (iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                q0VarC0 = ((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD).C0();
            } else {
                q0VarC0 = null;
            }
        } else {
            q0VarC0 = null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarD2 = d();
        if (dVarD2.S().isEmpty()) {
            listS = Collections.EMPTY_LIST;
            if (listS == null) {
                Z(16);
                throw null;
            }
        } else {
            listS = dVarD2.S();
            if (listS == null) {
                Z(15);
                throw null;
            }
        }
        G0(null, q0VarC0, listS, list2, list, null, Modality.FINAL, qVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.h
    public final boolean U() {
        return this.E;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.h
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d V() {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarD = d();
        if (dVarD != null) {
            return dVarD;
        }
        Z(18);
        throw null;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        Z(21);
        throw null;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor k0(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, Modality modality, kotlin.reflect.jvm.internal.impl.descriptors.n nVar, CallableMemberDescriptor.Kind kind) {
        return (kotlin.reflect.jvm.internal.impl.descriptors.c) super.k0(dVar, modality, nVar, kind);
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.b(this, d);
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final void v0(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection != null) {
            return;
        }
        Z(22);
        throw null;
    }

    @Override // tv1.z
    @NotNull
    /* JADX INFO: renamed from: z0 */
    public final kotlin.reflect.jvm.internal.impl.descriptors.t k0(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, Modality modality, kotlin.reflect.jvm.internal.impl.descriptors.n nVar, CallableMemberDescriptor.Kind kind) {
        return (kotlin.reflect.jvm.internal.impl.descriptors.c) super.k0(dVar, modality, nVar, kind);
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t, kotlin.reflect.jvm.internal.impl.descriptors.w0
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.c b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.c) super.b(typeSubstitutor);
        }
        Z(20);
        throw null;
    }

    @Override // tv1.z, tv1.p
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.c z0() {
        kotlin.reflect.jvm.internal.impl.descriptors.c cVar = (kotlin.reflect.jvm.internal.impl.descriptors.c) super.z0();
        if (cVar != null) {
            return cVar;
        }
        Z(19);
        throw null;
    }
}
