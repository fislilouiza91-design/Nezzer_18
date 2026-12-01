package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableConcatArray$ConcatArraySubscriber<T> extends SubscriptionArbiter implements uu1.g<T> {
    private static final long serialVersionUID = -8158322871608889516L;
    final boolean delayError;
    final oz1.c<? super T> downstream;
    List<Throwable> errors;
    int index;
    long produced;
    final oz1.b<? extends T>[] sources;
    final AtomicInteger wip;

    public FlowableConcatArray$ConcatArraySubscriber(oz1.b<? extends T>[] bVarArr, boolean z12, oz1.c<? super T> cVar) {
        super(false);
        this.downstream = cVar;
        this.sources = bVarArr;
        this.delayError = z12;
        this.wip = new AtomicInteger();
    }

    @Override // oz1.c
    public void onComplete() {
        if (this.wip.getAndIncrement() == 0) {
            oz1.b<? extends T>[] bVarArr = this.sources;
            int length = bVarArr.length;
            int i12 = this.index;
            while (i12 != length) {
                oz1.b<? extends T> bVar = bVarArr[i12];
                if (bVar == null) {
                    NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                    if (!this.delayError) {
                        this.downstream.onError(nullPointerException);
                        return;
                    }
                    List arrayList = this.errors;
                    if (arrayList == null) {
                        arrayList = new ArrayList((length - i12) + 1);
                        this.errors = arrayList;
                    }
                    arrayList.add(nullPointerException);
                    i12++;
                } else {
                    long j12 = this.produced;
                    if (j12 != 0) {
                        this.produced = 0L;
                        produced(j12);
                    }
                    bVar.subscribe(this);
                    i12++;
                    this.index = i12;
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
            List<Throwable> list = this.errors;
            if (list == null) {
                this.downstream.onComplete();
            } else if (list.size() == 1) {
                this.downstream.onError(list.get(0));
            } else {
                this.downstream.onError(new CompositeException(list));
            }
        }
    }

    @Override // oz1.c
    public void onError(Throwable th2) {
        if (!this.delayError) {
            this.downstream.onError(th2);
            return;
        }
        List arrayList = this.errors;
        if (arrayList == null) {
            arrayList = new ArrayList((this.sources.length - this.index) + 1);
            this.errors = arrayList;
        }
        arrayList.add(th2);
        onComplete();
    }

    @Override // oz1.c
    public void onNext(T t7) {
        this.produced++;
        this.downstream.onNext(t7);
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        setSubscription(dVar);
    }
}
