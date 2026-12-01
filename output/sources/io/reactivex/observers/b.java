package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b<T> implements q<T>, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<io.reactivex.disposables.b> f56440a = new AtomicReference<>();

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this.f56440a);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f56440a.get() == DisposableHelper.DISPOSED;
    }

    @Override // uu1.q
    public final void onSubscribe(@NonNull io.reactivex.disposables.b bVar) {
        AtomicReference<io.reactivex.disposables.b> atomicReference = this.f56440a;
        Class<?> cls = getClass();
        io.reactivex.internal.functions.a.b(bVar, "next is null");
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.dispose();
                if (atomicReference.get() != DisposableHelper.DISPOSED) {
                    io.reactivex.internal.util.c.a(cls);
                    return;
                }
                return;
            }
        }
    }
}
