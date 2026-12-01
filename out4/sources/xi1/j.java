package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    public static <TResult> TResult a(@NonNull g<TResult> gVar) throws ExecutionException, InterruptedException {
        com.google.android.gms.common.internal.g.h("Must not be called on the main application thread");
        com.google.android.gms.common.internal.g.g();
        com.google.android.gms.common.internal.g.j(gVar, "Task must not be null");
        if (gVar.n()) {
            return (TResult) f(gVar);
        }
        k kVar = new k();
        y yVar = i.b;
        gVar.f(yVar, kVar);
        gVar.d(yVar, kVar);
        gVar.a(yVar, kVar);
        kVar.a.await();
        return (TResult) f(gVar);
    }

    public static <TResult> TResult b(@NonNull g<TResult> gVar, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        com.google.android.gms.common.internal.g.h("Must not be called on the main application thread");
        com.google.android.gms.common.internal.g.g();
        com.google.android.gms.common.internal.g.j(gVar, "Task must not be null");
        com.google.android.gms.common.internal.g.j(timeUnit, "TimeUnit must not be null");
        if (gVar.n()) {
            return (TResult) f(gVar);
        }
        k kVar = new k();
        y yVar = i.b;
        gVar.f(yVar, kVar);
        gVar.d(yVar, kVar);
        gVar.a(yVar, kVar);
        if (kVar.a.await(j, timeUnit)) {
            return (TResult) f(gVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @NonNull
    @Deprecated
    public static b0 c(@NonNull Executor executor, @NonNull Callable callable) {
        com.google.android.gms.common.internal.g.j(executor, "Executor must not be null");
        b0 b0Var = new b0();
        executor.execute(new c0(b0Var, callable));
        return b0Var;
    }

    @NonNull
    public static b0 d(@NonNull Exception exc) {
        b0 b0Var = new b0();
        b0Var.r(exc);
        return b0Var;
    }

    @NonNull
    public static b0 e(Object obj) {
        b0 b0Var = new b0();
        b0Var.s(obj);
        return b0Var;
    }

    public static Object f(@NonNull g gVar) throws ExecutionException {
        if (gVar.o()) {
            return gVar.k();
        }
        if (gVar.m()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(gVar.j());
    }
}
