package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class p extends o implements kotlin.reflect.jvm.internal.impl.descriptors.j {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.u0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var) {
        super(gVar, fVar);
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
        if (u0Var == null) {
            Z(3);
            throw null;
        }
        this.c = iVar;
        this.d = u0Var;
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 4 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i == 4) {
            objArr[1] = "getOriginal";
        } else if (i == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5 && i != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar = this.c;
        if (iVar != null) {
            return iVar;
        }
        Z(5);
        throw null;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.u0 f() {
        kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var = this.d;
        if (u0Var != null) {
            return u0Var;
        }
        Z(6);
        throw null;
    }

    @Override // tv1.o, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: w0 */
    public kotlin.reflect.jvm.internal.impl.descriptors.l z0() {
        return this;
    }
}
