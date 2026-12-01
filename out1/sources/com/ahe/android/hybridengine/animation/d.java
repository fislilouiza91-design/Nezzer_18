package com.ahe.android.hybridengine.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f4946a;

    public d(e eVar) {
        this.f4946a = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003535499")) {
            iSurgeon.surgeon$dispatch("-1003535499", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        super.onAnimationEnd(animator);
        e eVar = this.f4946a;
        q0 q0VarD = eVar.d();
        if (q0VarD == null) {
            return;
        }
        q0VarD.a(AHEAnimationStatus.END, eVar);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525625230")) {
            iSurgeon.surgeon$dispatch("525625230", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        super.onAnimationStart(animator);
        e eVar = this.f4946a;
        q0 q0VarD = eVar.d();
        if (q0VarD == null) {
            return;
        }
        q0VarD.a(AHEAnimationStatus.START, eVar);
    }
}
