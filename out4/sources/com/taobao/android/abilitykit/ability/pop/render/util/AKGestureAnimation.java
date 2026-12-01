package com.taobao.android.abilitykit.ability.pop.render.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKGestureAnimation implements IAKGestureAnimation {

    @Nullable
    private Animator mCurrentAnimator;
    private int mInitHeight;
    private int mMaxHeight;

    /* JADX INFO: Access modifiers changed from: private */
    public void resetCurrentAnimator() {
        this.mCurrentAnimator = null;
    }

    private void startAnimator(@NonNull View view, float f, float f2, @NonNull final Runnable runnable) {
        cancelAnimator();
        float translationY = view.getTranslationY();
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", translationY, f2);
        objectAnimatorOfFloat.setDuration(Math.min(300L, Math.max(50L, (long) ((Math.abs(translationY - f2) / Math.min(8000.0f, Math.max(200.0f, f))) * 1000.0f))));
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.AKGestureAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (AKGestureAnimation.this.mCurrentAnimator == objectAnimatorOfFloat) {
                    AKGestureAnimation.this.resetCurrentAnimator();
                }
                runnable.run();
            }
        });
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.mCurrentAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IAKGestureAnimation
    public void cancelAnimator() {
        if (this.mCurrentAnimator != null && isAnimating()) {
            this.mCurrentAnimator.cancel();
        }
        resetCurrentAnimator();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IAKGestureAnimation
    public void close(@NonNull View view, float f, @NonNull Runnable runnable) {
        startAnimator(view, f, this.mInitHeight, runnable);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IAKGestureAnimation
    public void collapse(@NonNull View view, float f, @NonNull Runnable runnable) {
        startAnimator(view, f, BitmapDescriptorFactory.HUE_RED, runnable);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IAKGestureAnimation
    public void expand(@NonNull View view, float f, @NonNull Runnable runnable) {
        startAnimator(view, f, this.mInitHeight - this.mMaxHeight, runnable);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IAKGestureAnimation
    public boolean isAnimating() {
        Animator animator = this.mCurrentAnimator;
        return animator != null && animator.isStarted();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IAKGestureAnimation
    public void updateLimitSize(int i, int i2) {
        this.mInitHeight = i;
        this.mMaxHeight = i2;
    }
}
