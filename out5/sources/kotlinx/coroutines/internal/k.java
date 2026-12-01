package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.v0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 2 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,317:1\n297#1,5:325\n302#1,12:331\n314#1:387\n301#1:389\n302#1,12:391\n314#1:420\n217#2,7:318\n224#2:346\n243#2,8:347\n225#2:355\n255#2:356\n256#2,2:367\n258#2:371\n227#2:372\n229#2:388\n1#3:330\n1#3:390\n1#3:421\n200#4,3:343\n203#4,14:373\n200#4,17:403\n200#4,17:422\n107#5,10:357\n118#5,2:369\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n*L\n282#1:325,5\n282#1:331,12\n282#1:387\n287#1:389\n287#1:391,12\n287#1:420\n282#1:318,7\n282#1:346\n282#1:347,8\n282#1:355\n282#1:356\n282#1:367,2\n282#1:371\n282#1:372\n282#1:388\n282#1:330\n287#1:390\n282#1:343,3\n282#1:373,14\n287#1:403,17\n313#1:422,17\n282#1:357,10\n282#1:369,2\n*E\n"})
public final class k {

    @NotNull
    public static final c0 a = new c0("UNDEFINED");

    @JvmField
    @NotNull
    public static final c0 b = new c0("REUSABLE_CLAIMED");

    @InternalCoroutinesApi
    public static final void a(@NotNull Object obj, @NotNull kotlin.coroutines.e eVar) {
        if (!(eVar instanceof j)) {
            eVar.resumeWith(obj);
            return;
        }
        j jVar = (j) eVar;
        Throwable thM45exceptionOrNullimpl = Result.m45exceptionOrNullimpl(obj);
        Object tVar = thM45exceptionOrNullimpl == null ? obj : new kotlinx.coroutines.t(false, thM45exceptionOrNullimpl);
        ContinuationImpl continuationImpl = jVar.e;
        kotlin.coroutines.h context = continuationImpl.getContext();
        kotlinx.coroutines.z zVar = jVar.d;
        if (zVar.l0(context)) {
            jVar.f = tVar;
            jVar.c = 1;
            zVar.j0(continuationImpl.getContext(), jVar);
            return;
        }
        v0 v0VarA = c2.a();
        if (v0VarA.c >= 4294967296L) {
            jVar.f = tVar;
            jVar.c = 1;
            v0VarA.n0(jVar);
            return;
        }
        v0VarA.o0(true);
        try {
            i1 i1Var = (i1) continuationImpl.getContext().get(i1.b.a);
            if (i1Var == null || i1Var.isActive()) {
                Object obj2 = jVar.g;
                kotlin.coroutines.h context2 = continuationImpl.getContext();
                Object objC = ThreadContextKt.c(context2, obj2);
                f2<?> f2VarD = objC != ThreadContextKt.a ? CoroutineContextKt.d(continuationImpl, context2, objC) : null;
                try {
                    continuationImpl.resumeWith(obj);
                    kotlin.l lVar = kotlin.l.a;
                    if (f2VarD == null || f2VarD.i0()) {
                        ThreadContextKt.a(context2, objC);
                    }
                } catch (Throwable th) {
                    if (f2VarD == null || f2VarD.i0()) {
                        ThreadContextKt.a(context2, objC);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionR = i1Var.r();
                jVar.b(tVar, cancellationExceptionR);
                jVar.resumeWith(Result.m42constructorimpl(kotlin.g.a(cancellationExceptionR)));
            }
            while (v0VarA.q0()) {
            }
        } catch (Throwable th2) {
            try {
                jVar.i(th2, null);
            } finally {
                v0VarA.m0(true);
            }
        }
    }
}
