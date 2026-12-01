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
    public final c6.a f50887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c6.a f50888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c6.a f50889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c6.a f50890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f50891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f50892j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LruCache<ExposeKey, b6.b.a<ExposeData>> f50893k;

    /* JADX INFO: renamed from: d6.a$a, reason: collision with other inner class name */
    public static class C0486a<ExposeKey, ExposeData> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c6.a f50894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c6.a f50895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c6.a f50896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c6.a f50897d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f50898e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Handler f50899f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public LruCache<ExposeKey, b6.b.a<ExposeData>> f50900g;

        public final a<ExposeKey, ExposeData> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1870635037") ? (a) iSurgeon.surgeon$dispatch("-1870635037", new Object[]{this}) : new a<>(this.f50895b, this.f50894a, this.f50896c, this.f50897d, this.f50898e, this.f50899f, this.f50900g);
        }

        public final C0486a<ExposeKey, ExposeData> b(LruCache<ExposeKey, b6.b.a<ExposeData>> lruCache) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1349203951")) {
                return (C0486a) iSurgeon.surgeon$dispatch("-1349203951", new Object[]{this, lruCache});
            }
            this.f50900g = lruCache;
            return this;
        }

        public final void c(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "252933297")) {
            } else {
                this.f50898e = j12;
            }
        }

        public final C0486a<ExposeKey, ExposeData> d(Handler handler) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2050109556")) {
                return (C0486a) iSurgeon.surgeon$dispatch("-2050109556", new Object[]{this, handler});
            }
            this.f50899f = handler;
            return this;
        }

        public final void e(c6.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1613554556")) {
            } else {
                this.f50897d = aVar;
            }
        }

        public final C0486a<ExposeKey, ExposeData> f(c6.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "963180168")) {
                return (C0486a) iSurgeon.surgeon$dispatch("963180168", new Object[]{this, aVar});
            }
            this.f50894a = aVar;
            return this;
        }

        public final C0486a<ExposeKey, ExposeData> g(c6.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1598227304")) {
                return (C0486a) iSurgeon.surgeon$dispatch("1598227304", new Object[]{this, aVar});
            }
            this.f50896c = aVar;
            return this;
        }

        public final C0486a<ExposeKey, ExposeData> h(c6.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628897320")) {
                return (C0486a) iSurgeon.surgeon$dispatch("1628897320", new Object[]{this, aVar});
            }
            this.f50895b = aVar;
            return this;
        }
    }

    public a(c6.a aVar, c6.a aVar2, c6.a aVar3, c6.a aVar4, long j12, Handler handler, LruCache lruCache) {
        this.f50887e = aVar2;
        this.f50888f = aVar;
        this.f50889g = aVar3;
        this.f50890h = aVar4;
        this.f50891i = j12;
        this.f50892j = handler;
        this.f50893k = lruCache;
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
        LruCache<ExposeKey, b6.b.a<ExposeData>> lruCache = this.f50893k;
        return lruCache != null ? lruCache : super.l();
    }

    @Override // b6.b
    public final Handler m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980852075")) {
            return (Handler) iSurgeon.surgeon$dispatch("980852075", new Object[]{this});
        }
        Handler handler = this.f50892j;
        return handler != null ? handler : super.m();
    }

    @Override // b6.b
    public final long n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110837086")) {
            return ((Long) iSurgeon.surgeon$dispatch("1110837086", new Object[]{this})).longValue();
        }
        long j12 = this.f50891i;
        return j12 > 0 ? j12 : super.n();
    }

    @Override // b6.b
    public final void q(Object obj, Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054682682")) {
            iSurgeon.surgeon$dispatch("-1054682682", new Object[]{this, num, obj, str});
            return;
        }
        c6.a aVar = this.f50890h;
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
        c6.a aVar = this.f50887e;
        return aVar != null ? aVar.c(exposekey, exposedata, str) : super.r(exposekey, exposedata, str);
    }

    @Override // b6.b
    public final void s(ExposeKey exposekey, ExposeData exposedata, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864864918")) {
            iSurgeon.surgeon$dispatch("1864864918", new Object[]{this, exposekey, exposedata, str});
            return;
        }
        c6.a aVar = this.f50889g;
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
        c6.a aVar = this.f50888f;
        if (aVar != null) {
            return aVar.a(str, obj, obj2, map);
        }
        return false;
    }
}
