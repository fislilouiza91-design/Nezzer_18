package io.reactivex.internal.subscriptions;

import av1.d;
import io.reactivex.annotations.Nullable;
import oz1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum EmptySubscription implements d<Object> {
    INSTANCE;

    public static void complete(c<?> cVar) {
        cVar.onSubscribe(INSTANCE);
        cVar.onComplete();
    }

    public static void error(Throwable th2, c<?> cVar) {
        cVar.onSubscribe(INSTANCE);
        cVar.onError(th2);
    }

    @Override // oz1.d
    public void cancel() {
    }

    @Override // av1.g
    public void clear() {
    }

    @Override // av1.g
    public boolean isEmpty() {
        return true;
    }

    @Override // av1.g
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // av1.g
    @Nullable
    public Object poll() {
        return null;
    }

    @Override // oz1.d
    public void request(long j12) {
        SubscriptionHelper.validate(j12);
    }

    @Override // av1.c
    public int requestFusion(int i12) {
        return i12 & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
