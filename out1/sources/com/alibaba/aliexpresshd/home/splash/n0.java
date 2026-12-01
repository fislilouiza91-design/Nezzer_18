package com.alibaba.aliexpresshd.home.splash;

import androidx.constraintlayout.motion.widget.MotionLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n0 implements MotionLayout.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f8414a;

    public n0(a0 a0Var) {
        this.f8414a = a0Var;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public final void onTransitionChange(@Nullable MotionLayout motionLayout, int i10, int i11, float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "414796478")) {
            iSurgeon.surgeon$dispatch("414796478", new Object[]{this, motionLayout, Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(f10)});
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public final void onTransitionCompleted(@Nullable MotionLayout motionLayout, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891647744")) {
            iSurgeon.surgeon$dispatch("-1891647744", new Object[]{this, motionLayout, Integer.valueOf(i10)});
            return;
        }
        a0 a0Var = this.f8414a;
        a0.B(a0Var);
        a0Var.f8327a.a(true);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public final void onTransitionStarted(@Nullable MotionLayout motionLayout, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1004488819")) {
            iSurgeon.surgeon$dispatch("-1004488819", new Object[]{this, motionLayout, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public final void onTransitionTrigger(@Nullable MotionLayout motionLayout, int i10, boolean z10, float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1688834855")) {
            iSurgeon.surgeon$dispatch("-1688834855", new Object[]{this, motionLayout, Integer.valueOf(i10), Boolean.valueOf(z10), Float.valueOf(f10)});
        }
    }
}
