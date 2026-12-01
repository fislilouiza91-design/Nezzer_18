package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 4 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,222:1\n200#1,17:240\n1#2:223\n255#3:224\n256#3,2:235\n258#3:239\n107#4,10:225\n118#4,2:237\n61#5,2:257\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n*L\n190#1:240,17\n178#1:224\n178#1:235,2\n178#1:239\n178#1:225,10\n178#1:237,2\n220#1:257,2\n*E\n"})
public final class p0 {
    public static final void a(@NotNull j jVar, @NotNull kotlin.coroutines.e eVar, boolean z) {
        Object obj = j.g.get(jVar);
        Throwable thF = jVar.f(obj);
        Object objM42constructorimpl = Result.m42constructorimpl(thF != null ? kotlin.g.a(thF) : jVar.h(obj));
        if (!z) {
            eVar.resumeWith(objM42constructorimpl);
            return;
        }
        kotlin.jvm.internal.i.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        kotlinx.coroutines.internal.j jVar2 = (kotlinx.coroutines.internal.j) eVar;
        ContinuationImpl continuationImpl = jVar2.e;
        kotlin.coroutines.h context = continuationImpl.getContext();
        Object objC = ThreadContextKt.c(context, jVar2.g);
        f2<?> f2VarD = objC != ThreadContextKt.a ? CoroutineContextKt.d(continuationImpl, context, objC) : null;
        try {
            continuationImpl.resumeWith(objM42constructorimpl);
            kotlin.l lVar = kotlin.l.a;
        } finally {
            if (f2VarD == null || f2VarD.i0()) {
                ThreadContextKt.a(context, objC);
            }
        }
    }
}
