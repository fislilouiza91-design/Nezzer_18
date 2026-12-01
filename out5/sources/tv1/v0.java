package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v0 extends j {
    public final ArrayList k;
    public boolean l;

    /* JADX WARN: Illegal instructions before constructor call */
    public v0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull rv1.g gVar, boolean z, @NotNull Variance variance, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, int i, @NotNull kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.x0.a aVar = kotlin.reflect.jvm.internal.impl.descriptors.x0.a.a;
        if (iVar == null) {
            Z(19);
            throw null;
        }
        if (gVar == null) {
            Z(20);
            throw null;
        }
        if (variance == null) {
            Z(21);
            throw null;
        }
        if (fVar == null) {
            Z(22);
            throw null;
        }
        if (nVar == null) {
            Z(25);
            throw null;
        }
        super(nVar, iVar, gVar, fVar, variance, z, i, aVar);
        this.k = new ArrayList(1);
        this.l = false;
    }

    public static v0 F0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull rv1.g gVar, boolean z, @NotNull Variance variance, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, int i, @NotNull kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        if (iVar == null) {
            Z(6);
            throw null;
        }
        if (gVar == null) {
            Z(7);
            throw null;
        }
        if (variance == null) {
            Z(8);
            throw null;
        }
        if (fVar == null) {
            Z(9);
            throw null;
        }
        if (nVar != null) {
            return new v0(iVar, gVar, z, variance, fVar, i, nVar);
        }
        Z(11);
        throw null;
    }

    @NotNull
    public static v0 G0(@NotNull a aVar, @NotNull Variance variance, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, int i, @NotNull LockBasedStorageManager lockBasedStorageManager) {
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        if (aVar == null) {
            Z(0);
            throw null;
        }
        if (variance == null) {
            Z(2);
            throw null;
        }
        if (lockBasedStorageManager == null) {
            Z(4);
            throw null;
        }
        v0 v0VarF0 = F0(aVar, c0153a, false, variance, fVar, i, lockBasedStorageManager);
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarO = DescriptorUtilsKt.e(aVar).o();
        if (v0VarF0.l) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + v0VarF0.H0());
        }
        if (!kotlin.reflect.jvm.internal.impl.types.i0.a(n0VarO)) {
            v0VarF0.k.add(n0VarO);
        }
        if (!v0VarF0.l) {
            v0VarF0.l = true;
            return v0VarF0;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + v0VarF0.H0());
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 5 || i == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 28) ? 2 : 3];
        switch (i) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 5 && i != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // tv1.j
    public final void D0(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
        if (e0Var != null) {
            return;
        }
        Z(27);
        throw null;
    }

    @Override // tv1.j
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.types.e0> E0() {
        if (!this.l) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + H0());
        }
        ArrayList arrayList = this.k;
        if (arrayList != null) {
            return arrayList;
        }
        Z(28);
        throw null;
    }

    public final String H0() {
        return getName() + " declared in " + iw1.h.g(d());
    }
}
