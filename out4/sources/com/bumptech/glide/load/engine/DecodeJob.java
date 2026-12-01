package com.bumptech.glide.load.engine;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class DecodeJob<R> implements f.a, Runnable, Comparable<DecodeJob<?>>, vf1.a.d {
    public com.bumptech.glide.load.data.d<?> A;
    public volatile f B;
    public volatile boolean C;
    public volatile boolean D;
    public boolean E;
    public final d d;
    public final vf1.a.c e;
    public com.bumptech.glide.e h;
    public ef1.c i;
    public Priority j;
    public l k;
    public int l;
    public int m;
    public i n;
    public ef1.f o;
    public j p;
    public int q;
    public Stage r;
    public RunReason s;
    public boolean t;
    public Object u;
    public Thread v;
    public ef1.c w;
    public ef1.c x;
    public Object y;
    public DataSource z;
    public final g<R> a = new g<>();
    public final ArrayList b = new ArrayList();
    public final vf1.d.a c = new vf1.d.a();
    public final c<?> f = new c<>();
    public final e g = new e();

    public enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public final class b<Z> {
        public final DataSource a;

        public b(DataSource dataSource) {
            this.a = dataSource;
        }
    }

    public static class c<Z> {
        public ef1.a a;
        public ef1.h<Z> b;
        public r<Z> c;
    }

    public interface d {
        gf1.a getDiskCache();
    }

    public static class e {
        public boolean a;
        public boolean b;
        public boolean c;

        public final boolean a() {
            return (this.c || this.b) && this.a;
        }
    }

    public DecodeJob(d dVar, vf1.a.c cVar) {
        this.d = dVar;
        this.e = cVar;
    }

    @Override // vf1.a.d
    @NonNull
    public final vf1.d.a a() {
        return this.c;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public final void b(ef1.c cVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, ef1.c cVar2) {
        this.w = cVar;
        this.y = obj;
        this.A = dVar;
        this.z = dataSource;
        this.x = cVar2;
        this.E = cVar != this.a.a().get(0);
        if (Thread.currentThread() != this.v) {
            r(RunReason.DECODE_DATA);
        } else {
            j();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull DecodeJob<?> decodeJob) {
        DecodeJob<?> decodeJob2 = decodeJob;
        int iOrdinal = this.j.ordinal() - decodeJob2.j.ordinal();
        return iOrdinal == 0 ? this.q - decodeJob2.q : iOrdinal;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public final void d(ef1.c cVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        dVar.cleanup();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(cVar, dataSource, dVar.getDataClass());
        this.b.add(glideException);
        if (Thread.currentThread() != this.v) {
            r(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            s();
        }
    }

    public final <Data> s<R> h(com.bumptech.glide.load.data.d<?> dVar, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            dVar.cleanup();
            return null;
        }
        try {
            int i = uf1.h.a;
            SystemClock.elapsedRealtimeNanos();
            s<R> sVarI = i(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                sVarI.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.k);
                Thread.currentThread().getName();
            }
            return sVarI;
        } finally {
            dVar.cleanup();
        }
    }

    public final <Data> s<R> i(Data data, DataSource dataSource) throws GlideException {
        Class<?> cls = data.getClass();
        g<R> gVar = this.a;
        q<Data, ?, R> qVarC = gVar.c(cls);
        ef1.f fVar = this.o;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || gVar.r;
            ef1.e<Boolean> eVar = com.bumptech.glide.load.resource.bitmap.u.i;
            Boolean bool = (Boolean) fVar.b(eVar);
            if (bool == null || (bool.booleanValue() && !z)) {
                fVar = new ef1.f();
                uf1.b bVar = this.o.b;
                uf1.b bVar2 = fVar.b;
                bVar2.putAll(bVar);
                bVar2.put(eVar, Boolean.valueOf(z));
            }
        }
        ef1.f fVar2 = fVar;
        com.bumptech.glide.load.data.e eVarF = this.h.a().f(data);
        try {
            return qVarC.a(this.l, this.m, eVarF, new b(dataSource), fVar2);
        } finally {
            eVarF.cleanup();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [ef1.a, ef1.c] */
    public final void j() {
        r rVarH;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.y + ", cache key: " + this.w + ", fetcher: " + this.A;
            int i = uf1.h.a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.k);
            if (str != null) {
                AVFSCacheConstants.COMMA_SEP.concat(str);
            }
            Thread.currentThread().getName();
        }
        r rVar = null;
        try {
            rVarH = h(this.A, this.y, this.z);
        } catch (GlideException e2) {
            e2.setLoggingDetails(this.x, this.z);
            this.b.add(e2);
            rVarH = null;
        }
        if (rVarH == null) {
            s();
            return;
        }
        DataSource dataSource = this.z;
        boolean z = this.E;
        if (rVarH instanceof o) {
            ((o) rVarH).initialize();
        }
        boolean z2 = true;
        if (this.f.c != null) {
            rVar = (r) r.e.acquire();
            rVar.d = false;
            rVar.c = true;
            rVar.b = rVarH;
            rVarH = rVar;
        }
        u();
        j jVar = this.p;
        synchronized (jVar) {
            jVar.q = rVarH;
            jVar.r = dataSource;
            jVar.y = z;
        }
        jVar.g();
        this.r = Stage.ENCODE;
        try {
            c<?> cVar = this.f;
            if (cVar.c == null) {
                z2 = false;
            }
            if (z2) {
                d dVar = this.d;
                ef1.f fVar = this.o;
                cVar.getClass();
                try {
                    dVar.getDiskCache().b(cVar.a, new com.bumptech.glide.load.engine.e(cVar.b, cVar.c, fVar));
                    cVar.c.c();
                } catch (Throwable th) {
                    cVar.c.c();
                    throw th;
                }
            }
            if (rVar != null) {
                rVar.c();
            }
            n();
        } catch (Throwable th2) {
            if (rVar != null) {
                rVar.c();
            }
            throw th2;
        }
    }

    public final f k() {
        int i = a.b[this.r.ordinal()];
        g<R> gVar = this.a;
        if (i == 1) {
            return new t(gVar, this);
        }
        if (i == 2) {
            return new com.bumptech.glide.load.engine.c(gVar.a(), gVar, this);
        }
        if (i == 3) {
            return new x(gVar, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    public final Stage l(Stage stage) {
        int i = a.b[stage.ordinal()];
        if (i == 1) {
            return this.n.a() ? Stage.DATA_CACHE : l(Stage.DATA_CACHE);
        }
        if (i == 2) {
            return this.t ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i == 3 || i == 4) {
            return Stage.FINISHED;
        }
        if (i == 5) {
            return this.n.b() ? Stage.RESOURCE_CACHE : l(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    public final void m() {
        u();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.b));
        j jVar = this.p;
        synchronized (jVar) {
            jVar.t = glideException;
        }
        jVar.f();
        o();
    }

    public final void n() {
        boolean zA;
        e eVar = this.g;
        synchronized (eVar) {
            eVar.b = true;
            zA = eVar.a();
        }
        if (zA) {
            q();
        }
    }

    public final void o() {
        boolean zA;
        e eVar = this.g;
        synchronized (eVar) {
            eVar.c = true;
            zA = eVar.a();
        }
        if (zA) {
            q();
        }
    }

    public final void p() {
        boolean zA;
        e eVar = this.g;
        synchronized (eVar) {
            eVar.a = true;
            zA = eVar.a();
        }
        if (zA) {
            q();
        }
    }

    public final void q() {
        e eVar = this.g;
        synchronized (eVar) {
            eVar.b = false;
            eVar.a = false;
            eVar.c = false;
        }
        c<?> cVar = this.f;
        cVar.a = null;
        cVar.b = null;
        cVar.c = null;
        g<R> gVar = this.a;
        gVar.c = null;
        gVar.d = null;
        gVar.n = null;
        gVar.g = null;
        gVar.k = null;
        gVar.i = null;
        gVar.o = null;
        gVar.j = null;
        gVar.p = null;
        gVar.a.clear();
        gVar.l = false;
        gVar.b.clear();
        gVar.m = false;
        this.C = false;
        this.h = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.B = null;
        this.v = null;
        this.w = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.D = false;
        this.u = null;
        this.b.clear();
        this.e.a(this);
    }

    public final void r(RunReason runReason) {
        hf1.a aVar;
        this.s = runReason;
        j jVar = this.p;
        if (jVar.n) {
            aVar = jVar.i;
        } else {
            aVar = jVar.o ? jVar.j : jVar.h;
        }
        aVar.execute(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.d<?> dVar = this.A;
        try {
            try {
                if (this.D) {
                    m();
                    if (dVar != null) {
                        dVar.cleanup();
                        return;
                    }
                    return;
                }
                t();
                if (dVar != null) {
                    dVar.cleanup();
                }
            } catch (Throwable th) {
                if (dVar != null) {
                    dVar.cleanup();
                }
                throw th;
            }
        } catch (CallbackException e2) {
            throw e2;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Objects.toString(this.r);
            }
            if (this.r != Stage.ENCODE) {
                this.b.add(th2);
                m();
            }
            if (!this.D) {
                throw th2;
            }
            throw th2;
        }
    }

    public final void s() {
        this.v = Thread.currentThread();
        int i = uf1.h.a;
        SystemClock.elapsedRealtimeNanos();
        boolean zA = false;
        while (!this.D && this.B != null && !(zA = this.B.a())) {
            this.r = l(this.r);
            this.B = k();
            if (this.r == Stage.SOURCE) {
                r(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.r == Stage.FINISHED || this.D) && !zA) {
            m();
        }
    }

    public final void t() {
        int i = a.a[this.s.ordinal()];
        if (i == 1) {
            this.r = l(Stage.INITIALIZE);
            this.B = k();
            s();
        } else if (i == 2) {
            s();
        } else if (i == 3) {
            j();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    public final void u() {
        this.c.a();
        if (this.C) {
            throw new IllegalStateException("Already notified", this.b.isEmpty() ? null : (Throwable) ah1.c.a(1, this.b));
        }
        this.C = true;
    }
}
