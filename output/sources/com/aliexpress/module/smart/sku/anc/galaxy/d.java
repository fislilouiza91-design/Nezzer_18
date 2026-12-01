package com.aliexpress.module.smart.sku.anc.galaxy;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lambda f37711a;

    /* JADX WARN: Multi-variable type inference failed */
    public d(kv1.a aVar) {
        this.f37711a = (Lambda) aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-64528348")) {
            iSurgeon.surgeon$dispatch("-64528348", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053739125")) {
            iSurgeon.surgeon$dispatch("-2053739125", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045920029")) {
            iSurgeon.surgeon$dispatch("-2045920029", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597255204")) {
            iSurgeon.surgeon$dispatch("597255204", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }
}
