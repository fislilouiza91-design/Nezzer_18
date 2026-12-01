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
    public final Object a = new Object();
    public final x b = new x();
    public boolean c;
    public volatile boolean d;

    @Nullable
    public Object e;
    public Exception f;

    @Override // xi1.g
    @NonNull
    public final void a(@NonNull y yVar, @NonNull b bVar) {
        this.b.a(new q(yVar, bVar));
        u();
    }

    @Override // xi1.g
    @NonNull
    public final void b(@NonNull Executor executor, @NonNull c cVar) {
        this.b.a(new r(executor, cVar));
        u();
    }

    @Override // xi1.g
    @NonNull
    public final void c(@NonNull c cVar) {
        this.b.a(new r(i.a, cVar));
        u();
    }

    @Override // xi1.g
    @NonNull
    public final b0 d(@NonNull Executor executor, @NonNull d dVar) {
        this.b.a(new s(executor, dVar));
        u();
        return this;
    }

    @Override // xi1.g
    @NonNull
    public final b0 e(@NonNull d dVar) {
        d(i.a, dVar);
        return this;
    }

    @Override // xi1.g
    @NonNull
    public final b0 f(@NonNull Executor executor, @NonNull e eVar) {
        this.b.a(new u(executor, eVar));
        u();
        return this;
    }

    @Override // xi1.g
    @NonNull
    public final b0 g(@NonNull e eVar) {
        f(i.a, eVar);
        return this;
    }

    @Override // xi1.g
    @NonNull
    public final <TContinuationResult> g<TContinuationResult> h(@NonNull Executor executor, @NonNull a<TResult, TContinuationResult> aVar) {
        b0 b0Var = new b0();
        this.b.a(new m(executor, aVar, b0Var));
        u();
        return b0Var;
    }

    @Override // xi1.g
    @NonNull
    public final <TContinuationResult> g<TContinuationResult> i(@NonNull Executor executor, @NonNull a<TResult, g<TContinuationResult>> aVar) {
        b0 b0Var = new b0();
        this.b.a(new o(executor, aVar, b0Var));
        u();
        return b0Var;
    }

    @Override // xi1.g
    @Nullable
    public final Exception j() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // xi1.g
    public final TResult k() {
        TResult tresult;
        synchronized (this.a) {
            try {
                com.google.android.gms.common.internal.g.k("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                tresult = (TResult) this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // xi1.g
    public final Object l() throws Throwable {
        Object obj;
        synchronized (this.a) {
            try {
                com.google.android.gms.common.internal.g.k("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                if (IOException.class.isInstance(this.f)) {
                    throw ((Throwable) IOException.class.cast(this.f));
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // xi1.g
    public final boolean m() {
        return this.d;
    }

    @Override // xi1.g
    public final boolean n() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // xi1.g
    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // xi1.g
    @NonNull
    public final <TContinuationResult> g<TContinuationResult> p(Executor executor, f<TResult, TContinuationResult> fVar) {
        b0 b0Var = new b0();
        this.b.a(new v(executor, fVar, b0Var));
        u();
        return b0Var;
    }

    @Override // xi1.g
    @NonNull
    public final <TContinuationResult> g<TContinuationResult> q(@NonNull f<TResult, TContinuationResult> fVar) {
        z zVar = i.a;
        b0 b0Var = new b0();
        this.b.a(new v(zVar, fVar, b0Var));
        u();
        return b0Var;
    }

    public final void r(@NonNull Exception exc) {
        com.google.android.gms.common.internal.g.j(exc, "Exception must not be null");
        synchronized (this.a) {
            if (this.c) {
                throw DuplicateTaskCompletionException.of(this);
            }
            this.c = true;
            this.f = exc;
        }
        this.b.b(this);
    }

    public final void s(@Nullable Object obj) {
        synchronized (this.a) {
            if (this.c) {
                throw DuplicateTaskCompletionException.of(this);
            }
            this.c = true;
            this.e = obj;
        }
        this.b.b(this);
    }

    public final void t() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
