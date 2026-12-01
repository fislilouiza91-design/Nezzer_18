package androidx.p002lifecycle;

import am1.d;
import ax1.b;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.h;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.f;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y {
    @NotNull
    public static final LifecycleCoroutineScopeImpl a(@NotNull x xVar) {
        i.f(xVar, "<this>");
        Lifecycle lifecycle = xVar.getLifecycle();
        i.f(lifecycle, "<this>");
        while (true) {
            AtomicReference<Object> atomicReference = lifecycle.f2824a;
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) atomicReference.get();
            if (lifecycleCoroutineScopeImpl != null) {
                return lifecycleCoroutineScopeImpl;
            }
            a2 a2VarA = d.a();
            b bVar = q0.a;
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = new LifecycleCoroutineScopeImpl(lifecycle, h.a.a.b(u.a.m0(), a2VarA));
            do {
                if (atomicReference.compareAndSet(null, lifecycleCoroutineScopeImpl2)) {
                    b bVar2 = q0.a;
                    f.a(lifecycleCoroutineScopeImpl2, u.a.m0(), (CoroutineStart) null, new C0246LifecycleCoroutineScopeImpl$register$1(lifecycleCoroutineScopeImpl2, null), 2);
                    return lifecycleCoroutineScopeImpl2;
                }
            } while (atomicReference.get() == null);
        }
    }
}
