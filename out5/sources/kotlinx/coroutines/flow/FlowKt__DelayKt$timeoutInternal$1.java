package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/e0;", "Lkotlinx/coroutines/flow/d;", "downStream", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;Lkotlinx/coroutines/flow/d;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", f = "Delay.kt", i = {0, 0}, l = {424}, m = "invokeSuspend", n = {"downStream", "values"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n+ 2 WhileSelect.kt\nkotlinx/coroutines/selects/WhileSelectKt\n+ 3 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,415:1\n31#2:416\n32#2:425\n55#3,8:417\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n*L\n401#1:416\n401#1:425\n401#1:417,8\n*E\n"})
final class FlowKt__DelayKt$timeoutInternal$1 extends SuspendLambda implements kv1.q<kotlinx.coroutines.e0, d<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ c<Object> $this_timeoutInternal;
    final /* synthetic */ long $timeout;
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1(long j, c<Object> cVar, kotlin.coroutines.e<? super FlowKt__DelayKt$timeoutInternal$1> eVar) {
        super(3, eVar);
        this.$timeout = j;
        this.$this_timeoutInternal = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x008c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0081 -> B:20:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 != r3) goto L18
            long r4 = r10.J$0
            java.lang.Object r1 = r10.L$1
            kotlinx.coroutines.channels.p r1 = (kotlinx.coroutines.channels.p) r1
            java.lang.Object r6 = r10.L$0
            kotlinx.coroutines.flow.d r6 = (kotlinx.coroutines.flow.d) r6
            kotlin.g.b(r11)
            goto L84
        L18:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L20:
            kotlin.g.b(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.e0 r11 = (kotlinx.coroutines.e0) r11
            java.lang.Object r1 = r10.L$1
            kotlinx.coroutines.flow.d r1 = (kotlinx.coroutines.flow.d) r1
            long r4 = r10.$timeout
            int r4 = kotlin.time.b.d(r4)
            if (r4 <= 0) goto L8f
            kotlinx.coroutines.flow.c<java.lang.Object> r4 = r10.$this_timeoutInternal
            kotlinx.coroutines.flow.c r4 = kotlinx.coroutines.flow.e.a(r4)
            boolean r5 = r4 instanceof kotlinx.coroutines.flow.internal.d
            if (r5 == 0) goto L41
            r5 = r4
            kotlinx.coroutines.flow.internal.d r5 = (kotlinx.coroutines.flow.internal.d) r5
            goto L42
        L41:
            r5 = r2
        L42:
            if (r5 != 0) goto L4c
            kotlinx.coroutines.flow.internal.h r5 = new kotlinx.coroutines.flow.internal.h
            r6 = 0
            r7 = 14
            r5.<init>(r4, r6, r2, r7)
        L4c:
            kotlinx.coroutines.channels.m r11 = r5.h(r11)
            long r4 = r10.$timeout
            r6 = r1
            r1 = r11
        L54:
            kotlinx.coroutines.selects.h r11 = new kotlinx.coroutines.selects.h
            kotlin.coroutines.h r7 = r10.getContext()
            r11.<init>(r7)
            kotlinx.coroutines.selects.e r7 = r1.l()
            kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1 r8 = new kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1
            r8.<init>(r6, r2)
            r11.j(r7, r8)
            kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2 r7 = new kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2
            r7.<init>(r4, r2)
            long r8 = kotlinx.coroutines.m0.c(r4)
            kotlinx.coroutines.selects.c.a(r11, r8, r7)
            r10.L$0 = r6
            r10.L$1 = r1
            r10.J$0 = r4
            r10.label = r3
            java.lang.Object r11 = r11.g(r10)
            if (r11 != r0) goto L84
            return r0
        L84:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L54
            kotlin.l r11 = kotlin.l.a
            return r11
        L8f:
            kotlinx.coroutines.TimeoutCancellationException r11 = new kotlinx.coroutines.TimeoutCancellationException
            java.lang.String r0 = "Timed out immediately"
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.q
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @NotNull d<Object> dVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        FlowKt__DelayKt$timeoutInternal$1 flowKt__DelayKt$timeoutInternal$1 = new FlowKt__DelayKt$timeoutInternal$1(this.$timeout, this.$this_timeoutInternal, eVar);
        flowKt__DelayKt$timeoutInternal$1.L$0 = e0Var;
        flowKt__DelayKt$timeoutInternal$1.L$1 = dVar;
        return flowKt__DelayKt$timeoutInternal$1.invokeSuspend(kotlin.l.a);
    }
}
