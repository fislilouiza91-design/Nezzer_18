package kotlinx.coroutines;

import com.uc.webview.export.extension.UCCore;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
@SourceDebugExtension({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImplKt\n+ 4 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,662:1\n230#1,2:666\n232#1,8:669\n230#1,10:677\n230#1,10:688\n1#2:663\n24#3:664\n24#3:665\n22#3:687\n21#3:698\n22#3,3:699\n21#3:702\n22#3,3:703\n22#3:711\n21#3,4:712\n22#4:668\n13#4:710\n61#5,2:706\n61#5,2:708\n61#5,2:716\n*S KotlinDebug\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n*L\n246#1:666,2\n246#1:669,8\n249#1:677,10\n254#1:688,10\n72#1:664\n158#1:665\n252#1:687\n277#1:698\n278#1:699,3\n287#1:702\n288#1:703,3\n389#1:711\n392#1:712,4\n246#1:668\n350#1:710\n329#1:706,2\n339#1:708,2\n613#1:716,2\n*E\n"})
public final class j<T> extends o0<T> implements i<T>, gv1.b, h2 {

    @NotNull
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(j.class, "_decisionAndIndex");

    @NotNull
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_state");

    @NotNull
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_parentHandle");

    @Volatile
    private volatile int _decisionAndIndex;

    @Volatile
    @Nullable
    private volatile Object _parentHandle;

    @Volatile
    @Nullable
    private volatile Object _state;

    @NotNull
    public final kotlin.coroutines.e<T> d;

    @NotNull
    public final kotlin.coroutines.h e;

    public j(int i, @NotNull kotlin.coroutines.e eVar) {
        super(i);
        this.d = eVar;
        this.e = eVar.getContext();
        this._decisionAndIndex = 536870911;
        this._state = b.a;
    }

    public static Object A(v1 v1Var, Object obj, int i, kv1.l lVar) {
        if (obj instanceof t) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (lVar != null || (v1Var instanceof h)) {
            return new s(obj, v1Var instanceof h ? (h) v1Var : null, lVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void w(v1 v1Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + v1Var + ", already has " + obj).toString());
    }

    public final kotlinx.coroutines.internal.c0 B(Object obj, kv1.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z = obj2 instanceof v1;
            kotlinx.coroutines.internal.c0 c0Var = k.a;
            if (!z) {
                boolean z2 = obj2 instanceof s;
                return null;
            }
            Object objA = A((v1) obj2, obj, this.c, lVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objA)) {
                    if (!v()) {
                        n();
                    }
                    return c0Var;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // kotlinx.coroutines.h2
    public final void a(@NotNull kotlinx.coroutines.internal.a0<?> a0Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        u(a0Var);
    }

    @Override // kotlinx.coroutines.o0
    public final void b(@Nullable Object obj, @NotNull CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof v1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof t) {
                return;
            }
            if (!(obj2 instanceof s)) {
                cancellationException2 = cancellationException;
                s sVar = new s(obj2, (h) null, (kv1.l) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, sVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            s sVar2 = (s) obj2;
            if (sVar2.e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            s sVarA = s.a(sVar2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, sVarA)) {
                    h hVar = sVar2.b;
                    if (hVar != null) {
                        k(hVar, cancellationException);
                    }
                    kv1.l<Throwable, kotlin.l> lVar = sVar2.c;
                    if (lVar != null) {
                        l(lVar, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // kotlinx.coroutines.i
    public final boolean c(@Nullable Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof v1)) {
                return false;
            }
            m mVar = new m(this, th, (obj instanceof h) || (obj instanceof kotlinx.coroutines.internal.a0));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                    v1 v1Var = (v1) obj;
                    if (v1Var instanceof h) {
                        k((h) obj, th);
                    } else if (v1Var instanceof kotlinx.coroutines.internal.a0) {
                        m((kotlinx.coroutines.internal.a0) obj, th);
                    }
                    if (!v()) {
                        n();
                    }
                    o(this.c);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // kotlinx.coroutines.o0
    @NotNull
    public final kotlin.coroutines.e<T> d() {
        return this.d;
    }

    @Override // kotlinx.coroutines.i
    @Nullable
    public final kotlinx.coroutines.internal.c0 e(Object obj, @Nullable kv1.l lVar) {
        return B(obj, lVar);
    }

    @Override // kotlinx.coroutines.o0
    @Nullable
    public final Throwable f(@Nullable Object obj) {
        Throwable thF = super.f(obj);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    @Override // kotlinx.coroutines.i
    public final void g(T t, @Nullable kv1.l<? super Throwable, kotlin.l> lVar) {
        y(t, this.c, lVar);
    }

    @Override // gv1.b
    @Nullable
    public final gv1.b getCallerFrame() {
        kotlin.coroutines.e<T> eVar = this.d;
        if (eVar instanceof gv1.b) {
            return (gv1.b) eVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.e
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return this.e;
    }

    @Override // gv1.b
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.o0
    public final <T> T h(@Nullable Object obj) {
        return obj instanceof s ? (T) ((s) obj).a : obj;
    }

    @Override // kotlinx.coroutines.i
    public final boolean isActive() {
        return g.get(this) instanceof v1;
    }

    @Override // kotlinx.coroutines.o0
    @Nullable
    public final Object j() {
        return g.get(this);
    }

    public final void k(@NotNull h hVar, @Nullable Throwable th) {
        try {
            hVar.e(th);
        } catch (Throwable th2) {
            b0.a(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), this.e);
        }
    }

    public final void l(@NotNull kv1.l<? super Throwable, kotlin.l> lVar, @NotNull Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            b0.a(new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2), this.e);
        }
    }

    public final void m(kotlinx.coroutines.internal.a0<?> a0Var, Throwable th) {
        kotlin.coroutines.h hVar = this.e;
        int i = f.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            a0Var.g(i, hVar);
        } catch (Throwable th2) {
            b0.a(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), hVar);
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        s0 s0Var = (s0) atomicReferenceFieldUpdater.get(this);
        if (s0Var == null) {
            return;
        }
        s0Var.dispose();
        atomicReferenceFieldUpdater.set(this, u1.a);
    }

    public final void o(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = f;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z = i == 4;
                kotlin.coroutines.e<T> eVar = this.d;
                if (!z && (eVar instanceof kotlinx.coroutines.internal.j)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.c;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        z zVar = ((kotlinx.coroutines.internal.j) eVar).d;
                        kotlin.coroutines.h context = ((kotlinx.coroutines.internal.j) eVar).e.getContext();
                        if (zVar.l0(context)) {
                            zVar.j0(context, this);
                            return;
                        }
                        v0 v0VarA = c2.a();
                        if (v0VarA.c >= 4294967296L) {
                            v0VarA.n0(this);
                            return;
                        }
                        v0VarA.o0(true);
                        try {
                            p0.a(this, eVar, true);
                            do {
                            } while (v0VarA.q0());
                        } catch (Throwable th) {
                            try {
                                i(th, null);
                            } finally {
                                v0VarA.m0(true);
                            }
                        }
                        return;
                    }
                }
                p0.a(this, eVar, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, UCCore.VERIFY_POLICY_QUICK + (536870911 & i2)));
    }

    @PublishedApi
    @Nullable
    public final Object p() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        boolean zV = v();
        do {
            atomicIntegerFieldUpdater = f;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zV) {
                    x();
                }
                Object obj = g.get(this);
                if (obj instanceof t) {
                    throw ((t) obj).a;
                }
                int i3 = this.c;
                if (i3 == 1 || i3 == 2) {
                    i1 i1Var = (i1) this.e.get(i1.b.a);
                    if (i1Var != null && !i1Var.isActive()) {
                        CancellationException cancellationExceptionR = i1Var.r();
                        b(obj, cancellationExceptionR);
                        throw cancellationExceptionR;
                    }
                }
                return h(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, UCCore.VERIFY_POLICY_PAK_QUICK + (536870911 & i)));
        if (((s0) h.get(this)) == null) {
            s();
        }
        if (zV) {
            x();
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlinx.coroutines.i
    public final void q(@NotNull Object obj) {
        o(this.c);
    }

    public final void r() {
        s0 s0VarS = s();
        if (s0VarS == null || (g.get(this) instanceof v1)) {
            return;
        }
        s0VarS.dispose();
        h.set(this, u1.a);
    }

    @Override // kotlin.coroutines.e
    public final void resumeWith(@NotNull Object obj) {
        Throwable thM45exceptionOrNullimpl = Result.m45exceptionOrNullimpl(obj);
        if (thM45exceptionOrNullimpl != null) {
            obj = new t(false, thM45exceptionOrNullimpl);
        }
        y(obj, this.c, null);
    }

    public final s0 s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i1 i1Var = (i1) this.e.get(i1.b.a);
        if (i1Var == null) {
            return null;
        }
        s0 s0VarK = i1Var.k((1 & 1) == 0, (1 & 2) != 0, new n(this));
        do {
            atomicReferenceFieldUpdater = h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, s0VarK)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return s0VarK;
    }

    public final void t(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        u(lVar instanceof h ? (h) lVar : new f1(lVar));
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(g0.b(this.d));
        sb.append("){");
        Object obj = g.get(this);
        if (obj instanceof v1) {
            str = "Active";
        } else {
            str = obj instanceof m ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(g0.a(this));
        return sb.toString();
    }

    public final void u(v1 v1Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, v1Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if (obj instanceof h ? true : obj instanceof kotlinx.coroutines.internal.a0) {
                w(v1Var, obj);
                throw null;
            }
            if (obj instanceof t) {
                t tVar = (t) obj;
                tVar.getClass();
                if (!t.b.compareAndSet(tVar, 0, 1)) {
                    w(v1Var, obj);
                    throw null;
                }
                if (obj instanceof m) {
                    if (((t) obj) == null) {
                        tVar = null;
                    }
                    Throwable th = tVar != null ? tVar.a : null;
                    if (v1Var instanceof h) {
                        k((h) v1Var, th);
                        return;
                    } else {
                        kotlin.jvm.internal.i.d(v1Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        m((kotlinx.coroutines.internal.a0) v1Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof s)) {
                if (v1Var instanceof kotlinx.coroutines.internal.a0) {
                    return;
                }
                kotlin.jvm.internal.i.d(v1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                s sVar = new s(obj, (h) v1Var, (kv1.l) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, sVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            s sVar2 = (s) obj;
            if (sVar2.b != null) {
                w(v1Var, obj);
                throw null;
            }
            if (v1Var instanceof kotlinx.coroutines.internal.a0) {
                return;
            }
            kotlin.jvm.internal.i.d(v1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            h hVar = (h) v1Var;
            Throwable th2 = sVar2.e;
            if (th2 != null) {
                k(hVar, th2);
                return;
            }
            s sVarA = s.a(sVar2, hVar, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, sVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean v() {
        if (this.c != 2) {
            return false;
        }
        kotlin.coroutines.e<T> eVar = this.d;
        kotlin.jvm.internal.i.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return kotlinx.coroutines.internal.j.h.get((kotlinx.coroutines.internal.j) eVar) != null;
    }

    public final void x() {
        kotlin.coroutines.e<T> eVar = this.d;
        Throwable th = null;
        kotlinx.coroutines.internal.j jVar = eVar instanceof kotlinx.coroutines.internal.j ? (kotlinx.coroutines.internal.j) eVar : null;
        if (jVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.h;
                Object obj = atomicReferenceFieldUpdater.get(jVar);
                kotlinx.coroutines.internal.c0 c0Var = kotlinx.coroutines.internal.k.b;
                if (obj != c0Var) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(jVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(jVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(jVar, c0Var, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(jVar) == c0Var);
            }
            if (th == null) {
                return;
            }
            n();
            c(th);
        }
    }

    public final void y(Object obj, int i, kv1.l<? super Throwable, kotlin.l> lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof v1)) {
                if (obj2 instanceof m) {
                    m mVar = (m) obj2;
                    mVar.getClass();
                    if (m.c.compareAndSet(mVar, 0, 1)) {
                        if (lVar != null) {
                            l(lVar, mVar.a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objA = A((v1) obj2, obj, i, lVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objA)) {
                    if (!v()) {
                        n();
                    }
                    o(i);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void z(@NotNull z zVar, T t) {
        kotlin.coroutines.e<T> eVar = this.d;
        kotlinx.coroutines.internal.j jVar = eVar instanceof kotlinx.coroutines.internal.j ? (kotlinx.coroutines.internal.j) eVar : null;
        y(t, (jVar != null ? jVar.d : null) == zVar ? 4 : this.c, null);
    }
}
