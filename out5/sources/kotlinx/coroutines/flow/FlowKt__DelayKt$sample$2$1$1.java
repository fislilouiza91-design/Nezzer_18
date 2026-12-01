package kotlinx.coroutines.flow;

import com.taobao.tao.messagekit.base.network.MtopConnection;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/channels/g;", "", MtopConnection.KEY_RESULT, "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/channels/g;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,415:1\n514#2,6:416\n530#2,4:422\n534#2:427\n1#3:426\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n*L\n287#1:416,6\n288#1:422,4\n288#1:427\n*E\n"})
public final class FlowKt__DelayKt$sample$2$1$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.channels.g<? extends Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    final /* synthetic */ kotlinx.coroutines.channels.p<kotlin.l> $ticker;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2$1$1(Ref$ObjectRef<Object> ref$ObjectRef, kotlinx.coroutines.channels.p<kotlin.l> pVar, kotlin.coroutines.e<? super FlowKt__DelayKt$sample$2$1$1> eVar) {
        super(2, eVar);
        this.$lastValue = ref$ObjectRef;
        this.$ticker = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        FlowKt__DelayKt$sample$2$1$1 flowKt__DelayKt$sample$2$1$1 = new FlowKt__DelayKt$sample$2$1$1(this.$lastValue, this.$ticker, eVar);
        flowKt__DelayKt$sample$2$1$1.L$0 = obj;
        return flowKt__DelayKt$sample$2$1$1;
    }

    @Override // kv1.p
    public /* synthetic */ Object invoke(kotlinx.coroutines.channels.g<? extends Object> gVar, kotlin.coroutines.e<? super kotlin.l> eVar) {
        return m71invokeWpGqRn0(gVar.a, eVar);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m71invokeWpGqRn0(@NotNull Object obj, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((FlowKt__DelayKt$sample$2$1$1) create(new kotlinx.coroutines.channels.g(obj), eVar)).invokeSuspend(kotlin.l.a);
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [T, kotlinx.coroutines.internal.c0] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        ?? r4 = ((kotlinx.coroutines.channels.g) this.L$0).a;
        Ref$ObjectRef<Object> ref$ObjectRef = this.$lastValue;
        boolean z = r4 instanceof kotlinx.coroutines.channels.g.b;
        if (!z) {
            ref$ObjectRef.element = r4;
        }
        kotlinx.coroutines.channels.p<kotlin.l> pVar = this.$ticker;
        if (z) {
            Throwable thA = kotlinx.coroutines.channels.g.a(r4);
            if (thA != null) {
                throw thA;
            }
            pVar.f(new ChildCancelledException());
            ref$ObjectRef.element = kotlinx.coroutines.flow.internal.n.c;
        }
        return kotlin.l.a;
    }
}
