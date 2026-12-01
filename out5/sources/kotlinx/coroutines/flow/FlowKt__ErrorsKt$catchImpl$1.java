package kotlinx.coroutines.flow;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", i = {0}, l = {156}, m = "catchImpl", n = {"fromDownstream"}, s = {"L$0"})
final class FlowKt__ErrorsKt$catchImpl$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ErrorsKt$catchImpl$1(kotlin.coroutines.e<? super FlowKt__ErrorsKt$catchImpl$1> eVar) {
        super(eVar);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [int, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlinx.coroutines.i1 i1Var;
        this.result = obj;
        ?? r0 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = r0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (r0 == 0) {
                kotlin.g.b(obj);
                this.L$0 = new Ref$ObjectRef();
                this.label = 1;
                throw null;
            }
            if (r0 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            return null;
        } catch (Throwable th) {
            Throwable th2 = (Throwable) r0.element;
            if ((th2 != null && th2.equals(th)) || ((i1Var = (kotlinx.coroutines.i1) getContext().get(kotlinx.coroutines.i1.b.a)) != null && i1Var.f0() && i1Var.r().equals(th))) {
                throw th;
            }
            if (th2 == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                kotlin.b.a(th2, th);
                throw th2;
            }
            kotlin.b.a(th, th2);
            throw th;
        }
    }
}
