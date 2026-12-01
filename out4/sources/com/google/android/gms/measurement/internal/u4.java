package com.google.android.gms.measurement.internal;

import android.os.Process;
import androidx.annotation.GuardedBy;
import java.util.AbstractQueue;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u4 extends Thread {
    public final Object a;
    public final AbstractQueue b;

    @GuardedBy("threadLifeCycleLock")
    public boolean c = false;
    public final /* synthetic */ v4 d;

    /* JADX WARN: Multi-variable type inference failed */
    public u4(v4 v4Var, String str, BlockingQueue blockingQueue) {
        this.d = v4Var;
        com.google.android.gms.common.internal.g.i(blockingQueue);
        this.a = new Object();
        this.b = (AbstractQueue) blockingQueue;
        setName(str);
    }

    public final void a() {
        synchronized (this.a) {
            this.a.notifyAll();
        }
    }

    public final void b() {
        synchronized (this.d.i) {
            try {
                if (!this.c) {
                    this.d.j.release();
                    this.d.i.notifyAll();
                    v4 v4Var = this.d;
                    if (this == v4Var.c) {
                        v4Var.c = null;
                    } else if (this == v4Var.d) {
                        v4Var.d = null;
                    } else {
                        p3 p3Var = v4Var.a.i;
                        x4.k(p3Var);
                        p3Var.f.a("Current scheduler thread is neither worker nor network");
                    }
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.d.j.acquire();
                z = true;
            } catch (InterruptedException e) {
                p3 p3Var = this.d.a.i;
                x4.k(p3Var);
                p3Var.i.b(e, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                t4 t4Var = (t4) this.b.poll();
                if (t4Var != null) {
                    Process.setThreadPriority(true != t4Var.b ? 10 : threadPriority);
                    t4Var.run();
                } else {
                    synchronized (this.a) {
                        if (this.b.peek() == null) {
                            this.d.getClass();
                            try {
                                this.a.wait(30000L);
                            } catch (InterruptedException e2) {
                                p3 p3Var2 = this.d.a.i;
                                x4.k(p3Var2);
                                p3Var2.i.b(e2, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.d.i) {
                        if (this.b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
