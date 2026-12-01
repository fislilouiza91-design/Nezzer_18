package com.alibaba.aliexpress.android.search.util.widget;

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
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RoundFrameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f7523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f7524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7525c;

    public RoundFrameLayout(@NonNull Context context) {
        super(context);
        this.f7523a = new Path();
        this.f7524b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957497744")) {
            iSurgeon.surgeon$dispatch("1957497744", new Object[]{this, canvas});
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f7523a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796455819")) {
            iSurgeon.surgeon$dispatch("-1796455819", new Object[]{this, canvas});
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f7523a);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "922401304")) {
            iSurgeon.surgeon$dispatch("922401304", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        super.onMeasure(i10, i11);
        Path path = this.f7523a;
        path.reset();
        RectF rectF = this.f7524b;
        rectF.set(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        int i12 = this.f7525c;
        path.addRoundRect(rectF, i12, i12, Path.Direction.CW);
    }

    public RoundFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7523a = new Path();
        this.f7524b = new RectF();
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.a3);
        this.f7525c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
