package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/e0;", "Lkotlinx/coroutines/flow/d;", "downstream", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;Lkotlinx/coroutines/flow/d;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", i = {0, 0, 0, 0}, l = {423}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "ticker"}, s = {"L$0", "L$1", "L$2", "L$3"})
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,415:1\n55#2,8:416\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n*L\n284#1:416,8\n*E\n"})
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements kv1.q<kotlinx.coroutines.e0, d<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ c<Object> $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2(long j, c<Object> cVar, kotlin.coroutines.e<? super FlowKt__DelayKt$sample$2> eVar) {
        super(3, eVar);
        this.$periodMillis = j;
        this.$this_sample = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlinx.coroutines.channels.p pVar;
        Ref$ObjectRef ref$ObjectRef;
        d dVar;
        kotlinx.coroutines.channels.p pVarB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            kotlinx.coroutines.e0 e0Var = (kotlinx.coroutines.e0) this.L$0;
            d dVar2 = (d) this.L$1;
            kotlinx.coroutines.channels.m mVarB = kotlinx.coroutines.channels.l.b(e0Var, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            long j = this.$periodMillis;
            if (j < 0) {
                throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
            }
            if (j < 0) {
                throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j + " ms").toString());
            }
            pVar = mVarB;
            ref$ObjectRef = ref$ObjectRef2;
            dVar = dVar2;
            pVarB = kotlinx.coroutines.channels.l.b(e0Var, 0, new FlowKt__DelayKt$fixedPeriodTicker$3(j, j, null), 1);
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pVarB = (kotlinx.coroutines.channels.p) this.L$3;
            ref$ObjectRef = (Ref$ObjectRef) this.L$2;
            pVar = (kotlinx.coroutines.channels.p) this.L$1;
            dVar = (d) this.L$0;
            kotlin.g.b(obj);
        }
        while (ref$ObjectRef.element != kotlinx.coroutines.flow.internal.n.c) {
            kotlinx.coroutines.selects.h hVar = new kotlinx.coroutines.selects.h(getContext());
            hVar.j(pVar.l(), new FlowKt__DelayKt$sample$2$1$1(ref$ObjectRef, pVarB, null));
            hVar.j(pVarB.j(), new FlowKt__DelayKt$sample$2$1$2(ref$ObjectRef, dVar, null));
            this.L$0 = dVar;
            this.L$1 = pVar;
            this.L$2 = ref$ObjectRef;
            this.L$3 = pVarB;
            this.label = 1;
            if (hVar.g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return kotlin.l.a;
    }

    @Override // kv1.q
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @NotNull d<Object> dVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, eVar);
        flowKt__DelayKt$sample$2.L$0 = e0Var;
        flowKt__DelayKt$sample$2.L$1 = dVar;
        return flowKt__DelayKt$sample$2.invokeSuspend(kotlin.l.a);
    }
}
