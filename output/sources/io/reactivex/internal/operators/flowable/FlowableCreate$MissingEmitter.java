package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableCreate$MissingEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 3776720187248809713L;

    public FlowableCreate$MissingEmitter(oz1.c<? super T> cVar) {
        super(cVar);
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter, uu1.d
    public void onNext(T t7) {
        long j12;
        if (isCancelled()) {
            return;
        }
        if (t7 == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        this.downstream.onNext(t7);
        do {
            j12 = get();
            if (j12 == 0) {
                return;
            }
        } while (!compareAndSet(j12, j12 - 1));
    }
}
