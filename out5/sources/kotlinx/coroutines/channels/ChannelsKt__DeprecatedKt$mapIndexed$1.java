package kotlinx.coroutines.channels;

import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "R", "Lkotlinx/coroutines/channels/n;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 2, 2}, l = {344, 345, 345}, m = "invokeSuspend", n = {"$this$produce", PowerMsg4WW.KEY_INDEX, "$this$produce", PowerMsg4WW.KEY_INDEX, "$this$produce", PowerMsg4WW.KEY_INDEX}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
final class ChannelsKt__DeprecatedKt$mapIndexed$1 extends SuspendLambda implements kv1.p<n<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ p<Object> $this_mapIndexed;
    final /* synthetic */ kv1.q<Integer, Object, kotlin.coroutines.e<Object>, Object> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelsKt__DeprecatedKt$mapIndexed$1(p<Object> pVar, kv1.q<? super Integer, Object, ? super kotlin.coroutines.e<Object>, ? extends Object> qVar, kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$mapIndexed$1> eVar) {
        super(2, eVar);
        this.$this_mapIndexed = pVar;
        this.$transform = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$1 = new ChannelsKt__DeprecatedKt$mapIndexed$1(this.$this_mapIndexed, this.$transform, eVar);
        channelsKt__DeprecatedKt$mapIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$mapIndexed$1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0065  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a4 -> B:13:0x0056). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 1
            r3 = 3
            r4 = 2
            if (r1 == 0) goto L46
            if (r1 == r2) goto L38
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$1
            kotlinx.coroutines.channels.e r5 = (kotlinx.coroutines.channels.e) r5
            java.lang.Object r6 = r11.L$0
            kotlinx.coroutines.channels.n r6 = (kotlinx.coroutines.channels.n) r6
            kotlin.g.b(r12)
            r12 = r6
            goto L56
        L1e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L26:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$2
            kotlinx.coroutines.channels.n r5 = (kotlinx.coroutines.channels.n) r5
            java.lang.Object r6 = r11.L$1
            kotlinx.coroutines.channels.e r6 = (kotlinx.coroutines.channels.e) r6
            java.lang.Object r7 = r11.L$0
            kotlinx.coroutines.channels.n r7 = (kotlinx.coroutines.channels.n) r7
            kotlin.g.b(r12)
            goto L92
        L38:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$1
            kotlinx.coroutines.channels.e r5 = (kotlinx.coroutines.channels.e) r5
            java.lang.Object r6 = r11.L$0
            kotlinx.coroutines.channels.n r6 = (kotlinx.coroutines.channels.n) r6
            kotlin.g.b(r12)
            goto L68
        L46:
            kotlin.g.b(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.channels.n r12 = (kotlinx.coroutines.channels.n) r12
            kotlinx.coroutines.channels.p<java.lang.Object> r1 = r11.$this_mapIndexed
            kotlinx.coroutines.channels.e r1 = r1.iterator()
            r5 = 0
            r5 = r1
            r1 = 0
        L56:
            r11.L$0 = r12
            r11.L$1 = r5
            r11.I$0 = r1
            r11.label = r2
            java.lang.Object r6 = r5.b(r11)
            if (r6 != r0) goto L65
            goto La3
        L65:
            r10 = r6
            r6 = r12
            r12 = r10
        L68:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto La7
            java.lang.Object r12 = r5.next()
            kv1.q<java.lang.Integer, java.lang.Object, kotlin.coroutines.e<java.lang.Object>, java.lang.Object> r7 = r11.$transform
            int r8 = r1 + 1
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r1)
            r11.L$0 = r6
            r11.L$1 = r5
            r11.L$2 = r6
            r11.I$0 = r8
            r11.label = r4
            java.lang.Object r12 = r7.invoke(r9, r12, r11)
            if (r12 != r0) goto L8e
            goto La3
        L8e:
            r7 = r6
            r1 = r8
            r6 = r5
            r5 = r7
        L92:
            r11.L$0 = r7
            r11.L$1 = r6
            r8 = 0
            r11.L$2 = r8
            r11.I$0 = r1
            r11.label = r3
            java.lang.Object r12 = r5.p(r12, r11)
            if (r12 != r0) goto La4
        La3:
            return r0
        La4:
            r5 = r6
            r12 = r7
            goto L56
        La7:
            kotlin.l r12 = kotlin.l.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.p
    @Nullable
    public final Object invoke(@NotNull n<Object> nVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((ChannelsKt__DeprecatedKt$mapIndexed$1) create(nVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
