package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c extends o implements kotlin.reflect.jvm.internal.impl.descriptors.q0 {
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
            case 11:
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
            case 11:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 2:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 G() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 J() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean Y() {
        return false;
    }

    @Override // tv1.o, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.a z0() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f1> e() {
        List<f1> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        Z(7);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.u0 f() {
        return kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.types.e0 getReturnType() {
        return getType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.e1
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.e0 getType() {
        kotlin.reflect.jvm.internal.impl.types.e0 type = getValue().getType();
        if (type != null) {
            return type;
        }
        Z(6);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> getTypeParameters() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        Z(5);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        kotlin.reflect.jvm.internal.impl.descriptors.p.i iVar = kotlin.reflect.jvm.internal.impl.descriptors.p.f;
        if (iVar != null) {
            return iVar;
        }
        Z(9);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.a> k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        Z(8);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.a(this, d);
    }

    @Override // tv1.o, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.i z0() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.w0
    @Nullable
    public final c b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            Z(3);
            throw null;
        }
        if (!typeSubstitutor.a.e()) {
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarJ = d() instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? typeSubstitutor.j(getType(), Variance.OUT_VARIANCE) : typeSubstitutor.j(getType(), Variance.INVARIANT);
            if (e0VarJ == null) {
                return null;
            }
            if (e0VarJ != getType()) {
                return new p0(d(), new ow1.j(e0VarJ, null), getAnnotations());
            }
        }
        return this;
    }
}
