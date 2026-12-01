package kotlinx.coroutines.future;

import com.taobao.analysis.v3.AbilitySpanImpl;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "cause", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FutureKt$asCompletableFuture$2 extends Lambda implements l<Throwable, kotlin.l> {
    final /* synthetic */ CompletableFuture<kotlin.l> $future;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FutureKt$asCompletableFuture$2(CompletableFuture<kotlin.l> completableFuture) {
        super(1);
        this.$future = completableFuture;
    }

    @Override // kv1.l
    public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
        invoke2(th2);
        return kotlin.l.f58020a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Throwable th2) {
        if (th2 == null) {
            this.$future.complete(kotlin.l.f58020a);
        } else {
            this.$future.completeExceptionally(th2);
        }
    }
}
