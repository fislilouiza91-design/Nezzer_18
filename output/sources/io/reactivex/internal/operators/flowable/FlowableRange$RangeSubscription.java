package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableRange$RangeSubscription extends FlowableRange$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final oz1.c<? super Integer> downstream;

    public FlowableRange$RangeSubscription(oz1.c<? super Integer> cVar, int i12, int i13) {
        super(i12, i13);
        this.downstream = cVar;
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
    public void fastPath() {
        int i12 = this.end;
        oz1.c<? super Integer> cVar = this.downstream;
        for (int i13 = this.index; i13 != i12; i13++) {
            if (this.cancelled) {
                return;
            }
            cVar.onNext(Integer.valueOf(i13));
        }
        if (this.cancelled) {
            return;
        }
        cVar.onComplete();
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
    public void slowPath(long j12) {
        int i12 = this.end;
        int i13 = this.index;
        oz1.c<? super Integer> cVar = this.downstream;
        do {
            long j13 = 0;
            while (true) {
                if (j13 == j12 || i13 == i12) {
                    if (i13 == i12) {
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
                    cVar.onNext(Integer.valueOf(i13));
                    j13++;
                    i13++;
                }
            }
            this.index = i13;
            j12 = addAndGet(-j13);
        } while (j12 != 0);
    }
}
