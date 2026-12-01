package io.reactivex.internal.observers;

import com.google.android.gms.common.internal.w;
import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import uu1.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e<T, U, V> implements q<T> {
    public final AtomicInteger a = new AtomicInteger();
    public final io.reactivex.observers.c b;
    public final MpscLinkedQueue c;
    public volatile boolean d;
    public volatile boolean e;

    public e(io.reactivex.observers.c cVar, MpscLinkedQueue mpscLinkedQueue) {
        this.b = cVar;
        this.c = mpscLinkedQueue;
    }

    public abstract void a(io.reactivex.observers.c cVar, Object obj);

    public final boolean b() {
        return this.a.getAndIncrement() == 0;
    }

    public final void c(Object obj, io.reactivex.disposables.b bVar) {
        AtomicInteger atomicInteger = this.a;
        int i = atomicInteger.get();
        io.reactivex.observers.c cVar = this.b;
        MpscLinkedQueue mpscLinkedQueue = this.c;
        if (i != 0 || !atomicInteger.compareAndSet(0, 1)) {
            mpscLinkedQueue.offer(obj);
            if (!b()) {
                return;
            }
        } else if (mpscLinkedQueue.isEmpty()) {
            a(cVar, obj);
            if (atomicInteger.addAndGet(-1) == 0) {
                return;
            }
        } else {
            mpscLinkedQueue.offer(obj);
        }
        w.c(mpscLinkedQueue, cVar, bVar, this);
    }
}
