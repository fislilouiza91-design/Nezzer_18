package androidx.p001activity;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.channels.n;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/n;", "Landroid/graphics/Rect;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", f = "PipHintTracker.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
final class PipHintTrackerKt$trackPipAnimationHintView$flow$1 extends SuspendLambda implements p<n<? super Rect>, e<? super l>, Object> {
    final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    int label;

    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<Rect> f641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ r f643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ q f644d;

        public a(n nVar, View view, r rVar, q qVar) {
            this.f641a = nVar;
            this.f642b = view;
            this.f643c = rVar;
            this.f644d = qVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            i.f(view, "v");
            Rect rect = new Rect();
            View view2 = this.f642b;
            view2.getGlobalVisibleRect(rect);
            this.f641a.d(rect);
            view2.getViewTreeObserver().addOnScrollChangedListener(this.f643c);
            view2.addOnLayoutChangeListener(this.f644d);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            i.f(view, "v");
            view.getViewTreeObserver().removeOnScrollChangedListener(this.f643c);
            view.removeOnLayoutChangeListener(this.f644d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipHintTrackerKt$trackPipAnimationHintView$flow$1(View view, e<? super PipHintTrackerKt$trackPipAnimationHintView$flow$1> eVar) {
        super(2, eVar);
        this.$view = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(n nVar, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i10 == i14 && i12 == i16 && i11 == i15 && i13 == i17) {
            return;
        }
        i.e(view, "v");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        nVar.d(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(n nVar, View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        nVar.d(rect);
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        PipHintTrackerKt$trackPipAnimationHintView$flow$1 pipHintTrackerKt$trackPipAnimationHintView$flow$1 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1(this.$view, eVar);
        pipHintTrackerKt$trackPipAnimationHintView$flow$1.L$0 = obj;
        return pipHintTrackerKt$trackPipAnimationHintView$flow$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$OnLayoutChangeListener, androidx.activity.q] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.ViewTreeObserver$OnScrollChangedListener, androidx.activity.r] */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            g.b(obj);
            final n nVar = (n) this.L$0;
            final ?? r1 = new View.OnLayoutChangeListener() { // from class: androidx.activity.q
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                    PipHintTrackerKt$trackPipAnimationHintView$flow$1.invokeSuspend$lambda$0(nVar, view, i11, i12, i13, i14, i15, i16, i17, i18);
                }
            };
            final View view = this.$view;
            final ?? r6 = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.activity.r
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    PipHintTrackerKt$trackPipAnimationHintView$flow$1.invokeSuspend$lambda$1(nVar, view);
                }
            };
            final a aVar = new a(nVar, view, r6, r1);
            i.f(view, "view");
            if (view.isAttachedToWindow()) {
                View view2 = this.$view;
                Rect rect = new Rect();
                view2.getGlobalVisibleRect(rect);
                nVar.d(rect);
                this.$view.getViewTreeObserver().addOnScrollChangedListener(r6);
                this.$view.addOnLayoutChangeListener(r1);
            }
            this.$view.addOnAttachStateChangeListener(aVar);
            final View view3 = this.$view;
            kv1.a<l> aVar2 = new kv1.a<l>() { // from class: androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m8invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m8invoke() {
                    view3.getViewTreeObserver().removeOnScrollChangedListener(r6);
                    view3.removeOnLayoutChangeListener(r1);
                    view3.removeOnAttachStateChangeListener(aVar);
                }
            };
            this.label = 1;
            if (kotlinx.coroutines.channels.l.a(nVar, aVar2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull n<? super Rect> nVar, @Nullable e<? super l> eVar) {
        return create(nVar, eVar).invokeSuspend(l.a);
    }
}
