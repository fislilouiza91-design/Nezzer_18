package io.reactivex.internal.operators.flowable;

import com.google.android.gms.common.internal.w;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableBuffer$PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements uu1.g<T>, oz1.d, yu1.e {
    private static final long serialVersionUID = -7370244972039324525L;
    final Callable<C> bufferSupplier;
    volatile boolean cancelled;
    boolean done;
    final oz1.c<? super C> downstream;
    int index;
    long produced;
    final int size;
    final int skip;
    oz1.d upstream;
    final AtomicBoolean once = new AtomicBoolean();
    final ArrayDeque<C> buffers = new ArrayDeque<>();

    public FlowableBuffer$PublisherBufferOverlappingSubscriber(oz1.c<? super C> cVar, int i, int i2, Callable<C> callable) {
        this.downstream = cVar;
        this.size = i;
        this.skip = i2;
        this.bufferSupplier = callable;
    }

    @Override // oz1.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    @Override // yu1.e
    public boolean getAsBoolean() {
        return this.cancelled;
    }

    @Override // oz1.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        long j = this.produced;
        if (j != 0) {
            io.reactivex.internal.util.b.g(this, j);
        }
        oz1.c<? super C> cVar = this.downstream;
        ArrayDeque<C> arrayDeque = this.buffers;
        if (arrayDeque.isEmpty()) {
            cVar.onComplete();
            return;
        }
        FlowableBuffer$PublisherBufferOverlappingSubscriber<T, C> flowableBuffer$PublisherBufferOverlappingSubscriber = this;
        if (w.d(get(), cVar, arrayDeque, flowableBuffer$PublisherBufferOverlappingSubscriber, this)) {
            return;
        }
        while (true) {
            long j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                return;
            }
            long j3 = Long.MIN_VALUE | j2;
            if (compareAndSet(j2, j3)) {
                if (j2 != 0) {
                    w.d(j3, cVar, arrayDeque, flowableBuffer$PublisherBufferOverlappingSubscriber, this);
                    return;
                }
                return;
            }
            flowableBuffer$PublisherBufferOverlappingSubscriber = this;
        }
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        if (this.done) {
            bv1.a.b(th);
            return;
        }
        this.done = true;
        this.buffers.clear();
        this.downstream.onError(th);
    }

    @Override // oz1.c
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        ArrayDeque<C> arrayDeque = this.buffers;
        int i = this.index;
        int i2 = i + 1;
        if (i == 0) {
            try {
                C cCall = this.bufferSupplier.call();
                io.reactivex.internal.functions.a.b(cCall, "The bufferSupplier returned a null buffer");
                arrayDeque.offer(cCall);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                cancel();
                onError(th);
                return;
            }
        }
        Collection collection = (Collection) arrayDeque.peek();
        if (collection != null && collection.size() + 1 == this.size) {
            arrayDeque.poll();
            collection.add(t);
            this.produced++;
            this.downstream.onNext(collection);
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).add(t);
        }
        if (i2 == this.skip) {
            i2 = 0;
        }
        this.index = i2;
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // oz1.d
    public void request(long j) {
        long j2;
        if (SubscriptionHelper.validate(j)) {
            oz1.c<? super C> cVar = this.downstream;
            ArrayDeque<C> arrayDeque = this.buffers;
            do {
                j2 = get();
            } while (!compareAndSet(j2, io.reactivex.internal.util.b.c(Long.MAX_VALUE & j2, j) | (j2 & Long.MIN_VALUE)));
            if (j2 == Long.MIN_VALUE) {
                w.d(j | Long.MIN_VALUE, cVar, arrayDeque, this, this);
                return;
            }
            if (this.once.get() || !this.once.compareAndSet(false, true)) {
                this.upstream.request(io.reactivex.internal.util.b.f(this.skip, j));
            } else {
                this.upstream.request(io.reactivex.internal.util.b.c(this.size, io.reactivex.internal.util.b.f(this.skip, j - 1)));
            }
        }
    }
}
