package com.lazada.msg.ui.component.translationpanel.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TranslationLoadingView extends LinearLayout implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f48018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f48019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f48020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TranslateAnimation f48021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TranslateAnimation f48022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TranslateAnimation f48023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TranslateAnimation f48024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TranslateAnimation f48025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TranslateAnimation f48026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TranslateAnimation f48027j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TranslateAnimation f48028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f48029l;

    public TranslationLoadingView(Context context) {
        super(context);
        this.f48029l = true;
        a(context);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311408387")) {
            iSurgeon.surgeon$dispatch("-311408387", new Object[]{this, context});
            return;
        }
        this.f48018a = context;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1468352443")) {
            iSurgeon2.surgeon$dispatch("-1468352443", new Object[]{this});
        } else {
            View viewInflate = LayoutInflater.from(this.f48018a).inflate(2131559656, this);
            this.f48020c = (ImageView) viewInflate.findViewById(2131366954);
            this.f48019b = (ImageView) viewInflate.findViewById(2131366955);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "502401840")) {
            iSurgeon3.surgeon$dispatch("502401840", new Object[]{this});
        } else {
            TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 0.0f, 2, 0.3f);
            this.f48021d = translateAnimation;
            translateAnimation.setDuration(400L);
            this.f48021d.setFillAfter(true);
            this.f48021d.setAnimationListener(this);
            TranslateAnimation translateAnimation2 = new TranslateAnimation(2, 0.0f, 2, -0.3f, 2, 0.3f, 2, 0.3f);
            this.f48022e = translateAnimation2;
            translateAnimation2.setDuration(400L);
            this.f48022e.setFillAfter(true);
            this.f48022e.setAnimationListener(this);
            TranslateAnimation translateAnimation3 = new TranslateAnimation(2, -0.3f, 2, -0.3f, 2, 0.3f, 2, 0.0f);
            this.f48023f = translateAnimation3;
            translateAnimation3.setDuration(400L);
            this.f48023f.setFillAfter(true);
            this.f48023f.setAnimationListener(this);
            TranslateAnimation translateAnimation4 = new TranslateAnimation(2, -0.3f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
            this.f48024g = translateAnimation4;
            translateAnimation4.setDuration(400L);
            this.f48024g.setFillAfter(true);
            this.f48024g.setAnimationListener(this);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1127968227")) {
            iSurgeon4.surgeon$dispatch("-1127968227", new Object[]{this});
            return;
        }
        TranslateAnimation translateAnimation5 = new TranslateAnimation(2, 0.3f, 2, 0.3f, 2, -0.3f, 2, 0.0f);
        this.f48025h = translateAnimation5;
        translateAnimation5.setDuration(400L);
        this.f48025h.setFillAfter(true);
        this.f48025h.setAnimationListener(this);
        TranslateAnimation translateAnimation6 = new TranslateAnimation(2, 0.3f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        this.f48026i = translateAnimation6;
        translateAnimation6.setDuration(400L);
        this.f48026i.setFillAfter(true);
        this.f48026i.setAnimationListener(this);
        TranslateAnimation translateAnimation7 = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 0.0f, 2, -0.3f);
        this.f48027j = translateAnimation7;
        translateAnimation7.setDuration(400L);
        this.f48027j.setFillAfter(true);
        this.f48027j.setAnimationListener(this);
        TranslateAnimation translateAnimation8 = new TranslateAnimation(2, 0.0f, 2, 0.3f, 2, -0.3f, 2, -0.3f);
        this.f48028k = translateAnimation8;
        translateAnimation8.setDuration(400L);
        this.f48028k.setFillAfter(true);
        this.f48028k.setAnimationListener(this);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-423452099")) {
            iSurgeon.surgeon$dispatch("-423452099", new Object[]{this, animation});
            return;
        }
        if (this.f48029l) {
            if (animation == this.f48024g) {
                this.f48019b.clearAnimation();
                this.f48019b.startAnimation(this.f48021d);
            } else if (animation == this.f48021d) {
                this.f48019b.clearAnimation();
                this.f48019b.startAnimation(this.f48022e);
            } else if (animation == this.f48022e) {
                this.f48019b.clearAnimation();
                this.f48019b.startAnimation(this.f48023f);
            } else if (animation == this.f48023f) {
                this.f48019b.clearAnimation();
                this.f48019b.startAnimation(this.f48024g);
            }
            if (animation == this.f48028k) {
                this.f48020c.clearAnimation();
                this.f48020c.startAnimation(this.f48025h);
                return;
            }
            if (animation == this.f48025h) {
                this.f48020c.clearAnimation();
                this.f48020c.startAnimation(this.f48026i);
            } else if (animation == this.f48026i) {
                this.f48020c.clearAnimation();
                this.f48020c.startAnimation(this.f48027j);
            } else if (animation == this.f48027j) {
                this.f48020c.clearAnimation();
                this.f48020c.startAnimation(this.f48028k);
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255139305")) {
            iSurgeon.surgeon$dispatch("-1255139305", new Object[]{this, animation});
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420373930")) {
            iSurgeon.surgeon$dispatch("-420373930", new Object[]{this, animation});
        }
    }

    public void startAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669340623")) {
            iSurgeon.surgeon$dispatch("-669340623", new Object[]{this});
            return;
        }
        this.f48029l = true;
        this.f48019b.startAnimation(this.f48021d);
        this.f48020c.startAnimation(this.f48027j);
    }

    public void stopAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656018027")) {
            iSurgeon.surgeon$dispatch("-656018027", new Object[]{this});
            return;
        }
        this.f48029l = false;
        this.f48019b.clearAnimation();
        this.f48020c.clearAnimation();
    }

    public TranslationLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f48029l = true;
        a(context);
    }

    public TranslationLoadingView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f48029l = true;
        a(context);
    }
}
