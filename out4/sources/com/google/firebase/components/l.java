package com.google.firebase.components;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l<T> implements wk1.a<T> {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile wk1.a<T> b;

    public l(wk1.a<T> aVar) {
        this.b = aVar;
    }

    @Override // wk1.a
    public final T get() {
        T t;
        T t2 = (T) this.a;
        Object obj = c;
        if (t2 != obj) {
            return t2;
        }
        synchronized (this) {
            try {
                t = (T) this.a;
                if (t == obj) {
                    t = this.b.get();
                    this.a = t;
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }
}
