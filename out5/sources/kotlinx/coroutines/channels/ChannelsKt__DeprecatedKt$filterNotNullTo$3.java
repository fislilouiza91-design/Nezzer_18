package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.channels.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {487, 242}, m = "filterNotNullTo", n = {"destination", "$this$consume$iv$iv", "destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
final class ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends q<? super E>> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$filterNotNullTo$3(kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$filterNotNullTo$3> eVar) {
        super(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041 A[Catch: all -> 0x0026, PHI: r0 r5 r6 r7 r9
      0x0041: PHI (r0v6 kotlinx.coroutines.channels.e) = (r0v5 kotlinx.coroutines.channels.e), (r0v7 kotlinx.coroutines.channels.e) binds: [B:15:0x003d, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r5v3 kotlinx.coroutines.channels.p) = (r5v2 kotlinx.coroutines.channels.p), (r5v4 kotlinx.coroutines.channels.p) binds: [B:15:0x003d, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r6v2 ??) = (r6v9 ??), (r6v10 ??) binds: [B:15:0x003d, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r7v1 kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends kotlinx.coroutines.channels.q<? super E>>) = 
      (r7v0 kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends kotlinx.coroutines.channels.q<? super E>>)
      (r7v2 kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends kotlinx.coroutines.channels.q<? super E>>)
     binds: [B:15:0x003d, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r9v4 java.lang.Object) = (r9v0 java.lang.Object), (r9v10 java.lang.Object) binds: [B:15:0x003d, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0026, blocks: (B:8:0x0021, B:23:0x005e, B:16:0x0041, B:18:0x0049, B:20:0x004f, B:26:0x006d, B:15:0x003d), top: B:36:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0049 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:8:0x0021, B:23:0x005e, B:16:0x0041, B:18:0x0049, B:20:0x004f, B:26:0x006d, B:15:0x003d), top: B:36:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x004f A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:8:0x0021, B:23:0x005e, B:16:0x0041, B:18:0x0049, B:20:0x004f, B:26:0x006d, B:15:0x003d), top: B:36:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e A[Catch: all -> 0x0026, PHI: r0 r5 r6 r7
      0x005e: PHI (r0v7 kotlinx.coroutines.channels.e) = (r0v6 kotlinx.coroutines.channels.e), (r0v6 kotlinx.coroutines.channels.e), (r0v10 kotlinx.coroutines.channels.e) binds: [B:19:0x004d, B:21:0x005b, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r5v4 kotlinx.coroutines.channels.p) = (r5v3 kotlinx.coroutines.channels.p), (r5v3 kotlinx.coroutines.channels.p), (r5v6 kotlinx.coroutines.channels.p) binds: [B:19:0x004d, B:21:0x005b, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r6v3 ??) = (r6v6 ??), (r6v7 ??), (r6v8 ??) binds: [B:19:0x004d, B:21:0x005b, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r7v2 kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends kotlinx.coroutines.channels.q<? super E>>) = 
      (r7v1 kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends kotlinx.coroutines.channels.q<? super E>>)
      (r7v1 kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends kotlinx.coroutines.channels.q<? super E>>)
      (r7v3 kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends kotlinx.coroutines.channels.q<? super E>>)
     binds: [B:19:0x004d, B:21:0x005b, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0026, blocks: (B:8:0x0021, B:23:0x005e, B:16:0x0041, B:18:0x0049, B:20:0x004f, B:26:0x006d, B:15:0x003d), top: B:36:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x006d A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:8:0x0021, B:23:0x005e, B:16:0x0041, B:18:0x0049, B:20:0x004f, B:26:0x006d, B:15:0x003d), top: B:36:0x0011 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlinx.coroutines.channels.q] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004d -> B:23:0x005e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005b -> B:23:0x005e). Please report as a decompilation issue!!! */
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
            if (r0 == 0) goto L73
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L31
            if (r0 != r3) goto L29
            java.lang.Object r0 = r8.L$2
            kotlinx.coroutines.channels.e r0 = (kotlinx.coroutines.channels.e) r0
            java.lang.Object r5 = r8.L$1
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            java.lang.Object r6 = r8.L$0
            kotlinx.coroutines.channels.q r6 = (kotlinx.coroutines.channels.q) r6
            kotlin.g.b(r9)     // Catch: java.lang.Throwable -> L26
            r7 = r8
            goto L5e
        L26:
            r9 = move-exception
            r2 = r5
            goto L78
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L31:
            java.lang.Object r0 = r8.L$2
            kotlinx.coroutines.channels.e r0 = (kotlinx.coroutines.channels.e) r0
            java.lang.Object r5 = r8.L$1
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            java.lang.Object r6 = r8.L$0
            kotlinx.coroutines.channels.q r6 = (kotlinx.coroutines.channels.q) r6
            kotlin.g.b(r9)     // Catch: java.lang.Throwable -> L26
            r7 = r8
        L41:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L26
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L26
            if (r9 == 0) goto L6d
            java.lang.Object r9 = r0.next()     // Catch: java.lang.Throwable -> L26
            if (r9 == 0) goto L5e
            r7.L$0 = r6     // Catch: java.lang.Throwable -> L26
            r7.L$1 = r5     // Catch: java.lang.Throwable -> L26
            r7.L$2 = r0     // Catch: java.lang.Throwable -> L26
            r7.label = r3     // Catch: java.lang.Throwable -> L26
            java.lang.Object r9 = r6.p(r9, r7)     // Catch: java.lang.Throwable -> L26
            if (r9 != r1) goto L5e
            goto L6c
        L5e:
            r7.L$0 = r6     // Catch: java.lang.Throwable -> L26
            r7.L$1 = r5     // Catch: java.lang.Throwable -> L26
            r7.L$2 = r0     // Catch: java.lang.Throwable -> L26
            r7.label = r4     // Catch: java.lang.Throwable -> L26
            java.lang.Object r9 = r0.b(r7)     // Catch: java.lang.Throwable -> L26
            if (r9 != r1) goto L41
        L6c:
            return r1
        L6d:
            kotlin.l r9 = kotlin.l.a     // Catch: java.lang.Throwable -> L26
            r5.f(r2)
            return r6
        L73:
            kotlin.g.b(r9)
            throw r2     // Catch: java.lang.Throwable -> L77
        L77:
            r9 = move-exception
        L78:
            throw r9     // Catch: java.lang.Throwable -> L79
        L79:
            r0 = move-exception
            kotlinx.coroutines.channels.i.a(r2, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
