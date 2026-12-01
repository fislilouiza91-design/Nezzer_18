package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/k;", "Landroid/view/View;", "Lkotlin/l;", "<anonymous>", "(Lkotlin/sequences/k;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {119, 121}, m = "invokeSuspend", n = {"$this$sequence", "$this$forEach$iv", "child", "index$iv", "$this$sequence", "$this$forEach$iv", "index$iv"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0"})
@SourceDebugExtension({"SMAP\nViewGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewGroup.kt\nandroidx/core/view/ViewGroupKt$descendants$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,175:1\n55#2,4:176\n*S KotlinDebug\n*F\n+ 1 ViewGroup.kt\nandroidx/core/view/ViewGroupKt$descendants$1\n*L\n118#1:176,4\n*E\n"})
final class ViewGroupKt$descendants$1 extends RestrictedSuspendLambda implements kv1.p<kotlin.sequences.k<? super View>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ ViewGroup $this_descendants;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewGroupKt$descendants$1(ViewGroup viewGroup, kotlin.coroutines.e<? super ViewGroupKt$descendants$1> eVar) {
        super(2, eVar);
        this.$this_descendants = viewGroup;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ViewGroupKt$descendants$1 viewGroupKt$descendants$1 = new ViewGroupKt$descendants$1(this.$this_descendants, eVar);
        viewGroupKt$descendants$1.L$0 = obj;
        return viewGroupKt$descendants$1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0066  */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009d -> B:25:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a4 -> B:27:0x00a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            int r1 = r10.I$1
            int r4 = r10.I$0
            java.lang.Object r5 = r10.L$1
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            java.lang.Object r6 = r10.L$0
            kotlin.sequences.k r6 = (kotlin.sequences.k) r6
            kotlin.g.b(r11)
            goto L9f
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            int r1 = r10.I$1
            int r4 = r10.I$0
            java.lang.Object r5 = r10.L$2
            android.view.View r5 = (android.view.View) r5
            java.lang.Object r6 = r10.L$1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            java.lang.Object r7 = r10.L$0
            kotlin.sequences.k r7 = (kotlin.sequences.k) r7
            kotlin.g.b(r11)
            r11 = r7
            goto L6b
        L3a:
            kotlin.g.b(r11)
            java.lang.Object r11 = r10.L$0
            kotlin.sequences.k r11 = (kotlin.sequences.k) r11
            android.view.ViewGroup r1 = r10.$this_descendants
            int r4 = r1.getChildCount()
            r5 = 0
        L48:
            if (r5 >= r4) goto Lab
            android.view.View r6 = r1.getChildAt(r5)
            java.lang.String r7 = "getChildAt(index)"
            kotlin.jvm.internal.i.e(r6, r7)
            r10.L$0 = r11
            r10.L$1 = r1
            r10.L$2 = r6
            r10.I$0 = r5
            r10.I$1 = r4
            r10.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r11.d(r6, r10)
            if (r7 != r0) goto L66
            goto L9c
        L66:
            r9 = r6
            r6 = r1
            r1 = r4
            r4 = r5
            r5 = r9
        L6b:
            boolean r7 = r5 instanceof android.view.ViewGroup
            if (r7 == 0) goto La4
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.i.f(r5, r7)
            androidx.core.view.ViewGroupKt$descendants$1 r7 = new androidx.core.view.ViewGroupKt$descendants$1
            r8 = 0
            r7.<init>(r5, r8)
            r10.L$0 = r11
            r10.L$1 = r6
            r10.L$2 = r8
            r10.I$0 = r4
            r10.I$1 = r1
            r10.label = r2
            r11.getClass()
            kotlin.sequences.j r5 = kotlin.sequences.m.a(r7)
            java.lang.Object r5 = r11.f(r5, r10)
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r5 != r7) goto L98
            goto L9a
        L98:
            kotlin.l r5 = kotlin.l.a
        L9a:
            if (r5 != r0) goto L9d
        L9c:
            return r0
        L9d:
            r5 = r6
            r6 = r11
        L9f:
            r11 = r5
            r5 = r1
            r1 = r11
            r11 = r6
            goto La6
        La4:
            r5 = r1
            r1 = r6
        La6:
            int r4 = r4 + r3
            r9 = r5
            r5 = r4
            r4 = r9
            goto L48
        Lab:
            kotlin.l r11 = kotlin.l.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt$descendants$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull kotlin.sequences.k<? super View> kVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        return create(kVar, eVar).invokeSuspend(kotlin.l.a);
    }
}
