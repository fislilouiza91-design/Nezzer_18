package com.aliexpress.module.placeorder.biz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class RoundedFrameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f34440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f34441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f34442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34443d;
    final Path path;

    public RoundedFrameLayout(@NonNull Context context) {
        super(context);
        this.path = new Path();
        a(context, null, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933095054")) {
            iSurgeon.surgeon$dispatch("1933095054", new Object[]{this, context, attributeSet, Integer.valueOf(i12)});
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f24994b3, 0, 0);
        this.f34440a = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.f34441b = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f34442c = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f34443d = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        setLayerType(1, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179414468")) {
            iSurgeon.surgeon$dispatch("179414468", new Object[]{this, canvas});
            return;
        }
        int iSave = canvas.save();
        this.path.reset();
        float f12 = this.f34440a;
        float f13 = this.f34441b;
        float f14 = this.f34443d;
        float f15 = this.f34442c;
        this.path.addRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), new float[]{f12, f12, f13, f13, f14, f14, f15, f15}, Path.Direction.CW);
        canvas.clipPath(this.path);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void setBottomLeftCornerRadius(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259677968")) {
            iSurgeon.surgeon$dispatch("1259677968", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f34442c = f12;
            invalidate();
        }
    }

    public void setBottomRightCornerRadius(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-785051753")) {
            iSurgeon.surgeon$dispatch("-785051753", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f34443d = f12;
            invalidate();
        }
    }

    public void setTopLeftCornerRadius(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821720094")) {
            iSurgeon.surgeon$dispatch("-821720094", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f34440a = f12;
            invalidate();
        }
    }

    public void setTopRightCornerRadius(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883882235")) {
            iSurgeon.surgeon$dispatch("-883882235", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f34441b = f12;
            invalidate();
        }
    }

    public RoundedFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.path = new Path();
        a(context, attributeSet, 0);
    }

    public RoundedFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.path = new Path();
        a(context, attributeSet, i12);
    }
}
