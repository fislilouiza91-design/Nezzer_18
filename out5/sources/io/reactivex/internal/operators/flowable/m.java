package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m<T> implements uu1.g<Object> {
    public final FlowableSamplePublisher$SamplePublisherSubscriber<T> a;

    public m(FlowableSamplePublisher$SamplePublisherSubscriber<T> flowableSamplePublisher$SamplePublisherSubscriber) {
        this.a = flowableSamplePublisher$SamplePublisherSubscriber;
    }

    @Override // oz1.c
    public final void onComplete() {
        this.a.complete();
    }

    @Override // oz1.c
    public final void onError(Throwable th) {
        this.a.error(th);
    }

    @Override // oz1.c
    public final void onNext(Object obj) {
        this.a.run();
    }

    @Override // oz1.c
    public final void onSubscribe(oz1.d dVar) {
        this.a.setOther(dVar);
    }
}
