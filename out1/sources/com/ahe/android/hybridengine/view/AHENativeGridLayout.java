package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeGridLayout extends AHENativeFrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f5426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f5428g;

    public AHENativeGridLayout(@NonNull Context context) {
        super(context);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376700052")) {
            iSurgeon.surgeon$dispatch("376700052", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        if (this.f5427f) {
            canvas.drawLines(this.f5428g, this.f5426e);
        }
    }

    public void setLines(boolean z10, @ColorInt int i10, int i11, @Size(multiple = 4) float[] fArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152577896")) {
            iSurgeon.surgeon$dispatch("152577896", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), fArr});
            return;
        }
        this.f5427f = z10;
        if (z10) {
            if (fArr == null || fArr.length == 0 || i11 == 0) {
                this.f5427f = false;
                return;
            }
            if (this.f5426e == null) {
                this.f5426e = new Paint();
            }
            this.f5426e.setColor(i10);
            this.f5426e.setStrokeWidth(i11);
            this.f5428g = fArr;
        }
    }

    public AHENativeGridLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
    }

    public AHENativeGridLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setWillNotDraw(false);
    }
}
