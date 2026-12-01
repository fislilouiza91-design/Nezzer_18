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
    public static final int f52260d = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f52261e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f52262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f52263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadPoolExecutor f52264c;

    public interface a<T> {
        Object a(d dVar);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52265a;

        public b(int i12) {
            this.f52265a = i12;
        }
    }

    public interface c<T> extends a<T> {
        int b();
    }

    public class d<T> implements Runnable, ek.a<T>, Comparable<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ek.d.b f52266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ek.b<T> f52267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f52268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f52269d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f52270e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f52271f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f52272g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ ek.d f52273h;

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
                    dVar.f52267b.b(dVar);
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
                    dVar.f52267b.a(dVar);
                }
            }
        }

        public d(ek.d dVar, ek.d.b bVar, ek.b bVar2, boolean z12) {
            this.f52273h = dVar;
            this.f52266a = bVar;
            this.f52267b = bVar2;
            this.f52271f = z12;
            this.f52272g = 1;
            this.f52272g = bVar.b();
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
                    int i12 = bVar.f52265a;
                    if (i12 > 0) {
                        bVar.f52265a = i12 - 1;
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

        public final b b(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2029815746")) {
                return (b) iSurgeon.surgeon$dispatch("-2029815746", new Object[]{this, Integer.valueOf(i12)});
            }
            ek.d dVar = this.f52273h;
            if (i12 == 1) {
                return dVar.f52262a;
            }
            if (i12 == 2) {
                return dVar.f52263b;
            }
            return null;
        }

        @Override // java.lang.Comparable
        public final int compareTo(d dVar) {
            d dVar2 = dVar;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "223358894") ? ((Integer) iSurgeon.surgeon$dispatch("223358894", new Object[]{this, dVar2})).intValue() : this.f52266a.compareTo(dVar2.f52266a);
        }

        public final boolean d(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1921434938")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1921434938", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
            }
            b bVarB = b(this.f52270e);
            if (bVarB != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "860432724")) {
                    iSurgeon2.surgeon$dispatch("860432724", new Object[]{this, bVarB});
                } else {
                    synchronized (bVarB) {
                        bVarB.f52265a++;
                        bVarB.notifyAll();
                    }
                }
            }
            this.f52270e = 0;
            b bVarB2 = b(i12);
            if (bVarB2 != null) {
                if (!a(bVarB2)) {
                    return false;
                }
                this.f52270e = i12;
            }
            return true;
        }

        @Override // ek.a
        public final synchronized T get() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-167644126")) {
                return (T) iSurgeon.surgeon$dispatch("-167644126", new Object[]{this});
            }
            while (!this.f52268c) {
                try {
                    wait();
                } catch (Exception unused) {
                }
            }
            return this.f52269d;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1302196667")) {
                iSurgeon.surgeon$dispatch("1302196667", new Object[]{this});
                return;
            }
            ek.b<T> bVar = this.f52267b;
            if (bVar != null) {
                if (this.f52271f) {
                    f.f52261e.post(new a());
                } else {
                    bVar.b(this);
                }
            }
            T t7 = d(this.f52272g) ? (T) this.f52266a.a(this) : null;
            synchronized (this) {
                d(0);
                this.f52269d = t7;
                this.f52268c = true;
                notifyAll();
            }
            ek.b<T> bVar2 = this.f52267b;
            if (bVar2 != null) {
                if (this.f52271f) {
                    f.f52261e.post(new b());
                } else {
                    bVar2.a(this);
                }
            }
        }
    }

    public f(int i12, int i13, PriorityBlockingQueue priorityBlockingQueue) {
        this.f52262a = null;
        this.f52263b = null;
        int i14 = i12 <= 0 ? 1 : i12;
        int i15 = i13 <= i14 ? i14 : i13;
        this.f52264c = new ThreadPoolExecutor(i14, i15, 10L, TimeUnit.SECONDS, priorityBlockingQueue, new ek.c());
        this.f52262a = new b(i14);
        this.f52263b = new b(i15);
    }

    public <T> ek.a<T> a(a<T> aVar, ek.b<T> bVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61435276")) {
            return (ek.a) iSurgeon.surgeon$dispatch("61435276", new Object[]{this, aVar, bVar, Boolean.valueOf(z12)});
        }
        d dVar = new d((ek.d) this, (ek.d.b) aVar, bVar, z12);
        this.f52264c.execute(dVar);
        return dVar;
    }
}
