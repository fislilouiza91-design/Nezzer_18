package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {420, 422}, m = "maxWith", n = {"comparator", "$this$consume$iv", "iterator", "comparator", "$this$consume$iv", "iterator", "max"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
final class ChannelsKt__DeprecatedKt$maxWith$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$maxWith$1(kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$maxWith$1> eVar) {
        super(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #1 {all -> 0x0090, blocks: (B:25:0x0074, B:27:0x007c), top: B:47:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006d -> B:47:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            r10.result = r11
            int r0 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r10.label = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            r2 = 0
            if (r0 == 0) goto L9a
            r3 = 1
            r4 = 2
            if (r0 == r3) goto L38
            if (r0 != r4) goto L30
            java.lang.Object r0 = r10.L$3
            java.lang.Object r3 = r10.L$2
            kotlinx.coroutines.channels.e r3 = (kotlinx.coroutines.channels.e) r3
            java.lang.Object r5 = r10.L$1
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            java.lang.Object r6 = r10.L$0
            java.util.Comparator r6 = (java.util.Comparator) r6
            kotlin.g.b(r11)     // Catch: java.lang.Throwable -> L2c
            r7 = r6
            r6 = r5
            r5 = r3
            r3 = r0
            r0 = r10
            goto L74
        L2c:
            r11 = move-exception
            r2 = r5
            goto L9f
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L38:
            java.lang.Object r0 = r10.L$2
            kotlinx.coroutines.channels.e r0 = (kotlinx.coroutines.channels.e) r0
            java.lang.Object r3 = r10.L$1
            kotlinx.coroutines.channels.p r3 = (kotlinx.coroutines.channels.p) r3
            java.lang.Object r5 = r10.L$0
            java.util.Comparator r5 = (java.util.Comparator) r5
            kotlin.g.b(r11)     // Catch: java.lang.Throwable -> L97
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L97
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L97
            if (r11 != 0) goto L53
            r3.f(r2)
            return r2
        L53:
            java.lang.Object r11 = r0.next()     // Catch: java.lang.Throwable -> L97
            r6 = r5
            r5 = r3
            r3 = r0
            r0 = r11
            r11 = r10
        L5c:
            r11.L$0 = r6     // Catch: java.lang.Throwable -> L2c
            r11.L$1 = r5     // Catch: java.lang.Throwable -> L2c
            r11.L$2 = r3     // Catch: java.lang.Throwable -> L2c
            r11.L$3 = r0     // Catch: java.lang.Throwable -> L2c
            r11.label = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r7 = r3.b(r11)     // Catch: java.lang.Throwable -> L2c
            if (r7 != r1) goto L6d
            return r1
        L6d:
            r9 = r0
            r0 = r11
            r11 = r7
            r7 = r6
            r6 = r5
            r5 = r3
            r3 = r9
        L74:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L90
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L90
            if (r11 == 0) goto L93
            java.lang.Object r11 = r5.next()     // Catch: java.lang.Throwable -> L90
            int r8 = r7.compare(r3, r11)     // Catch: java.lang.Throwable -> L90
            if (r8 >= 0) goto L8d
            r3 = r0
            r0 = r11
            r11 = r3
        L89:
            r3 = r5
            r5 = r6
            r6 = r7
            goto L5c
        L8d:
            r11 = r0
            r0 = r3
            goto L89
        L90:
            r11 = move-exception
            r2 = r6
            goto L9f
        L93:
            r6.f(r2)
            return r3
        L97:
            r11 = move-exception
            r2 = r3
            goto L9f
        L9a:
            kotlin.g.b(r11)
            throw r2     // Catch: java.lang.Throwable -> L9e
        L9e:
            r11 = move-exception
        L9f:
            throw r11     // Catch: java.lang.Throwable -> La0
        La0:
            r0 = move-exception
            kotlinx.coroutines.channels.i.a(r2, r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
