package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/k;", "Lkotlinx/coroutines/i1;", "Lkotlin/l;", "<anonymous>", "(Lkotlin/sequences/k;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {1, 1, 1}, l = {956, 958}, m = "invokeSuspend", n = {"$this$sequence", "this_$iv", "cur$iv"}, s = {"L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n+ 2 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1454:1\n341#2,6:1455\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n*L\n958#1:1455,6\n*E\n"})
final class JobSupport$children$1 extends RestrictedSuspendLambda implements kv1.p<kotlin.sequences.k<? super i1>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ n1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(n1 n1Var, kotlin.coroutines.e<? super JobSupport$children$1> eVar) {
        super(2, eVar);
        this.this$0 = n1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.this$0, eVar);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0069 -> B:27:0x007f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:27:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r5.L$2
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            java.lang.Object r3 = r5.L$1
            kotlinx.coroutines.internal.p r3 = (kotlinx.coroutines.internal.p) r3
            java.lang.Object r4 = r5.L$0
            kotlin.sequences.k r4 = (kotlin.sequences.k) r4
            kotlin.g.b(r6)
            goto L7f
        L1c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L24:
            kotlin.g.b(r6)
            goto L84
        L28:
            kotlin.g.b(r6)
            java.lang.Object r6 = r5.L$0
            kotlin.sequences.k r6 = (kotlin.sequences.k) r6
            kotlinx.coroutines.n1 r1 = r5.this$0
            java.lang.Object r1 = r1.P()
            boolean r4 = r1 instanceof kotlinx.coroutines.p
            if (r4 == 0) goto L46
            kotlinx.coroutines.p r1 = (kotlinx.coroutines.p) r1
            kotlinx.coroutines.n1 r1 = r1.e
            r5.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = r6.d(r1, r5)
            if (r6 != r0) goto L84
            goto L7e
        L46:
            boolean r3 = r1 instanceof kotlinx.coroutines.d1
            if (r3 == 0) goto L84
            kotlinx.coroutines.d1 r1 = (kotlinx.coroutines.d1) r1
            kotlinx.coroutines.t1 r1 = r1.b()
            if (r1 == 0) goto L84
            java.lang.Object r3 = r1.e()
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            kotlin.jvm.internal.i.d(r3, r4)
            kotlinx.coroutines.internal.LockFreeLinkedListNode r3 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r3
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
        L61:
            boolean r6 = r1.equals(r3)
            if (r6 != 0) goto L84
            boolean r6 = r1 instanceof kotlinx.coroutines.p
            if (r6 == 0) goto L7f
            r6 = r1
            kotlinx.coroutines.p r6 = (kotlinx.coroutines.p) r6
            r5.L$0 = r4
            r5.L$1 = r3
            r5.L$2 = r1
            r5.label = r2
            kotlinx.coroutines.n1 r6 = r6.e
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = r4.d(r6, r5)
            if (r6 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = r1.f()
            goto L61
        L84:
            kotlin.l r6 = kotlin.l.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.p
    @Nullable
    public final Object invoke(@NotNull kotlin.sequences.k<? super i1> kVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((JobSupport$children$1) create(kVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
