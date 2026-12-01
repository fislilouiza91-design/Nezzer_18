package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static c a(c cVar) {
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        return cVar instanceof kotlinx.coroutines.flow.internal.k ? ((kotlinx.coroutines.flow.internal.k) cVar).c(EmptyCoroutineContext.INSTANCE, 0, bufferOverflow) : new kotlinx.coroutines.flow.internal.h(cVar, 0, bufferOverflow, 2);
    }

    @Nullable
    public static final Object b(@NotNull c cVar, @NotNull kv1.p pVar, @NotNull SuspendLambda suspendLambda) {
        int i = l0.a;
        Object objD = a(new ChannelFlowTransformLatest(new FlowKt__MergeKt$mapLatest$1(pVar, null), cVar, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND)).d(kotlinx.coroutines.flow.internal.m.a, suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objD != coroutineSingletons) {
            objD = kotlin.l.a;
        }
        return objD == coroutineSingletons ? objD : kotlin.l.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, kotlinx.coroutines.internal.c0] */
    @Nullable
    public static final Object c(@NotNull w1 w1Var, @NotNull kv1.p pVar, @NotNull ContinuationImpl continuationImpl) throws Throwable {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        kv1.p pVar2;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        FlowKt__ReduceKt$first$$inlined$collectWhile$2 flowKt__ReduceKt$first$$inlined$collectWhile$2;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) continuationImpl;
            int i = flowKt__ReduceKt$first$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$first$3.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = flowKt__ReduceKt$first$3.label;
        ?? r3 = kotlinx.coroutines.flow.internal.n.a;
        if (i2 == 0) {
            kotlin.g.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = r3;
            FlowKt__ReduceKt$first$$inlined$collectWhile$2 flowKt__ReduceKt$first$$inlined$collectWhile$3 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2(pVar, ref$ObjectRef2);
            try {
                flowKt__ReduceKt$first$3.L$0 = pVar;
                flowKt__ReduceKt$first$3.L$1 = ref$ObjectRef2;
                flowKt__ReduceKt$first$3.L$2 = flowKt__ReduceKt$first$$inlined$collectWhile$3;
                flowKt__ReduceKt$first$3.label = 1;
                if (w1Var.d(flowKt__ReduceKt$first$$inlined$collectWhile$3, flowKt__ReduceKt$first$3) == obj2) {
                    return obj2;
                }
                pVar2 = pVar;
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e2) {
                pVar2 = pVar;
                ref$ObjectRef = ref$ObjectRef2;
                e = e2;
                flowKt__ReduceKt$first$$inlined$collectWhile$2 = flowKt__ReduceKt$first$$inlined$collectWhile$3;
                if (e.owner != flowKt__ReduceKt$first$$inlined$collectWhile$2) {
                    throw e;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__ReduceKt$first$$inlined$collectWhile$2 = (FlowKt__ReduceKt$first$$inlined$collectWhile$2) flowKt__ReduceKt$first$3.L$2;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$3.L$1;
            pVar2 = (kv1.p) flowKt__ReduceKt$first$3.L$0;
            try {
                kotlin.g.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.owner != flowKt__ReduceKt$first$$inlined$collectWhile$2) {
                    throw e;
                }
            }
        }
        T t = ref$ObjectRef.element;
        if (t != r3) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + pVar2);
    }

    @NotNull
    public static final kotlinx.coroutines.z1 d(@NotNull FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1, @NotNull kotlinx.coroutines.e0 e0Var) {
        return kotlinx.coroutines.f.a(e0Var, null, null, new FlowKt__CollectKt$launchIn$1(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1, null), 3);
    }
}
