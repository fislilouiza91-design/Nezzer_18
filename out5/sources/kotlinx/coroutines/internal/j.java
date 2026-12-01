package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
@SourceDebugExtension({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,317:1\n243#1,8:381\n255#1:389\n256#1,2:400\n258#1:404\n1#2:318\n1#2:324\n1#2:365\n297#3,5:319\n302#3,12:325\n314#3:359\n297#3,5:360\n302#3,12:366\n314#3:419\n200#4,3:337\n203#4,14:345\n200#4,3:378\n203#4,14:405\n95#5,5:340\n107#5,10:390\n118#5,2:402\n107#5,13:420\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n*L\n224#1:381,8\n225#1:389\n225#1:400,2\n225#1:404\n202#1:324\n223#1:365\n202#1:319,5\n202#1:325,12\n202#1:359\n223#1:360,5\n223#1:366,12\n223#1:419\n202#1:337,3\n202#1:345,14\n223#1:378,3\n223#1:405,14\n203#1:340,5\n225#1:390,10\n225#1:402,2\n255#1:420,13\n*E\n"})
public final class j<T> extends o0<T> implements gv1.b, kotlin.coroutines.e<T> {

    @NotNull
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_reusableCancellableContinuation");

    @Volatile
    @Nullable
    private volatile Object _reusableCancellableContinuation;

    @JvmField
    @NotNull
    public final kotlinx.coroutines.z d;

    @JvmField
    @NotNull
    public final ContinuationImpl e;

    @JvmField
    @Nullable
    public Object f;

    @JvmField
    @NotNull
    public final Object g;

    public j(@NotNull kotlinx.coroutines.z zVar, @NotNull ContinuationImpl continuationImpl) {
        super(-1);
        this.d = zVar;
        this.e = continuationImpl;
        this.f = k.a;
        this.g = ThreadContextKt.b(continuationImpl.getContext());
    }

    @Override // kotlinx.coroutines.o0
    public final void b(@Nullable Object obj, @NotNull CancellationException cancellationException) {
        if (obj instanceof kotlinx.coroutines.u) {
            ((kotlinx.coroutines.u) obj).getClass();
            throw null;
        }
    }

    @Override // kotlinx.coroutines.o0
    @NotNull
    public final kotlin.coroutines.e<T> d() {
        return this;
    }

    @Override // gv1.b
    @Nullable
    public final gv1.b getCallerFrame() {
        ContinuationImpl continuationImpl = this.e;
        if (androidx.fragment.app.g0.b(continuationImpl)) {
            return continuationImpl;
        }
        return null;
    }

    @Override // kotlin.coroutines.e
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return this.e.getContext();
    }

    @Override // gv1.b
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.o0
    @Nullable
    public final Object j() {
        Object obj = this.f;
        this.f = k.a;
        return obj;
    }

    @Override // kotlin.coroutines.e
    public final void resumeWith(@NotNull Object obj) {
        ContinuationImpl continuationImpl = this.e;
        kotlin.coroutines.h context = continuationImpl.getContext();
        Throwable thM45exceptionOrNullimpl = Result.m45exceptionOrNullimpl(obj);
        Object tVar = thM45exceptionOrNullimpl == null ? obj : new kotlinx.coroutines.t(false, thM45exceptionOrNullimpl);
        kotlinx.coroutines.z zVar = this.d;
        if (zVar.l0(context)) {
            this.f = tVar;
            this.c = 0;
            zVar.j0(context, this);
            return;
        }
        v0 v0VarA = c2.a();
        if (v0VarA.c >= 4294967296L) {
            this.f = tVar;
            this.c = 0;
            v0VarA.n0(this);
            return;
        }
        v0VarA.o0(true);
        try {
            kotlin.coroutines.h context2 = continuationImpl.getContext();
            Object objC = ThreadContextKt.c(context2, this.g);
            try {
                continuationImpl.resumeWith(obj);
                kotlin.l lVar = kotlin.l.a;
                ThreadContextKt.a(context2, objC);
                while (v0VarA.q0()) {
                }
            } catch (Throwable th) {
                ThreadContextKt.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                i(th2, null);
            } finally {
                v0VarA.m0(true);
            }
        }
    }

    @NotNull
    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + kotlinx.coroutines.g0.b(this.e) + ']';
    }
}
