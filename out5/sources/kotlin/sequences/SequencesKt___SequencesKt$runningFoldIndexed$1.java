package kotlin.sequences;

import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlin/sequences/k;", "Lkotlin/l;", "<anonymous>", "(Lkotlin/sequences/k;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", f = "_Sequences.kt", i = {0, 1, 1, 1}, l = {2451, 2456}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "accumulator", PowerMsg4WW.KEY_INDEX}, s = {"L$0", "L$0", "L$1", "I$0"})
final class SequencesKt___SequencesKt$runningFoldIndexed$1 extends RestrictedSuspendLambda implements kv1.p<k<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ Object $initial;
    final /* synthetic */ kv1.q<Integer, Object, Object, Object> $operation;
    final /* synthetic */ i<Object> $this_runningFoldIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt___SequencesKt$runningFoldIndexed$1(Object obj, i<Object> iVar, kv1.q<? super Integer, Object, Object, Object> qVar, kotlin.coroutines.e<? super SequencesKt___SequencesKt$runningFoldIndexed$1> eVar) {
        super(2, eVar);
        this.$initial = obj;
        this.$this_runningFoldIndexed = iVar;
        this.$operation = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<kotlin.l> create(Object obj, kotlin.coroutines.e<?> eVar) {
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.$initial, this.$this_runningFoldIndexed, this.$operation, eVar);
        sequencesKt___SequencesKt$runningFoldIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningFoldIndexed$1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[LOOP:0: B:14:0x004d->B:21:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (r1.d(r10, r9) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2e
            if (r1 == r2) goto L26
            if (r1 != r3) goto L1e
            int r1 = r9.I$0
            java.lang.Object r2 = r9.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r9.L$1
            java.lang.Object r5 = r9.L$0
            kotlin.sequences.k r5 = (kotlin.sequences.k) r5
            kotlin.g.b(r10)
            r10 = r4
            r4 = r1
            goto L4d
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L26:
            java.lang.Object r1 = r9.L$0
            kotlin.sequences.k r1 = (kotlin.sequences.k) r1
            kotlin.g.b(r10)
            goto L43
        L2e:
            kotlin.g.b(r10)
            java.lang.Object r10 = r9.L$0
            r1 = r10
            kotlin.sequences.k r1 = (kotlin.sequences.k) r1
            java.lang.Object r10 = r9.$initial
            r9.L$0 = r1
            r9.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = r1.d(r10, r9)
            if (r10 != r0) goto L43
            goto L76
        L43:
            java.lang.Object r10 = r9.$initial
            kotlin.sequences.i<java.lang.Object> r2 = r9.$this_runningFoldIndexed
            java.util.Iterator r2 = r2.iterator()
            r4 = 0
            r5 = r1
        L4d:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L7f
            java.lang.Object r1 = r2.next()
            kv1.q<java.lang.Integer, java.lang.Object, java.lang.Object, java.lang.Object> r6 = r9.$operation
            int r7 = r4 + 1
            if (r4 < 0) goto L7a
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r4)
            java.lang.Object r4 = r6.invoke(r8, r10, r1)
            r9.L$0 = r5
            r9.L$1 = r4
            r9.L$2 = r2
            r9.I$0 = r7
            r9.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = r5.d(r4, r9)
            if (r10 != r0) goto L77
        L76:
            return r0
        L77:
            r10 = r4
            r4 = r7
            goto L4d
        L7a:
            kotlin.collections.r.l()
            r10 = 0
            throw r10
        L7f:
            kotlin.l r10 = kotlin.l.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.p
    public final Object invoke(k<Object> kVar, kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) create(kVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
