package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableRepeatWhen$RepeatWhenObserver<T> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 802743776666017014L;
    volatile boolean active;
    final uu1.q<? super T> downstream;
    final io.reactivex.subjects.b<Object> signaller;
    final uu1.o<T> source;
    final AtomicInteger wip = new AtomicInteger();
    final AtomicThrowable error = new AtomicThrowable();
    final ObservableRepeatWhen$RepeatWhenObserver<T>.InnerRepeatObserver inner = new InnerRepeatObserver();
    final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();

    public final class InnerRepeatObserver extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<Object> {
        private static final long serialVersionUID = 3254781284376480842L;

        public InnerRepeatObserver() {
        }

        @Override // uu1.q
        public void onComplete() {
            ObservableRepeatWhen$RepeatWhenObserver.this.innerComplete();
        }

        @Override // uu1.q
        public void onError(Throwable th2) {
            ObservableRepeatWhen$RepeatWhenObserver.this.innerError(th2);
        }

        @Override // uu1.q
        public void onNext(Object obj) {
            ObservableRepeatWhen$RepeatWhenObserver.this.innerNext();
        }

        @Override // uu1.q
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public ObservableRepeatWhen$RepeatWhenObserver(uu1.q<? super T> qVar, io.reactivex.subjects.b<Object> bVar, uu1.o<T> oVar) {
        this.downstream = qVar;
        this.signaller = bVar;
        this.source = oVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.inner);
    }

    public void innerComplete() {
        DisposableHelper.dispose(this.upstream);
        io.reactivex.internal.util.d.c(this.downstream, this, this.error);
    }

    public void innerError(Throwable th2) {
        DisposableHelper.dispose(this.upstream);
        io.reactivex.internal.util.d.e(this.downstream, th2, this, this.error);
    }

    public void innerNext() {
        subscribeNext();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    @Override // uu1.q
    public void onComplete() {
        DisposableHelper.replace(this.upstream, null);
        this.active = false;
        this.signaller.onNext(0);
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        DisposableHelper.dispose(this.inner);
        io.reactivex.internal.util.d.e(this.downstream, th2, this, this.error);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        io.reactivex.internal.util.d.g(this.downstream, t7, this, this.error);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.upstream, bVar);
    }

    public void subscribeNext() {
        if (this.wip.getAndIncrement() == 0) {
            while (!isDisposed()) {
                if (!this.active) {
                    this.active = true;
                    this.source.subscribe(this);
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }
}
