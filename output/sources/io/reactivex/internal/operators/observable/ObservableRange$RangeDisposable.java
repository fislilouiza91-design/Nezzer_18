package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableRange$RangeDisposable extends BasicIntQueueDisposable<Integer> {
    private static final long serialVersionUID = 396518478098735504L;
    final uu1.q<? super Integer> downstream;
    final long end;
    boolean fused;
    long index;

    public ObservableRange$RangeDisposable(uu1.q<? super Integer> qVar, long j12, long j13) {
        this.downstream = qVar;
        this.index = j12;
        this.end = j13;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    public void clear() {
        this.index = this.end;
        lazySet(1);
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public void dispose() {
        set(1);
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, io.reactivex.disposables.b
    public boolean isDisposed() {
        return get() != 0;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    public boolean isEmpty() {
        return this.index == this.end;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.c
    public int requestFusion(int i12) {
        if ((i12 & 1) == 0) {
            return 0;
        }
        this.fused = true;
        return 1;
    }

    public void run() {
        if (this.fused) {
            return;
        }
        uu1.q<? super Integer> qVar = this.downstream;
        long j12 = this.end;
        for (long j13 = this.index; j13 != j12 && get() == 0; j13++) {
            qVar.onNext(Integer.valueOf((int) j13));
        }
        if (get() == 0) {
            lazySet(1);
            qVar.onComplete();
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    @Nullable
    public Integer poll() throws Exception {
        long j12 = this.index;
        if (j12 != this.end) {
            this.index = 1 + j12;
            return Integer.valueOf((int) j12);
        }
        lazySet(1);
        return null;
    }
}
