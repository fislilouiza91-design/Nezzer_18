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

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f5306c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final z f5307d;

    static {
        z oVar;
        k kVar = k.f5323c;
        int i12 = e0.f60052a;
        if (64 >= i12) {
            i12 = 64;
        }
        int iB = d0.b(i12, 12, "kotlinx.coroutines.io.parallelism");
        kVar.getClass();
        if (iB < 1) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB, "Expected positive parallelism level, but got ").toString());
        }
        if (iB < j.f5318d) {
            if (iB < 1) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB, "Expected positive parallelism level, but got ").toString());
            }
            oVar = new o(kVar, iB);
        }
        oVar = kVar;
        f5307d = oVar;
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
        f5307d.j0(hVar, runnable);
    }

    @Override // kotlinx.coroutines.z
    @InternalCoroutinesApi
    public final void k0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        f5307d.k0(hVar, runnable);
    }

    @Override // kotlinx.coroutines.z
    @NotNull
    public final String toString() {
        return "Dispatchers.IO";
    }
}
