package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f2625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f2626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j.a f2628d;

    public m(View view, j.a aVar, j jVar, SpecialEffectsController.Operation operation) {
        this.f2625a = operation;
        this.f2626b = jVar;
        this.f2627c = view;
        this.f2628d = aVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(@NotNull Animation animation) {
        kotlin.jvm.internal.i.f(animation, "animation");
        final j jVar = this.f2626b;
        ViewGroup viewGroup = jVar.f2547a;
        final j.a aVar = this.f2628d;
        final View view = this.f2627c;
        viewGroup.post(new Runnable() { // from class: androidx.fragment.app.l
            @Override // java.lang.Runnable
            public final void run() {
                j jVar2 = jVar;
                kotlin.jvm.internal.i.f(jVar2, "this$0");
                j.a aVar2 = aVar;
                kotlin.jvm.internal.i.f(aVar2, "$animationInfo");
                jVar2.f2547a.endViewTransition(view);
                aVar2.a();
            }
        });
        if (FragmentManager.I(2)) {
            Objects.toString(this.f2625a);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(@NotNull Animation animation) {
        kotlin.jvm.internal.i.f(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(@NotNull Animation animation) {
        kotlin.jvm.internal.i.f(animation, "animation");
        if (FragmentManager.I(2)) {
            Objects.toString(this.f2625a);
        }
    }
}
