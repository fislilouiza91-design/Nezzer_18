package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import uu1.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<T, R> implements q<T>, av1.b<R> {
    public final q<? super R> a;
    public io.reactivex.disposables.b b;
    public av1.b<T> c;
    public boolean d;
    public int e;

    public a(q<? super R> qVar) {
        this.a = qVar;
    }

    @Override // av1.g
    public final void clear() {
        this.c.clear();
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // av1.g
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // av1.g
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // uu1.q
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // uu1.q
    public final void onError(Throwable th) {
        if (this.d) {
            bv1.a.b(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.b, bVar)) {
            this.b = bVar;
            if (bVar instanceof av1.b) {
                this.c = (av1.b) bVar;
            }
            this.a.onSubscribe(this);
        }
    }

    @Override // av1.c
    public int requestFusion(int i) {
        av1.b<T> bVar = this.c;
        if (bVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = bVar.requestFusion(i);
        if (iRequestFusion == 0) {
            return iRequestFusion;
        }
        this.e = iRequestFusion;
        return iRequestFusion;
    }
}
