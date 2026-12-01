package io.reactivex.internal.operators.flowable;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableFromIterable$IteratorSubscription<T> extends FlowableFromIterable$BaseRangeSubscription<T> {
    private static final long serialVersionUID = -6022804456014692607L;
    final oz1.c<? super T> downstream;

    public FlowableFromIterable$IteratorSubscription(oz1.c<? super T> cVar, Iterator<? extends T> it) {
        super(it);
        this.downstream = cVar;
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
    public void fastPath() {
        Iterator<? extends T> it = this.it;
        oz1.c<? super T> cVar = this.downstream;
        while (!this.cancelled) {
            try {
                T next = it.next();
                if (this.cancelled) {
                    return;
                }
                if (next == null) {
                    cVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                    return;
                }
                cVar.onNext(next);
                if (this.cancelled) {
                    return;
                }
                try {
                    if (!it.hasNext()) {
                        if (this.cancelled) {
                            return;
                        }
                        cVar.onComplete();
                        return;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.a(th2);
                    cVar.onError(th2);
                    return;
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.a(th3);
                cVar.onError(th3);
                return;
            }
        }
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
    public void slowPath(long j12) {
        Iterator<? extends T> it = this.it;
        oz1.c<? super T> cVar = this.downstream;
        do {
            long j13 = 0;
            while (true) {
                if (j13 == j12) {
                    j12 = get();
                    if (j13 == j12) {
                        break;
                    }
                } else {
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        T next = it.next();
                        if (this.cancelled) {
                            return;
                        }
                        if (next == null) {
                            cVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        cVar.onNext(next);
                        if (this.cancelled) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                if (this.cancelled) {
                                    return;
                                }
                                cVar.onComplete();
                                return;
                            }
                            j13++;
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.a(th2);
                            cVar.onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.a(th3);
                        cVar.onError(th3);
                        return;
                    }
                }
            }
            j12 = addAndGet(-j13);
        } while (j12 != 0);
    }
}
