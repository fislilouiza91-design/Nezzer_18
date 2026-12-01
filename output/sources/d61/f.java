package d61;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f50935d = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Handler f50936e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f50937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f50938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadPoolExecutor f50939c;

    public interface a<T> {
        T run(b bVar);
    }

    public interface b {
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50940a;

        public c(int i12) {
            this.f50940a = i12;
        }
    }

    public interface d<T> extends a<T> {
        int b();
    }

    public class e<T> implements Runnable, d61.a<T>, b, Comparable<e> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d61.d.b f50941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d61.b<T> f50942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f50943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f50944d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f50945e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public T f50946f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f50947g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f50948h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f50949i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ d61.d f50950j;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1388414271")) {
                    iSurgeon.surgeon$dispatch("-1388414271", new Object[]{this});
                    return;
                }
                try {
                    e eVar = e.this;
                    eVar.f50942b.a(eVar);
                } catch (Exception e12) {
                    if (z51.a.a() != 4) {
                        throw e12;
                    }
                    l.d("Exception", e12, new Object[0]);
                }
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1099098562")) {
                    iSurgeon.surgeon$dispatch("1099098562", new Object[]{this});
                    return;
                }
                try {
                    e eVar = e.this;
                    eVar.f50942b.b(eVar);
                } catch (Exception e12) {
                    if (z51.a.a() != 4) {
                        throw e12;
                    }
                    l.d("Exception", e12, new Object[0]);
                }
            }
        }

        public e(d61.d dVar, d61.d.b bVar, d61.b bVar2, boolean z12) {
            this.f50950j = dVar;
            this.f50941a = bVar;
            this.f50942b = bVar2;
            this.f50948h = z12;
            this.f50949i = 1;
            this.f50949i = bVar.b();
        }

        public final boolean a(c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2134481450")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2134481450", new Object[]{this, cVar})).booleanValue();
            }
            while (true) {
                synchronized (this) {
                    try {
                        if (this.f50944d) {
                            this.f50943c = null;
                            return false;
                        }
                        this.f50943c = cVar;
                        synchronized (cVar) {
                            int i12 = cVar.f50940a;
                            if (i12 > 0) {
                                cVar.f50940a = i12 - 1;
                                synchronized (this) {
                                    this.f50943c = null;
                                }
                                return true;
                            }
                            try {
                                cVar.wait();
                            } catch (InterruptedException unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public final c b(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1940117281")) {
                return (c) iSurgeon.surgeon$dispatch("-1940117281", new Object[]{this, Integer.valueOf(i12)});
            }
            d61.d dVar = this.f50950j;
            if (i12 == 1) {
                return dVar.f50937a;
            }
            if (i12 == 2) {
                return dVar.f50938b;
            }
            return null;
        }

        @Override // d61.a
        public final synchronized void cancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "635328017")) {
                iSurgeon.surgeon$dispatch("635328017", new Object[]{this});
                return;
            }
            if (this.f50944d) {
                return;
            }
            this.f50944d = true;
            c cVar = this.f50943c;
            if (cVar != null) {
                synchronized (cVar) {
                    this.f50943c.notifyAll();
                }
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(e eVar) {
            e eVar2 = eVar;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1399458967") ? ((Integer) iSurgeon.surgeon$dispatch("-1399458967", new Object[]{this, eVar2})).intValue() : this.f50941a.compareTo(eVar2.f50941a);
        }

        public final boolean d(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-637187411")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-637187411", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
            }
            c cVarB = b(this.f50947g);
            if (cVarB != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1401054269")) {
                    iSurgeon2.surgeon$dispatch("-1401054269", new Object[]{this, cVarB});
                } else {
                    synchronized (cVarB) {
                        cVarB.f50940a++;
                        cVarB.notifyAll();
                    }
                }
            }
            this.f50947g = 0;
            c cVarB2 = b(i12);
            if (cVarB2 != null) {
                if (!a(cVarB2)) {
                    return false;
                }
                this.f50947g = i12;
            }
            return true;
        }

        @Override // d61.a
        public final synchronized T get() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1238736503")) {
                return (T) iSurgeon.surgeon$dispatch("-1238736503", new Object[]{this});
            }
            while (!this.f50945e) {
                try {
                    wait();
                } catch (Exception unused) {
                }
            }
            return this.f50946f;
        }

        @Override // d61.a
        public final boolean isCancelled() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1926302012") ? ((Boolean) iSurgeon.surgeon$dispatch("1926302012", new Object[]{this})).booleanValue() : this.f50944d;
        }

        @Override // java.lang.Runnable
        public final void run() throws Exception {
            T t7;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-924627596")) {
                iSurgeon.surgeon$dispatch("-924627596", new Object[]{this});
                return;
            }
            d61.b<T> bVar = this.f50942b;
            if (bVar != null) {
                if (this.f50948h) {
                    f.f50936e.post(new a());
                } else {
                    try {
                        bVar.a(this);
                    } catch (Exception e12) {
                        if (z51.a.a() != 4) {
                            throw e12;
                        }
                        l.d("Exception", e12, new Object[0]);
                    }
                }
            }
            if (d(this.f50949i)) {
                try {
                    t7 = (T) this.f50941a.run(this);
                } catch (Exception e13) {
                    if (z51.a.a() != 4) {
                        throw e13;
                    }
                    l.d("Exception", e13, new Object[0]);
                    t7 = null;
                }
            } else {
                t7 = null;
            }
            synchronized (this) {
                d(0);
                this.f50946f = t7;
                this.f50945e = true;
                notifyAll();
            }
            d61.b<T> bVar2 = this.f50942b;
            if (bVar2 != null) {
                if (this.f50948h) {
                    f.f50936e.post(new b());
                    return;
                }
                try {
                    bVar2.b(this);
                } catch (Exception e14) {
                    if (z51.a.a() != 4) {
                        throw e14;
                    }
                    l.d("Exception", e14, new Object[0]);
                }
            }
        }
    }

    public f(String str, int i12, int i13, PriorityBlockingQueue priorityBlockingQueue) {
        this.f50937a = null;
        this.f50938b = null;
        int i14 = i12 <= 0 ? 1 : i12;
        int i15 = i13 <= i14 ? i14 : i13;
        this.f50939c = new ThreadPoolExecutor(i14, i15, 10L, TimeUnit.SECONDS, priorityBlockingQueue, new d61.c(str));
        this.f50937a = new c(i14);
        this.f50938b = new c(i15);
    }

    public <T> d61.a<T> a(a<T> aVar, d61.b<T> bVar, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988486835")) {
            return (d61.a) iSurgeon.surgeon$dispatch("988486835", new Object[]{this, aVar, bVar, Boolean.valueOf(z12)});
        }
        e eVar = new e((d61.d) this, (d61.d.b) aVar, bVar, z12);
        this.f50939c.execute(eVar);
        return eVar;
    }
}
