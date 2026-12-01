package com.google.firebase.components;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l<T> implements wk1.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f46392c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f46393a = f46392c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile wk1.a<T> f46394b;

    public l(wk1.a<T> aVar) {
        this.f46394b = aVar;
    }

    @Override // wk1.a
    public final T get() {
        T t7;
        T t12 = (T) this.f46393a;
        Object obj = f46392c;
        if (t12 != obj) {
            return t12;
        }
        synchronized (this) {
            try {
                t7 = (T) this.f46393a;
                if (t7 == obj) {
                    t7 = this.f46394b.get();
                    this.f46393a = t7;
                    this.f46394b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t7;
    }
}
