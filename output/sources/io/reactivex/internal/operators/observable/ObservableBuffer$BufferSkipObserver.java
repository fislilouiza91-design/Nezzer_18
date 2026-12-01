package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableBuffer$BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -8223395059921494546L;
    final Callable<U> bufferSupplier;
    final ArrayDeque<U> buffers = new ArrayDeque<>();
    final int count;
    final uu1.q<? super U> downstream;
    long index;
    final int skip;
    io.reactivex.disposables.b upstream;

    public ObservableBuffer$BufferSkipObserver(uu1.q<? super U> qVar, int i12, int i13, Callable<U> callable) {
        this.downstream = qVar;
        this.count = i12;
        this.skip = i13;
        this.bufferSupplier = callable;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // uu1.q
    public void onComplete() {
        while (!this.buffers.isEmpty()) {
            this.downstream.onNext(this.buffers.poll());
        }
        this.downstream.onComplete();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        this.buffers.clear();
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        long j12 = this.index;
        this.index = 1 + j12;
        if (j12 % ((long) this.skip) == 0) {
            try {
                U uCall = this.bufferSupplier.call();
                io.reactivex.internal.functions.a.b(uCall, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                this.buffers.offer(uCall);
            } catch (Throwable th2) {
                this.buffers.clear();
                this.upstream.dispose();
                this.downstream.onError(th2);
                return;
            }
        }
        Iterator<U> it = this.buffers.iterator();
        while (it.hasNext()) {
            U next = it.next();
            next.add(t7);
            if (this.count <= next.size()) {
                it.remove();
                this.downstream.onNext(next);
            }
        }
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
