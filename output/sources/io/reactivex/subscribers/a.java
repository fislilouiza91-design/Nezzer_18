package io.reactivex.subscribers;

import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.c;
import java.util.concurrent.atomic.AtomicReference;
import oz1.d;
import uu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<T> implements g<T>, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<d> f56492a = new AtomicReference<>();

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        SubscriptionHelper.cancel(this.f56492a);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f56492a.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // oz1.c
    public final void onSubscribe(d dVar) {
        AtomicReference<d> atomicReference = this.f56492a;
        Class<?> cls = getClass();
        io.reactivex.internal.functions.a.b(dVar, "next is null");
        while (!atomicReference.compareAndSet(null, dVar)) {
            if (atomicReference.get() != null) {
                dVar.cancel();
                if (atomicReference.get() != SubscriptionHelper.CANCELLED) {
                    c.a(cls);
                    return;
                }
                return;
            }
        }
        atomicReference.get().request(Long.MAX_VALUE);
    }
}
