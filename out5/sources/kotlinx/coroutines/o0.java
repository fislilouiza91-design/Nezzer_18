package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
@SourceDebugExtension({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n*L\n1#1,222:1\n1#2:223\n107#3,10:224\n118#3,2:238\n220#4:234\n221#4:237\n61#5,2:235\n75#6:240\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n*L\n90#1:224,10\n90#1:238,2\n103#1:234\n103#1:237\n103#1:235,2\n142#1:240\n*E\n"})
public abstract class o0<T> extends ax1.g {

    @JvmField
    public int c;

    public o0(int i) {
        this.c = i;
    }

    @NotNull
    public abstract kotlin.coroutines.e<T> d();

    @Nullable
    public Throwable f(@Nullable Object obj) {
        t tVar = obj instanceof t ? (t) obj : null;
        if (tVar != null) {
            return tVar.a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T h(@Nullable Object obj) {
        return obj;
    }

    public final void i(@Nullable Throwable th, @Nullable Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            kotlin.b.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.i.c(th);
        b0.a(new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), d().getContext());
    }

    @Nullable
    public abstract Object j();

    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM42constructorimpl;
        i1 i1Var;
        Object objM42constructorimpl2;
        ax1.h hVar = this.b;
        try {
            kotlin.coroutines.e<T> eVarD = d();
            kotlin.jvm.internal.i.d(eVarD, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            kotlinx.coroutines.internal.j jVar = (kotlinx.coroutines.internal.j) eVarD;
            ContinuationImpl continuationImpl = jVar.e;
            Object obj = jVar.g;
            kotlin.coroutines.h context = continuationImpl.getContext();
            Object objC = ThreadContextKt.c(context, obj);
            f2<?> f2VarD = objC != ThreadContextKt.a ? CoroutineContextKt.d(continuationImpl, context, objC) : null;
            try {
                kotlin.coroutines.h context2 = continuationImpl.getContext();
                Object objJ = j();
                Throwable thF = f(objJ);
                if (thF == null) {
                    int i = this.c;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        i1Var = (i1) context2.get(i1.b.a);
                    } else {
                        i1Var = null;
                    }
                } else {
                    i1Var = null;
                }
                if (i1Var != null && !i1Var.isActive()) {
                    CancellationException cancellationExceptionR = i1Var.r();
                    b(objJ, cancellationExceptionR);
                    continuationImpl.resumeWith(Result.m42constructorimpl(kotlin.g.a(cancellationExceptionR)));
                } else if (thF != null) {
                    continuationImpl.resumeWith(Result.m42constructorimpl(kotlin.g.a(thF)));
                } else {
                    continuationImpl.resumeWith(Result.m42constructorimpl(h(objJ)));
                }
                kotlin.l lVar = kotlin.l.a;
                if (f2VarD == null || f2VarD.i0()) {
                    ThreadContextKt.a(context, objC);
                }
                try {
                    hVar.getClass();
                    objM42constructorimpl2 = Result.m42constructorimpl(kotlin.l.a);
                } catch (Throwable th) {
                    objM42constructorimpl2 = Result.m42constructorimpl(kotlin.g.a(th));
                }
                i(null, Result.m45exceptionOrNullimpl(objM42constructorimpl2));
            } catch (Throwable th2) {
                if (f2VarD == null || f2VarD.i0()) {
                    ThreadContextKt.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                hVar.getClass();
                objM42constructorimpl = Result.m42constructorimpl(kotlin.l.a);
            } catch (Throwable th4) {
                objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th4));
            }
            i(th3, Result.m45exceptionOrNullimpl(objM42constructorimpl));
        }
    }

    public void b(@Nullable Object obj, @NotNull CancellationException cancellationException) {
    }
}
