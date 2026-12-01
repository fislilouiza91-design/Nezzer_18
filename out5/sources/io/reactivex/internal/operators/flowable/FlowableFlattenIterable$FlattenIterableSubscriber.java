package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableFlattenIterable$FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements uu1.g<T> {
    private static final long serialVersionUID = -3096000382929934955L;
    volatile boolean cancelled;
    int consumed;
    Iterator<? extends R> current;
    volatile boolean done;
    final oz1.c<? super R> downstream;
    int fusionMode;
    final int limit;
    final yu1.h<? super T, ? extends Iterable<? extends R>> mapper;
    final int prefetch;
    av1.g<T> queue;
    oz1.d upstream;
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();

    public FlowableFlattenIterable$FlattenIterableSubscriber(oz1.c<? super R> cVar, yu1.h<? super T, ? extends Iterable<? extends R>> hVar, int i) {
        this.downstream = cVar;
        this.mapper = hVar;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, oz1.c<?> cVar, av1.g<?> gVar) {
        if (this.cancelled) {
            this.current = null;
            gVar.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        if (this.error.get() == null) {
            if (!z2) {
                return false;
            }
            cVar.onComplete();
            return true;
        }
        Throwable thB = ExceptionHelper.b(this.error);
        this.current = null;
        gVar.clear();
        cVar.onError(thB);
        return true;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    public void clear() {
        this.current = null;
        this.queue.clear();
    }

    public void consumedOne(boolean z) {
        if (z) {
            int i = this.consumed + 1;
            if (i != this.limit) {
                this.consumed = i;
            } else {
                this.consumed = 0;
                this.upstream.request(i);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0127 A[PHI: r6
      0x0127: PHI (r6v4 java.util.Iterator<? extends R>) = (r6v3 java.util.Iterator<? extends R>), (r6v6 java.util.Iterator<? extends R>) binds: [B:31:0x0081, B:68:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x012e A[SYNTHETIC] */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        oz1.c<?> cVar = this.downstream;
        av1.g<T> gVar = this.queue;
        boolean z = this.fusionMode != 1;
        Iterator<? extends R> it = this.current;
        int iAddAndGet = 1;
        while (true) {
            if (it == null) {
                boolean z2 = this.done;
                try {
                    T tPoll = gVar.poll();
                    if (checkTerminated(z2, tPoll == null, cVar, gVar)) {
                        return;
                    }
                    if (tPoll != null) {
                        try {
                            it = this.mapper.apply(tPoll).iterator();
                            if (it.hasNext()) {
                                this.current = it;
                            } else {
                                consumedOne(z);
                                it = null;
                            }
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.a(th);
                            this.upstream.cancel();
                            ExceptionHelper.a(this.error, th);
                            cVar.onError(ExceptionHelper.b(this.error));
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.a(th2);
                    this.upstream.cancel();
                    ExceptionHelper.a(this.error, th2);
                    Throwable thB = ExceptionHelper.b(this.error);
                    this.current = null;
                    gVar.clear();
                    cVar.onError(thB);
                    return;
                }
            }
            if (it != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (j2 != j) {
                    if (checkTerminated(this.done, false, cVar, gVar)) {
                        return;
                    }
                    try {
                        R next = it.next();
                        io.reactivex.internal.functions.a.b(next, "The iterator returned a null value");
                        cVar.onNext(next);
                        if (checkTerminated(this.done, false, cVar, gVar)) {
                            return;
                        }
                        j2++;
                        try {
                            if (!it.hasNext()) {
                                consumedOne(z);
                                this.current = null;
                                it = null;
                                break;
                            }
                        } catch (Throwable th3) {
                            io.reactivex.exceptions.a.a(th3);
                            this.current = null;
                            this.upstream.cancel();
                            ExceptionHelper.a(this.error, th3);
                            cVar.onError(ExceptionHelper.b(this.error));
                            return;
                        }
                    } catch (Throwable th4) {
                        io.reactivex.exceptions.a.a(th4);
                        this.current = null;
                        this.upstream.cancel();
                        ExceptionHelper.a(this.error, th4);
                        cVar.onError(ExceptionHelper.b(this.error));
                        return;
                    }
                }
                if (j2 == j) {
                    if (checkTerminated(this.done, gVar.isEmpty() && it == null, cVar, gVar)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j2);
                }
                if (it != null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            } else {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    public boolean isEmpty() {
        return this.current == null && this.queue.isEmpty();
    }

    @Override // oz1.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        if (this.done || !ExceptionHelper.a(this.error, th)) {
            bv1.a.b(th);
        } else {
            this.done = true;
            drain();
        }
    }

    @Override // oz1.c
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        if (this.fusionMode != 0 || this.queue.offer(t)) {
            drain();
        } else {
            onError(new MissingBackpressureException("Queue is full?!"));
        }
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            if (dVar instanceof av1.d) {
                av1.d dVar2 = (av1.d) dVar;
                int iRequestFusion = dVar2.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = dVar2;
                    this.downstream.onSubscribe(this);
                    dVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            dVar.request(this.prefetch);
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    @Nullable
    public R poll() throws Exception {
        Iterator<? extends R> it = this.current;
        while (it == null) {
            T tPoll = this.queue.poll();
            if (tPoll != null) {
                it = this.mapper.apply(tPoll).iterator();
                if (it.hasNext()) {
                    this.current = it;
                    break;
                }
                it = null;
            } else {
                return null;
            }
        }
        R next = it.next();
        io.reactivex.internal.functions.a.b(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.current = null;
        }
        return next;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            io.reactivex.internal.util.b.a(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.c
    public int requestFusion(int i) {
        return ((i & 1) == 0 || this.fusionMode != 1) ? 0 : 1;
    }
}
