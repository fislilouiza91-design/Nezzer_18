package xi1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0<TResult> extends g<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f73058a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f73059b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f73060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f73061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Object f73062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f73063f;

    @Override // xi1.g
    @NonNull
    public final void a(@NonNull y yVar, @NonNull b bVar) {
        this.f73059b.a(new q(yVar, bVar));
        u();
    }

    @Override // xi1.g
    @NonNull
    public final void b(@NonNull Executor executor, @NonNull c cVar) {
        this.f73059b.a(new r(executor, cVar));
        u();
    }

    @Override // xi1.g
    @NonNull
    public final void c(@NonNull c cVar) {
        this.f73059b.a(new r(i.f73067a, cVar));
        u();
    }

    @Override // xi1.g
    @NonNull
    public final b0 d(@NonNull Executor executor, @NonNull d dVar) {
        this.f73059b.a(new s(executor, dVar));
        u();
        return this;
    }

    @Override // xi1.g
    @NonNull
    public final b0 e(@NonNull d dVar) {
        d(i.f73067a, dVar);
        return this;
    }

    @Override // xi1.g
    @NonNull
    public final b0 f(@NonNull Executor executor, @NonNull e eVar) {
        this.f73059b.a(new u(executor, eVar));
        u();
        return this;
    }

    @Override // xi1.g
    @NonNull
    public final b0 g(@NonNull e eVar) {
        f(i.f73067a, eVar);
        return this;
    }

    @Override // xi1.g
    @NonNull
    public final <TContinuationResult> g<TContinuationResult> h(@NonNull Executor executor, @NonNull a<TResult, TContinuationResult> aVar) {
        b0 b0Var = new b0();
        this.f73059b.a(new m(executor, aVar, b0Var));
        u();
        return b0Var;
    }

    @Override // xi1.g
    @NonNull
    public final <TContinuationResult> g<TContinuationResult> i(@NonNull Executor executor, @NonNull a<TResult, g<TContinuationResult>> aVar) {
        b0 b0Var = new b0();
        this.f73059b.a(new o(executor, aVar, b0Var));
        u();
        return b0Var;
    }

    @Override // xi1.g
    @Nullable
    public final Exception j() {
        Exception exc;
        synchronized (this.f73058a) {
            exc = this.f73063f;
        }
        return exc;
    }

    @Override // xi1.g
    public final TResult k() {
        TResult tresult;
        synchronized (this.f73058a) {
            try {
                com.google.android.gms.common.internal.g.k("Task is not yet complete", this.f73060c);
                if (this.f73061d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f73063f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.f73062e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // xi1.g
    public final Object l() throws Throwable {
        Object obj;
        synchronized (this.f73058a) {
            try {
                com.google.android.gms.common.internal.g.k("Task is not yet complete", this.f73060c);
                if (this.f73061d) {
                    throw new CancellationException("Task is already canceled.");
                }
                if (IOException.class.isInstance(this.f73063f)) {
                    throw ((Throwable) IOException.class.cast(this.f73063f));
                }
                Exception exc = this.f73063f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.f73062e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // xi1.g
    public final boolean m() {
        return this.f73061d;
    }

    @Override // xi1.g
    public final boolean n() {
        boolean z12;
        synchronized (this.f73058a) {
            z12 = this.f73060c;
        }
        return z12;
    }

    @Override // xi1.g
    public final boolean o() {
        boolean z12;
        synchronized (this.f73058a) {
            try {
                z12 = false;
                if (this.f73060c && !this.f73061d && this.f73063f == null) {
                    z12 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }

    @Override // xi1.g
    @NonNull
    public final <TContinuationResult> g<TContinuationResult> p(Executor executor, f<TResult, TContinuationResult> fVar) {
        b0 b0Var = new b0();
        this.f73059b.a(new v(executor, fVar, b0Var));
        u();
        return b0Var;
    }

    @Override // xi1.g
    @NonNull
    public final <TContinuationResult> g<TContinuationResult> q(@NonNull f<TResult, TContinuationResult> fVar) {
        z zVar = i.f73067a;
        b0 b0Var = new b0();
        this.f73059b.a(new v(zVar, fVar, b0Var));
        u();
        return b0Var;
    }

    public final void r(@NonNull Exception exc) {
        com.google.android.gms.common.internal.g.j(exc, "Exception must not be null");
        synchronized (this.f73058a) {
            if (this.f73060c) {
                throw DuplicateTaskCompletionException.of(this);
            }
            this.f73060c = true;
            this.f73063f = exc;
        }
        this.f73059b.b(this);
    }

    public final void s(@Nullable Object obj) {
        synchronized (this.f73058a) {
            if (this.f73060c) {
                throw DuplicateTaskCompletionException.of(this);
            }
            this.f73060c = true;
            this.f73062e = obj;
        }
        this.f73059b.b(this);
    }

    public final void t() {
        synchronized (this.f73058a) {
            try {
                if (this.f73060c) {
                    return;
                }
                this.f73060c = true;
                this.f73061d = true;
                this.f73059b.b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void u() {
        synchronized (this.f73058a) {
            try {
                if (this.f73060c) {
                    this.f73059b.b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
