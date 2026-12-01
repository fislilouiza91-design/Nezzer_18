package androidx.p002lifecycle;

import android.taobao.windvane.extra.uc.i;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f2829k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1.b<f0<? super T>, LiveData<T>.c> f2831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f2834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f2835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f2839j;

    public class LifecycleBoundObserver extends LiveData<T>.c implements v {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        public final x f2840e;

        public LifecycleBoundObserver(x xVar, f0<? super T> f0Var) {
            super(f0Var);
            this.f2840e = xVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        public final void b() {
            this.f2840e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        public final boolean c(x xVar) {
            return this.f2840e == xVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        public final boolean d() {
            return this.f2840e.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.p002lifecycle.v
        public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
            x xVar2 = this.f2840e;
            Lifecycle.State stateB = xVar2.getLifecycle().b();
            if (stateB == Lifecycle.State.DESTROYED) {
                LiveData.this.k(this.f2843a);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateB) {
                a(d());
                state = stateB;
                stateB = xVar2.getLifecycle().b();
            }
        }
    }

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            synchronized (LiveData.this.f2830a) {
                obj = LiveData.this.f2835f;
                LiveData.this.f2835f = LiveData.f2829k;
            }
            LiveData.this.m(obj);
        }
    }

    public class b extends LiveData<T>.c {
        @Override // androidx.lifecycle.LiveData.c
        public final boolean d() {
            return true;
        }
    }

    public abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f0<? super T> f2843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2845c = -1;

        public c(f0<? super T> f0Var) {
            this.f2843a = f0Var;
        }

        public final void a(boolean z10) {
            if (z10 == this.f2844b) {
                return;
            }
            this.f2844b = z10;
            int i10 = z10 ? 1 : -1;
            LiveData liveData = LiveData.this;
            int i11 = liveData.f2832c;
            liveData.f2832c = i10 + i11;
            if (!liveData.f2833d) {
                liveData.f2833d = true;
                while (true) {
                    try {
                        int i12 = liveData.f2832c;
                        if (i11 == i12) {
                            break;
                        }
                        boolean z11 = i11 == 0 && i12 > 0;
                        boolean z12 = i11 > 0 && i12 == 0;
                        if (z11) {
                            liveData.h();
                        } else if (z12) {
                            liveData.i();
                        }
                        i11 = i12;
                    } catch (Throwable th2) {
                        liveData.f2833d = false;
                        throw th2;
                    }
                }
                liveData.f2833d = false;
            }
            if (this.f2844b) {
                liveData.c(this);
            }
        }

        public void b() {
        }

        public boolean c(x xVar) {
            return false;
        }

        public abstract boolean d();
    }

    public LiveData(T t7) {
        this.f2830a = new Object();
        this.f2831b = new g1.b<>();
        this.f2832c = 0;
        this.f2835f = f2829k;
        this.f2839j = new a();
        this.f2834e = t7;
        this.f2836g = 0;
    }

    public static void a(String str) {
        if (!f1.c.a().f13253a.b()) {
            throw new IllegalStateException(i.b("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.c cVar) {
        if (cVar.f2844b) {
            if (!cVar.d()) {
                cVar.a(false);
                return;
            }
            int i10 = cVar.f2845c;
            int i11 = this.f2836g;
            if (i10 >= i11) {
                return;
            }
            cVar.f2845c = i11;
            cVar.f2843a.onChanged((Object) this.f2834e);
        }
    }

    public final void c(@Nullable LiveData<T>.c cVar) {
        if (this.f2837h) {
            this.f2838i = true;
            return;
        }
        this.f2837h = true;
        do {
            this.f2838i = false;
            if (cVar != null) {
                b(cVar);
                cVar = null;
            } else {
                g1.b<f0<? super T>, LiveData<T>.c>.d dVarB = this.f2831b.b();
                while (dVarB.hasNext()) {
                    b((c) ((Map.Entry) dVarB.next()).getValue());
                    if (this.f2838i) {
                        break;
                    }
                }
            }
        } while (this.f2838i);
        this.f2837h = false;
    }

    @Nullable
    public T d() {
        T t7 = (T) this.f2834e;
        if (t7 != f2829k) {
            return t7;
        }
        return null;
    }

    public final boolean e() {
        return this.f2832c > 0;
    }

    @MainThread
    public void f(@NonNull x xVar, @NonNull f0<? super T> f0Var) {
        a("observe");
        if (xVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(xVar, f0Var);
        LiveData<T>.c cVarC = this.f2831b.c(f0Var, lifecycleBoundObserver);
        if (cVarC != null && !cVarC.c(xVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarC != null) {
            return;
        }
        xVar.getLifecycle().a(lifecycleBoundObserver);
    }

    @MainThread
    public void g(@NonNull f0<? super T> f0Var) {
        a("observeForever");
        b bVar = new b(f0Var);
        LiveData<T>.c cVarC = this.f2831b.c(f0Var, bVar);
        if (cVarC instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarC != null) {
            return;
        }
        bVar.a(true);
    }

    public void h() {
    }

    public void i() {
    }

    public void j(T t7) {
        boolean z10;
        synchronized (this.f2830a) {
            z10 = this.f2835f == f2829k;
            this.f2835f = t7;
        }
        if (z10) {
            f1.c.a().c(this.f2839j);
        }
    }

    @MainThread
    public void k(@NonNull f0<? super T> f0Var) {
        a("removeObserver");
        LiveData<T>.c cVarD = this.f2831b.d(f0Var);
        if (cVarD == null) {
            return;
        }
        cVarD.b();
        cVarD.a(false);
    }

    @MainThread
    public void l(@NonNull x xVar) {
        a("removeObservers");
        Iterator<Map.Entry<f0<? super T>, LiveData<T>.c>> it = this.f2831b.iterator();
        while (true) {
            g1.b.e eVar = (g1.b.e) it;
            if (!eVar.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            if (((c) entry.getValue()).c(xVar)) {
                k((f0) entry.getKey());
            }
        }
    }

    @MainThread
    public void m(T t7) {
        a("setValue");
        this.f2836g++;
        this.f2834e = t7;
        c(null);
    }

    public LiveData() {
        this.f2830a = new Object();
        this.f2831b = new g1.b<>();
        this.f2832c = 0;
        Object obj = f2829k;
        this.f2835f = obj;
        this.f2839j = new a();
        this.f2834e = obj;
        this.f2836g = -1;
    }
}
