package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m<T> implements uu1.g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlowableSamplePublisher$SamplePublisherSubscriber<T> f56139a;

    public m(FlowableSamplePublisher$SamplePublisherSubscriber<T> flowableSamplePublisher$SamplePublisherSubscriber) {
        this.f56139a = flowableSamplePublisher$SamplePublisherSubscriber;
    }

    @Override // oz1.c
    public final void onComplete() {
        this.f56139a.complete();
    }

    @Override // oz1.c
    public final void onError(Throwable th2) {
        this.f56139a.error(th2);
    }

    @Override // oz1.c
    public final void onNext(Object obj) {
        this.f56139a.run();
    }

    @Override // oz1.c
    public final void onSubscribe(oz1.d dVar) {
        this.f56139a.setOther(dVar);
    }
}
