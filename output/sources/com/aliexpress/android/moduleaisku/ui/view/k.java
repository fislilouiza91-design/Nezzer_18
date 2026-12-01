package com.aliexpress.android.moduleaisku.ui.view;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k extends Animation {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Camera f23096c = new Camera();

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f12, @Nullable Transformation transformation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754292203")) {
            iSurgeon.surgeon$dispatch("-754292203", new Object[]{this, Float.valueOf(f12), transformation});
            return;
        }
        Matrix matrix = transformation != null ? transformation.getMatrix() : null;
        Camera camera = this.f23096c;
        camera.save();
        camera.rotateY(360 * f12);
        camera.getMatrix(matrix);
        if (matrix != null) {
            matrix.preTranslate(-this.f23094a, -this.f23095b);
        }
        if (matrix != null) {
            matrix.postTranslate(this.f23094a, this.f23095b);
        }
        camera.restore();
    }

    @Override // android.view.animation.Animation
    public final void initialize(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324794767")) {
            iSurgeon.surgeon$dispatch("-1324794767", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.initialize(i12, i13, i14, i15);
        this.f23094a = i12 / 2;
        this.f23095b = i13 / 2;
        setDuration(1000L);
        setInterpolator(new DecelerateInterpolator());
    }
}
