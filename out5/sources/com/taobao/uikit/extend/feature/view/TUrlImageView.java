package com.taobao.uikit.extend.feature.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.alibaba.ariver.kernel.common.RVProxy;
import com.alibaba.triver.kit.api.proxy.IImageProxy;
import com.taobao.uikit.feature.features.AbsFeature;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TUrlImageView extends AppCompatImageView {
    private boolean mFastEnable;
    private Paint mPaint;
    private Path mPath;
    private Path mPathExtraA;
    private Path mPathExtraB;
    private Path mPathExtraC;
    private Path mPathExtraD;
    private float mRadius;
    private RectF mRectF;
    private Rect mRectOld;
    private Rect mRectOut;
    private Drawable mShadowDrawable;
    private int mShadowOffset;
    private int mShadowOffsetPixel;

    public TUrlImageView(Context context) {
        super(context);
        this.mFastEnable = false;
        this.mRadius = 0.0f;
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void calcRect(Rect rect) {
        int i;
        int i2;
        Drawable drawable = this.mShadowDrawable;
        int i3 = 0;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth() / this.mShadowDrawable.getIntrinsicHeight();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i4 = (int) (measuredHeight * intrinsicWidth);
        if (i4 <= measuredWidth) {
            int i5 = (measuredWidth - i4) / 2;
            i3 = i5;
            measuredWidth = i5 + i4;
            i2 = measuredHeight;
            i = 0;
        } else {
            int i6 = (int) (measuredWidth / intrinsicWidth);
            i = (measuredHeight - i6) / 2;
            i2 = i6 + i;
        }
        this.mShadowOffsetPixel = ((measuredWidth - i3) * this.mShadowOffset) / this.mShadowDrawable.getIntrinsicWidth();
        rect.set(i3, i, measuredWidth, i2);
    }

    private void drawShadow(Canvas canvas, Rect rect) {
        Drawable drawable = this.mShadowDrawable;
        if (drawable != null) {
            this.mRectOld.set(drawable.getBounds());
            this.mShadowDrawable.setBounds(rect);
            this.mShadowDrawable.draw(canvas);
            this.mShadowDrawable.setBounds(this.mRectOld);
        }
    }

    private void init() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(-1);
        if (!this.mFastEnable) {
            this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        this.mRectF = new RectF();
        this.mRectOut = new Rect();
        this.mPath = new Path();
        this.mRectOld = new Rect();
        this.mPathExtraA = new Path();
        this.mPathExtraB = new Path();
        this.mPathExtraC = new Path();
        this.mPathExtraD = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void invalidateHost() {
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void update() {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f = measuredWidth > measuredHeight ? measuredHeight / 2.0f : measuredWidth / 2.0f;
        float f2 = this.mShadowOffsetPixel;
        float f3 = this.mRadius;
        if (f3 > 0.0f && f3 < f) {
            f2 += f - f3;
            f = f3;
        }
        float f4 = f2;
        calcRect(this.mRectOut);
        this.mRectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        this.mPath.reset();
        this.mPathExtraA.reset();
        this.mPathExtraB.reset();
        this.mPathExtraC.reset();
        this.mPathExtraD.reset();
        this.mPath.addCircle(measuredWidth / 2.0f, measuredHeight / 2.0f, f - this.mShadowOffsetPixel, Path.Direction.CCW);
        this.mPath.setFillType(Path.FillType.INVERSE_WINDING);
        if (measuredHeight > measuredWidth) {
            Path path = this.mPathExtraA;
            float f5 = ((measuredHeight - measuredWidth) / 2.0f) + f4;
            Path.Direction direction = Path.Direction.CW;
            path.addRect(0.0f, 0.0f, measuredWidth, f5, direction);
            float f6 = ((measuredHeight + measuredWidth) / 2.0f) - f4;
            this.mPathExtraB.addRect(0.0f, f6, measuredWidth, measuredHeight, direction);
            this.mPathExtraC.addRect(0.0f, f5, f4, f6, direction);
            this.mPathExtraD.addRect(measuredWidth - f4, f5, measuredWidth, f6, direction);
            return;
        }
        Path path2 = this.mPathExtraA;
        float f7 = ((measuredWidth - measuredHeight) / 2.0f) + f4;
        Path.Direction direction2 = Path.Direction.CW;
        path2.addRect(0.0f, 0.0f, f7, measuredHeight, direction2);
        float f8 = ((measuredHeight + measuredWidth) / 2.0f) - f4;
        this.mPathExtraB.addRect(f8, 0.0f, measuredWidth, measuredHeight, direction2);
        this.mPathExtraC.addRect(f7, 0.0f, f8, f4, direction2);
        this.mPathExtraD.addRect(f7, measuredHeight - f4, f8, measuredHeight, direction2);
    }

    public boolean addFeature(AbsFeature<? super ImageView> absFeature) {
        return true;
    }

    public void afterDraw(Canvas canvas) {
        canvas.drawPath(this.mPath, this.mPaint);
        canvas.drawPath(this.mPathExtraA, this.mPaint);
        canvas.drawPath(this.mPathExtraB, this.mPaint);
        canvas.drawPath(this.mPathExtraC, this.mPaint);
        canvas.drawPath(this.mPathExtraD, this.mPaint);
        drawShadow(canvas, this.mRectOut);
        if (this.mFastEnable) {
            return;
        }
        canvas.restore();
    }

    public void afterOnLayout(boolean z, int i, int i2, int i3, int i4) {
        update();
    }

    public void beforeDraw(Canvas canvas) {
        if (this.mFastEnable) {
            return;
        }
        canvas.saveLayerAlpha(this.mRectF, 255, 31);
    }

    public void beforeOnLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void draw(Canvas canvas) {
        beforeDraw(canvas);
        super/*android.widget.ImageView*/.draw(canvas);
        afterDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        beforeOnLayout(z, i, i2, i3, i4);
        super/*android.widget.ImageView*/.onLayout(z, i, i2, i3, i4);
        afterOnLayout(z, i, i2, i3, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageUrl(String str) {
        ((IImageProxy) RVProxy.get(IImageProxy.class)).setImageUrl(this, str, (IImageProxy.ImageStrategy) null);
    }

    public void setRadius(float f) {
        if (f != this.mRadius) {
            this.mRadius = f;
            update();
            invalidateHost();
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.mShadowDrawable = drawable;
        invalidateHost();
    }

    public TUrlImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFastEnable = false;
        this.mRadius = 0.0f;
        init();
    }

    public TUrlImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mFastEnable = false;
        this.mRadius = 0.0f;
        init();
    }
}
