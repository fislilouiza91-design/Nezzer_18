package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.SingleRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j<R> implements vf1.a.d {
    public static final c z = new c();
    public final e a;
    public final vf1.d.a b;
    public final Engine c;
    public final vf1.a.c d;
    public final c e;
    public final Engine f;
    public final hf1.a g;
    public final hf1.a h;
    public final hf1.a i;
    public final hf1.a j;
    public final AtomicInteger k;
    public l l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public s<?> q;
    public DataSource r;
    public boolean s;
    public GlideException t;
    public boolean u;
    public n<?> v;
    public DecodeJob<R> w;
    public volatile boolean x;
    public boolean y;

    public class a implements Runnable {
        public final com.bumptech.glide.request.h a;

        public a(com.bumptech.glide.request.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SingleRequest singleRequest = (SingleRequest) this.a;
            singleRequest.a.a();
            synchronized (singleRequest.b) {
                synchronized (j.this) {
                    try {
                        e eVar = j.this.a;
                        com.bumptech.glide.request.h hVar = this.a;
                        eVar.getClass();
                        if (eVar.a.contains(new d(hVar, uf1.e.b))) {
                            j jVar = j.this;
                            com.bumptech.glide.request.h hVar2 = this.a;
                            jVar.getClass();
                            try {
                                ((SingleRequest) hVar2).i(jVar.t, 5);
                            } catch (Throwable th) {
                                throw new CallbackException(th);
                            }
                        }
                        j.this.c();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public final com.bumptech.glide.request.h a;

        public b(com.bumptech.glide.request.h hVar) {
            this.a = hVar;
            if (hVar instanceof SingleRequest) {
                ((SingleRequest) hVar).B = System.currentTimeMillis();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            SingleRequest singleRequest = (SingleRequest) this.a;
            singleRequest.a.a();
            synchronized (singleRequest.b) {
                synchronized (j.this) {
                    try {
                        e eVar = j.this.a;
                        com.bumptech.glide.request.h hVar = this.a;
                        eVar.getClass();
                        if (eVar.a.contains(new d(hVar, uf1.e.b))) {
                            j.this.v.a();
                            j jVar = j.this;
                            com.bumptech.glide.request.h hVar2 = this.a;
                            jVar.getClass();
                            try {
                                ((SingleRequest) hVar2).k(jVar.v, jVar.r, jVar.y);
                                j.this.i(this.a);
                            } catch (Throwable th) {
                                throw new CallbackException(th);
                            }
                        }
                        j.this.c();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    @VisibleForTesting
    public static class c {
    }

    public static final class d {
        public final com.bumptech.glide.request.h a;
        public final Executor b;

        public d(com.bumptech.glide.request.h hVar, Executor executor) {
            this.a = hVar;
            this.b = executor;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    public static final class e implements Iterable<d> {
        public final ArrayList a;

        public e(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Iterable
        @NonNull
        public final Iterator<d> iterator() {
            return this.a.iterator();
        }
    }

    @VisibleForTesting
    public j() {
        throw null;
    }

    public j(hf1.a aVar, hf1.a aVar2, hf1.a aVar3, hf1.a aVar4, Engine engine, Engine engine2, vf1.a.c cVar) {
        c cVar2 = z;
        this.a = new e(new ArrayList(2));
        this.b = new vf1.d.a();
        this.k = new AtomicInteger();
        this.g = aVar;
        this.h = aVar2;
        this.i = aVar3;
        this.j = aVar4;
        this.f = engine;
        this.c = engine2;
        this.d = cVar;
        this.e = cVar2;
    }

    @Override // vf1.a.d
    @NonNull
    public final vf1.d.a a() {
        return this.b;
    }

    public final synchronized void b(com.bumptech.glide.request.h hVar, Executor executor) {
        try {
            this.b.a();
            e eVar = this.a;
            eVar.getClass();
            eVar.a.add(new d(hVar, executor));
            if (this.s) {
                d(1);
                executor.execute(new b(hVar));
            } else if (this.u) {
                d(1);
                executor.execute(new a(hVar));
            } else {
                uf1.l.a("Cannot add callbacks to a cancelled EngineJob", !this.x);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        n<?> nVar;
        synchronized (this) {
            try {
                this.b.a();
                uf1.l.a("Not yet complete!", e());
                int iDecrementAndGet = this.k.decrementAndGet();
                uf1.l.a("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    nVar = this.v;
                    h();
                } else {
                    nVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nVar != null) {
            nVar.c();
        }
    }

    public final synchronized void d(int i) {
        n<?> nVar;
        uf1.l.a("Not yet complete!", e());
        if (this.k.getAndAdd(i) == 0 && (nVar = this.v) != null) {
            nVar.a();
        }
    }

    public final boolean e() {
        return this.u || this.s || this.x;
    }

    public final void f() {
        synchronized (this) {
            try {
                this.b.a();
                if (this.x) {
                    h();
                    return;
                }
                if (this.a.a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.u = true;
                l lVar = this.l;
                e eVar = this.a;
                eVar.getClass();
                ArrayList<d> arrayList = new ArrayList(eVar.a);
                d(arrayList.size() + 1);
                this.f.onEngineJobComplete(this, lVar, null);
                for (d dVar : arrayList) {
                    dVar.b.execute(new a(dVar.a));
                }
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this) {
            try {
                this.b.a();
                if (this.x) {
                    this.q.recycle();
                    h();
                    return;
                }
                if (this.a.a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.s) {
                    throw new IllegalStateException("Already have resource");
                }
                c cVar = this.e;
                s<?> sVar = this.q;
                boolean z2 = this.m;
                l lVar = this.l;
                Engine engine = this.c;
                cVar.getClass();
                this.v = new n<>(sVar, z2, true, lVar, engine);
                this.s = true;
                e eVar = this.a;
                eVar.getClass();
                ArrayList<d> arrayList = new ArrayList(eVar.a);
                d(arrayList.size() + 1);
                this.f.onEngineJobComplete(this, this.l, this.v);
                for (d dVar : arrayList) {
                    dVar.b.execute(new b(dVar.a));
                }
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void h() {
        if (this.l == null) {
            throw new IllegalArgumentException();
        }
        this.a.a.clear();
        this.l = null;
        this.v = null;
        this.q = null;
        this.u = false;
        this.x = false;
        this.s = false;
        this.y = false;
        this.w.p();
        this.w = null;
        this.t = null;
        this.r = null;
        this.d.a(this);
    }

    public final synchronized void i(com.bumptech.glide.request.h hVar) {
        try {
            this.b.a();
            e eVar = this.a;
            eVar.a.remove(new d(hVar, uf1.e.b));
            if (this.a.a.isEmpty()) {
                if (!e()) {
                    this.x = true;
                    DecodeJob<R> decodeJob = this.w;
                    decodeJob.D = true;
                    f fVar = decodeJob.B;
                    if (fVar != null) {
                        fVar.cancel();
                    }
                    this.f.onEngineJobCancelled(this, this.l);
                }
                if (this.s || this.u) {
                    if (this.k.get() == 0) {
                        h();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j(DecodeJob<R> decodeJob) {
        hf1.a aVar;
        this.w = decodeJob;
        DecodeJob.Stage stageL = decodeJob.l(DecodeJob.Stage.INITIALIZE);
        if (stageL == DecodeJob.Stage.RESOURCE_CACHE || stageL == DecodeJob.Stage.DATA_CACHE) {
            aVar = this.g;
        } else if (this.n) {
            aVar = this.i;
        } else {
            aVar = this.o ? this.j : this.h;
        }
        aVar.execute(decodeJob);
    }
}
