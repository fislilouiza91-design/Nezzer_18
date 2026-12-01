package kotlinx.coroutines;

import com.taobao.tao.util.OssImageUrlStrategy;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class m1 extends v implements s0, d1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n1 f60103d;

    @Override // kotlinx.coroutines.d1
    @Nullable
    public final t1 b() {
        return null;
    }

    @Override // kotlinx.coroutines.s0
    public final void dispose() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        n1 n1VarI = i();
        while (true) {
            Object objP = n1VarI.P();
            if (objP instanceof m1) {
                if (objP != this) {
                    return;
                }
                u0 u0Var = p1.f60130g;
                do {
                    atomicReferenceFieldUpdater2 = n1.f60106a;
                    if (atomicReferenceFieldUpdater2.compareAndSet(n1VarI, objP, u0Var)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(n1VarI) == objP);
            } else {
                if (!(objP instanceof d1) || ((d1) objP).b() == null) {
                    return;
                }
                while (true) {
                    Object objE = e();
                    if (objE instanceof kotlinx.coroutines.internal.x) {
                        LockFreeLinkedListNode lockFreeLinkedListNode = ((kotlinx.coroutines.internal.x) objE).f60093a;
                        return;
                    }
                    if (objE == this) {
                        return;
                    }
                    kotlin.jvm.internal.i.d(objE, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) objE;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = LockFreeLinkedListNode.f60036c;
                    kotlinx.coroutines.internal.x xVar = (kotlinx.coroutines.internal.x) atomicReferenceFieldUpdater3.get(lockFreeLinkedListNode2);
                    if (xVar == null) {
                        xVar = new kotlinx.coroutines.internal.x(lockFreeLinkedListNode2);
                        atomicReferenceFieldUpdater3.lazySet(lockFreeLinkedListNode2, xVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = LockFreeLinkedListNode.f60034a;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objE, xVar)) {
                            lockFreeLinkedListNode2.c();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objE);
                }
            }
        }
    }

    @NotNull
    public i1 getParent() {
        return i();
    }

    @NotNull
    public final n1 i() {
        n1 n1Var = this.f60103d;
        if (n1Var != null) {
            return n1Var;
        }
        kotlin.jvm.internal.i.o("job");
        throw null;
    }

    @Override // kotlinx.coroutines.d1
    public final boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + g0.a(this) + "[job@" + g0.a(i()) + ']';
    }
}
