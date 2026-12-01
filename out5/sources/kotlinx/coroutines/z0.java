package kotlinx.coroutines;

import java.io.Closeable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class z0 extends z implements Closeable {
    static {
        ExecutorCoroutineDispatcher$Key$1 safeCast = new kv1.l<kotlin.coroutines.h.a, z0>() { // from class: kotlinx.coroutines.ExecutorCoroutineDispatcher$Key$1
            @Override // kv1.l
            @Nullable
            public final z0 invoke(@NotNull kotlin.coroutines.h.a aVar) {
                if (aVar instanceof z0) {
                    return (z0) aVar;
                }
                return null;
            }
        };
        z.a baseKey = z.b;
        kotlin.jvm.internal.i.f(baseKey, "baseKey");
        kotlin.jvm.internal.i.f(safeCast, "safeCast");
    }
}
