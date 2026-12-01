package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "R", "Lkotlinx/coroutines/channels/n;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", f = "Deprecated.kt", i = {0, 1, 2}, l = {321, 322, 322}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
final class ChannelsKt__DeprecatedKt$flatMap$1 extends SuspendLambda implements kv1.p {
    final /* synthetic */ p $this_flatMap;
    final /* synthetic */ kv1.p $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$flatMap$1(p pVar, kv1.p pVar2, kotlin.coroutines.e eVar) {
        super(2, eVar);
        this.$this_flatMap = pVar;
        this.$transform = pVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ChannelsKt__DeprecatedKt$flatMap$1 channelsKt__DeprecatedKt$flatMap$1 = new ChannelsKt__DeprecatedKt$flatMap$1(this.$this_flatMap, this.$transform, eVar);
        channelsKt__DeprecatedKt$flatMap$1.L$0 = obj;
        return channelsKt__DeprecatedKt$flatMap$1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049 A[PHI: r1 r5
      0x0049: PHI (r1v5 kotlinx.coroutines.channels.e) = (r1v2 kotlinx.coroutines.channels.e), (r1v3 kotlinx.coroutines.channels.e), (r1v11 kotlinx.coroutines.channels.e) binds: [B:12:0x003b, B:22:0x007d, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r5v3 kotlinx.coroutines.channels.n) = (r5v0 kotlinx.coroutines.channels.n), (r5v1 kotlinx.coroutines.channels.n), (r5v9 kotlinx.coroutines.channels.n) binds: [B:12:0x003b, B:22:0x007d, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0056 A[PHI: r1 r5 r8
      0x0056: PHI (r1v4 kotlinx.coroutines.channels.e) = (r1v5 kotlinx.coroutines.channels.e), (r1v7 kotlinx.coroutines.channels.e) binds: [B:14:0x0053, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0056: PHI (r5v2 kotlinx.coroutines.channels.n) = (r5v3 kotlinx.coroutines.channels.n), (r5v5 kotlinx.coroutines.channels.n) binds: [B:14:0x0053, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0056: PHI (r8v6 java.lang.Object) = (r8v12 java.lang.Object), (r8v0 java.lang.Object) binds: [B:14:0x0053, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0071 A[PHI: r1 r5 r8
      0x0071: PHI (r1v3 kotlinx.coroutines.channels.e) = (r1v4 kotlinx.coroutines.channels.e), (r1v9 kotlinx.coroutines.channels.e) binds: [B:19:0x006e, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r5v1 kotlinx.coroutines.channels.n) = (r5v2 kotlinx.coroutines.channels.n), (r5v7 kotlinx.coroutines.channels.n) binds: [B:19:0x006e, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r8v3 java.lang.Object) = (r8v11 java.lang.Object), (r8v0 java.lang.Object) binds: [B:19:0x006e, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007d -> B:13:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L2f
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.channels.e r1 = (kotlinx.coroutines.channels.e) r1
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.channels.n r5 = (kotlinx.coroutines.channels.n) r5
            kotlin.g.b(r8)
            goto L49
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L23:
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.channels.e r1 = (kotlinx.coroutines.channels.e) r1
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.channels.n r5 = (kotlinx.coroutines.channels.n) r5
            kotlin.g.b(r8)
            goto L71
        L2f:
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.channels.e r1 = (kotlinx.coroutines.channels.e) r1
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.channels.n r5 = (kotlinx.coroutines.channels.n) r5
            kotlin.g.b(r8)
            goto L56
        L3b:
            kotlin.g.b(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.channels.n r8 = (kotlinx.coroutines.channels.n) r8
            kotlinx.coroutines.channels.p r1 = r7.$this_flatMap
            kotlinx.coroutines.channels.e r1 = r1.iterator()
            r5 = r8
        L49:
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r4
            java.lang.Object r8 = r1.b(r7)
            if (r8 != r0) goto L56
            goto L7f
        L56:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L80
            java.lang.Object r8 = r1.next()
            kv1.p r6 = r7.$transform
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r8 = r6.invoke(r8, r7)
            if (r8 != r0) goto L71
            goto L7f
        L71:
            kotlinx.coroutines.channels.p r8 = (kotlinx.coroutines.channels.p) r8
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.channels.i.b(r8, r5, r7)
            if (r8 != r0) goto L49
        L7f:
            return r0
        L80:
            kotlin.l r8 = kotlin.l.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.p
    @Nullable
    public final Object invoke(@NotNull n nVar, @Nullable kotlin.coroutines.e eVar) {
        return ((ChannelsKt__DeprecatedKt$flatMap$1) create(nVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
