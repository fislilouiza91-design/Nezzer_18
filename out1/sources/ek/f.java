package ek;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13216d = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f13217e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f13218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f13219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadPoolExecutor f13220c;

    public interface a<T> {
        Object a(d dVar);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13221a;

        public b(int i10) {
            this.f13221a = i10;
        }
    }

    public interface c<T> extends a<T> {
        int b();
    }

    public class d<T> implements Runnable, ek.a<T>, Comparable<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ek.d.b f13222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ek.b<T> f13223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f13225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13226e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f13227f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f13228g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ ek.d f13229h;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-304010936")) {
                    iSurgeon.surgeon$dispatch("-304010936", new Object[]{this});
                } else {
                    d dVar = d.this;
                    dVar.f13223b.b(dVar);
                }
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2111465399")) {
                    iSurgeon.surgeon$dispatch("-2111465399", new Object[]{this});
                } else {
                    d dVar = d.this;
                    dVar.f13223b.a(dVar);
                }
            }
        }

        public d(ek.d dVar, ek.d.b bVar, ek.b bVar2, boolean z10) {
            this.f13229h = dVar;
            this.f13222a = bVar;
            this.f13223b = bVar2;
            this.f13227f = z10;
            this.f13228g = 1;
            this.f13228g = bVar.b();
        }

        public final boolean a(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-170200855")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-170200855", new Object[]{this, bVar})).booleanValue();
            }
            while (true) {
                synchronized (this) {
                }
                synchronized (bVar) {
                    int i10 = bVar.f13221a;
                    if (i10 > 0) {
                        bVar.f13221a = i10 - 1;
                        synchronized (this) {
                        }
                        return true;
                    }
                    try {
                        bVar.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }

        public final b b(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2029815746")) {
                return (b) iSurgeon.surgeon$dispatch("-2029815746", new Object[]{this, Integer.valueOf(i10)});
            }
            ek.d dVar = this.f13229h;
            if (i10 == 1) {
                return dVar.f13218a;
            }
            if (i10 == 2) {
                return dVar.f13219b;
            }
            return null;
        }

        @Override // java.lang.Comparable
        public final int compareTo(d dVar) {
            d dVar2 = dVar;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "223358894") ? ((Integer) iSurgeon.surgeon$dispatch("223358894", new Object[]{this, dVar2})).intValue() : this.f13222a.compareTo(dVar2.f13222a);
        }

        public final boolean d(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1921434938")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1921434938", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
            }
            b bVarB = b(this.f13226e);
            if (bVarB != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "860432724")) {
                    iSurgeon2.surgeon$dispatch("860432724", new Object[]{this, bVarB});
                } else {
                    synchronized (bVarB) {
                        bVarB.f13221a++;
                        bVarB.notifyAll();
                    }
                }
            }
            this.f13226e = 0;
            b bVarB2 = b(i10);
            if (bVarB2 != null) {
                if (!a(bVarB2)) {
                    return false;
                }
                this.f13226e = i10;
            }
            return true;
        }

        @Override // ek.a
        public final synchronized T get() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-167644126")) {
                return (T) iSurgeon.surgeon$dispatch("-167644126", new Object[]{this});
            }
            while (!this.f13224c) {
                try {
                    wait();
                } catch (Exception unused) {
                }
            }
            return this.f13225d;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1302196667")) {
                iSurgeon.surgeon$dispatch("1302196667", new Object[]{this});
                return;
            }
            ek.b<T> bVar = this.f13223b;
            if (bVar != null) {
                if (this.f13227f) {
                    f.f13217e.post(new a());
                } else {
                    bVar.b(this);
                }
            }
            T t7 = d(this.f13228g) ? (T) this.f13222a.a(this) : null;
            synchronized (this) {
                d(0);
                this.f13225d = t7;
                this.f13224c = true;
                notifyAll();
            }
            ek.b<T> bVar2 = this.f13223b;
            if (bVar2 != null) {
                if (this.f13227f) {
                    f.f13217e.post(new b());
                } else {
                    bVar2.a(this);
                }
            }
        }
    }

    public f(int i10, int i11, PriorityBlockingQueue priorityBlockingQueue) {
        this.f13218a = null;
        this.f13219b = null;
        int i12 = i10 <= 0 ? 1 : i10;
        int i13 = i11 <= i12 ? i12 : i11;
        this.f13220c = new ThreadPoolExecutor(i12, i13, 10L, TimeUnit.SECONDS, priorityBlockingQueue, new ek.c());
        this.f13218a = new b(i12);
        this.f13219b = new b(i13);
    }

    public <T> ek.a<T> a(a<T> aVar, ek.b<T> bVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61435276")) {
            return (ek.a) iSurgeon.surgeon$dispatch("61435276", new Object[]{this, aVar, bVar, Boolean.valueOf(z10)});
        }
        d dVar = new d((ek.d) this, (ek.d.b) aVar, bVar, z10);
        this.f13220c.execute(dVar);
        return dVar;
    }
}
