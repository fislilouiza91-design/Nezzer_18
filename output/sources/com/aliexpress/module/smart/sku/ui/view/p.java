package com.aliexpress.module.smart.sku.ui.view;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p extends Animation {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Camera f38506c = new Camera();

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f12, @Nullable Transformation transformation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226868698")) {
            iSurgeon.surgeon$dispatch("1226868698", new Object[]{this, Float.valueOf(f12), transformation});
            return;
        }
        Matrix matrix = transformation != null ? transformation.getMatrix() : null;
        Camera camera = this.f38506c;
        camera.save();
        camera.rotateY(360 * f12);
        camera.getMatrix(matrix);
        if (matrix != null) {
            matrix.preTranslate(-this.f38504a, -this.f38505b);
        }
        if (matrix != null) {
            matrix.postTranslate(this.f38504a, this.f38505b);
        }
        camera.restore();
    }

    @Override // android.view.animation.Animation
    public final void initialize(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711216780")) {
            iSurgeon.surgeon$dispatch("711216780", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.initialize(i12, i13, i14, i15);
        this.f38504a = i12 / 2;
        this.f38505b = i13 / 2;
        setDuration(1000L);
        setInterpolator(new DecelerateInterpolator());
    }
}
