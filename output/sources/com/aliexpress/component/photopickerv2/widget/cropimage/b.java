package com.aliexpress.component.photopickerv2.widget.cropimage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropImageView f26890a;

    public b(CropImageView cropImageView) {
        this.f26890a = cropImageView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830538142")) {
            iSurgeon.surgeon$dispatch("-830538142", new Object[]{this, animator});
            return;
        }
        super.onAnimationEnd(animator);
        CropImageView cropImageView = this.f26890a;
        cropImageView.initBase();
        cropImageView.invalidate();
    }
}
