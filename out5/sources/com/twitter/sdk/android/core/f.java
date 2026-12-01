package com.twitter.sdk.android.core;

import com.twitter.sdk.android.core.h;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T extends h> {
    public final vs1.a a;
    public final vs1.c<T> b;
    public final ConcurrentHashMap<Long, T> c;
    public final ConcurrentHashMap<Long, vs1.b<T>> d;
    public final vs1.b<T> e;
    public final AtomicReference<T> f;
    public final String g;
    public volatile boolean h;

    public f(vs1.a aVar, vs1.c cVar, String str, String str2) {
        ConcurrentHashMap<Long, T> concurrentHashMap = new ConcurrentHashMap<>(1);
        ConcurrentHashMap<Long, vs1.b<T>> concurrentHashMap2 = new ConcurrentHashMap<>(1);
        vs1.b<T> bVar = new vs1.b<>(aVar, cVar, str);
        this.h = true;
        this.a = aVar;
        this.b = cVar;
        this.c = concurrentHashMap;
        this.d = concurrentHashMap2;
        this.e = bVar;
        this.f = new AtomicReference<>();
        this.g = str2;
    }

    public final void a() {
        d();
        if (this.f.get() != null && this.f.get().b == 0) {
            synchronized (this) {
                this.f.set(null);
                vs1.b<T> bVar = this.e;
                bVar.a.a.edit().remove(bVar.c).commit();
            }
        }
        this.c.remove(0L);
        vs1.b<T> bVarRemove = this.d.remove(0L);
        if (bVarRemove != null) {
            bVarRemove.a.a.edit().remove(bVarRemove.c).commit();
        }
    }

    public final T b() {
        d();
        return this.f.get();
    }

    public final void c(long j, T t, boolean z) {
        this.c.put(Long.valueOf(j), t);
        vs1.b<T> bVar = this.d.get(Long.valueOf(j));
        if (bVar == null) {
            bVar = new vs1.b<>(this.a, this.b, com.aliexpress.framework.pojo.b.c(new StringBuilder(), this.g, "_", j));
            this.d.putIfAbsent(Long.valueOf(j), bVar);
        }
        bVar.a.a.edit().putString(bVar.c, bVar.b.a(t)).apply();
        T t2 = this.f.get();
        if (t2 == null || t2.b == j || z) {
            synchronized (this) {
                AtomicReference<T> atomicReference = this.f;
                while (!atomicReference.compareAndSet(t2, t) && atomicReference.get() == t2) {
                }
                vs1.b<T> bVar2 = this.e;
                bVar2.a.a.edit().putString(bVar2.c, bVar2.b.a(t)).apply();
            }
        }
    }

    public final void d() {
        if (this.h) {
            synchronized (this) {
                if (this.h) {
                    vs1.b<T> bVar = this.e;
                    T tB = bVar.b.b(bVar.a.a.getString(bVar.c, null));
                    if (tB != null) {
                        c(tB.b, tB, false);
                    }
                    e();
                    this.h = false;
                }
            }
        }
    }

    public final void e() {
        for (Map.Entry<String, ?> entry : this.a.a.getAll().entrySet()) {
            if (entry.getKey().startsWith(this.g)) {
                T tB = this.b.b((String) entry.getValue());
                if (tB != null) {
                    c(tB.b, tB, false);
                }
            }
        }
    }
}
