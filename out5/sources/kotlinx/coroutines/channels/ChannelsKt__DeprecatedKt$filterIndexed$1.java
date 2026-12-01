package kotlinx.coroutines.channels;

import com.taobao.metrickit.event.lifecycle.LifecycleEventSource;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/n;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {211, LifecycleEventSource.ON_FRAGMENT_VIEW_DESTROYED, LifecycleEventSource.ON_FRAGMENT_VIEW_DESTROYED}, m = "invokeSuspend", n = {"$this$produce", PowerMsg4WW.KEY_INDEX, "$this$produce", "e", PowerMsg4WW.KEY_INDEX, "$this$produce", PowerMsg4WW.KEY_INDEX}, s = {"L$0", "I$0", "L$0", "L$2", "I$0", "L$0", "I$0"})
final class ChannelsKt__DeprecatedKt$filterIndexed$1 extends SuspendLambda implements kv1.p {
    final /* synthetic */ kv1.q $predicate;
    final /* synthetic */ p $this_filterIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$filterIndexed$1(p pVar, kv1.q qVar, kotlin.coroutines.e eVar) {
        super(2, eVar);
        this.$this_filterIndexed = pVar;
        this.$predicate = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ChannelsKt__DeprecatedKt$filterIndexed$1 channelsKt__DeprecatedKt$filterIndexed$1 = new ChannelsKt__DeprecatedKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, eVar);
        channelsKt__DeprecatedKt$filterIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filterIndexed$1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069 A[PHI: r1 r6 r7 r13
      0x0069: PHI (r1v5 int) = (r1v8 int), (r1v9 int) binds: [B:14:0x0066, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r6v3 kotlinx.coroutines.channels.e) = (r6v4 kotlinx.coroutines.channels.e), (r6v6 kotlinx.coroutines.channels.e) binds: [B:14:0x0066, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r7v4 kotlinx.coroutines.channels.n) = (r7v6 kotlinx.coroutines.channels.n), (r7v8 kotlinx.coroutines.channels.n) binds: [B:14:0x0066, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r13v7 java.lang.Object) = (r13v13 java.lang.Object), (r13v0 java.lang.Object) binds: [B:14:0x0066, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 1
            r3 = 0
            r4 = 3
            r5 = 2
            if (r1 == 0) goto L47
            if (r1 == r2) goto L39
            if (r1 == r5) goto L26
            if (r1 != r4) goto L1e
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$1
            kotlinx.coroutines.channels.e r6 = (kotlinx.coroutines.channels.e) r6
            java.lang.Object r7 = r12.L$0
            kotlinx.coroutines.channels.n r7 = (kotlinx.coroutines.channels.n) r7
            kotlin.g.b(r13)
            goto L58
        L1e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L26:
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$2
            java.lang.Object r7 = r12.L$1
            kotlinx.coroutines.channels.e r7 = (kotlinx.coroutines.channels.e) r7
            java.lang.Object r8 = r12.L$0
            kotlinx.coroutines.channels.n r8 = (kotlinx.coroutines.channels.n) r8
            kotlin.g.b(r13)
            r11 = r7
            r7 = r6
            r6 = r11
            goto L93
        L39:
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$1
            kotlinx.coroutines.channels.e r6 = (kotlinx.coroutines.channels.e) r6
            java.lang.Object r7 = r12.L$0
            kotlinx.coroutines.channels.n r7 = (kotlinx.coroutines.channels.n) r7
            kotlin.g.b(r13)
            goto L69
        L47:
            kotlin.g.b(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.channels.n r13 = (kotlinx.coroutines.channels.n) r13
            kotlinx.coroutines.channels.p r1 = r12.$this_filterIndexed
            kotlinx.coroutines.channels.e r1 = r1.iterator()
            r6 = 0
            r7 = r13
            r6 = r1
            r1 = 0
        L58:
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r3
            r12.I$0 = r1
            r12.label = r2
            java.lang.Object r13 = r6.b(r12)
            if (r13 != r0) goto L69
            goto Lab
        L69:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lae
            java.lang.Object r13 = r6.next()
            kv1.q r8 = r12.$predicate
            int r9 = r1 + 1
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r1)
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r13
            r12.I$0 = r9
            r12.label = r5
            java.lang.Object r1 = r8.invoke(r10, r13, r12)
            if (r1 != r0) goto L8f
            goto Lab
        L8f:
            r8 = r7
            r7 = r13
            r13 = r1
            r1 = r9
        L93:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lac
            r12.L$0 = r8
            r12.L$1 = r6
            r12.L$2 = r3
            r12.I$0 = r1
            r12.label = r4
            java.lang.Object r13 = r8.p(r7, r12)
            if (r13 != r0) goto Lac
        Lab:
            return r0
        Lac:
            r7 = r8
            goto L58
        Lae:
            kotlin.l r13 = kotlin.l.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.p
    @Nullable
    public final Object invoke(@NotNull n nVar, @Nullable kotlin.coroutines.e eVar) {
        return ((ChannelsKt__DeprecatedKt$filterIndexed$1) create(nVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
