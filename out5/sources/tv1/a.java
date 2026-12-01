package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a extends d0 {
    public final kotlin.reflect.jvm.internal.impl.name.f a;
    public final kotlin.reflect.jvm.internal.impl.storage.i<kotlin.reflect.jvm.internal.impl.types.n0> b;
    public final kotlin.reflect.jvm.internal.impl.storage.i<nw1.j> c;
    public final kotlin.reflect.jvm.internal.impl.storage.i<kotlin.reflect.jvm.internal.impl.descriptors.q0> d;

    public a(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        if (lockBasedStorageManager == null) {
            w0(0);
            throw null;
        }
        if (fVar == null) {
            w0(1);
            throw null;
        }
        this.a = fVar;
        this.b = new LockBasedStorageManager.h(lockBasedStorageManager, new kotlin.reflect.jvm.internal.d0(this, 1));
        this.c = new LockBasedStorageManager.h(lockBasedStorageManager, new kotlin.reflect.jvm.internal.e0(this, 1));
        this.d = new LockBasedStorageManager.h(lockBasedStorageManager, new kotlin.reflect.jvm.internal.f0(this, 2));
    }

    public static /* synthetic */ void w0(int i) {
        String str = (i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i == 9 || i == 12 || i == 14 || i == 16) {
            objArr[1] = "getMemberScope";
        } else if (i == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i == 19) {
            objArr[1] = "substitute";
        } else if (i != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6 && i != 9 && i != 12 && i != 14 && i != 16 && i != 17 && i != 19 && i != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 C0() {
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarInvoke = this.d.invoke();
        if (q0VarInvoke != null) {
            return q0VarInvoke;
        }
        w0(5);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public nw1.j N() {
        nw1.j jVarInvoke = this.c.invoke();
        if (jVarInvoke != null) {
            return jVarInvoke;
        }
        w0(4);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public nw1.j Q() {
        nw1.j jVarA0 = a0(DescriptorUtilsKt.i(iw1.h.d(this)));
        if (jVarA0 != null) {
            return jVarA0;
        }
        w0(17);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public List<kotlin.reflect.jvm.internal.impl.descriptors.q0> S() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.q0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        w0(6);
        throw null;
    }

    @Override // tv1.d0
    @NotNull
    public nw1.j Z(@NotNull l1 l1Var, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
        if (fVar == null) {
            w0(11);
            throw null;
        }
        if (!l1Var.e()) {
            return new nw1.q(a0(fVar), TypeSubstitutor.e(l1Var));
        }
        nw1.j jVarA0 = a0(fVar);
        if (jVarA0 != null) {
            return jVarA0;
        }
        w0(12);
        throw null;
    }

    @Override // tv1.d0, kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.f z0() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        kotlin.reflect.jvm.internal.impl.name.f fVar = this.a;
        if (fVar != null) {
            return fVar;
        }
        w0(2);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final nw1.j h0(@NotNull l1 l1Var) {
        nw1.j jVarZ = Z(l1Var, DescriptorUtilsKt.i(iw1.h.d(this)));
        if (jVarZ != null) {
            return jVarZ;
        }
        w0(16);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 n() {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarInvoke = this.b.invoke();
        if (n0VarInvoke != null) {
            return n0VarInvoke;
        }
        w0(20);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.f(this, d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.w0
    @NotNull
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public kotlin.reflect.jvm.internal.impl.descriptors.d b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return typeSubstitutor.a.e() ? this : new c0(this, typeSubstitutor);
        }
        w0(18);
        throw null;
    }

    @Override // tv1.d0, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.i z0() {
        return this;
    }

    @Override // tv1.d0, kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.d z0() {
        return this;
    }
}
