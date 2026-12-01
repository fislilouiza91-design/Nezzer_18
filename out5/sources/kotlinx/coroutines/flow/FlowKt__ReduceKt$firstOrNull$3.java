package kotlinx.coroutines.flow;

import com.taobao.tao.messagekit.base.network.MtopConnection;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {183}, m = "firstOrNull", n = {MtopConnection.KEY_RESULT, "collector$iv"}, s = {"L$0", "L$1"})
final class FlowKt__ReduceKt$firstOrNull$3<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ReduceKt$firstOrNull$3(kotlin.coroutines.e<? super FlowKt__ReduceKt$firstOrNull$3> eVar) {
        super(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) this.L$1;
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            try {
                kotlin.g.b(obj);
            } catch (AbortFlowException e2) {
                e = e2;
                if (e.owner != flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) {
                    throw e;
                }
            }
            return ref$ObjectRef.element;
        }
        kotlin.g.b(obj);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2(ref$ObjectRef2);
        try {
            this.L$0 = ref$ObjectRef2;
            this.L$1 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
            this.label = 1;
            throw null;
        } catch (AbortFlowException e3) {
            ref$ObjectRef = ref$ObjectRef2;
            e = e3;
        }
        if (e.owner != flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) {
            throw e;
        }
        return ref$ObjectRef.element;
    }
}
