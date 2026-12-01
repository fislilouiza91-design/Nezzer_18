package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableFromArray$ArrayConditionalSubscription<T> extends FlowableFromArray$BaseArraySubscription<T> {
    private static final long serialVersionUID = 2587302975077663557L;
    final av1.a<? super T> downstream;

    public FlowableFromArray$ArrayConditionalSubscription(av1.a<? super T> aVar, T[] tArr) {
        super(tArr);
        this.downstream = aVar;
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    public void fastPath() {
        T[] tArr = this.array;
        int length = tArr.length;
        av1.a<? super T> aVar = this.downstream;
        for (int i12 = this.index; i12 != length; i12++) {
            if (this.cancelled) {
                return;
            }
            T t7 = tArr[i12];
            if (t7 == null) {
                aVar.onError(new NullPointerException(androidx.core.os.l.c(i12, "The element at index ", " is null")));
                return;
            }
            aVar.tryOnNext(t7);
        }
        if (this.cancelled) {
            return;
        }
        aVar.onComplete();
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    public void slowPath(long j12) {
        T[] tArr = this.array;
        int length = tArr.length;
        int i12 = this.index;
        av1.a<? super T> aVar = this.downstream;
        do {
            long j13 = 0;
            while (true) {
                if (j13 == j12 || i12 == length) {
                    if (i12 == length) {
                        if (this.cancelled) {
                            return;
                        }
                        aVar.onComplete();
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
                        aVar.onError(new NullPointerException(androidx.core.os.l.c(i12, "The element at index ", " is null")));
                        return;
                    } else {
                        if (aVar.tryOnNext(t7)) {
                            j13++;
                        }
                        i12++;
                    }
                }
            }
            this.index = i12;
            j12 = addAndGet(-j13);
        } while (j12 != 0);
    }
}
