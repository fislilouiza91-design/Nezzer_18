package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,141:1\n74#2,7:142\n*E\n"})
public final class q0 implements d<Object> {
    public final /* synthetic */ Ref$ObjectRef a;

    public q0(Ref$ObjectRef ref$ObjectRef) {
        this.a = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.c0] */
    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public final Object emit(Object obj, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Ref$ObjectRef ref$ObjectRef = this.a;
        T t = ref$ObjectRef.element;
        ?? r1 = kotlinx.coroutines.flow.internal.n.a;
        if (t == r1) {
            ref$ObjectRef.element = obj;
            return kotlin.l.a;
        }
        ref$ObjectRef.element = r1;
        throw new AbortFlowException(this);
    }
}
