package com.google.android.play.core.splitinstall.internal;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b1 implements xi1.c, uu1.i {
    public final Object a;
    public final Object b;

    public /* synthetic */ b1(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // xi1.c
    public void a(xi1.g gVar) {
        f fVar = (f) this.a;
        xi1.h hVar = (xi1.h) this.b;
        synchronized (fVar.f) {
            fVar.e.remove(hVar);
        }
    }

    public void onComplete() {
        ((uu1.i) this.b).onComplete();
    }

    public void onError(Throwable th) {
        ((uu1.i) this.b).onError(th);
    }

    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace((AtomicReference) this.a, bVar);
    }

    public void onSuccess(Object obj) {
        ((uu1.i) this.b).onSuccess(obj);
    }
}
