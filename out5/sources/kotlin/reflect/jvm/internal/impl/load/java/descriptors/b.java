package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.i;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.k;
import tv1.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends k implements a {
    public Boolean F;
    public Boolean G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @Nullable b bVar, @NotNull rv1.g gVar, boolean z, @NotNull CallableMemberDescriptor.Kind kind, @NotNull u0 u0Var) {
        super(dVar, bVar, gVar, z, kind, u0Var);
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
        this.F = null;
        this.G = null;
    }

    @NotNull
    public static b Q0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull rv1.g gVar, boolean z, @NotNull bw1.a aVar) {
        if (dVar == null) {
            Z(4);
            throw null;
        }
        if (aVar != null) {
            return new b(dVar, null, gVar, z, CallableMemberDescriptor.Kind.DECLARATION, aVar);
        }
        Z(6);
        throw null;
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 11 || i == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 11 || i == 18) ? 2 : 3];
        switch (i) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // tv1.k, tv1.z
    @NotNull
    public final /* bridge */ /* synthetic */ z D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull i iVar, @Nullable t tVar, @NotNull u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g gVar) {
        return R0(iVar, tVar, kind, gVar, u0Var);
    }

    @Override // tv1.z
    public final void J0(boolean z) {
        this.F = Boolean.valueOf(z);
    }

    @Override // tv1.z
    public final void K0(boolean z) {
        this.G = Boolean.valueOf(z);
    }

    @Override // tv1.k
    @NotNull
    /* JADX INFO: renamed from: M0 */
    public final /* bridge */ /* synthetic */ k D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull i iVar, @Nullable t tVar, @NotNull u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g gVar) {
        return R0(iVar, tVar, kind, gVar, u0Var);
    }

    @NotNull
    public final b R0(@NotNull i iVar, @Nullable t tVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull rv1.g gVar, @NotNull u0 u0Var) {
        if (iVar == null) {
            Z(7);
            throw null;
        }
        if (kind == null) {
            Z(8);
            throw null;
        }
        if (gVar == null) {
            Z(9);
            throw null;
        }
        if (u0Var == null) {
            Z(10);
            throw null;
        }
        if (kind != CallableMemberDescriptor.Kind.DECLARATION && kind != CallableMemberDescriptor.Kind.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + iVar + "\nkind: " + kind);
        }
        b bVar = new b((kotlin.reflect.jvm.internal.impl.descriptors.d) iVar, (b) tVar, gVar, this.E, kind, u0Var);
        Boolean bool = this.F;
        bool.getClass();
        bVar.F = bool;
        Boolean bool2 = this.G;
        bool2.getClass();
        bVar.G = bool2;
        return bVar;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean Y() {
        return this.G.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    @NotNull
    public final a o0(@Nullable e0 e0Var, @NotNull ArrayList arrayList, @NotNull e0 e0Var2, @Nullable Pair pair) {
        b bVarR0 = R0(d(), null, getKind(), getAnnotations(), f());
        bVarR0.G0(e0Var == null ? null : iw1.g.h(bVarR0, e0Var, rv1.g.a.a), this.j, EmptyList.INSTANCE, getTypeParameters(), g.a(arrayList, e(), bVarR0), e0Var2, p(), getVisibility());
        if (pair != null) {
            bVarR0.I0((kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a) pair.getFirst(), pair.getSecond());
        }
        return bVarR0;
    }
}
