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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TranslationLoadingView extends LinearLayout implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Context a;
    public ImageView b;
    public ImageView c;
    public TranslateAnimation d;
    public TranslateAnimation e;
    public TranslateAnimation f;
    public TranslateAnimation g;
    public TranslateAnimation h;
    public TranslateAnimation i;
    public TranslateAnimation j;
    public TranslateAnimation k;
    public boolean l;

    public TranslationLoadingView(Context context) {
        super(context);
        this.l = true;
        a(context);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311408387")) {
            iSurgeon.surgeon$dispatch("-311408387", new Object[]{this, context});
            return;
        }
        this.a = context;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1468352443")) {
            iSurgeon2.surgeon$dispatch("-1468352443", new Object[]{this});
        } else {
            View viewInflate = LayoutInflater.from(this.a).inflate(2131559656, this);
            this.c = (ImageView) viewInflate.findViewById(2131366954);
            this.b = (ImageView) viewInflate.findViewById(2131366955);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "502401840")) {
            iSurgeon3.surgeon$dispatch("502401840", new Object[]{this});
        } else {
            TranslateAnimation translateAnimation = new TranslateAnimation(2, BitmapDescriptorFactory.HUE_RED, 2, BitmapDescriptorFactory.HUE_RED, 2, BitmapDescriptorFactory.HUE_RED, 2, 0.3f);
            this.d = translateAnimation;
            translateAnimation.setDuration(400L);
            this.d.setFillAfter(true);
            this.d.setAnimationListener(this);
            TranslateAnimation translateAnimation2 = new TranslateAnimation(2, BitmapDescriptorFactory.HUE_RED, 2, -0.3f, 2, 0.3f, 2, 0.3f);
            this.e = translateAnimation2;
            translateAnimation2.setDuration(400L);
            this.e.setFillAfter(true);
            this.e.setAnimationListener(this);
            TranslateAnimation translateAnimation3 = new TranslateAnimation(2, -0.3f, 2, -0.3f, 2, 0.3f, 2, BitmapDescriptorFactory.HUE_RED);
            this.f = translateAnimation3;
            translateAnimation3.setDuration(400L);
            this.f.setFillAfter(true);
            this.f.setAnimationListener(this);
            TranslateAnimation translateAnimation4 = new TranslateAnimation(2, -0.3f, 2, BitmapDescriptorFactory.HUE_RED, 2, BitmapDescriptorFactory.HUE_RED, 2, BitmapDescriptorFactory.HUE_RED);
            this.g = translateAnimation4;
            translateAnimation4.setDuration(400L);
            this.g.setFillAfter(true);
            this.g.setAnimationListener(this);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1127968227")) {
            iSurgeon4.surgeon$dispatch("-1127968227", new Object[]{this});
            return;
        }
        TranslateAnimation translateAnimation5 = new TranslateAnimation(2, 0.3f, 2, 0.3f, 2, -0.3f, 2, BitmapDescriptorFactory.HUE_RED);
        this.h = translateAnimation5;
        translateAnimation5.setDuration(400L);
        this.h.setFillAfter(true);
        this.h.setAnimationListener(this);
        TranslateAnimation translateAnimation6 = new TranslateAnimation(2, 0.3f, 2, BitmapDescriptorFactory.HUE_RED, 2, BitmapDescriptorFactory.HUE_RED, 2, BitmapDescriptorFactory.HUE_RED);
        this.i = translateAnimation6;
        translateAnimation6.setDuration(400L);
        this.i.setFillAfter(true);
        this.i.setAnimationListener(this);
        TranslateAnimation translateAnimation7 = new TranslateAnimation(2, BitmapDescriptorFactory.HUE_RED, 2, BitmapDescriptorFactory.HUE_RED, 2, BitmapDescriptorFactory.HUE_RED, 2, -0.3f);
        this.j = translateAnimation7;
        translateAnimation7.setDuration(400L);
        this.j.setFillAfter(true);
        this.j.setAnimationListener(this);
        TranslateAnimation translateAnimation8 = new TranslateAnimation(2, BitmapDescriptorFactory.HUE_RED, 2, 0.3f, 2, -0.3f, 2, -0.3f);
        this.k = translateAnimation8;
        translateAnimation8.setDuration(400L);
        this.k.setFillAfter(true);
        this.k.setAnimationListener(this);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-423452099")) {
            iSurgeon.surgeon$dispatch("-423452099", new Object[]{this, animation});
            return;
        }
        if (this.l) {
            if (animation == this.g) {
                this.b.clearAnimation();
                this.b.startAnimation(this.d);
            } else if (animation == this.d) {
                this.b.clearAnimation();
                this.b.startAnimation(this.e);
            } else if (animation == this.e) {
                this.b.clearAnimation();
                this.b.startAnimation(this.f);
            } else if (animation == this.f) {
                this.b.clearAnimation();
                this.b.startAnimation(this.g);
            }
            if (animation == this.k) {
                this.c.clearAnimation();
                this.c.startAnimation(this.h);
                return;
            }
            if (animation == this.h) {
                this.c.clearAnimation();
                this.c.startAnimation(this.i);
            } else if (animation == this.i) {
                this.c.clearAnimation();
                this.c.startAnimation(this.j);
            } else if (animation == this.j) {
                this.c.clearAnimation();
                this.c.startAnimation(this.k);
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
        this.l = true;
        this.b.startAnimation(this.d);
        this.c.startAnimation(this.j);
    }

    public void stopAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656018027")) {
            iSurgeon.surgeon$dispatch("-656018027", new Object[]{this});
            return;
        }
        this.l = false;
        this.b.clearAnimation();
        this.c.clearAnimation();
    }

    public TranslationLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = true;
        a(context);
    }

    public TranslationLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = true;
        a(context);
    }
}
