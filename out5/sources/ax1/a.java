package ax1;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.o;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends z0 implements Executor {

    @NotNull
    public static final a c = new a();

    @NotNull
    public static final z d;

    static {
        z oVar;
        k kVar = k.c;
        int i = e0.a;
        if (64 >= i) {
            i = 64;
        }
        int iB = d0.b(i, 12, "kotlinx.coroutines.io.parallelism");
        kVar.getClass();
        if (iB < 1) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB, "Expected positive parallelism level, but got ").toString());
        }
        if (iB < j.d) {
            if (iB < 1) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB, "Expected positive parallelism level, but got ").toString());
            }
            oVar = new o(kVar, iB);
        }
        oVar = kVar;
        d = oVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NotNull Runnable runnable) {
        j0(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final void j0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        d.j0(hVar, runnable);
    }

    @Override // kotlinx.coroutines.z
    @InternalCoroutinesApi
    public final void k0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        d.k0(hVar, runnable);
    }

    @Override // kotlinx.coroutines.z
    @NotNull
    public final String toString() {
        return "Dispatchers.IO";
    }
}
