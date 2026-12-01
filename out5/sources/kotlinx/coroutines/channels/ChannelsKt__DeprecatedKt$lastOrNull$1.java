package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1, 1}, l = {123, 126}, m = "lastOrNull", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "iterator", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
final class ChannelsKt__DeprecatedKt$lastOrNull$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$lastOrNull$1(kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$lastOrNull$1> eVar) {
        super(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #4 {all -> 0x0079, blocks: (B:25:0x0067, B:27:0x006f), top: B:50:0x0067 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0061 -> B:50:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            r8.result = r9
            int r0 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r8.label = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            r2 = 0
            if (r0 == 0) goto L83
            r3 = 1
            r4 = 2
            if (r0 == r3) goto L33
            if (r0 != r4) goto L2b
            java.lang.Object r0 = r8.L$2
            java.lang.Object r3 = r8.L$1
            kotlinx.coroutines.channels.e r3 = (kotlinx.coroutines.channels.e) r3
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            kotlin.g.b(r9)     // Catch: java.lang.Throwable -> L27
            r6 = r5
            r5 = r3
            r3 = r0
            r0 = r8
            goto L67
        L27:
            r9 = move-exception
            r2 = r5
            goto L88
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L33:
            java.lang.Object r0 = r8.L$1
            kotlinx.coroutines.channels.e r0 = (kotlinx.coroutines.channels.e) r0
            java.lang.Object r3 = r8.L$0
            kotlinx.coroutines.channels.p r3 = (kotlinx.coroutines.channels.p) r3
            kotlin.g.b(r9)     // Catch: java.lang.Throwable -> L80
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L80
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L80
            if (r9 != 0) goto L4a
            r3.f(r2)
            return r2
        L4a:
            java.lang.Object r9 = r0.next()     // Catch: java.lang.Throwable -> L80
            r5 = r3
            r3 = r0
            r0 = r9
            r9 = r8
        L52:
            r9.L$0 = r5     // Catch: java.lang.Throwable -> L27
            r9.L$1 = r3     // Catch: java.lang.Throwable -> L27
            r9.L$2 = r0     // Catch: java.lang.Throwable -> L27
            r9.label = r4     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r3.b(r9)     // Catch: java.lang.Throwable -> L27
            if (r6 != r1) goto L61
            return r1
        L61:
            r7 = r0
            r0 = r9
            r9 = r6
            r6 = r5
            r5 = r3
            r3 = r7
        L67:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L79
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L79
            if (r9 == 0) goto L7c
            java.lang.Object r9 = r5.next()     // Catch: java.lang.Throwable -> L79
            r3 = r0
            r0 = r9
            r9 = r3
            r3 = r5
            r5 = r6
            goto L52
        L79:
            r9 = move-exception
            r2 = r6
            goto L88
        L7c:
            r6.f(r2)
            return r3
        L80:
            r9 = move-exception
            r2 = r3
            goto L88
        L83:
            kotlin.g.b(r9)
            throw r2     // Catch: java.lang.Throwable -> L87
        L87:
            r9 = move-exception
        L88:
            throw r9     // Catch: java.lang.Throwable -> L89
        L89:
            r0 = move-exception
            kotlinx.coroutines.channels.i.a(r2, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
