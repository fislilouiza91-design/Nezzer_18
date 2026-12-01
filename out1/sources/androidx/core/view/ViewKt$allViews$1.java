package androidx.core.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/k;", "Landroid/view/View;", "Lkotlin/l;", "<anonymous>", "(Lkotlin/sequences/k;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", i = {0}, l = {414, 416}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
final class ViewKt$allViews$1 extends RestrictedSuspendLambda implements kv1.p<kotlin.sequences.k<? super View>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, kotlin.coroutines.e<? super ViewKt$allViews$1> eVar) {
        super(2, eVar);
        this.$this_allViews = view;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, eVar);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r6 == r0) goto L20;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.g.b(r6)
            goto L5f
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            java.lang.Object r1 = r5.L$0
            kotlin.sequences.k r1 = (kotlin.sequences.k) r1
            kotlin.g.b(r6)
            goto L35
        L20:
            kotlin.g.b(r6)
            java.lang.Object r6 = r5.L$0
            r1 = r6
            kotlin.sequences.k r1 = (kotlin.sequences.k) r1
            android.view.View r6 = r5.$this_allViews
            r5.L$0 = r1
            r5.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = r1.d(r6, r5)
            if (r6 != r0) goto L35
            goto L5e
        L35:
            android.view.View r6 = r5.$this_allViews
            boolean r3 = r6 instanceof android.view.ViewGroup
            if (r3 == 0) goto L5f
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.i.f(r6, r3)
            androidx.core.view.ViewGroupKt$descendants$1 r3 = new androidx.core.view.ViewGroupKt$descendants$1
            r4 = 0
            r3.<init>(r6, r4)
            r5.L$0 = r4
            r5.label = r2
            r1.getClass()
            kotlin.sequences.j r6 = kotlin.sequences.m.a(r3)
            java.lang.Object r6 = r1.f(r6, r5)
            if (r6 != r0) goto L5a
            goto L5c
        L5a:
            kotlin.l r6 = kotlin.l.a
        L5c:
            if (r6 != r0) goto L5f
        L5e:
            return r0
        L5f:
            kotlin.l r6 = kotlin.l.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewKt$allViews$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull kotlin.sequences.k<? super View> kVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        return create(kVar, eVar).invokeSuspend(kotlin.l.a);
    }
}
