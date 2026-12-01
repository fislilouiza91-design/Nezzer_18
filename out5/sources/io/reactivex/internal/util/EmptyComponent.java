package io.reactivex.internal.util;

import uu1.g;
import uu1.i;
import uu1.q;
import uu1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum EmptyComponent implements g<Object>, q<Object>, i<Object>, t<Object>, uu1.b, oz1.d, io.reactivex.disposables.b {
    INSTANCE;

    public static <T> q<T> asObserver() {
        return INSTANCE;
    }

    public static <T> oz1.c<T> asSubscriber() {
        return INSTANCE;
    }

    @Override // oz1.d
    public void cancel() {
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return true;
    }

    @Override // oz1.c
    public void onComplete() {
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        bv1.a.b(th);
    }

    @Override // oz1.c
    public void onNext(Object obj) {
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        bVar.dispose();
    }

    @Override // uu1.i
    public void onSuccess(Object obj) {
    }

    @Override // oz1.d
    public void request(long j) {
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        dVar.cancel();
    }
}
