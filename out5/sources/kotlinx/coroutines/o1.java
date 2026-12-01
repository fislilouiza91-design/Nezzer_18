package kotlinx.coroutines;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,367:1\n526#2:368\n*E\n"})
public final class o1 extends LockFreeLinkedListNode.a {
    public final /* synthetic */ n1 d;
    public final /* synthetic */ d1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(m1 m1Var, n1 n1Var, d1 d1Var) {
        super(m1Var);
        this.d = n1Var;
        this.e = d1Var;
    }

    @Override // kotlinx.coroutines.internal.b
    public final kotlinx.coroutines.internal.c0 c(Object obj) {
        if (this.d.P() == this.e) {
            return null;
        }
        return kotlinx.coroutines.internal.q.a;
    }
}
