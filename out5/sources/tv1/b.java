package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Variance variance, boolean z, int i, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.x0.a aVar) {
        super(lockBasedStorageManager, iVar, gVar, fVar, variance, z, i, aVar);
        if (lockBasedStorageManager == null) {
            Z(0);
            throw null;
        }
        if (iVar == null) {
            Z(1);
            throw null;
        }
        if (fVar == null) {
            Z(3);
            throw null;
        }
        if (variance == null) {
            Z(4);
            throw null;
        }
        if (aVar != null) {
        } else {
            Z(6);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // tv1.o
    public final String toString() {
        String str = "";
        String str2 = this.f ? "reified " : "";
        if (i() != Variance.INVARIANT) {
            str = i() + " ";
        }
        return str2 + str + getName();
    }
}
