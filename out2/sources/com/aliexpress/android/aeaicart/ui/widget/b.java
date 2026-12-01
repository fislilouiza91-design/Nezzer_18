package com.aliexpress.android.aeaicart.ui.widget;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AddonNodeProgressBar a;
    public final /* synthetic */ Lambda b;
    public final /* synthetic */ int c;

    public b(AddonNodeProgressBar addonNodeProgressBar, kv1.a<l> aVar, int i) {
        this.a = addonNodeProgressBar;
        this.b = (Lambda) aVar;
        this.c = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619685759")) {
            iSurgeon.surgeon$dispatch("-619685759", new Object[]{this, animator});
            return;
        }
        i.f(animator, "animation");
        AddonNodeProgressBar addonNodeProgressBar = this.a;
        addonNodeProgressBar.q = false;
        addonNodeProgressBar.m.setProgress(this.c);
        p.a(addonNodeProgressBar.r).remove(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158060622")) {
            iSurgeon.surgeon$dispatch("1158060622", new Object[]{this, animator});
            return;
        }
        i.f(animator, "animation");
        AddonNodeProgressBar addonNodeProgressBar = this.a;
        addonNodeProgressBar.q = false;
        this.b.invoke();
        p.a(addonNodeProgressBar.r).remove(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1693889856")) {
            iSurgeon.surgeon$dispatch("1693889856", new Object[]{this, animator});
        } else {
            i.f(animator, "animation");
            this.a.q = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-944673753")) {
            iSurgeon.surgeon$dispatch("-944673753", new Object[]{this, animator});
        } else {
            i.f(animator, "animation");
            this.a.q = true;
        }
    }
}
