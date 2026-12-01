package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {
    public static z1 a(e0 e0Var, z zVar, CoroutineStart coroutineStart, kv1.p pVar, int i) {
        kotlin.coroutines.h hVar = zVar;
        if ((i & 1) != 0) {
            hVar = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        kotlin.coroutines.h hVarC = CoroutineContextKt.c(e0Var, hVar);
        z1 r1Var = coroutineStart.isLazy() ? new r1(hVarC, pVar) : new z1(hVarC, true);
        coroutineStart.invoke(pVar, r1Var, r1Var);
        return r1Var;
    }

    public static Object b(kv1.p pVar) throws Throwable {
        v0 v0VarA;
        kotlin.coroutines.h hVarA;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.coroutines.f.a aVar = kotlin.coroutines.f.a.a;
        kotlin.coroutines.f fVar = (kotlin.coroutines.f) emptyCoroutineContext.get(aVar);
        if (fVar == null) {
            v0VarA = c2.a();
            hVarA = CoroutineContextKt.a(emptyCoroutineContext, emptyCoroutineContext.plus(v0VarA), true);
            ax1.b bVar = q0.a;
            if (hVarA != bVar && hVarA.get(aVar) == null) {
                hVarA = hVarA.plus(bVar);
            }
        } else {
            if (fVar instanceof v0) {
            }
            v0VarA = c2.a.get();
            hVarA = CoroutineContextKt.a(emptyCoroutineContext, emptyCoroutineContext, true);
            ax1.b bVar2 = q0.a;
            if (hVarA != bVar2 && hVarA.get(aVar) == null) {
                hVarA = hVarA.plus(bVar2);
            }
        }
        d dVar = new d(hVarA, threadCurrentThread, v0VarA);
        CoroutineStart.DEFAULT.invoke(pVar, dVar, dVar);
        v0 v0Var = dVar.e;
        if (v0Var != null) {
            int i = v0.f;
            v0Var.o0(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jP0 = v0Var != null ? v0Var.p0() : Long.MAX_VALUE;
                if (!(dVar.P() instanceof d1)) {
                    if (v0Var != null) {
                        int i2 = v0.f;
                        v0Var.m0(false);
                    }
                    Object objA = p1.a(dVar.P());
                    t tVar = objA instanceof t ? (t) objA : null;
                    if (tVar == null) {
                        return objA;
                    }
                    throw tVar.a;
                }
                LockSupport.parkNanos(dVar, jP0);
            } catch (Throwable th) {
                if (v0Var != null) {
                    int i3 = v0.f;
                    v0Var.m0(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        dVar.w(interruptedException);
        throw interruptedException;
    }

    @Nullable
    public static final <T> Object c(@NotNull kotlin.coroutines.h hVar, @NotNull kv1.p<? super e0, ? super kotlin.coroutines.e<? super T>, ? extends Object> pVar, @NotNull kotlin.coroutines.e<? super T> eVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        Object objA;
        kotlin.coroutines.h context = eVar.getContext();
        kotlin.coroutines.h hVarPlus = !((Boolean) hVar.fold(Boolean.FALSE, CoroutineContextKt$hasCopyableElements$1.INSTANCE)).booleanValue() ? context.plus(hVar) : CoroutineContextKt.a(context, hVar, false);
        l1.c(hVarPlus);
        if (hVarPlus == context) {
            kotlinx.coroutines.internal.z zVar = new kotlinx.coroutines.internal.z(eVar, hVarPlus);
            objA = zw1.b.a(zVar, zVar, pVar);
        } else {
            kotlin.coroutines.f.a aVar = kotlin.coroutines.f.a.a;
            if (kotlin.jvm.internal.i.a(hVarPlus.get(aVar), context.get(aVar))) {
                f2 f2Var = new f2(eVar, hVarPlus);
                kotlin.coroutines.h hVar2 = f2Var.c;
                Object objC = ThreadContextKt.c(hVar2, null);
                try {
                    Object objA2 = zw1.b.a(f2Var, f2Var, pVar);
                    ThreadContextKt.a(hVar2, objC);
                    objA = objA2;
                } catch (Throwable th) {
                    ThreadContextKt.a(hVar2, objC);
                    throw th;
                }
            } else {
                n0 n0Var = new n0(eVar, hVarPlus);
                zw1.a.b(pVar, n0Var, n0Var);
                do {
                    atomicIntegerFieldUpdater = n0.e;
                    int i = atomicIntegerFieldUpdater.get(n0Var);
                    if (i != 0) {
                        if (i != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        objA = p1.a(n0Var.P());
                        if (objA instanceof t) {
                            throw ((t) objA).a;
                        }
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(n0Var, 0, 1));
                objA = CoroutineSingletons.COROUTINE_SUSPENDED;
            }
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objA;
    }
}
