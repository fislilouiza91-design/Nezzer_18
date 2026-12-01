package d6;

import android.os.Handler;
import android.util.LruCache;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<ExposeKey, ExposeData> extends b6.b<ExposeKey, ExposeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c6.a f12792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c6.a f12793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c6.a f12794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c6.a f12795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f12796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f12797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LruCache<ExposeKey, b6.b.a<ExposeData>> f12798k;

    /* JADX INFO: renamed from: d6.a$a, reason: collision with other inner class name */
    public static class C0105a<ExposeKey, ExposeData> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c6.a f12799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c6.a f12800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c6.a f12801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c6.a f12802d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f12803e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Handler f12804f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public LruCache<ExposeKey, b6.b.a<ExposeData>> f12805g;

        public final a<ExposeKey, ExposeData> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1870635037") ? (a) iSurgeon.surgeon$dispatch("-1870635037", new Object[]{this}) : new a<>(this.f12800b, this.f12799a, this.f12801c, this.f12802d, this.f12803e, this.f12804f, this.f12805g);
        }

        public final C0105a<ExposeKey, ExposeData> b(LruCache<ExposeKey, b6.b.a<ExposeData>> lruCache) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1349203951")) {
                return (C0105a) iSurgeon.surgeon$dispatch("-1349203951", new Object[]{this, lruCache});
            }
            this.f12805g = lruCache;
            return this;
        }

        public final void c(long j10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "252933297")) {
            } else {
                this.f12803e = j10;
            }
        }

        public final C0105a<ExposeKey, ExposeData> d(Handler handler) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2050109556")) {
                return (C0105a) iSurgeon.surgeon$dispatch("-2050109556", new Object[]{this, handler});
            }
            this.f12804f = handler;
            return this;
        }

        public final void e(c6.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1613554556")) {
            } else {
                this.f12802d = aVar;
            }
        }

        public final C0105a<ExposeKey, ExposeData> f(c6.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "963180168")) {
                return (C0105a) iSurgeon.surgeon$dispatch("963180168", new Object[]{this, aVar});
            }
            this.f12799a = aVar;
            return this;
        }

        public final C0105a<ExposeKey, ExposeData> g(c6.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1598227304")) {
                return (C0105a) iSurgeon.surgeon$dispatch("1598227304", new Object[]{this, aVar});
            }
            this.f12801c = aVar;
            return this;
        }

        public final C0105a<ExposeKey, ExposeData> h(c6.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628897320")) {
                return (C0105a) iSurgeon.surgeon$dispatch("1628897320", new Object[]{this, aVar});
            }
            this.f12800b = aVar;
            return this;
        }
    }

    public a(c6.a aVar, c6.a aVar2, c6.a aVar3, c6.a aVar4, long j10, Handler handler, LruCache lruCache) {
        this.f12792e = aVar2;
        this.f12793f = aVar;
        this.f12794g = aVar3;
        this.f12795h = aVar4;
        this.f12796i = j10;
        this.f12797j = handler;
        this.f12798k = lruCache;
    }

    @Override // b6.b
    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "358044505") ? ((Integer) iSurgeon.surgeon$dispatch("358044505", new Object[]{this})).intValue() : super.k();
    }

    @Override // b6.b
    public final LruCache<ExposeKey, b6.b.a<ExposeData>> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294836556")) {
            return (LruCache) iSurgeon.surgeon$dispatch("-1294836556", new Object[]{this});
        }
        LruCache<ExposeKey, b6.b.a<ExposeData>> lruCache = this.f12798k;
        return lruCache != null ? lruCache : super.l();
    }

    @Override // b6.b
    public final Handler m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980852075")) {
            return (Handler) iSurgeon.surgeon$dispatch("980852075", new Object[]{this});
        }
        Handler handler = this.f12797j;
        return handler != null ? handler : super.m();
    }

    @Override // b6.b
    public final long n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110837086")) {
            return ((Long) iSurgeon.surgeon$dispatch("1110837086", new Object[]{this})).longValue();
        }
        long j10 = this.f12796i;
        return j10 > 0 ? j10 : super.n();
    }

    @Override // b6.b
    public final void q(Object obj, Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054682682")) {
            iSurgeon.surgeon$dispatch("-1054682682", new Object[]{this, num, obj, str});
            return;
        }
        c6.a aVar = this.f12795h;
        if (aVar != null) {
            aVar.d(obj, num, str);
        } else {
            super.q(obj, num, str);
        }
    }

    @Override // b6.b
    public final boolean r(ExposeKey exposekey, ExposeData exposedata, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662452955")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("662452955", new Object[]{this, exposekey, exposedata, str})).booleanValue();
        }
        c6.a aVar = this.f12792e;
        return aVar != null ? aVar.c(exposekey, exposedata, str) : super.r(exposekey, exposedata, str);
    }

    @Override // b6.b
    public final void s(ExposeKey exposekey, ExposeData exposedata, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864864918")) {
            iSurgeon.surgeon$dispatch("1864864918", new Object[]{this, exposekey, exposedata, str});
            return;
        }
        c6.a aVar = this.f12794g;
        if (aVar != null) {
            aVar.b(exposekey, exposedata, str);
        }
    }

    @Override // b6.b
    public final boolean t(String str, Object obj, Object obj2, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542121577")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("542121577", new Object[]{this, obj, obj2, str, map})).booleanValue();
        }
        c6.a aVar = this.f12793f;
        if (aVar != null) {
            return aVar.a(str, obj, obj2, map);
        }
        return false;
    }
}
