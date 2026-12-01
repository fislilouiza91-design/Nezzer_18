package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n+ 2 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 EventLoop.kt\nkotlinx/coroutines/EventLoopKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n60#2:544\n61#2,7:550\n28#3,4:545\n20#4:549\n56#5:557\n1#6:558\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n*L\n269#1:544\n269#1:550,7\n269#1:545,4\n269#1:549\n280#1:557\n*E\n"})
public abstract class w0 extends x0 implements l0 {

    @NotNull
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(w0.class, Object.class, "_queue");

    @NotNull
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(w0.class, Object.class, "_delayed");

    @NotNull
    public static final AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(w0.class, "_isCompleted");

    @Volatile
    @Nullable
    private volatile Object _delayed;

    @Volatile
    private volatile int _isCompleted = 0;

    @Volatile
    @Nullable
    private volatile Object _queue;

    @SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
    public final class a extends c {

        @NotNull
        public final j c;

        public a(@NotNull long j, j jVar) {
            super(j);
            this.c = jVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.z(w0.this, kotlin.l.a);
        }

        @Override // kotlinx.coroutines.w0.c
        @NotNull
        public final String toString() {
            return super.toString() + this.c;
        }
    }

    public static final class b extends c {

        @NotNull
        public final Runnable c;

        public b(long j, @NotNull Runnable runnable) {
            super(j);
            this.c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.run();
        }

        @Override // kotlinx.coroutines.w0.c
        @NotNull
        public final String toString() {
            return super.toString() + this.c;
        }
    }

    @SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n1#1,543:1\n28#2,4:544\n28#2,4:550\n28#2,4:562\n20#3:548\n20#3:554\n20#3:566\n72#4:549\n73#4,7:555\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n*L\n437#1:544,4\n439#1:550,4\n479#1:562,4\n437#1:548\n439#1:554\n479#1:566\n439#1:549\n439#1:555,7\n*E\n"})
    public static abstract class c implements Runnable, Comparable<c>, s0, kotlinx.coroutines.internal.g0 {

        @Nullable
        private volatile Object _heap;

        @JvmField
        public long a;
        public int b = -1;

        public c(long j) {
            this.a = j;
        }

        @Override // kotlinx.coroutines.internal.g0
        public final void b(@Nullable d dVar) {
            if (this._heap == y0.a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = dVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            long j = this.a - cVar.a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        @Override // kotlinx.coroutines.internal.g0
        public final void d(int i) {
            this.b = i;
        }

        @Override // kotlinx.coroutines.s0
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    kotlinx.coroutines.internal.c0 c0Var = y0.a;
                    if (obj == c0Var) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.c(this);
                    }
                    this._heap = c0Var;
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Nullable
        public final kotlinx.coroutines.internal.f0<?> h() {
            Object obj = this._heap;
            if (obj instanceof kotlinx.coroutines.internal.f0) {
                return (kotlinx.coroutines.internal.f0) obj;
            }
            return null;
        }

        public final int i(long j, @NotNull d dVar, @NotNull w0 w0Var) {
            synchronized (this) {
                if (this._heap == y0.a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        Object[] objArr = dVar.a;
                        c cVar = (c) (objArr != null ? objArr[0] : null);
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w0.g;
                        w0Var.getClass();
                        if (w0.i.get(w0Var) != 0) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.c = j;
                        } else {
                            long j2 = cVar.a;
                            if (j2 - j < 0) {
                                j = j2;
                            }
                            if (j - dVar.c > 0) {
                                dVar.c = j;
                            }
                        }
                        long j3 = this.a;
                        long j4 = dVar.c;
                        if (j3 - j4 < 0) {
                            this.a = j4;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @NotNull
        public String toString() {
            return androidx.appcompat.view.menu.a.b(new StringBuilder("Delayed[nanos="), this.a, ']');
        }
    }

    public static final class d extends kotlinx.coroutines.internal.f0<c> {

        @JvmField
        public long c;
    }

    @Override // kotlinx.coroutines.l0
    public final void S(long j, @NotNull j jVar) {
        long jA = y0.a(j);
        if (jA < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            a aVar = new a(jA + jNanoTime, jVar);
            w0(jNanoTime, aVar);
            jVar.t(new t0(aVar));
        }
    }

    @Override // kotlinx.coroutines.z
    public final void j0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        t0(runnable);
    }

    @Override // kotlinx.coroutines.v0
    public final long p0() {
        c cVarB;
        c cVarD;
        if (!q0()) {
            d dVar = (d) h.get(this);
            Runnable runnable = null;
            if (dVar != null && kotlinx.coroutines.internal.f0.b.get(dVar) != 0) {
                long jNanoTime = System.nanoTime();
                do {
                    synchronized (dVar) {
                        try {
                            Object[] objArr = dVar.a;
                            Object obj = objArr != null ? objArr[0] : null;
                            if (obj == null) {
                                cVarD = null;
                            } else {
                                c cVar = (c) obj;
                                cVarD = ((jNanoTime - cVar.a) > 0L ? 1 : ((jNanoTime - cVar.a) == 0L ? 0 : -1)) >= 0 ? u0(cVar) : false ? dVar.d(0) : null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (cVarD != null);
            }
            loop1: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 == null) {
                    break;
                }
                if (obj2 instanceof kotlinx.coroutines.internal.s) {
                    kotlinx.coroutines.internal.s sVar = (kotlinx.coroutines.internal.s) obj2;
                    Object objD = sVar.d();
                    if (objD != kotlinx.coroutines.internal.s.g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    kotlinx.coroutines.internal.s sVarC = sVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, sVarC) && atomicReferenceFieldUpdater.get(this) == obj2) {
                    }
                } else {
                    if (obj2 == y0.b) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, null)) {
                            runnable = (Runnable) obj2;
                            break loop1;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj2);
                }
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kotlin.collections.j<o0<?>> jVar = this.e;
            if (((jVar == null || jVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj3 = g.get(this);
                if (obj3 != null) {
                    if (obj3 instanceof kotlinx.coroutines.internal.s) {
                        long j = kotlinx.coroutines.internal.s.f.get((kotlinx.coroutines.internal.s) obj3);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                        }
                    } else if (obj3 == y0.b) {
                        return Long.MAX_VALUE;
                    }
                }
                d dVar2 = (d) h.get(this);
                if (dVar2 != null && (cVarB = dVar2.b()) != null) {
                    long jNanoTime2 = cVarB.a - System.nanoTime();
                    if (jNanoTime2 >= 0) {
                        return jNanoTime2;
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    @Override // kotlinx.coroutines.v0
    public void shutdown() {
        c cVarD;
        c2.a.set(null);
        i.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            kotlinx.coroutines.internal.c0 c0Var = y0.b;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, c0Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof kotlinx.coroutines.internal.s) {
                ((kotlinx.coroutines.internal.s) obj).b();
                break;
            } else {
                if (obj == c0Var) {
                    break;
                }
                kotlinx.coroutines.internal.s sVar = new kotlinx.coroutines.internal.s(8, true);
                sVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, sVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (p0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) h.get(this);
            if (dVar == null) {
                return;
            }
            synchronized (dVar) {
                cVarD = kotlinx.coroutines.internal.f0.b.get(dVar) > 0 ? dVar.d(0) : null;
            }
            c cVar = cVarD;
            if (cVar == null) {
                return;
            } else {
                s0(jNanoTime, cVar);
            }
        }
    }

    public void t0(@NotNull Runnable runnable) {
        if (!u0(runnable)) {
            h0.j.t0(runnable);
            return;
        }
        Thread threadR0 = r0();
        if (Thread.currentThread() != threadR0) {
            LockSupport.unpark(threadR0);
        }
    }

    public final boolean u0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (i.get(this) != 0) {
                break;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof kotlinx.coroutines.internal.s)) {
                if (obj == y0.b) {
                    break;
                }
                kotlinx.coroutines.internal.s sVar = new kotlinx.coroutines.internal.s(8, true);
                sVar.a((Runnable) obj);
                sVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, sVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            kotlinx.coroutines.internal.s sVar2 = (kotlinx.coroutines.internal.s) obj;
            int iA = sVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                kotlinx.coroutines.internal.s sVarC = sVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, sVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                break;
            }
        }
        return false;
    }

    public final boolean v0() {
        d dVar;
        kotlin.collections.j<o0<?>> jVar = this.e;
        if (!(jVar != null ? jVar.isEmpty() : true) || ((dVar = (d) h.get(this)) != null && kotlinx.coroutines.internal.f0.b.get(dVar) != 0)) {
            return false;
        }
        Object obj = g.get(this);
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.s) {
                long j = kotlinx.coroutines.internal.s.f.get((kotlinx.coroutines.internal.s) obj);
                return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
            }
            if (obj != y0.b) {
                return false;
            }
        }
        return true;
    }

    public final void w0(long j, @NotNull c cVar) {
        int i2;
        Thread threadR0;
        boolean z = i.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        if (z) {
            i2 = 1;
        } else {
            d dVar = (d) atomicReferenceFieldUpdater.get(this);
            if (dVar == null) {
                d dVar2 = new d();
                dVar2.c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, dVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.i.c(obj);
                dVar = (d) obj;
            }
            i2 = cVar.i(j, dVar, this);
        }
        if (i2 != 0) {
            if (i2 == 1) {
                s0(j, cVar);
                return;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        d dVar3 = (d) atomicReferenceFieldUpdater.get(this);
        if ((dVar3 != null ? dVar3.b() : null) != cVar || Thread.currentThread() == (threadR0 = r0())) {
            return;
        }
        LockSupport.unpark(threadR0);
    }

    @NotNull
    public s0 z(long j, @NotNull Runnable runnable, @NotNull kotlin.coroutines.h hVar) {
        return l0.a.a(j, runnable, hVar);
    }
}
