package androidx.window.flow;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.channels.c;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/d;", "Landroidx/window/layout/d;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/flow/d;)V"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", f = "WindowInfoTrackerImpl.kt", i = {0, 0, 1, 1}, l = {54, 55}, m = "invokeSuspend", n = {"$this$flow", "listener", "$this$flow", "listener"}, s = {"L$0", "L$1", "L$0", "L$1"})
final class d extends SuspendLambda implements p<kotlinx.coroutines.flow.d<? super C0251d>, e<? super l>, Object> {
    final /* synthetic */ Activity $activity;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, Activity activity, e<? super d> eVar) {
        super(2, eVar);
        this.$activity = activity;
    }

    /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
    private static final void m95invokeSuspend$lambda0(c cVar, C0251d c0251d) {
        i.e(c0251d, "info");
        cVar.d(c0251d);
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        d dVar = new d(null, this.$activity, eVar);
        dVar.L$0 = obj;
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034 A[Catch: all -> 0x0061, PHI: r1 r5 r6 r8
      0x0034: PHI (r1v4 kotlinx.coroutines.channels.e) = (r1v3 kotlinx.coroutines.channels.e), (r1v5 kotlinx.coroutines.channels.e) binds: [B:13:0x0031, B:20:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r5v2 androidx.core.util.Consumer) = (r5v1 androidx.core.util.Consumer), (r5v3 androidx.core.util.Consumer) binds: [B:13:0x0031, B:20:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r6v2 kotlinx.coroutines.flow.d) = (r6v1 kotlinx.coroutines.flow.d), (r6v3 kotlinx.coroutines.flow.d) binds: [B:13:0x0031, B:20:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r8v4 java.lang.Object) = (r8v0 java.lang.Object), (r8v10 java.lang.Object) binds: [B:13:0x0031, B:20:0x005d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0019, B:19:0x0051, B:14:0x0034, B:16:0x003c, B:13:0x0031), top: B:26:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0019, B:19:0x0051, B:14:0x0034, B:16:0x003c, B:13:0x0031), top: B:26:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0051 A[Catch: all -> 0x0061, PHI: r1 r5 r6
      0x0051: PHI (r1v5 kotlinx.coroutines.channels.e) = (r1v4 kotlinx.coroutines.channels.e), (r1v7 kotlinx.coroutines.channels.e) binds: [B:17:0x004e, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r5v3 androidx.core.util.Consumer) = (r5v2 androidx.core.util.Consumer), (r5v5 androidx.core.util.Consumer) binds: [B:17:0x004e, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r6v3 kotlinx.coroutines.flow.d) = (r6v2 kotlinx.coroutines.flow.d), (r6v5 kotlinx.coroutines.flow.d) binds: [B:17:0x004e, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:8:0x0019, B:19:0x0051, B:14:0x0034, B:16:0x003c, B:13:0x0031), top: B:26:0x0009 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004e -> B:19:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 0
            if (r1 == 0) goto L62
            r3 = 2
            r4 = 1
            if (r1 == r4) goto L25
            if (r1 != r3) goto L1d
            java.lang.Object r1 = r7.L$2
            kotlinx.coroutines.channels.e r1 = (kotlinx.coroutines.channels.e) r1
            java.lang.Object r5 = r7.L$1
            androidx.core.util.Consumer r5 = (androidx.core.util.Consumer) r5
            java.lang.Object r6 = r7.L$0
            kotlinx.coroutines.flow.d r6 = (kotlinx.coroutines.flow.d) r6
            kotlin.g.b(r8)     // Catch: java.lang.Throwable -> L61
            goto L51
        L1d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L25:
            java.lang.Object r1 = r7.L$2
            kotlinx.coroutines.channels.e r1 = (kotlinx.coroutines.channels.e) r1
            java.lang.Object r5 = r7.L$1
            androidx.core.util.Consumer r5 = (androidx.core.util.Consumer) r5
            java.lang.Object r6 = r7.L$0
            kotlinx.coroutines.flow.d r6 = (kotlinx.coroutines.flow.d) r6
            kotlin.g.b(r8)     // Catch: java.lang.Throwable -> L61
        L34:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L61
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L61
            if (r8 == 0) goto L60
            java.lang.Object r8 = r1.next()     // Catch: java.lang.Throwable -> L61
            androidx.window.layout.d r8 = (androidx.window.flow.C0251d) r8     // Catch: java.lang.Throwable -> L61
            r7.L$0 = r6     // Catch: java.lang.Throwable -> L61
            r7.L$1 = r5     // Catch: java.lang.Throwable -> L61
            r7.L$2 = r1     // Catch: java.lang.Throwable -> L61
            r7.label = r3     // Catch: java.lang.Throwable -> L61
            java.lang.Object r8 = r6.emit(r8, r7)     // Catch: java.lang.Throwable -> L61
            if (r8 != r0) goto L51
            goto L5f
        L51:
            r7.L$0 = r6     // Catch: java.lang.Throwable -> L61
            r7.L$1 = r5     // Catch: java.lang.Throwable -> L61
            r7.L$2 = r1     // Catch: java.lang.Throwable -> L61
            r7.label = r4     // Catch: java.lang.Throwable -> L61
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L61
            if (r8 != r0) goto L34
        L5f:
            return r0
        L60:
            throw r2
        L61:
            throw r2
        L62:
            kotlin.g.b(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.flow.d r8 = (kotlinx.coroutines.flow.d) r8
            kotlinx.coroutines.channels.BufferOverflow r8 = kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST
            r0 = 4
            r1 = 10
            kotlinx.coroutines.channels.f.a(r1, r0, r8)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.flow.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.flow.d<? super C0251d> dVar, @Nullable e<? super l> eVar) {
        return create(dVar, eVar).invokeSuspend(l.a);
    }
}
