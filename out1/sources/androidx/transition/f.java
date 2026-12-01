package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    public static class a extends AnimatorListenerAdapter implements Transition.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f3545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f3546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f3549e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3550f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3551g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f3552h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f3553i;

        public a(View view, View view2, int i10, int i11, float f10, float f11) {
            this.f3546b = view;
            this.f3545a = view2;
            this.f3547c = i10 - Math.round(view.getTranslationX());
            this.f3548d = i11 - Math.round(view.getTranslationY());
            this.f3552h = f10;
            this.f3553i = f11;
            int[] iArr = (int[]) view2.getTag(2131366939);
            this.f3549e = iArr;
            if (iArr != null) {
                view2.setTag(2131366939, null);
            }
        }

        @Override // androidx.transition.Transition.d
        public final void a(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.d
        public final void b(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.d
        public final void c(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.d
        public final void d(@NonNull Transition transition) {
            View view = this.f3546b;
            view.setTranslationX(this.f3552h);
            view.setTranslationY(this.f3553i);
            transition.z(this);
        }

        @Override // androidx.transition.Transition.d
        public final void e(@NonNull Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            if (this.f3549e == null) {
                this.f3549e = new int[2];
            }
            int[] iArr = this.f3549e;
            float f10 = this.f3547c;
            View view = this.f3546b;
            iArr[0] = Math.round(view.getTranslationX() + f10);
            this.f3549e[1] = Math.round(view.getTranslationY() + this.f3548d);
            this.f3545a.setTag(2131366939, this.f3549e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            View view = this.f3546b;
            this.f3550f = view.getTranslationX();
            this.f3551g = view.getTranslationY();
            view.setTranslationX(this.f3552h);
            view.setTranslationY(this.f3553i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            float f10 = this.f3550f;
            View view = this.f3546b;
            view.setTranslationX(f10);
            view.setTranslationY(this.f3551g);
        }
    }

    @Nullable
    public static ObjectAnimator a(@NonNull View view, @NonNull s2.g gVar, int i10, int i11, float f10, float f11, float f12, float f13, @Nullable TimeInterpolator timeInterpolator, @NonNull Slide slide) {
        float f14;
        float f15;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) gVar.f15723b.getTag(2131366939);
        if (iArr != null) {
            f14 = (iArr[0] - i10) + translationX;
            f15 = (iArr[1] - i11) + translationY;
        } else {
            f14 = f10;
            f15 = f11;
        }
        int iRound = Math.round(f14 - translationX) + i10;
        int iRound2 = Math.round(f15 - translationY) + i11;
        view.setTranslationX(f14);
        view.setTranslationY(f15);
        if (f14 == f12 && f15 == f13) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f14, f12), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f15, f13));
        a aVar = new a(view, gVar.f15723b, iRound, iRound2, translationX, translationY);
        slide.a(aVar);
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(aVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
