package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDefaultExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultExecutor.kt\nkotlinx/coroutines/DefaultExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
public final class h0 extends w0 implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    @NotNull
    public static final h0 j;
    public static final long k;

    static {
        Long l;
        h0 h0Var = new h0();
        j = h0Var;
        h0Var.o0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        k = timeUnit.toNanos(l.longValue());
    }

    @Override // kotlinx.coroutines.x0
    @NotNull
    public final Thread r0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c2.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    x0();
                    if (v0()) {
                        return;
                    }
                    r0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jP0 = p0();
                    if (jP0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j2 == Long.MAX_VALUE) {
                            j2 = k + jNanoTime;
                        }
                        long j3 = j2 - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            x0();
                            if (v0()) {
                                return;
                            }
                            r0();
                            return;
                        }
                        if (jP0 > j3) {
                            jP0 = j3;
                        }
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (jP0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            x0();
                            if (v0()) {
                                return;
                            }
                            r0();
                            return;
                        }
                        LockSupport.parkNanos(this, jP0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            x0();
            if (!v0()) {
                r0();
            }
            throw th;
        }
    }

    @Override // kotlinx.coroutines.x0
    public final void s0(long j2, @NotNull w0.c cVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.w0, kotlinx.coroutines.v0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.w0
    public final void t0(@NotNull Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.t0(runnable);
    }

    public final synchronized void x0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            w0.g.set(this, null);
            w0.h.set(this, null);
            notifyAll();
        }
    }

    @Override // kotlinx.coroutines.w0, kotlinx.coroutines.l0
    @NotNull
    public final s0 z(long j2, @NotNull Runnable runnable, @NotNull kotlin.coroutines.h hVar) {
        long jA = y0.a(j2);
        if (jA >= 4611686018427387903L) {
            return u1.a;
        }
        long jNanoTime = System.nanoTime();
        w0.b bVar = new w0.b(jA + jNanoTime, runnable);
        w0(jNanoTime, bVar);
        return bVar;
    }
}
