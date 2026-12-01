package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<T> implements ev1.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f42998c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f42999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f43000b;

    public static ev1.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        a aVar = new a();
        aVar.f43000b = f42998c;
        aVar.f42999a = bVar;
        return aVar;
    }

    @Override // ev1.a
    public final T get() {
        T t7;
        T t12 = (T) this.f43000b;
        Object obj = f42998c;
        if (t12 != obj) {
            return t12;
        }
        synchronized (this) {
            try {
                t7 = (T) this.f43000b;
                if (t7 == obj) {
                    t7 = this.f42999a.get();
                    Object obj2 = this.f43000b;
                    if (obj2 != obj && obj2 != t7) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t7 + ". This is likely due to a circular dependency.");
                    }
                    this.f43000b = t7;
                    this.f42999a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t7;
    }
}
