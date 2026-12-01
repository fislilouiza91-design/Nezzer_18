package com.taobao.tao.messagekit.core.model;

import com.taobao.message.ripple.constant.RippleMonitorConstants;
import cv1.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.operators.observable.c;
import io.reactivex.internal.operators.observable.k;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import uu1.l;
import uu1.r;
import yu1.g;
import yu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PausableBuffer<T> {
    private l<T> observable;
    private long timespan;
    private b subscription = null;
    private PublishSubject<T> subject = new PublishSubject<>();

    public PausableBuffer<T> buffer(long j) {
        this.timespan = j;
        return this;
    }

    public PausableBuffer<T> from(l<T> lVar) {
        this.observable = lVar;
        return this;
    }

    public void subscribe(final g<List<T>> gVar) {
        l<T> lVar = this.observable;
        if (lVar == null) {
            return;
        }
        lVar.h((g<? super T>) new g<T>() { // from class: com.taobao.tao.messagekit.core.model.PausableBuffer.1
            @Override // yu1.g
            public void accept(T t) throws Exception {
                if (PausableBuffer.this.subscription == null) {
                    PausableBuffer pausableBuffer = PausableBuffer.this;
                    PublishSubject publishSubject = pausableBuffer.subject;
                    long j = PausableBuffer.this.timespan;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    publishSubject.getClass();
                    r rVar = a.a;
                    Callable callableAsCallable = ArrayListSupplier.asCallable();
                    io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
                    io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
                    io.reactivex.internal.functions.a.b(callableAsCallable, "bufferSupplier is null");
                    io.reactivex.internal.functions.a.c(Integer.MAX_VALUE, RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT);
                    pausableBuffer.subscription = new k(new c(publishSubject, j, j, rVar, callableAsCallable), new i<List<T>>() { // from class: com.taobao.tao.messagekit.core.model.PausableBuffer.1.1
                        @Override // yu1.i
                        public boolean test(List<T> list) throws Exception {
                            if (list.size() > 0 || PausableBuffer.this.subscription == null) {
                                return true;
                            }
                            PausableBuffer.this.subscription.dispose();
                            PausableBuffer.this.subscription = null;
                            return false;
                        }
                    }).h(gVar);
                }
                PausableBuffer.this.subject.onNext(t);
            }
        });
    }
}
