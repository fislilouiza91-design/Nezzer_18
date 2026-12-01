package com.twitter.sdk.android.core;

import com.taobao.ju.track.param.BaseParamBuilder;
import com.twitter.sdk.android.core.h;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T extends h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vs1.a f49050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vs1.c<T> f49051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap<Long, T> f49052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap<Long, vs1.b<T>> f49053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vs1.b<T> f49054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference<T> f49055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f49056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f49057h;

    public f(vs1.a aVar, vs1.c cVar, String str, String str2) {
        ConcurrentHashMap<Long, T> concurrentHashMap = new ConcurrentHashMap<>(1);
        ConcurrentHashMap<Long, vs1.b<T>> concurrentHashMap2 = new ConcurrentHashMap<>(1);
        vs1.b<T> bVar = new vs1.b<>(aVar, cVar, str);
        this.f49057h = true;
        this.f49050a = aVar;
        this.f49051b = cVar;
        this.f49052c = concurrentHashMap;
        this.f49053d = concurrentHashMap2;
        this.f49054e = bVar;
        this.f49055f = new AtomicReference<>();
        this.f49056g = str2;
    }

    public final void a() {
        d();
        if (this.f49055f.get() != null && this.f49055f.get().f49060b == 0) {
            synchronized (this) {
                this.f49055f.set(null);
                vs1.b<T> bVar = this.f49054e;
                bVar.f71715a.f71714a.edit().remove(bVar.f71717c).commit();
            }
        }
        this.f49052c.remove(0L);
        vs1.b<T> bVarRemove = this.f49053d.remove(0L);
        if (bVarRemove != null) {
            bVarRemove.f71715a.f71714a.edit().remove(bVarRemove.f71717c).commit();
        }
    }

    public final T b() {
        d();
        return this.f49055f.get();
    }

    public final void c(long j12, T t7, boolean z12) {
        this.f49052c.put(Long.valueOf(j12), t7);
        vs1.b<T> bVar = this.f49053d.get(Long.valueOf(j12));
        if (bVar == null) {
            bVar = new vs1.b<>(this.f49050a, this.f49051b, com.aliexpress.framework.pojo.b.c(new StringBuilder(), this.f49056g, BaseParamBuilder.DIVIDER, j12));
            this.f49053d.putIfAbsent(Long.valueOf(j12), bVar);
        }
        bVar.f71715a.f71714a.edit().putString(bVar.f71717c, bVar.f71716b.a(t7)).apply();
        T t12 = this.f49055f.get();
        if (t12 == null || t12.f49060b == j12 || z12) {
            synchronized (this) {
                AtomicReference<T> atomicReference = this.f49055f;
                while (!atomicReference.compareAndSet(t12, t7) && atomicReference.get() == t12) {
                }
                vs1.b<T> bVar2 = this.f49054e;
                bVar2.f71715a.f71714a.edit().putString(bVar2.f71717c, bVar2.f71716b.a(t7)).apply();
            }
        }
    }

    public final void d() {
        if (this.f49057h) {
            synchronized (this) {
                if (this.f49057h) {
                    vs1.b<T> bVar = this.f49054e;
                    T tB = bVar.f71716b.b(bVar.f71715a.f71714a.getString(bVar.f71717c, null));
                    if (tB != null) {
                        c(tB.f49060b, tB, false);
                    }
                    e();
                    this.f49057h = false;
                }
            }
        }
    }

    public final void e() {
        for (Map.Entry<String, ?> entry : this.f49050a.f71714a.getAll().entrySet()) {
            if (entry.getKey().startsWith(this.f49056g)) {
                T tB = this.f49051b.b((String) entry.getValue());
                if (tB != null) {
                    c(tB.f49060b, tB, false);
                }
            }
        }
    }
}
