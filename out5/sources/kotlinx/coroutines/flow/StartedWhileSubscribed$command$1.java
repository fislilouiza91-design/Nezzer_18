package kotlinx.coroutines.flow;

import com.taobao.message.ripple.constant.RippleMonitorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/d;", "Lkotlinx/coroutines/flow/SharingCommand;", "", RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/flow/d;I)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", i = {1, 2, 3}, l = {178, 180, 182, 183, 185}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements kv1.q<d<? super SharingCommand>, Integer, kotlin.coroutines.e<? super kotlin.l>, Object> {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ v1 this$0;

    public StartedWhileSubscribed$command$1(v1 v1Var, kotlin.coroutines.e<? super StartedWhileSubscribed$command$1> eVar) {
        super(3, eVar);
    }

    @Override // kv1.q
    public /* bridge */ /* synthetic */ Object invoke(d<? super SharingCommand> dVar, Integer num, kotlin.coroutines.e<? super kotlin.l> eVar) {
        return invoke(dVar, num.intValue(), eVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r1.emit(r6, r5) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r6.emit(r1, r5) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L46
            if (r1 == r2) goto L16
            r2 = 2
            if (r1 == r2) goto L3e
            r2 = 3
            if (r1 == r2) goto L36
            r2 = 4
            r4 = 5
            if (r1 == r2) goto L22
            if (r1 != r4) goto L1a
        L16:
            kotlin.g.b(r6)
            goto L5c
        L1a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L22:
            java.lang.Object r1 = r5.L$0
            kotlinx.coroutines.flow.d r1 = (kotlinx.coroutines.flow.d) r1
            kotlin.g.b(r6)
            kotlinx.coroutines.flow.SharingCommand r6 = kotlinx.coroutines.flow.SharingCommand.STOP_AND_RESET_REPLAY_CACHE
            r5.L$0 = r3
            r5.label = r4
            java.lang.Object r6 = r1.emit(r6, r5)
            if (r6 != r0) goto L5c
            goto L5b
        L36:
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.flow.d r0 = (kotlinx.coroutines.flow.d) r0
            kotlin.g.b(r6)
            throw r3
        L3e:
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.flow.d r0 = (kotlinx.coroutines.flow.d) r0
            kotlin.g.b(r6)
            throw r3
        L46:
            kotlin.g.b(r6)
            java.lang.Object r6 = r5.L$0
            kotlinx.coroutines.flow.d r6 = (kotlinx.coroutines.flow.d) r6
            int r1 = r5.I$0
            if (r1 <= 0) goto L5f
            kotlinx.coroutines.flow.SharingCommand r1 = kotlinx.coroutines.flow.SharingCommand.START
            r5.label = r2
            java.lang.Object r6 = r6.emit(r1, r5)
            if (r6 != r0) goto L5c
        L5b:
            return r0
        L5c:
            kotlin.l r6 = kotlin.l.a
            return r6
        L5f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull d<? super SharingCommand> dVar, int i, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(null, eVar);
        startedWhileSubscribed$command$1.L$0 = dVar;
        startedWhileSubscribed$command$1.I$0 = i;
        return startedWhileSubscribed$command$1.invokeSuspend(kotlin.l.a);
    }
}
