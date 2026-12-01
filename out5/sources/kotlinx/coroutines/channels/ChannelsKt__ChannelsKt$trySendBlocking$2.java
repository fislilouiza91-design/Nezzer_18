package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "Lkotlinx/coroutines/e0;", "Lkotlinx/coroutines/channels/g;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Lkotlinx/coroutines/channels/g;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt$trySendBlocking$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
final class ChannelsKt__ChannelsKt$trySendBlocking$2 extends SuspendLambda implements kv1.p<e0, kotlin.coroutines.e<? super g<? extends kotlin.l>>, Object> {
    final /* synthetic */ Object $element;
    final /* synthetic */ q<Object> $this_trySendBlocking;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__ChannelsKt$trySendBlocking$2(q<Object> qVar, Object obj, kotlin.coroutines.e<? super ChannelsKt__ChannelsKt$trySendBlocking$2> eVar) {
        super(2, eVar);
        this.$this_trySendBlocking = qVar;
        this.$element = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ChannelsKt__ChannelsKt$trySendBlocking$2 channelsKt__ChannelsKt$trySendBlocking$2 = new ChannelsKt__ChannelsKt$trySendBlocking$2(this.$this_trySendBlocking, this.$element, eVar);
        channelsKt__ChannelsKt$trySendBlocking$2.L$0 = obj;
        return channelsKt__ChannelsKt$trySendBlocking$2;
    }

    @Override // kv1.p
    public /* bridge */ /* synthetic */ Object invoke(e0 e0Var, kotlin.coroutines.e<? super g<? extends kotlin.l>> eVar) {
        return invoke2(e0Var, (kotlin.coroutines.e<? super g<kotlin.l>>) eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM42constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                kotlin.g.b(obj);
                q<Object> qVar = this.$this_trySendBlocking;
                Object obj2 = this.$element;
                this.label = 1;
                if (qVar.p(obj2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
            }
            objM42constructorimpl = Result.m42constructorimpl(kotlin.l.a);
        } catch (Throwable th) {
            objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th));
        }
        return new g(Result.m49isSuccessimpl(objM42constructorimpl) ? kotlin.l.a : new g.a(Result.m45exceptionOrNullimpl(objM42constructorimpl)));
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super g<kotlin.l>> eVar) {
        return ((ChannelsKt__ChannelsKt$trySendBlocking$2) create(e0Var, eVar)).invokeSuspend(kotlin.l.a);
    }
}
