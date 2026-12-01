package io.reactivex.internal.operators.completable;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.c;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oh1.h;
import oh1.i;
import oh1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements uu1.b, com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f56095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f56096b;

    public /* synthetic */ a(Object obj, Object obj2) {
        this.f56095a = obj;
        this.f56096b = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ev1.a
    public Object get() {
        return new j((Context) ((c) this.f56095a).f43001a, (h) ((i) this.f56096b).get());
    }

    @Override // uu1.b
    public void onComplete() {
        ((uu1.b) this.f56096b).onComplete();
    }

    @Override // uu1.b
    public void onError(Throwable th2) {
        ((uu1.b) this.f56096b).onError(th2);
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace((AtomicReference) this.f56095a, bVar);
    }
}
