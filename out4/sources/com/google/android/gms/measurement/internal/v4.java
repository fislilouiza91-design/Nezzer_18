package com.google.android.gms.measurement.internal;

import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v4 extends q5 {
    public static final AtomicLong k = new AtomicLong(Long.MIN_VALUE);

    @Nullable
    public u4 c;

    @Nullable
    public u4 d;
    public final PriorityBlockingQueue e;
    public final LinkedBlockingQueue f;
    public final s4 g;
    public final s4 h;
    public final Object i;
    public final Semaphore j;

    public v4(x4 x4Var) {
        super(x4Var);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.e = new PriorityBlockingQueue();
        this.f = new LinkedBlockingQueue();
        this.g = new s4(this, "Thread death: Uncaught exception on worker thread");
        this.h = new s4(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // com.google.android.gms.measurement.internal.p5
    public final void g() {
        if (Thread.currentThread() != this.c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.q5
    public final boolean h() {
        return false;
    }

    public final void k() {
        if (Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Nullable
    public final Object l(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            v4 v4Var = this.a.j;
            x4.k(v4Var);
            v4Var.o(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                p3 p3Var = this.a.i;
                x4.k(p3Var);
                p3Var.i.a("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            p3 p3Var2 = this.a.i;
            x4.k(p3Var2);
            p3Var2.i.a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final t4 m(Callable callable) throws IllegalStateException {
        i();
        t4 t4Var = new t4(this, callable, false);
        if (Thread.currentThread() != this.c) {
            r(t4Var);
            return t4Var;
        }
        if (!this.e.isEmpty()) {
            p3 p3Var = this.a.i;
            x4.k(p3Var);
            p3Var.i.a("Callable skipped the worker queue.");
        }
        t4Var.run();
        return t4Var;
    }

    public final void n(Runnable runnable) throws IllegalStateException {
        i();
        t4 t4Var = new t4(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            try {
                this.f.add(t4Var);
                u4 u4Var = this.d;
                if (u4Var == null) {
                    u4 u4Var2 = new u4(this, "Measurement Network", this.f);
                    this.d = u4Var2;
                    u4Var2.setUncaughtExceptionHandler(this.h);
                    this.d.start();
                } else {
                    u4Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(Runnable runnable) throws IllegalStateException {
        i();
        r(new t4(this, runnable, false, "Task exception on worker thread"));
    }

    public final void p(Runnable runnable) throws IllegalStateException {
        i();
        r(new t4(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean q() {
        return Thread.currentThread() == this.c;
    }

    public final void r(t4 t4Var) {
        synchronized (this.i) {
            try {
                this.e.add(t4Var);
                u4 u4Var = this.c;
                if (u4Var == null) {
                    u4 u4Var2 = new u4(this, "Measurement Worker", this.e);
                    this.c = u4Var2;
                    u4Var2.setUncaughtExceptionHandler(this.g);
                    this.c.start();
                } else {
                    u4Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
