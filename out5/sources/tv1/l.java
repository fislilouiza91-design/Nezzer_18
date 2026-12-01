package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l extends a {
    public final kotlin.reflect.jvm.internal.impl.descriptors.i e;
    public final kotlin.reflect.jvm.internal.impl.descriptors.u0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var) {
        super(lockBasedStorageManager, fVar);
        if (lockBasedStorageManager == null) {
            w0(0);
            throw null;
        }
        if (iVar == null) {
            w0(1);
            throw null;
        }
        if (fVar == null) {
            w0(2);
            throw null;
        }
        if (u0Var == null) {
            w0(3);
            throw null;
        }
        this.e = iVar;
        this.f = u0Var;
    }

    public static /* synthetic */ void w0(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i == 2) {
            objArr[0] = OfficialTabModelKey.NAME;
        } else if (i == 3) {
            objArr[0] = "source";
        } else if (i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar = this.e;
        if (iVar != null) {
            return iVar;
        }
        w0(4);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.u0 f() {
        kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var = this.f;
        if (u0Var != null) {
            return u0Var;
        }
        w0(5);
        throw null;
    }

    public boolean isExternal() {
        return false;
    }
}
