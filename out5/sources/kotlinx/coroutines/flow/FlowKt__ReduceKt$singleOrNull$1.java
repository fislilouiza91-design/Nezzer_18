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
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {183}, m = "singleOrNull", n = {MtopConnection.KEY_RESULT, "collector$iv"}, s = {"L$0", "L$1"})
final class FlowKt__ReduceKt$singleOrNull$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ReduceKt$singleOrNull$1(kotlin.coroutines.e<? super FlowKt__ReduceKt$singleOrNull$1> eVar) {
        super(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        q0 q0Var;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e;
        T t;
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        T t2 = (T) kotlinx.coroutines.flow.internal.n.a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q0Var = (q0) this.L$1;
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            try {
                kotlin.g.b(obj);
            } catch (AbortFlowException e2) {
                e = e2;
                if (e.owner != q0Var) {
                    throw e;
                }
            }
            t = ref$ObjectRef.element;
            if (t == t2) {
                return null;
            }
            return t;
        }
        kotlin.g.b(obj);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = t2;
        q0Var = new q0(ref$ObjectRef2);
        try {
            this.L$0 = ref$ObjectRef2;
            this.L$1 = q0Var;
            this.label = 1;
            throw null;
        } catch (AbortFlowException e3) {
            ref$ObjectRef = ref$ObjectRef2;
            e = e3;
        }
        if (e.owner != q0Var) {
            throw e;
        }
        t = ref$ObjectRef.element;
        if (t == t2) {
            return null;
        }
        return t;
    }
}
