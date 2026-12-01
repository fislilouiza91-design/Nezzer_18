package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableRangeLong$RangeConditionalSubscription extends FlowableRangeLong$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final av1.a<? super Long> downstream;

    public FlowableRangeLong$RangeConditionalSubscription(av1.a<? super Long> aVar, long j12, long j13) {
        super(j12, j13);
        this.downstream = aVar;
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    public void fastPath() {
        long j12 = this.end;
        av1.a<? super Long> aVar = this.downstream;
        for (long j13 = this.index; j13 != j12; j13++) {
            if (this.cancelled) {
                return;
            }
            aVar.tryOnNext(Long.valueOf(j13));
        }
        if (this.cancelled) {
            return;
        }
        aVar.onComplete();
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    public void slowPath(long j12) {
        long j13 = this.end;
        long j14 = this.index;
        av1.a<? super Long> aVar = this.downstream;
        do {
            long j15 = 0;
            while (true) {
                if (j15 == j12 || j14 == j13) {
                    if (j14 == j13) {
                        if (this.cancelled) {
                            return;
                        }
                        aVar.onComplete();
                        return;
                    } else {
                        j12 = get();
                        if (j15 == j12) {
                            break;
                        }
                    }
                } else {
                    if (this.cancelled) {
                        return;
                    }
                    if (aVar.tryOnNext(Long.valueOf(j14))) {
                        j15++;
                    }
                    j14++;
                }
            }
            this.index = j14;
            j12 = addAndGet(-j15);
        } while (j12 != 0);
    }
}
