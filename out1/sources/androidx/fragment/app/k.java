package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f2612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f2614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f2615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j.a f2616e;

    public k(j jVar, View view, boolean z10, SpecialEffectsController.Operation operation, j.a aVar) {
        this.f2612a = jVar;
        this.f2613b = view;
        this.f2614c = z10;
        this.f2615d = operation;
        this.f2616e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        kotlin.jvm.internal.i.f(animator, "anim");
        ViewGroup viewGroup = this.f2612a.f2547a;
        View view = this.f2613b;
        viewGroup.endViewTransition(view);
        boolean z10 = this.f2614c;
        SpecialEffectsController.Operation operation = this.f2615d;
        if (z10) {
            SpecialEffectsController.Operation.State state = operation.f2552a;
            kotlin.jvm.internal.i.e(view, "viewToAnimate");
            state.applyState(view);
        }
        this.f2616e.a();
        if (FragmentManager.I(2)) {
            Objects.toString(operation);
        }
    }
}
