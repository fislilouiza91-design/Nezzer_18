package com.taobao.android.abilitykit.ability.pop.render.util;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.view.c;
import com.ahe.android.hybridengine.view.f;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class AKRoundCornerLayoutUtil {
    private float bottomLeftRadius;
    private float bottomRightRadius;

    @Nullable
    private Paint imagePaint;

    @NonNull
    private ViewGroup mViewGroup;

    @Nullable
    private Paint roundPaint;
    private float topLeftRadius;
    private float topRightRadius;
    private boolean useClipOutLine = false;

    private AKRoundCornerLayoutUtil() {
    }

    private void drawBottomLeft(Canvas canvas) {
        if (this.bottomLeftRadius <= BitmapDescriptorFactory.HUE_RED || this.roundPaint == null) {
            return;
        }
        int height = this.mViewGroup.getHeight();
        Path path = new Path();
        float f = height;
        path.moveTo(BitmapDescriptorFactory.HUE_RED, f - this.bottomLeftRadius);
        path.lineTo(BitmapDescriptorFactory.HUE_RED, f);
        path.lineTo(this.bottomLeftRadius, f);
        float f2 = this.bottomLeftRadius;
        path.arcTo(new RectF(BitmapDescriptorFactory.HUE_RED, f - (f2 * 2.0f), f2 * 2.0f, f), 90.0f, 90.0f);
        path.close();
        canvas.drawPath(path, this.roundPaint);
    }

    private void drawBottomRight(Canvas canvas) {
        if (this.bottomRightRadius <= BitmapDescriptorFactory.HUE_RED || this.roundPaint == null) {
            return;
        }
        int height = this.mViewGroup.getHeight();
        int width = this.mViewGroup.getWidth();
        Path path = new Path();
        float f = width;
        float f2 = height;
        path.moveTo(f - this.bottomRightRadius, f2);
        path.lineTo(f, f2);
        path.lineTo(f, f2 - this.bottomRightRadius);
        float f3 = this.bottomRightRadius;
        path.arcTo(new RectF(f - (f3 * 2.0f), f2 - (f3 * 2.0f), f, f2), BitmapDescriptorFactory.HUE_RED, 90.0f);
        path.close();
        canvas.drawPath(path, this.roundPaint);
    }

    private void drawTopLeft(Canvas canvas) {
        if (this.topLeftRadius <= BitmapDescriptorFactory.HUE_RED || this.roundPaint == null) {
            return;
        }
        Path path = new Path();
        path.moveTo(BitmapDescriptorFactory.HUE_RED, this.topLeftRadius);
        path.lineTo(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        path.lineTo(this.topLeftRadius, BitmapDescriptorFactory.HUE_RED);
        float f = this.topLeftRadius;
        path.arcTo(new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f * 2.0f, f * 2.0f), -90.0f, -90.0f);
        path.close();
        canvas.drawPath(path, this.roundPaint);
    }

    private void drawTopRight(Canvas canvas) {
        if (this.topRightRadius <= BitmapDescriptorFactory.HUE_RED || this.roundPaint == null) {
            return;
        }
        int width = this.mViewGroup.getWidth();
        Path path = new Path();
        float f = width;
        path.moveTo(f - this.topRightRadius, BitmapDescriptorFactory.HUE_RED);
        path.lineTo(f, BitmapDescriptorFactory.HUE_RED);
        path.lineTo(f, this.topRightRadius);
        float f2 = this.topRightRadius;
        path.arcTo(new RectF(f - (f2 * 2.0f), BitmapDescriptorFactory.HUE_RED, f, f2 * 2.0f), BitmapDescriptorFactory.HUE_RED, -90.0f);
        path.close();
        canvas.drawPath(path, this.roundPaint);
    }

    private boolean isSupportClipOutline() {
        return Build.VERSION.SDK_INT >= 22;
    }

    private void prepare() {
        if (isSupportClipOutline()) {
            float f = this.topLeftRadius;
            float f2 = this.topRightRadius;
            if (f == f2) {
                float f3 = this.bottomLeftRadius;
                if (f == f3 && f3 == this.bottomRightRadius) {
                    final int i = (int) f;
                    this.mViewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.AKRoundCornerLayoutUtil.1
                        @Override // android.view.ViewOutlineProvider
                        @SuppressLint({"NewApi"})
                        public void getOutline(View view, Outline outline) {
                            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i);
                        }
                    });
                    this.mViewGroup.setClipToOutline(true);
                    this.useClipOutLine = true;
                    return;
                }
            }
            if (f == f2 && this.bottomLeftRadius == BitmapDescriptorFactory.HUE_RED && this.bottomRightRadius == BitmapDescriptorFactory.HUE_RED) {
                final int i2 = (int) f;
                this.mViewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.AKRoundCornerLayoutUtil.2
                    @Override // android.view.ViewOutlineProvider
                    @SuppressLint({"NewApi"})
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, -i2, view.getWidth(), view.getHeight(), i2);
                        c.a(outline, i2);
                    }
                });
                this.mViewGroup.setClipToOutline(true);
                this.useClipOutLine = true;
                return;
            }
            float f4 = this.bottomLeftRadius;
            float f5 = this.bottomRightRadius;
            if (f4 == f5 && f == BitmapDescriptorFactory.HUE_RED && f2 == BitmapDescriptorFactory.HUE_RED) {
                final int i3 = (int) f4;
                this.mViewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.AKRoundCornerLayoutUtil.3
                    @Override // android.view.ViewOutlineProvider
                    @SuppressLint({"NewApi"})
                    public void getOutline(View view, Outline outline) {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        int i4 = i3;
                        outline.setRoundRect(0, 0, width, height + i4, i4);
                        c.a(outline, -i3);
                    }
                });
                this.mViewGroup.setClipToOutline(true);
                this.useClipOutLine = true;
                return;
            }
            if (f == f4 && f2 == BitmapDescriptorFactory.HUE_RED && f5 == BitmapDescriptorFactory.HUE_RED) {
                final int i4 = (int) f;
                this.mViewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.AKRoundCornerLayoutUtil.4
                    @Override // android.view.ViewOutlineProvider
                    @SuppressLint({"NewApi"})
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(-i4, 0, view.getWidth(), view.getHeight(), i4);
                        f.a(outline, i4);
                    }
                });
                this.mViewGroup.setClipToOutline(true);
                this.useClipOutLine = true;
                return;
            }
            if (f2 == f5 && f == BitmapDescriptorFactory.HUE_RED && f4 == BitmapDescriptorFactory.HUE_RED) {
                final int i5 = (int) f2;
                this.mViewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.AKRoundCornerLayoutUtil.5
                    @Override // android.view.ViewOutlineProvider
                    @SuppressLint({"NewApi"})
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, view.getWidth() + i5, view.getHeight(), i5);
                        f.a(outline, -i5);
                    }
                });
                this.mViewGroup.setClipToOutline(true);
                this.useClipOutLine = true;
                return;
            }
        }
        if (this.roundPaint == null) {
            Paint paint = new Paint();
            this.roundPaint = paint;
            paint.setColor(-1);
            this.roundPaint.setAntiAlias(true);
            this.roundPaint.setStyle(Paint.Style.FILL);
            this.roundPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        if (this.imagePaint == null) {
            Paint paint2 = new Paint();
            this.imagePaint = paint2;
            paint2.setXfermode(null);
        }
    }

    public void dispatchDraw(@NonNull Canvas canvas, @NonNull Runnable runnable) {
        if (this.useClipOutLine || this.imagePaint == null || this.roundPaint == null) {
            runnable.run();
            return;
        }
        canvas.saveLayer(new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, canvas.getWidth(), canvas.getHeight()), this.imagePaint, 31);
        runnable.run();
        drawTopLeft(canvas);
        drawTopRight(canvas);
        drawBottomLeft(canvas);
        drawBottomRight(canvas);
        canvas.restore();
    }

    public void setRadius(float f) {
        setRadius(f, f, f, f);
    }

    public void setRadius(float f, float f2, float f3, float f4) {
        this.topLeftRadius = f;
        this.topRightRadius = f2;
        this.bottomLeftRadius = f3;
        this.bottomRightRadius = f4;
        prepare();
    }

    public AKRoundCornerLayoutUtil(@NonNull ViewGroup viewGroup) {
        this.mViewGroup = viewGroup;
    }
}
