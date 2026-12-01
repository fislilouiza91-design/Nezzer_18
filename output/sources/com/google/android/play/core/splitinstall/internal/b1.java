package com.google.android.play.core.splitinstall.internal;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b1 implements xi1.c, uu1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f46232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f46233b;

    public /* synthetic */ b1(Object obj, Object obj2) {
        this.f46232a = obj;
        this.f46233b = obj2;
    }

    @Override // xi1.c
    public void a(xi1.g gVar) {
        f fVar = (f) this.f46232a;
        xi1.h hVar = (xi1.h) this.f46233b;
        synchronized (fVar.f46255f) {
            fVar.f46254e.remove(hVar);
        }
    }

    @Override // uu1.i
    public void onComplete() {
        ((uu1.i) this.f46233b).onComplete();
    }

    @Override // uu1.i
    public void onError(Throwable th2) {
        ((uu1.i) this.f46233b).onError(th2);
    }

    @Override // uu1.i
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace((AtomicReference) this.f46232a, bVar);
    }

    @Override // uu1.i
    public void onSuccess(Object obj) {
        ((uu1.i) this.f46233b).onSuccess(obj);
    }
}
