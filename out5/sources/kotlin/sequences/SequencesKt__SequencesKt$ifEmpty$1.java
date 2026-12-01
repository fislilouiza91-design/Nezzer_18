package kotlin.sequences;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlin/sequences/k;", "Lkotlin/l;", "<anonymous>", "(Lkotlin/sequences/k;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", f = "Sequences.kt", i = {}, l = {69, 71}, m = "invokeSuspend", n = {}, s = {})
final class SequencesKt__SequencesKt$ifEmpty$1 extends RestrictedSuspendLambda implements kv1.p<k<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ kv1.a<i<Object>> $defaultValue;
    final /* synthetic */ i<Object> $this_ifEmpty;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt__SequencesKt$ifEmpty$1(i<Object> iVar, kv1.a<? extends i<Object>> aVar, kotlin.coroutines.e<? super SequencesKt__SequencesKt$ifEmpty$1> eVar) {
        super(2, eVar);
        this.$this_ifEmpty = iVar;
        this.$defaultValue = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<kotlin.l> create(Object obj, kotlin.coroutines.e<?> eVar) {
        SequencesKt__SequencesKt$ifEmpty$1 sequencesKt__SequencesKt$ifEmpty$1 = new SequencesKt__SequencesKt$ifEmpty$1(this.$this_ifEmpty, this.$defaultValue, eVar);
        sequencesKt__SequencesKt$ifEmpty$1.L$0 = obj;
        return sequencesKt__SequencesKt$ifEmpty$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r6.f(r1, r5) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r6 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            kotlin.g.b(r6)
            goto L52
        L19:
            kotlin.g.b(r6)
            java.lang.Object r6 = r5.L$0
            kotlin.sequences.k r6 = (kotlin.sequences.k) r6
            kotlin.sequences.i<java.lang.Object> r1 = r5.$this_ifEmpty
            java.util.Iterator r1 = r1.iterator()
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L35
            r5.label = r3
            java.lang.Object r6 = r6.f(r1, r5)
            if (r6 != r0) goto L52
            goto L51
        L35:
            kv1.a<kotlin.sequences.i<java.lang.Object>> r1 = r5.$defaultValue
            java.lang.Object r1 = r1.invoke()
            kotlin.sequences.i r1 = (kotlin.sequences.i) r1
            r5.label = r2
            r6.getClass()
            java.util.Iterator r1 = r1.iterator()
            java.lang.Object r6 = r6.f(r1, r5)
            if (r6 != r0) goto L4d
            goto L4f
        L4d:
            kotlin.l r6 = kotlin.l.a
        L4f:
            if (r6 != r0) goto L52
        L51:
            return r0
        L52:
            kotlin.l r6 = kotlin.l.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.p
    public final Object invoke(k<Object> kVar, kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((SequencesKt__SequencesKt$ifEmpty$1) create(kVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
