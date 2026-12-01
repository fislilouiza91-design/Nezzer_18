package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLimitedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,134:1\n66#1,8:135\n66#1,8:143\n28#2,4:151\n28#2,4:156\n20#3:155\n20#3:160\n*S KotlinDebug\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n*L\n48#1:135,8\n55#1:143,8\n79#1:151,4\n92#1:156,4\n79#1:155\n92#1:160\n*E\n"})
public final class o extends kotlinx.coroutines.z implements l0 {

    @NotNull
    public static final AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(o.class, "runningWorkers");

    @NotNull
    public final ax1.k c;
    public final int d;
    public final /* synthetic */ l0 e;

    @NotNull
    public final r<Runnable> f;

    @NotNull
    public final Object g;

    @Volatile
    private volatile int runningWorkers;

    public final class a implements Runnable {

        @NotNull
        public Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o oVar;
            int i = 0;
            do {
                try {
                    this.a.run();
                } catch (Throwable th) {
                    kotlinx.coroutines.b0.a(th, EmptyCoroutineContext.INSTANCE);
                }
                oVar = o.this;
                Runnable runnableM0 = oVar.m0();
                if (runnableM0 == null) {
                    return;
                }
                this.a = runnableM0;
                i++;
            } while (i < 16);
            ax1.k kVar = oVar.c;
            kVar.getClass();
            kVar.j0(oVar, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(@NotNull ax1.k kVar, int i) {
        this.c = kVar;
        this.d = i;
        l0 l0Var = kVar instanceof l0 ? (l0) kVar : null;
        this.e = l0Var == null ? kotlinx.coroutines.i0.a : l0Var;
        this.f = new r<>();
        this.g = new Object();
    }

    @Override // kotlinx.coroutines.l0
    public final void S(long j, @NotNull kotlinx.coroutines.j jVar) {
        this.e.S(j, jVar);
    }

    @Override // kotlinx.coroutines.z
    public final void j0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        Runnable runnableM0;
        this.f.a(runnable);
        if (h.get(this) >= this.d || !n0() || (runnableM0 = m0()) == null) {
            return;
        }
        this.c.j0(this, new a(runnableM0));
    }

    @Override // kotlinx.coroutines.z
    @InternalCoroutinesApi
    public final void k0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        Runnable runnableM0;
        this.f.a(runnable);
        if (h.get(this) >= this.d || !n0() || (runnableM0 = m0()) == null) {
            return;
        }
        this.c.k0(this, new a(runnableM0));
    }

    public final Runnable m0() {
        while (true) {
            Runnable runnableD = this.f.d();
            if (runnableD != null) {
                return runnableD;
            }
            synchronized (this.g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean n0() {
        synchronized (this.g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
            if (atomicIntegerFieldUpdater.get(this) >= this.d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    public final s0 z(long j, @NotNull Runnable runnable, @NotNull kotlin.coroutines.h hVar) {
        return this.e.z(j, runnable, hVar);
    }
}
