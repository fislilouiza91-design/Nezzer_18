package kotlinx.coroutines.channels;

import com.uc.crashsdk.export.ExitType;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1, 1}, l = {ExitType.UNEXP_FOREGROUND_CRASH, 100}, m = "last", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "iterator", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
final class ChannelsKt__DeprecatedKt$last$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$last$1(kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$last$1> eVar) {
        super(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:23:0x0063, B:25:0x006b), top: B:42:0x0063 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005d -> B:42:0x0063). Please report as a decompilation issue!!! */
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
            if (r0 == 0) goto L87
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
            goto L63
        L27:
            r9 = move-exception
            r2 = r5
            goto L8c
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
            kotlin.g.b(r9)     // Catch: java.lang.Throwable -> L7c
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L7c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L7c
            if (r9 == 0) goto L7f
            java.lang.Object r9 = r0.next()     // Catch: java.lang.Throwable -> L7c
            r5 = r3
            r3 = r0
            r0 = r9
            r9 = r8
        L4e:
            r9.L$0 = r5     // Catch: java.lang.Throwable -> L27
            r9.L$1 = r3     // Catch: java.lang.Throwable -> L27
            r9.L$2 = r0     // Catch: java.lang.Throwable -> L27
            r9.label = r4     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r3.b(r9)     // Catch: java.lang.Throwable -> L27
            if (r6 != r1) goto L5d
            return r1
        L5d:
            r7 = r0
            r0 = r9
            r9 = r6
            r6 = r5
            r5 = r3
            r3 = r7
        L63:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L75
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L75
            if (r9 == 0) goto L78
            java.lang.Object r9 = r5.next()     // Catch: java.lang.Throwable -> L75
            r3 = r0
            r0 = r9
            r9 = r3
            r3 = r5
            r5 = r6
            goto L4e
        L75:
            r9 = move-exception
            r2 = r6
            goto L8c
        L78:
            r6.f(r2)
            return r3
        L7c:
            r9 = move-exception
            r2 = r3
            goto L8c
        L7f:
            java.util.NoSuchElementException r9 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = "ReceiveChannel is empty."
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L7c
            throw r9     // Catch: java.lang.Throwable -> L7c
        L87:
            kotlin.g.b(r9)
            throw r2     // Catch: java.lang.Throwable -> L8b
        L8b:
            r9 = move-exception
        L8c:
            throw r9     // Catch: java.lang.Throwable -> L8d
        L8d:
            r0 = move-exception
            kotlinx.coroutines.channels.i.a(r2, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
