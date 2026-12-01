package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/e0;", "Lkotlinx/coroutines/flow/d;", "downstream", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;Lkotlinx/coroutines/flow/d;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {221, 426}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "timeoutMillis", "downstream", "values", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,415:1\n18#2:416\n18#2:418\n1#3:417\n55#4,8:419\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n*L\n218#1:416\n221#1:418\n228#1:419,8\n*E\n"})
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements kv1.q<kotlinx.coroutines.e0, d<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ c<Object> $this_debounceInternal;
    final /* synthetic */ kv1.l<Object, Long> $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1(kv1.l<Object, Long> lVar, c<Object> cVar, kotlin.coroutines.e<? super FlowKt__DelayKt$debounceInternal$1> eVar) {
        super(3, eVar);
        this.$timeoutMillisSelector = lVar;
        this.$this_debounceInternal = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0061  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d A[PHI: r1 r5 r6 r7
      0x009d: PHI (r1v3 kotlin.jvm.internal.Ref$LongRef) = (r1v5 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:28:0x009b, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r5v2 kotlin.jvm.internal.Ref$ObjectRef) = 
      (r5v4 kotlin.jvm.internal.Ref$ObjectRef)
      (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
      (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
     binds: [B:28:0x009b, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r6v3 kotlinx.coroutines.channels.p) = (r6v5 kotlinx.coroutines.channels.p), (r6v6 kotlinx.coroutines.channels.p), (r6v6 kotlinx.coroutines.channels.p) binds: [B:28:0x009b, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r7v2 kotlinx.coroutines.flow.d) = (r7v4 kotlinx.coroutines.flow.d), (r7v5 kotlinx.coroutines.flow.d), (r7v5 kotlinx.coroutines.flow.d) binds: [B:28:0x009b, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (r7.emit(r15, r14) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00db, code lost:
    
        if (r7.g(r14) == r0) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00db -> B:7:0x001c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.q
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @NotNull d<Object> dVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, eVar);
        flowKt__DelayKt$debounceInternal$1.L$0 = e0Var;
        flowKt__DelayKt$debounceInternal$1.L$1 = dVar;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(kotlin.l.a);
    }
}
