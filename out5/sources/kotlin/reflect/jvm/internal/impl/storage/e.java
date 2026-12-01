package kotlin.reflect.jvm.internal.impl.storage;

import dw1.t0;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends LockBasedStorageManager.i<Object> {
    public final /* synthetic */ t0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(LockBasedStorageManager lockBasedStorageManager, kotlin.reflect.jvm.internal.impl.types.g gVar, t0 t0Var) {
        super(lockBasedStorageManager, gVar);
        this.e = t0Var;
        if (lockBasedStorageManager == null) {
            LockBasedStorageManager.i.a(0);
            throw null;
        }
        this.d = null;
    }

    public static /* synthetic */ void a(int i) {
        String str = i != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i != 2 ? 2 : 3];
        if (i != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f
    @NotNull
    public final LockBasedStorageManager.l<Object> d(boolean z) {
        return new LockBasedStorageManager.l<>(new kotlin.reflect.jvm.internal.impl.types.h.a(q.b(qw1.i.d)), false);
    }
}
