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
public final class d implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AddonUniProgressBar a;
    public final /* synthetic */ Lambda b;
    public final /* synthetic */ int c;

    public d(AddonUniProgressBar addonUniProgressBar, kv1.a<l> aVar, int i) {
        this.a = addonUniProgressBar;
        this.b = (Lambda) aVar;
        this.c = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772083637")) {
            iSurgeon.surgeon$dispatch("-1772083637", new Object[]{this, animator});
            return;
        }
        i.f(animator, "animation");
        AddonUniProgressBar addonUniProgressBar = this.a;
        addonUniProgressBar.l = false;
        addonUniProgressBar.b.setProgress(this.c);
        p.a(addonUniProgressBar.m).remove(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171476284")) {
            iSurgeon.surgeon$dispatch("-1171476284", new Object[]{this, animator});
            return;
        }
        i.f(animator, "animation");
        AddonUniProgressBar addonUniProgressBar = this.a;
        addonUniProgressBar.l = false;
        this.b.invoke();
        p.a(addonUniProgressBar.m).remove(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541491978")) {
            iSurgeon.surgeon$dispatch("541491978", new Object[]{this, animator});
        } else {
            i.f(animator, "animation");
            this.a.l = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951679203")) {
            iSurgeon.surgeon$dispatch("-1951679203", new Object[]{this, animator});
        } else {
            i.f(animator, "animation");
            this.a.l = true;
        }
    }
}
