package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", i = {0}, l = {216}, m = "invokeSafely$FlowKt__EmittersKt", n = {"cause"}, s = {"L$0"})
final class FlowKt__EmittersKt$invokeSafely$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public FlowKt__EmittersKt$invokeSafely$1(kotlin.coroutines.e<? super FlowKt__EmittersKt$invokeSafely$1> eVar) {
        super(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        FlowKt__EmittersKt$invokeSafely$1<T> flowKt__EmittersKt$invokeSafely$1;
        Throwable th;
        Throwable th2;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            flowKt__EmittersKt$invokeSafely$1 = this;
        } else {
            flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1<>(this);
        }
        Object obj2 = flowKt__EmittersKt$invokeSafely$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = flowKt__EmittersKt$invokeSafely$1.label;
        if (i2 == 0) {
            kotlin.g.b(obj2);
            try {
                flowKt__EmittersKt$invokeSafely$1.L$0 = null;
                flowKt__EmittersKt$invokeSafely$1.label = 1;
                throw null;
            } catch (Throwable th3) {
                th = th3;
                th2 = null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th2 = (Throwable) flowKt__EmittersKt$invokeSafely$1.L$0;
            try {
                kotlin.g.b(obj2);
                return kotlin.l.a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
        if (th2 != null && th2 != th) {
            kotlin.b.a(th, th2);
        }
        throw th;
    }
}
