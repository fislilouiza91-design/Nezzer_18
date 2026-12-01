package io.reactivex.internal.schedulers;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ExecutorScheduler$ExecutorWorker$InterruptibleRunnable extends AtomicInteger implements Runnable, io.reactivex.disposables.b {
    static final int FINISHED = 2;
    static final int INTERRUPTED = 4;
    static final int INTERRUPTING = 3;
    static final int READY = 0;
    static final int RUNNING = 1;
    private static final long serialVersionUID = -3603436687413320876L;
    final Runnable run;
    final zu1.a tasks;
    volatile Thread thread;

    public ExecutorScheduler$ExecutorWorker$InterruptibleRunnable(Runnable runnable, zu1.a aVar) {
        this.run = runnable;
        this.tasks = aVar;
    }

    public void cleanup() {
        zu1.a aVar = this.tasks;
        if (aVar != null) {
            aVar.c(this);
        }
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        while (true) {
            int i12 = get();
            if (i12 >= 2) {
                return;
            }
            if (i12 == 0) {
                if (compareAndSet(0, 4)) {
                    cleanup();
                    return;
                }
            } else if (compareAndSet(1, 3)) {
                Thread thread = this.thread;
                if (thread != null) {
                    thread.interrupt();
                    this.thread = null;
                }
                set(4);
                cleanup();
                return;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() >= 2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (get() == 0) {
            this.thread = Thread.currentThread();
            if (!compareAndSet(0, 1)) {
                this.thread = null;
                return;
            }
            try {
                this.run.run();
                this.thread = null;
                if (compareAndSet(1, 2)) {
                }
            } finally {
                this.thread = null;
                if (compareAndSet(1, 2)) {
                    cleanup();
                } else {
                    while (get() == 3) {
                        Thread.yield();
                    }
                    Thread.interrupted();
                }
            }
        }
    }
}
