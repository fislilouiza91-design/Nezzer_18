package com.taobao.tao.messagekit.core.model;

import com.taobao.tao.messagekit.core.utils.MsgLog;
import io.reactivex.BackpressureStrategy;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.f;
import io.reactivex.subjects.PublishSubject;
import uu1.e;
import uu1.l;
import uu1.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Pipe<T> implements q<T> {
    private PublishSubject<T> subject = new PublishSubject<>();

    public e<T> getObservable() {
        PublishSubject<T> publishSubject = this.subject;
        BackpressureStrategy backpressureStrategy = BackpressureStrategy.BUFFER;
        publishSubject.getClass();
        f fVar = new f(publishSubject);
        int i = l.a.a[backpressureStrategy.ordinal()];
        if (i == 1) {
            return new FlowableOnBackpressureDrop(fVar);
        }
        if (i == 2) {
            return new FlowableOnBackpressureLatest(fVar);
        }
        if (i == 3) {
            return fVar;
        }
        if (i == 4) {
            return new FlowableOnBackpressureError(fVar);
        }
        int i2 = e.a;
        a.c(i2, "capacity");
        return new FlowableOnBackpressureBuffer(fVar, i2);
    }

    @Override // uu1.q
    public void onComplete() {
    }

    @Override // uu1.q
    public void onError(Throwable th) {
        th.printStackTrace();
        MsgLog.e("Pipe", th, new Object[0]);
    }

    @Override // uu1.q
    public void onNext(T t) {
        try {
            this.subject.onNext(t);
        } catch (Exception e) {
            onError(e);
        }
    }

    @Override // uu1.q
    public void onSubscribe(b bVar) {
    }
}
