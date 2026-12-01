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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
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

    private void calcRect(Rect rect) {
        int i12;
        int i13;
        Drawable drawable = this.mShadowDrawable;
        int i14 = 0;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth() / this.mShadowDrawable.getIntrinsicHeight();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i15 = (int) (measuredHeight * intrinsicWidth);
        if (i15 <= measuredWidth) {
            int i16 = (measuredWidth - i15) / 2;
            i14 = i16;
            measuredWidth = i16 + i15;
            i13 = measuredHeight;
            i12 = 0;
        } else {
            int i17 = (int) (measuredWidth / intrinsicWidth);
            i12 = (measuredHeight - i17) / 2;
            i13 = i17 + i12;
        }
        this.mShadowOffsetPixel = ((measuredWidth - i14) * this.mShadowOffset) / this.mShadowDrawable.getIntrinsicWidth();
        rect.set(i14, i12, measuredWidth, i13);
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

    private void invalidateHost() {
        invalidate();
    }

    private void update() {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth > measuredHeight ? measuredHeight / 2.0f : measuredWidth / 2.0f;
        float f13 = this.mShadowOffsetPixel;
        float f14 = this.mRadius;
        if (f14 > 0.0f && f14 < f12) {
            f13 += f12 - f14;
            f12 = f14;
        }
        float f15 = f13;
        calcRect(this.mRectOut);
        this.mRectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        this.mPath.reset();
        this.mPathExtraA.reset();
        this.mPathExtraB.reset();
        this.mPathExtraC.reset();
        this.mPathExtraD.reset();
        this.mPath.addCircle(measuredWidth / 2.0f, measuredHeight / 2.0f, f12 - this.mShadowOffsetPixel, Path.Direction.CCW);
        this.mPath.setFillType(Path.FillType.INVERSE_WINDING);
        if (measuredHeight > measuredWidth) {
            Path path = this.mPathExtraA;
            float f16 = ((measuredHeight - measuredWidth) / 2.0f) + f15;
            Path.Direction direction = Path.Direction.CW;
            path.addRect(0.0f, 0.0f, measuredWidth, f16, direction);
            float f17 = ((measuredHeight + measuredWidth) / 2.0f) - f15;
            this.mPathExtraB.addRect(0.0f, f17, measuredWidth, measuredHeight, direction);
            this.mPathExtraC.addRect(0.0f, f16, f15, f17, direction);
            this.mPathExtraD.addRect(measuredWidth - f15, f16, measuredWidth, f17, direction);
            return;
        }
        Path path2 = this.mPathExtraA;
        float f18 = ((measuredWidth - measuredHeight) / 2.0f) + f15;
        Path.Direction direction2 = Path.Direction.CW;
        path2.addRect(0.0f, 0.0f, f18, measuredHeight, direction2);
        float f19 = ((measuredHeight + measuredWidth) / 2.0f) - f15;
        this.mPathExtraB.addRect(f19, 0.0f, measuredWidth, measuredHeight, direction2);
        this.mPathExtraC.addRect(f18, 0.0f, f19, f15, direction2);
        this.mPathExtraD.addRect(f18, measuredHeight - f15, f19, measuredHeight, direction2);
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

    public void afterOnLayout(boolean z12, int i12, int i13, int i14, int i15) {
        update();
    }

    public void beforeDraw(Canvas canvas) {
        if (this.mFastEnable) {
            return;
        }
        canvas.saveLayerAlpha(this.mRectF, CommonSearchBar.STROKE_ALPHA_OPAQUE, 31);
    }

    public void beforeOnLayout(boolean z12, int i12, int i13, int i14, int i15) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        beforeDraw(canvas);
        super.draw(canvas);
        afterDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        beforeOnLayout(z12, i12, i13, i14, i15);
        super.onLayout(z12, i12, i13, i14, i15);
        afterOnLayout(z12, i12, i13, i14, i15);
    }

    public void setImageUrl(String str) {
        ((IImageProxy) RVProxy.get(IImageProxy.class)).setImageUrl(this, str, (IImageProxy.ImageStrategy) null);
    }

    public void setRadius(float f12) {
        if (f12 != this.mRadius) {
            this.mRadius = f12;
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

    public TUrlImageView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mFastEnable = false;
        this.mRadius = 0.0f;
        init();
    }
}
