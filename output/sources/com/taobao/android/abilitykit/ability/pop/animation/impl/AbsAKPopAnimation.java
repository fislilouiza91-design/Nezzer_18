package com.taobao.android.abilitykit.ability.pop.animation.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimationCallback;
import h2.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class AbsAKPopAnimation<InAnimation extends Animator, OutAnimation extends Animator> implements IAKPopAnimation {

    @Nullable
    private InAnimation mInAnimator;

    @Nullable
    private OutAnimation mOutAnimator;

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public InAnimation getInAnimator(@NonNull View view) {
        InAnimation inanimation = (InAnimation) createInAnimator(view);
        this.mInAnimator = inanimation;
        inanimation.setDuration(showDurationInMills());
        this.mInAnimator.setInterpolator(provideInInterpolator());
        return this.mInAnimator;
    }

    @NonNull
    private OutAnimation getOutAnimator(@NonNull View view) {
        OutAnimation outanimation = (OutAnimation) createOutAnimator(view);
        this.mOutAnimator = outanimation;
        outanimation.setDuration(dismissDurationInMills());
        this.mOutAnimator.setInterpolator(provideOutInterpolator());
        return this.mOutAnimator;
    }

    @NonNull
    public abstract InAnimation createInAnimator(@NonNull View view);

    @NonNull
    public abstract OutAnimation createOutAnimator(@NonNull View view);

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public void dismiss(@NonNull View view, @Nullable final IAKPopAnimationCallback iAKPopAnimationCallback) {
        OutAnimation outanimation = (OutAnimation) getOutAnimator(view);
        this.mOutAnimator = outanimation;
        outanimation.removeAllListeners();
        this.mOutAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                IAKPopAnimationCallback iAKPopAnimationCallback2 = iAKPopAnimationCallback;
                if (iAKPopAnimationCallback2 != null) {
                    iAKPopAnimationCallback2.onAnimationFinished();
                }
            }
        });
        this.mOutAnimator.start();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public long dismissDurationInMills() {
        return 250L;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public boolean isAnimating() {
        InAnimation inanimation = this.mInAnimator;
        if (inanimation != null && inanimation.isStarted()) {
            return true;
        }
        OutAnimation outanimation = this.mOutAnimator;
        return outanimation != null && outanimation.isStarted();
    }

    public Interpolator provideInInterpolator() {
        return new b();
    }

    public Interpolator provideOutInterpolator() {
        return new b();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public void show(@NonNull final View view, @Nullable View view2, @Nullable final IAKPopAnimationCallback iAKPopAnimationCallback) {
        view.setVisibility(4);
        view.post(new Runnable() { // from class: com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation.1
            @Override // java.lang.Runnable
            public void run() {
                AbsAKPopAnimation absAKPopAnimation = AbsAKPopAnimation.this;
                absAKPopAnimation.mInAnimator = absAKPopAnimation.getInAnimator(view);
                AbsAKPopAnimation.this.mInAnimator.removeAllListeners();
                AbsAKPopAnimation.this.mInAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.taobao.android.abilitykit.ability.pop.animation.impl.AbsAKPopAnimation.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        IAKPopAnimationCallback iAKPopAnimationCallback2 = iAKPopAnimationCallback;
                        if (iAKPopAnimationCallback2 != null) {
                            iAKPopAnimationCallback2.onAnimationFinished();
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        view.setVisibility(0);
                    }
                });
                AbsAKPopAnimation.this.mInAnimator.start();
            }
        });
    }

    @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation
    public long showDurationInMills() {
        return 300L;
    }
}
