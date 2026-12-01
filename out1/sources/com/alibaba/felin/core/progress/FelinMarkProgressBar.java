package com.alibaba.felin.core.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinMarkProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f9869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9870b;

    public interface a {
    }

    public FelinMarkProgressBar(Context context) {
        this(context, null);
    }

    private int getIndicatorHeight() {
        Drawable drawable = this.f9869a;
        if (drawable == null) {
            return 0;
        }
        return drawable.copyBounds().height();
    }

    private int getIndicatorWidth() {
        Drawable drawable = this.f9869a;
        if (drawable == null) {
            return 0;
        }
        return drawable.copyBounds().width();
    }

    public final void a() {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable == null || !(progressDrawable instanceof LayerDrawable)) {
            return;
        }
        LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
        float progress = getMax() > 0 ? getProgress() / getMax() : 0.0f;
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(2131365547);
        int i10 = layerDrawable.getBounds().right - layerDrawable.getBounds().left;
        if (drawableFindDrawableByLayerId != null) {
            Rect bounds = drawableFindDrawableByLayerId.getBounds();
            bounds.right = bounds.left + ((int) ((i10 * progress) + 0.5f));
            drawableFindDrawableByLayerId.setBounds(bounds);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            Drawable progressDrawable = getProgressDrawable();
            int i10 = 0;
            if (this.f9869a != null) {
                if (progressDrawable != null && (progressDrawable instanceof LayerDrawable)) {
                    LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
                    for (int i11 = 0; i11 < layerDrawable.getNumberOfLayers(); i11++) {
                        layerDrawable.getDrawable(i11).getBounds().top = getIndicatorHeight();
                        layerDrawable.getDrawable(i11).getBounds().bottom = layerDrawable.getDrawable(i11).getBounds().height() + getIndicatorHeight();
                    }
                } else if (progressDrawable != null) {
                    progressDrawable.getBounds().top = this.f9869a.getIntrinsicHeight();
                    progressDrawable.getBounds().bottom = progressDrawable.getBounds().height() + getIndicatorHeight();
                }
            }
            a();
            super.onDraw(canvas);
            if (this.f9869a != null) {
                canvas.save();
                if (progressDrawable != null && (progressDrawable instanceof LayerDrawable)) {
                    i10 = ((LayerDrawable) progressDrawable).findDrawableByLayerId(2131365547).getBounds().right;
                } else if (progressDrawable != null) {
                    i10 = progressDrawable.getBounds().right;
                }
                canvas.translate(((i10 - (getIndicatorWidth() / 2)) - this.f9870b) + getPaddingLeft(), 0.0f);
                this.f9869a.draw(canvas);
                canvas.restore();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f9869a != null) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight() + getIndicatorHeight());
        }
    }

    public void setOffset(int i10) {
        this.f9870b = i10;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        super.setProgress(i10);
        invalidate();
    }

    public void setProgressIndicator(Drawable drawable) {
        this.f9869a = drawable;
    }

    public void setTextFormatter(a aVar) {
    }

    public FelinMarkProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FelinMarkProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9870b = 5;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Q0, i10, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f9870b = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
