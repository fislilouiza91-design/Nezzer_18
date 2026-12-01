package io.reactivex.internal.operators.single;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;
import uu1.q;
import uu1.t;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleFlatMapIterableObservable$FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements t<T> {
    private static final long serialVersionUID = -8938804753851907758L;
    volatile boolean cancelled;
    final q<? super R> downstream;
    volatile Iterator<? extends R> it;
    final h<? super T, ? extends Iterable<? extends R>> mapper;
    boolean outputFused;
    io.reactivex.disposables.b upstream;

    public SingleFlatMapIterableObservable$FlatMapIterableObserver(q<? super R> qVar, h<? super T, ? extends Iterable<? extends R>> hVar) {
        this.downstream = qVar;
        this.mapper = hVar;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    public void clear() {
        this.it = null;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    public boolean isEmpty() {
        return this.it == null;
    }

    @Override // uu1.t
    public void onError(Throwable th2) {
        this.upstream = DisposableHelper.DISPOSED;
        this.downstream.onError(th2);
    }

    @Override // uu1.t
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uu1.t
    public void onSuccess(T t7) {
        q<? super R> qVar = this.downstream;
        try {
            Iterator<? extends R> it = this.mapper.apply(t7).iterator();
            if (!it.hasNext()) {
                qVar.onComplete();
                return;
            }
            if (this.outputFused) {
                this.it = it;
                qVar.onNext(null);
                qVar.onComplete();
                return;
            }
            while (!this.cancelled) {
                try {
                    qVar.onNext(it.next());
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            qVar.onComplete();
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.a(th2);
                        qVar.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.a(th3);
                    qVar.onError(th3);
                    return;
                }
            }
        } catch (Throwable th4) {
            io.reactivex.exceptions.a.a(th4);
            this.downstream.onError(th4);
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    @Nullable
    public R poll() throws Exception {
        Iterator<? extends R> it = this.it;
        if (it == null) {
            return null;
        }
        R next = it.next();
        io.reactivex.internal.functions.a.b(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.it = null;
        }
        return next;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.c
    public int requestFusion(int i12) {
        if ((i12 & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }
}
