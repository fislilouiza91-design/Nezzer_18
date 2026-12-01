package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"E", "R", "V", "Lkotlinx/coroutines/channels/n;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {487, 469, 471}, m = "invokeSuspend", n = {"$this$produce", "otherIterator", "$this$consume$iv$iv", "$this$produce", "otherIterator", "$this$consume$iv$iv", "element1", "$this$produce", "otherIterator", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$5", "L$0", "L$1", "L$3"})
@SourceDebugExtension({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,479:1\n105#2:480\n82#2,6:481\n106#2,2:487\n92#2:489\n88#2,3:490\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2\n*L\n468#1:480\n468#1:481,6\n468#1:487,2\n468#1:489\n468#1:490,3\n*E\n"})
final class ChannelsKt__DeprecatedKt$zip$2 extends SuspendLambda implements kv1.p<n<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ p<Object> $other;
    final /* synthetic */ p<Object> $this_zip;
    final /* synthetic */ kv1.p<Object, Object, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$zip$2(p<Object> pVar, p<Object> pVar2, kv1.p<Object, Object, Object> pVar3, kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$zip$2> eVar) {
        super(2, eVar);
        this.$other = pVar;
        this.$this_zip = pVar2;
        this.$transform = pVar3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ChannelsKt__DeprecatedKt$zip$2 channelsKt__DeprecatedKt$zip$2 = new ChannelsKt__DeprecatedKt$zip$2(this.$other, this.$this_zip, this.$transform, eVar);
        channelsKt__DeprecatedKt$zip$2.L$0 = obj;
        return channelsKt__DeprecatedKt$zip$2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:27:0x009b A[Catch: all -> 0x0028, PHI: r1 r6 r7 r8 r9 r13
      0x009b: PHI (r1v5 kotlinx.coroutines.channels.e<java.lang.Object>) = (r1v6 kotlinx.coroutines.channels.e<java.lang.Object>), (r1v8 kotlinx.coroutines.channels.e<java.lang.Object>) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r6v7 kotlinx.coroutines.channels.p<java.lang.Object>) = (r6v9 kotlinx.coroutines.channels.p<java.lang.Object>), (r6v11 kotlinx.coroutines.channels.p<java.lang.Object>) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r7v5 kv1.p<java.lang.Object, java.lang.Object, java.lang.Object>) = 
      (r7v7 kv1.p<java.lang.Object, java.lang.Object, java.lang.Object>)
      (r7v9 kv1.p<java.lang.Object, java.lang.Object, java.lang.Object>)
     binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r8v5 kotlinx.coroutines.channels.e<java.lang.Object>) = (r8v7 kotlinx.coroutines.channels.e<java.lang.Object>), (r8v9 kotlinx.coroutines.channels.e<java.lang.Object>) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r9v5 kotlinx.coroutines.channels.n) = (r9v7 kotlinx.coroutines.channels.n), (r9v9 kotlinx.coroutines.channels.n) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r13v12 java.lang.Object) = (r13v19 java.lang.Object), (r13v0 java.lang.Object) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0028, blocks: (B:8:0x0024, B:24:0x0086, B:27:0x009b, B:29:0x00a3, B:39:0x00ed, B:20:0x0069, B:23:0x007e), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #2 {all -> 0x0028, blocks: (B:8:0x0024, B:24:0x0086, B:27:0x009b, B:29:0x00a3, B:39:0x00ed, B:20:0x0069, B:23:0x007e), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:33:0x00c3, B:35:0x00cb, B:15:0x0049), top: B:46:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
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
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.p
    @Nullable
    public final Object invoke(@NotNull n<Object> nVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((ChannelsKt__DeprecatedKt$zip$2) create(nVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
