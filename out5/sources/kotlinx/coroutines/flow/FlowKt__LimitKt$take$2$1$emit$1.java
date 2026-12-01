package kotlinx.coroutines.flow;

import com.taobao.metrickit.event.EventCenter;
import com.uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", f = "Limit.kt", i = {}, l = {EventCenter.EVENT_HONOR_KILLED, UCCore.DELETE_CORE_POLICY_ALL}, m = "emit", n = {}, s = {})
final class FlowKt__LimitKt$take$2$1$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f0<Object> this$0;

    public FlowKt__LimitKt$take$2$1$emit$1(f0<Object> f0Var, kotlin.coroutines.e<? super FlowKt__LimitKt$take$2$1$emit$1> eVar) {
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
