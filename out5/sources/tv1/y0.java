package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class y0 extends p implements g1 {
    public kotlin.reflect.jvm.internal.impl.types.e0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var) {
        super(iVar, gVar, fVar, u0Var);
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
        this.e = e0Var;
    }

    public static /* synthetic */ void Z(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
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
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public kotlin.reflect.jvm.internal.impl.descriptors.q0 G() {
        return null;
    }

    public kotlin.reflect.jvm.internal.impl.descriptors.q0 J() {
        return null;
    }

    public boolean Y() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f1> e() {
        List<f1> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        Z(6);
        throw null;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.types.e0 getReturnType() {
        kotlin.reflect.jvm.internal.impl.types.e0 type = getType();
        if (type != null) {
            return type;
        }
        Z(10);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.e1
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.e0 getType() {
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = this.e;
        if (e0Var != null) {
            return e0Var;
        }
        Z(4);
        throw null;
    }

    @NotNull
    public List<kotlin.reflect.jvm.internal.impl.descriptors.z0> getTypeParameters() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        Z(8);
        throw null;
    }
}
