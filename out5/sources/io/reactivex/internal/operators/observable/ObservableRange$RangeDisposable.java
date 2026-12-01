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

    public ObservableRange$RangeDisposable(uu1.q<? super Integer> qVar, long j, long j2) {
        this.downstream = qVar;
        this.index = j;
        this.end = j2;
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
    public int requestFusion(int i) {
        if ((i & 1) == 0) {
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
        long j = this.end;
        for (long j2 = this.index; j2 != j && get() == 0; j2++) {
            qVar.onNext(Integer.valueOf((int) j2));
        }
        if (get() == 0) {
            lazySet(1);
            qVar.onComplete();
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, av1.g
    @Nullable
    public Integer poll() throws Exception {
        long j = this.index;
        if (j != this.end) {
            this.index = 1 + j;
            return Integer.valueOf((int) j);
        }
        lazySet(1);
        return null;
    }
}
