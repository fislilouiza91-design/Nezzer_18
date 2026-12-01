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
    public Drawable f11978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11979b;

    public interface a {
    }

    public FelinMarkProgressBar(Context context) {
        this(context, null);
    }

    private int getIndicatorHeight() {
        Drawable drawable = this.f11978a;
        if (drawable == null) {
            return 0;
        }
        return drawable.copyBounds().height();
    }

    private int getIndicatorWidth() {
        Drawable drawable = this.f11978a;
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
        int i12 = layerDrawable.getBounds().right - layerDrawable.getBounds().left;
        if (drawableFindDrawableByLayerId != null) {
            Rect bounds = drawableFindDrawableByLayerId.getBounds();
            bounds.right = bounds.left + ((int) ((i12 * progress) + 0.5f));
            drawableFindDrawableByLayerId.setBounds(bounds);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            Drawable progressDrawable = getProgressDrawable();
            int i12 = 0;
            if (this.f11978a != null) {
                if (progressDrawable != null && (progressDrawable instanceof LayerDrawable)) {
                    LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
                    for (int i13 = 0; i13 < layerDrawable.getNumberOfLayers(); i13++) {
                        layerDrawable.getDrawable(i13).getBounds().top = getIndicatorHeight();
                        layerDrawable.getDrawable(i13).getBounds().bottom = layerDrawable.getDrawable(i13).getBounds().height() + getIndicatorHeight();
                    }
                } else if (progressDrawable != null) {
                    progressDrawable.getBounds().top = this.f11978a.getIntrinsicHeight();
                    progressDrawable.getBounds().bottom = progressDrawable.getBounds().height() + getIndicatorHeight();
                }
            }
            a();
            super.onDraw(canvas);
            if (this.f11978a != null) {
                canvas.save();
                if (progressDrawable != null && (progressDrawable instanceof LayerDrawable)) {
                    i12 = ((LayerDrawable) progressDrawable).findDrawableByLayerId(2131365547).getBounds().right;
                } else if (progressDrawable != null) {
                    i12 = progressDrawable.getBounds().right;
                }
                canvas.translate(((i12 - (getIndicatorWidth() / 2)) - this.f11979b) + getPaddingLeft(), 0.0f);
                this.f11978a.draw(canvas);
                canvas.restore();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        if (this.f11978a != null) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight() + getIndicatorHeight());
        }
    }

    public void setOffset(int i12) {
        this.f11979b = i12;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i12) {
        super.setProgress(i12);
        invalidate();
    }

    public void setProgressIndicator(Drawable drawable) {
        this.f11978a = drawable;
    }

    public void setTextFormatter(a aVar) {
    }

    public FelinMarkProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FelinMarkProgressBar(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f11979b = 5;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Q0, i12, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f11979b = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
