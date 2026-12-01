package androidx.p004lifecycle;

import android.taobao.windvane.extra.uc.i;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f3357k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1.b<f0<? super T>, LiveData<T>.c> f3359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f3362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f3363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f3367j;

    public class LifecycleBoundObserver extends LiveData<T>.c implements v {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        public final x f3368e;

        public LifecycleBoundObserver(x xVar, f0<? super T> f0Var) {
            super(f0Var);
            this.f3368e = xVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        public final void b() {
            this.f3368e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        public final boolean c(x xVar) {
            return this.f3368e == xVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        public final boolean d() {
            return this.f3368e.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.p004lifecycle.v
        public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
            x xVar2 = this.f3368e;
            Lifecycle.State stateB = xVar2.getLifecycle().b();
            if (stateB == Lifecycle.State.DESTROYED) {
                LiveData.this.k(this.f3371a);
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
            synchronized (LiveData.this.f3358a) {
                obj = LiveData.this.f3363f;
                LiveData.this.f3363f = LiveData.f3357k;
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
        public final f0<? super T> f3371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3373c = -1;

        public c(f0<? super T> f0Var) {
            this.f3371a = f0Var;
        }

        public final void a(boolean z12) {
            if (z12 == this.f3372b) {
                return;
            }
            this.f3372b = z12;
            int i12 = z12 ? 1 : -1;
            LiveData liveData = LiveData.this;
            int i13 = liveData.f3360c;
            liveData.f3360c = i12 + i13;
            if (!liveData.f3361d) {
                liveData.f3361d = true;
                while (true) {
                    try {
                        int i14 = liveData.f3360c;
                        if (i13 == i14) {
                            break;
                        }
                        boolean z13 = i13 == 0 && i14 > 0;
                        boolean z14 = i13 > 0 && i14 == 0;
                        if (z13) {
                            liveData.h();
                        } else if (z14) {
                            liveData.i();
                        }
                        i13 = i14;
                    } catch (Throwable th2) {
                        liveData.f3361d = false;
                        throw th2;
                    }
                }
                liveData.f3361d = false;
            }
            if (this.f3372b) {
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
        this.f3358a = new Object();
        this.f3359b = new g1.b<>();
        this.f3360c = 0;
        this.f3363f = f3357k;
        this.f3367j = new a();
        this.f3362e = t7;
        this.f3364g = 0;
    }

    public static void a(String str) {
        if (!f1.c.a().f52548a.b()) {
            throw new IllegalStateException(i.b("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.c cVar) {
        if (cVar.f3372b) {
            if (!cVar.d()) {
                cVar.a(false);
                return;
            }
            int i12 = cVar.f3373c;
            int i13 = this.f3364g;
            if (i12 >= i13) {
                return;
            }
            cVar.f3373c = i13;
            cVar.f3371a.onChanged((Object) this.f3362e);
        }
    }

    public final void c(@Nullable LiveData<T>.c cVar) {
        if (this.f3365h) {
            this.f3366i = true;
            return;
        }
        this.f3365h = true;
        do {
            this.f3366i = false;
            if (cVar != null) {
                b(cVar);
                cVar = null;
            } else {
                g1.b<f0<? super T>, LiveData<T>.c>.d dVarB = this.f3359b.b();
                while (dVarB.hasNext()) {
                    b((c) ((Map.Entry) dVarB.next()).getValue());
                    if (this.f3366i) {
                        break;
                    }
                }
            }
        } while (this.f3366i);
        this.f3365h = false;
    }

    @Nullable
    public T d() {
        T t7 = (T) this.f3362e;
        if (t7 != f3357k) {
            return t7;
        }
        return null;
    }

    public final boolean e() {
        return this.f3360c > 0;
    }

    @MainThread
    public void f(@NonNull x xVar, @NonNull f0<? super T> f0Var) {
        a("observe");
        if (xVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(xVar, f0Var);
        LiveData<T>.c cVarC = this.f3359b.c(f0Var, lifecycleBoundObserver);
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
        LiveData<T>.c cVarC = this.f3359b.c(f0Var, bVar);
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
        boolean z12;
        synchronized (this.f3358a) {
            z12 = this.f3363f == f3357k;
            this.f3363f = t7;
        }
        if (z12) {
            f1.c.a().c(this.f3367j);
        }
    }

    @MainThread
    public void k(@NonNull f0<? super T> f0Var) {
        a("removeObserver");
        LiveData<T>.c cVarD = this.f3359b.d(f0Var);
        if (cVarD == null) {
            return;
        }
        cVarD.b();
        cVarD.a(false);
    }

    @MainThread
    public void l(@NonNull x xVar) {
        a("removeObservers");
        Iterator<Map.Entry<f0<? super T>, LiveData<T>.c>> it = this.f3359b.iterator();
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
        this.f3364g++;
        this.f3362e = t7;
        c(null);
    }

    public LiveData() {
        this.f3358a = new Object();
        this.f3359b = new g1.b<>();
        this.f3360c = 0;
        Object obj = f3357k;
        this.f3363f = obj;
        this.f3367j = new a();
        this.f3362e = obj;
        this.f3364g = -1;
    }
}
