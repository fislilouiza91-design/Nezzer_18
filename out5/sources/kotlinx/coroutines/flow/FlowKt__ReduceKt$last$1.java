package kotlinx.coroutines.flow;

import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {155}, m = "last", n = {MtopConnection.KEY_RESULT}, s = {"L$0"})
final class FlowKt__ReduceKt$last$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ReduceKt$last$1(kotlin.coroutines.e<? super FlowKt__ReduceKt$last$1> eVar) {
        super(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        FlowKt__ReduceKt$last$1<T> flowKt__ReduceKt$last$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            flowKt__ReduceKt$last$1 = this;
        } else {
            flowKt__ReduceKt$last$1 = new FlowKt__ReduceKt$last$1<>(this);
        }
        Object obj2 = flowKt__ReduceKt$last$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = flowKt__ReduceKt$last$1.label;
        T t = (T) kotlinx.coroutines.flow.internal.n.a;
        if (i2 == 0) {
            kotlin.g.b(obj2);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = t;
            flowKt__ReduceKt$last$1.L$0 = ref$ObjectRef;
            flowKt__ReduceKt$last$1.label = 1;
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) flowKt__ReduceKt$last$1.L$0;
        kotlin.g.b(obj2);
        T t2 = ref$ObjectRef2.element;
        if (t2 != t) {
            return t2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }
}
