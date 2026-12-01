package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableTakeLast$TakeLastObserver<T> extends ArrayDeque<T> implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 7240042530241604978L;
    volatile boolean cancelled;
    final int count;
    final uu1.q<? super T> downstream;
    io.reactivex.disposables.b upstream;

    public ObservableTakeLast$TakeLastObserver(uu1.q<? super T> qVar, int i12) {
        this.downstream = qVar;
        this.count = i12;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // uu1.q
    public void onComplete() {
        uu1.q<? super T> qVar = this.downstream;
        while (!this.cancelled) {
            T tPoll = poll();
            if (tPoll == null) {
                if (this.cancelled) {
                    return;
                }
                qVar.onComplete();
                return;
            }
            qVar.onNext(tPoll);
        }
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        if (this.count == size()) {
            poll();
        }
        offer(t7);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
