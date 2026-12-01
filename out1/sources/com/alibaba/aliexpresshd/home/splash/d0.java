package com.alibaba.aliexpresshd.home.splash;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d0 implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f8367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Guideline f8368b;

    public d0(a0 a0Var, Guideline guideline) {
        this.f8367a = a0Var;
        this.f8368b = guideline;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634111574")) {
            iSurgeon.surgeon$dispatch("1634111574", new Object[]{this});
            return;
        }
        a0 a0Var = this.f8367a;
        ConstraintLayout constraintLayout = a0Var.f8333g;
        if (constraintLayout != null && (viewTreeObserver = constraintLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        ConstraintLayout constraintLayout2 = a0Var.f8333g;
        int height = constraintLayout2 == null ? 0 : constraintLayout2.getHeight();
        AppCompatImageView appCompatImageView = a0Var.f8332f;
        int bottom = appCompatImageView != null ? appCompatImageView.getBottom() : 0;
        Guideline guideline = this.f8368b;
        kotlin.jvm.internal.i.c(guideline);
        ViewGroup.LayoutParams layoutParams = guideline.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.f1451a = (int) ((((double) height) * 0.12d) + ((double) bottom));
        guideline.setLayoutParams(layoutParams2);
    }
}
