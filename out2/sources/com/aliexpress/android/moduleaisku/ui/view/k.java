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
    public int a;
    public int b;

    @NotNull
    public final Camera c = new Camera();

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, @Nullable Transformation transformation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754292203")) {
            iSurgeon.surgeon$dispatch("-754292203", new Object[]{this, Float.valueOf(f), transformation});
            return;
        }
        Matrix matrix = transformation != null ? transformation.getMatrix() : null;
        Camera camera = this.c;
        camera.save();
        camera.rotateY(360 * f);
        camera.getMatrix(matrix);
        if (matrix != null) {
            matrix.preTranslate(-this.a, -this.b);
        }
        if (matrix != null) {
            matrix.postTranslate(this.a, this.b);
        }
        camera.restore();
    }

    @Override // android.view.animation.Animation
    public final void initialize(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324794767")) {
            iSurgeon.surgeon$dispatch("-1324794767", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        super.initialize(i, i2, i3, i4);
        this.a = i / 2;
        this.b = i2 / 2;
        setDuration(1000L);
        setInterpolator(new DecelerateInterpolator());
    }
}
