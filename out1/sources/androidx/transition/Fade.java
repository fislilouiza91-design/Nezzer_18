package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.WeakHashMap;
import s2.k;
import s2.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Fade extends Visibility {

    public static class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f3479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3480b = false;

        public a(View view) {
            this.f3479a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            m mVar = k.f15730a;
            View view = this.f3479a;
            mVar.c(view, 1.0f);
            if (this.f3480b) {
                view.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            View view = this.f3479a;
            if (ViewCompat.d.h(view) && view.getLayerType() == 0) {
                this.f3480b = true;
                view.setLayerType(2, null);
            }
        }
    }

    public Fade(int i10) {
        this.f3515y = i10;
    }

    @Override // androidx.transition.Visibility
    public final ObjectAnimator P(ViewGroup viewGroup, View view, s2.g gVar, s2.g gVar2) {
        Float f10;
        float fFloatValue = (gVar == null || (f10 = (Float) gVar.f15722a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f10.floatValue();
        return R(view, fFloatValue != 1.0f ? fFloatValue : 0.0f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    public final ObjectAnimator Q(ViewGroup viewGroup, View view, s2.g gVar) {
        Float f10;
        k.f15730a.getClass();
        return R(view, (gVar == null || (f10 = (Float) gVar.f15722a.get("android:fade:transitionAlpha")) == null) ? 1.0f : f10.floatValue(), 0.0f);
    }

    public final ObjectAnimator R(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        k.f15730a.c(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, k.f15731b, f11);
        objectAnimatorOfFloat.addListener(new a(view));
        a(new androidx.transition.a(view));
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.Transition
    public final void g(@NonNull s2.g gVar) {
        Visibility.N(gVar);
        gVar.f15722a.put("android:fade:transitionAlpha", Float.valueOf(k.f15730a.a(gVar.f15723b)));
    }
}
