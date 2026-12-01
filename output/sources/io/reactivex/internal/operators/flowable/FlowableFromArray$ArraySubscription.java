package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableFromArray$ArraySubscription<T> extends FlowableFromArray$BaseArraySubscription<T> {
    private static final long serialVersionUID = 2587302975077663557L;
    final oz1.c<? super T> downstream;

    public FlowableFromArray$ArraySubscription(oz1.c<? super T> cVar, T[] tArr) {
        super(tArr);
        this.downstream = cVar;
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    public void fastPath() {
        T[] tArr = this.array;
        int length = tArr.length;
        oz1.c<? super T> cVar = this.downstream;
        for (int i12 = this.index; i12 != length; i12++) {
            if (this.cancelled) {
                return;
            }
            T t7 = tArr[i12];
            if (t7 == null) {
                cVar.onError(new NullPointerException(androidx.core.os.l.c(i12, "The element at index ", " is null")));
                return;
            }
            cVar.onNext(t7);
        }
        if (this.cancelled) {
            return;
        }
        cVar.onComplete();
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    public void slowPath(long j12) {
        T[] tArr = this.array;
        int length = tArr.length;
        int i12 = this.index;
        oz1.c<? super T> cVar = this.downstream;
        do {
            long j13 = 0;
            while (true) {
                if (j13 == j12 || i12 == length) {
                    if (i12 == length) {
                        if (this.cancelled) {
                            return;
                        }
                        cVar.onComplete();
                        return;
                    } else {
                        j12 = get();
                        if (j13 == j12) {
                            break;
                        }
                    }
                } else {
                    if (this.cancelled) {
                        return;
                    }
                    T t7 = tArr[i12];
                    if (t7 == null) {
                        cVar.onError(new NullPointerException(androidx.core.os.l.c(i12, "The element at index ", " is null")));
                        return;
                    } else {
                        cVar.onNext(t7);
                        j13++;
                        i12++;
                    }
                }
            }
            this.index = i12;
            j12 = addAndGet(-j13);
        } while (j12 != 0);
    }
}
