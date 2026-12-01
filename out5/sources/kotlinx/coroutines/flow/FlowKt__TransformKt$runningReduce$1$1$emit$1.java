package kotlinx.coroutines.flow;

import com.taobao.monitor.impl.common.ThreadSwitcher;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1", f = "Transform.kt", i = {0}, l = {ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_START, ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_PAUSE}, m = "emit", n = {"this"}, s = {"L$0"})
final class FlowKt__TransformKt$runningReduce$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ e1<Object> this$0;

    public FlowKt__TransformKt$runningReduce$1$1$emit$1(e1<Object> e1Var, kotlin.coroutines.e<? super FlowKt__TransformKt$runningReduce$1$1$emit$1> eVar) {
        super(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
