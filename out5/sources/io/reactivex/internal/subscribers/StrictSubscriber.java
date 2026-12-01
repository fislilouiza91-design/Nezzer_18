package io.reactivex.internal.subscribers;

import androidx.credentials.e;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oz1.d;
import uu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StrictSubscriber<T> extends AtomicInteger implements g<T>, d {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final oz1.c<? super T> downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<d> upstream = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public StrictSubscriber(oz1.c<? super T> cVar) {
        this.downstream = cVar;
    }

    @Override // oz1.d
    public void cancel() {
        if (this.done) {
            return;
        }
        SubscriptionHelper.cancel(this.upstream);
    }

    @Override // oz1.c
    public void onComplete() {
        this.done = true;
        io.reactivex.internal.util.d.b(this.downstream, this, this.error);
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        this.done = true;
        io.reactivex.internal.util.d.d(this.downstream, th, this, this.error);
    }

    @Override // oz1.c
    public void onNext(T t) {
        io.reactivex.internal.util.d.f(this.downstream, t, this, this.error);
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dVar);
        } else {
            dVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // oz1.d
    public void request(long j) {
        if (j > 0) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
        } else {
            cancel();
            onError(new IllegalArgumentException(e.b(j, "§3.9 violated: positive request amount required but it was ")));
        }
    }
}
