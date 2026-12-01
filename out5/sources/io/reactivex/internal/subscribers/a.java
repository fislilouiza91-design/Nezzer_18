package io.reactivex.internal.subscribers;

import av1.d;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<T, R> implements av1.a<T>, d<R> {
    public final av1.a<? super R> a;
    public oz1.d b;
    public d<T> c;
    public boolean d;
    public int e;

    public a(av1.a<? super R> aVar) {
        this.a = aVar;
    }

    @Override // oz1.d
    public final void cancel() {
        this.b.cancel();
    }

    @Override // av1.g
    public final void clear() {
        this.c.clear();
    }

    @Override // av1.g
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // av1.g
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // oz1.c
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // oz1.c
    public final void onError(Throwable th) {
        if (this.d) {
            bv1.a.b(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // oz1.c
    public final void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.b, dVar)) {
            this.b = dVar;
            if (dVar instanceof d) {
                this.c = (d) dVar;
            }
            this.a.onSubscribe(this);
        }
    }

    @Override // oz1.d
    public final void request(long j) {
        this.b.request(j);
    }

    @Override // av1.c
    public int requestFusion(int i) {
        d<T> dVar = this.c;
        if (dVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = dVar.requestFusion(i);
        if (iRequestFusion == 0) {
            return iRequestFusion;
        }
        this.e = iRequestFusion;
        return iRequestFusion;
    }
}
