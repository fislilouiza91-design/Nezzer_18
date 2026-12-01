package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.g0;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.SingleRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Engine implements k, gf1.i.a, n.a {
    private static final int JOB_POOL_SIZE = 150;
    private static final String TAG = "Engine";
    private static final boolean VERBOSE_IS_LOGGABLE = Log.isLoggable(TAG, 2);
    private final com.bumptech.glide.load.engine.a activeResources;
    private final gf1.i cache;
    private final a decodeJobFactory;
    private final LazyDiskCacheProvider diskCacheProvider;
    private final b engineJobFactory;
    private final p jobs;
    private final m keyFactory;
    private final v resourceRecycler;

    public static class LazyDiskCacheProvider implements DecodeJob.d {
        private volatile gf1.a diskCache;
        private final gf1.a.InterfaceC0074a factory;

        public LazyDiskCacheProvider(gf1.a.InterfaceC0074a interfaceC0074a) {
            this.factory = interfaceC0074a;
        }

        @VisibleForTesting
        public synchronized void clearDiskCacheIfCreated() {
            if (this.diskCache == null) {
                return;
            }
            this.diskCache.clear();
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.d
        public gf1.a getDiskCache() {
            if (this.diskCache == null) {
                synchronized (this) {
                    try {
                        if (this.diskCache == null) {
                            this.diskCache = this.factory.build();
                        }
                        if (this.diskCache == null) {
                            this.diskCache = new gf1.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.diskCache;
        }
    }

    @VisibleForTesting
    public static class a {
        public final DecodeJob.d a;
        public final vf1.a.c b = vf1.a.a(Engine.JOB_POOL_SIZE, new C0015a());
        public int c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.Engine$a$a, reason: collision with other inner class name */
        public class C0015a implements vf1.a.b<DecodeJob<?>> {
            public C0015a() {
            }

            @Override // vf1.a.b
            public final DecodeJob<?> a() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.a, aVar.b);
            }
        }

        public a(DecodeJob.d dVar) {
            this.a = dVar;
        }
    }

    @VisibleForTesting
    public static class b {
        public final hf1.a a;
        public final hf1.a b;
        public final hf1.a c;
        public final hf1.a d;
        public final Engine e;
        public final Engine f;
        public final vf1.a.c g = vf1.a.a(Engine.JOB_POOL_SIZE, new a());

        public class a implements vf1.a.b<j<?>> {
            public a() {
            }

            @Override // vf1.a.b
            public final j<?> a() {
                b bVar = b.this;
                return new j<>(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(hf1.a aVar, hf1.a aVar2, hf1.a aVar3, hf1.a aVar4, Engine engine, Engine engine2) {
            this.a = aVar;
            this.b = aVar2;
            this.c = aVar3;
            this.d = aVar4;
            this.e = engine;
            this.f = engine2;
        }
    }

    public class c {
        public final j<?> a;
        public final com.bumptech.glide.request.h b;

        public c(com.bumptech.glide.request.h hVar, j<?> jVar) {
            this.b = hVar;
            this.a = jVar;
        }
    }

    public Engine(gf1.i iVar, gf1.a.InterfaceC0074a interfaceC0074a, hf1.a aVar, hf1.a aVar2, hf1.a aVar3, hf1.a aVar4, boolean z) {
        this(iVar, interfaceC0074a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z);
    }

    private n<?> getEngineResourceFromCache(ef1.c cVar) {
        s<?> sVarC = this.cache.c(cVar);
        if (sVarC == null) {
            return null;
        }
        return sVarC instanceof n ? (n) sVarC : new n<>(sVarC, true, true, cVar, this);
    }

    @Nullable
    private n<?> loadFromActiveResources(ef1.c cVar) {
        n<?> nVar;
        com.bumptech.glide.load.engine.a aVar = this.activeResources;
        synchronized (aVar) {
            com.bumptech.glide.load.engine.a.b bVar = (com.bumptech.glide.load.engine.a.b) aVar.c.get(cVar);
            if (bVar == null) {
                nVar = null;
            } else {
                n<?> nVar2 = bVar.get();
                if (nVar2 == null) {
                    aVar.b(bVar);
                }
                nVar = nVar2;
            }
        }
        if (nVar != null) {
            nVar.a();
        }
        return nVar;
    }

    private n<?> loadFromCache(ef1.c cVar) {
        n<?> engineResourceFromCache = getEngineResourceFromCache(cVar);
        if (engineResourceFromCache != null) {
            engineResourceFromCache.a();
            this.activeResources.a(cVar, engineResourceFromCache);
        }
        return engineResourceFromCache;
    }

    @Nullable
    private n<?> loadFromMemory(l lVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        n<?> nVarLoadFromActiveResources = loadFromActiveResources(lVar);
        if (nVarLoadFromActiveResources != null) {
            if (VERBOSE_IS_LOGGABLE) {
                logWithTimeAndKey("Loaded resource from active resources", j, lVar);
            }
            return nVarLoadFromActiveResources;
        }
        n<?> nVarLoadFromCache = loadFromCache(lVar);
        if (nVarLoadFromCache == null) {
            return null;
        }
        if (VERBOSE_IS_LOGGABLE) {
            logWithTimeAndKey("Loaded resource from cache", j, lVar);
        }
        return nVarLoadFromCache;
    }

    private static void logWithTimeAndKey(String str, long j, ef1.c cVar) {
        int i = uf1.h.a;
        SystemClock.elapsedRealtimeNanos();
        Objects.toString(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <R> c waitForExistingOrStartNewJob(com.bumptech.glide.e eVar, Object obj, ef1.c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, ef1.i<?>> map, boolean z, boolean z2, ef1.f fVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.request.h hVar, Executor executor, l lVar, long j) {
        p pVar = this.jobs;
        j jVar = (j) (z6 ? pVar.b : pVar.a).get(lVar);
        if (jVar != null) {
            jVar.b(hVar, executor);
            if (VERBOSE_IS_LOGGABLE) {
                logWithTimeAndKey("Added to existing load", j, lVar);
            }
            return new c(hVar, jVar);
        }
        j jVar2 = (j) this.engineJobFactory.g.acquire();
        synchronized (jVar2) {
            jVar2.l = lVar;
            jVar2.m = z3;
            jVar2.n = z4;
            jVar2.o = z5;
            jVar2.p = z6;
        }
        a aVar = this.decodeJobFactory;
        DecodeJob<R> decodeJob = (DecodeJob) aVar.b.acquire();
        int i3 = aVar.c;
        aVar.c = i3 + 1;
        g<R> gVar = decodeJob.a;
        gVar.c = eVar;
        gVar.d = obj;
        gVar.n = cVar;
        gVar.e = i;
        gVar.f = i2;
        gVar.p = iVar;
        gVar.g = cls;
        gVar.h = decodeJob.d;
        gVar.k = cls2;
        gVar.o = priority;
        gVar.i = fVar;
        gVar.j = map;
        gVar.q = z;
        gVar.r = z2;
        decodeJob.h = eVar;
        decodeJob.i = cVar;
        decodeJob.j = priority;
        decodeJob.k = lVar;
        decodeJob.l = i;
        decodeJob.m = i2;
        decodeJob.n = iVar;
        decodeJob.t = z6;
        decodeJob.o = fVar;
        decodeJob.p = jVar2;
        decodeJob.q = i3;
        decodeJob.s = DecodeJob.RunReason.INITIALIZE;
        decodeJob.u = obj;
        p pVar2 = this.jobs;
        pVar2.getClass();
        (jVar2.p ? pVar2.b : pVar2.a).put(lVar, jVar2);
        jVar2.b(hVar, executor);
        jVar2.j(decodeJob);
        if (VERBOSE_IS_LOGGABLE) {
            logWithTimeAndKey("Started new load", j, lVar);
        }
        return new c(hVar, jVar2);
    }

    public void clearDiskCache() {
        this.diskCacheProvider.getDiskCache().clear();
    }

    public <R> c load(com.bumptech.glide.e eVar, Object obj, ef1.c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, ef1.i<?>> map, boolean z, boolean z2, ef1.f fVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.request.h hVar, Executor executor) {
        long jElapsedRealtimeNanos;
        if (VERBOSE_IS_LOGGABLE) {
            int i3 = uf1.h.a;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.keyFactory.getClass();
        l lVar = new l(obj, cVar, i, i2, map, cls, cls2, fVar);
        synchronized (this) {
            try {
                n<?> nVarLoadFromMemory = loadFromMemory(lVar, z3, jElapsedRealtimeNanos);
                if (nVarLoadFromMemory == null) {
                    return waitForExistingOrStartNewJob(eVar, obj, cVar, i, i2, cls, cls2, priority, iVar, map, z, z2, fVar, z3, z4, z5, z6, hVar, executor, lVar, jElapsedRealtimeNanos);
                }
                ((SingleRequest) hVar).k(nVarLoadFromMemory, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <R> c loadWithVariant(com.bumptech.glide.e eVar, Object obj, ef1.c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, ef1.i<?>> map, boolean z, boolean z2, ef1.f fVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.request.h hVar, Executor executor) {
        long jElapsedRealtimeNanos;
        if (VERBOSE_IS_LOGGABLE) {
            int i3 = uf1.h.a;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        long j = jElapsedRealtimeNanos;
        this.keyFactory.getClass();
        l lVar = new l(obj, cVar, i, i2, map, cls, cls2, fVar);
        synchronized (this) {
            try {
                n<?> nVarLoadFromMemory = loadFromMemory(lVar, z3, j);
                if (nVarLoadFromMemory == null && (obj instanceof bf1.a) && ((bf1.a) obj).c() != null) {
                    int[] iArrC = ((bf1.a) obj).c();
                    bf1.a aVar = null;
                    for (int length = iArrC.length - 1; length >= 0; length--) {
                        int i4 = iArrC[length];
                        if (i4 != Math.max(i, i2)) {
                            String strE = ((bf1.a) obj).e(i4);
                            if (strE == null || strE.isEmpty()) {
                                break;
                                break;
                            }
                            bf1.a aVarF = aVar == null ? ((bf1.a) obj).f(i4, strE) : aVar.d(i4, strE);
                            this.keyFactory.getClass();
                            n<?> nVarLoadFromMemory2 = loadFromMemory(new l(aVarF, cVar, i4, i4, map, cls, cls2, fVar), z3, j);
                            if (nVarLoadFromMemory2 != null) {
                                if (i4 >= Math.max(i, i2)) {
                                    ((bf1.a) obj).a();
                                    nVarLoadFromMemory = nVarLoadFromMemory2;
                                    break;
                                }
                                ((SingleRequest) hVar).g(nVarLoadFromMemory2);
                                ((bf1.a) obj).b();
                                nVarLoadFromMemory = null;
                                break;
                            }
                            nVarLoadFromMemory = nVarLoadFromMemory2;
                            aVar = aVarF;
                        }
                    }
                }
                if (nVarLoadFromMemory == null) {
                    return waitForExistingOrStartNewJob(eVar, obj, cVar, i, i2, cls, cls2, priority, iVar, map, z, z2, fVar, z3, z4, z5, z6, hVar, executor, lVar, j);
                }
                ((SingleRequest) hVar).k(nVarLoadFromMemory, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.k
    public synchronized void onEngineJobCancelled(j<?> jVar, ef1.c cVar) {
        p pVar = this.jobs;
        pVar.getClass();
        HashMap map = jVar.p ? pVar.b : pVar.a;
        if (jVar.equals(map.get(cVar))) {
            map.remove(cVar);
        }
    }

    @Override // com.bumptech.glide.load.engine.k
    public synchronized void onEngineJobComplete(j<?> jVar, ef1.c cVar, n<?> nVar) {
        if (nVar != null) {
            try {
                if (nVar.a) {
                    this.activeResources.a(cVar, nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p pVar = this.jobs;
        pVar.getClass();
        HashMap map = jVar.p ? pVar.b : pVar.a;
        if (jVar.equals(map.get(cVar))) {
            map.remove(cVar);
        }
    }

    @Override // com.bumptech.glide.load.engine.n.a
    public void onResourceReleased(ef1.c cVar, n<?> nVar) {
        com.bumptech.glide.load.engine.a aVar = this.activeResources;
        synchronized (aVar) {
            com.bumptech.glide.load.engine.a.b bVar = (com.bumptech.glide.load.engine.a.b) aVar.c.remove(cVar);
            if (bVar != null) {
                bVar.c = null;
                bVar.clear();
            }
        }
        if (nVar.a) {
            this.cache.d(cVar, nVar);
        } else {
            this.resourceRecycler.a(nVar, false);
        }
    }

    @Override // gf1.i.a
    public void onResourceRemoved(@NonNull s<?> sVar) {
        this.resourceRecycler.a(sVar, true);
    }

    public void release(s<?> sVar) {
        if (!(sVar instanceof n)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((n) sVar).c();
    }

    @VisibleForTesting
    public void shutdown() {
        b bVar = this.engineJobFactory;
        uf1.e.a(bVar.a);
        uf1.e.a(bVar.b);
        uf1.e.a(bVar.c);
        uf1.e.a(bVar.d);
        this.diskCacheProvider.clearDiskCacheIfCreated();
        com.bumptech.glide.load.engine.a aVar = this.activeResources;
        aVar.f = true;
        ExecutorService executorService = aVar.b;
        if (g0.b(executorService)) {
            uf1.e.a(executorService);
        }
    }

    @VisibleForTesting
    public Engine(gf1.i iVar, gf1.a.InterfaceC0074a interfaceC0074a, hf1.a aVar, hf1.a aVar2, hf1.a aVar3, hf1.a aVar4, p pVar, m mVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, v vVar, boolean z) {
        this.cache = iVar;
        LazyDiskCacheProvider lazyDiskCacheProvider = new LazyDiskCacheProvider(interfaceC0074a);
        this.diskCacheProvider = lazyDiskCacheProvider;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z) : aVar5;
        this.activeResources = aVar7;
        synchronized (this) {
            synchronized (aVar7) {
                aVar7.e = this;
            }
        }
        this.keyFactory = mVar == null ? new m() : mVar;
        this.jobs = pVar == null ? new p() : pVar;
        this.engineJobFactory = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.decodeJobFactory = aVar6 == null ? new a(lazyDiskCacheProvider) : aVar6;
        this.resourceRecycler = vVar == null ? new v() : vVar;
        iVar.b(this);
    }
}
