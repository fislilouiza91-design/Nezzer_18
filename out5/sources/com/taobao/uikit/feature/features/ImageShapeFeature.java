package com.taobao.uikit.feature.features;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.aliexpress.app.d;
import com.taobao.uikit.feature.callback.CanvasCallback;
import com.taobao.uikit.feature.callback.ImageCallback;
import com.taobao.uikit.feature.callback.LayoutCallback;
import com.taobao.uikit.feature.view.IGetBitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageShapeFeature extends AbsFeature<ImageView> implements LayoutCallback, ImageCallback, CanvasCallback {
    public static final int RoundRectShape = 1;
    public static final int RoundShape = 0;
    private float[] mCornerRadiusArray;
    private RectF mRectF;
    private Shape mShape;
    private Paint mStrokePaint;
    private Path mStrokePath;
    private final Matrix mMatrix = new Matrix();
    private boolean mIsRound = true;
    private boolean mStrokeEnable = false;
    private float mStrokeWidth = 0.0f;

    public static class MyShapeDrawable extends ShapeDrawable {
        public MyShapeDrawable() {
        }

        public MyShapeDrawable(Shape shape) {
            super(shape);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Bitmap getBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof IGetBitmap) {
            return ((IGetBitmap) drawable).getBitmap();
        }
        return null;
    }

    private void initCornerRadius(TypedArray typedArray) {
        float dimension = typedArray.getDimension(2, 0.0f);
        float dimension2 = typedArray.getDimension(7, dimension);
        float dimension3 = typedArray.getDimension(0, dimension);
        float dimension4 = typedArray.getDimension(8, dimension);
        float dimension5 = typedArray.getDimension(1, dimension);
        this.mCornerRadiusArray = new float[]{dimension2, dimension2, dimension4, dimension4, dimension5, dimension5, dimension3, dimension3};
    }

    private void initShape(int i) {
        if (i != 0) {
            if (1 == i) {
                this.mShape = new RoundRectShape(this.mCornerRadiusArray, new RectF(0.0f, 0.0f, 0.0f, 0.0f), null);
                this.mIsRound = false;
                return;
            }
            return;
        }
        this.mShape = new OvalShape();
        T t = this.mHost;
        if (t != 0) {
            ((ImageView) t).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        this.mIsRound = true;
    }

    private void invalidateHost() {
        T t = this.mHost;
        if (t != 0) {
            ((ImageView) t).invalidate();
        }
    }

    private void requestLayoutHost() {
        T t = this.mHost;
        if (t != 0) {
            ((ImageView) t).requestLayout();
        }
    }

    @Override // com.taobao.uikit.feature.callback.CanvasCallback
    public void afterDispatchDraw(Canvas canvas) {
    }

    @Override // com.taobao.uikit.feature.callback.CanvasCallback
    public void afterDraw(Canvas canvas) {
    }

    @Override // com.taobao.uikit.feature.callback.CanvasCallback
    public void afterOnDraw(Canvas canvas) {
        if (this.mStrokeEnable) {
            canvas.drawPath(this.mStrokePath, this.mStrokePaint);
        }
    }

    @Override // com.taobao.uikit.feature.callback.LayoutCallback
    public void afterOnLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            if (this.mIsRound) {
                int i5 = i3 - i;
                int i6 = i4 - i2;
                this.mStrokePath.addCircle(i5 * 0.5f, i6 * 0.5f, (Math.min(i5, i6) - this.mStrokeWidth) * 0.5f, Path.Direction.CCW);
            } else if (this.mCornerRadiusArray != null) {
                float f = this.mStrokeWidth * 0.5f;
                this.mRectF.set(f, f, (i3 - i) - f, (i4 - i2) - f);
                this.mStrokePath.addRoundRect(this.mRectF, this.mCornerRadiusArray, Path.Direction.CCW);
            }
            getHost().setImageDrawable(getHost().getDrawable());
        }
    }

    @Override // com.taobao.uikit.feature.callback.CanvasCallback
    public void beforeDispatchDraw(Canvas canvas) {
    }

    @Override // com.taobao.uikit.feature.callback.CanvasCallback
    public void beforeDraw(Canvas canvas) {
    }

    @Override // com.taobao.uikit.feature.callback.CanvasCallback
    public void beforeOnDraw(Canvas canvas) {
    }

    @Override // com.taobao.uikit.feature.callback.LayoutCallback
    public void beforeOnLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // com.taobao.uikit.feature.features.AbsFeature
    public void constructor(Context context, AttributeSet attributeSet, int i) {
        int color = -7829368;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.K1, i, 0);
            int i2 = typedArrayObtainStyledAttributes.getInt(3, 0);
            initCornerRadius(typedArrayObtainStyledAttributes);
            initShape(i2);
            color = typedArrayObtainStyledAttributes.getColor(4, -7829368);
            this.mStrokeWidth = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.mStrokeEnable = typedArrayObtainStyledAttributes.getBoolean(5, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.mStrokePaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.mStrokePaint.setAntiAlias(true);
        this.mStrokePaint.setColor(color);
        this.mStrokePaint.setStrokeWidth(this.mStrokeWidth);
        this.mStrokePath = new Path();
        this.mRectF = new RectF();
    }

    public void setCornerRadius(float f, float f2, float f3, float f4) {
        this.mCornerRadiusArray = new float[]{f, f, f2, f2, f4, f4, f3, f3};
        if (this.mShape instanceof RoundRectShape) {
            this.mShape = new RoundRectShape(this.mCornerRadiusArray, new RectF(0.0f, 0.0f, 0.0f, 0.0f), null);
            requestLayoutHost();
            invalidateHost();
        }
    }

    public void setShape(int i) {
        initShape(i);
        requestLayoutHost();
        invalidateHost();
    }

    public void setStrokeColor(int i) {
        this.mStrokePaint.setColor(i);
        invalidateHost();
    }

    public void setStrokeEnable(boolean z) {
        this.mStrokeEnable = z;
        requestLayoutHost();
        invalidateHost();
    }

    public void setStrokeWidth(float f) {
        this.mStrokeWidth = f;
        this.mStrokePaint.setStrokeWidth(f);
        requestLayoutHost();
        invalidateHost();
    }

    @Override // com.taobao.uikit.feature.callback.ImageCallback
    public Drawable wrapImageDrawable(Drawable drawable) {
        float f;
        float f2;
        if (getHost().getWidth() > 0 || getHost().getHeight() > 0) {
            Drawable drawable2 = getHost().getDrawable();
            MyShapeDrawable myShapeDrawable = drawable2 instanceof MyShapeDrawable ? (MyShapeDrawable) drawable2 : new MyShapeDrawable(this.mShape);
            int width = getHost().getWidth();
            int height = getHost().getHeight();
            if (myShapeDrawable.getIntrinsicHeight() <= 0 && myShapeDrawable.getIntrinsicWidth() <= 0) {
                if (this.mIsRound) {
                    width = Math.min(width, height);
                    height = width;
                }
                myShapeDrawable.setIntrinsicWidth(width);
                myShapeDrawable.setIntrinsicHeight(height);
            }
            if ((drawable instanceof BitmapDrawable) || (drawable instanceof IGetBitmap)) {
                Bitmap bitmap = getBitmap(drawable);
                if (bitmap != null) {
                    int width2 = bitmap.getWidth();
                    int height2 = bitmap.getHeight();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    float f3 = 0.0f;
                    if (width2 * height > height2 * width) {
                        f = height / height2;
                        f3 = (width - (width2 * f)) * 0.5f;
                        f2 = 0.0f;
                    } else {
                        f = width / width2;
                        f2 = (height - (height2 * f)) * 0.5f;
                    }
                    this.mMatrix.reset();
                    this.mMatrix.setScale(f, f);
                    this.mMatrix.postTranslate(f3 + 0.5f, f2 + 0.5f);
                    bitmapShader.setLocalMatrix(this.mMatrix);
                    myShapeDrawable.getPaint().setShader(bitmapShader);
                } else {
                    myShapeDrawable.getPaint().setShader(null);
                }
            } else if (drawable instanceof ColorDrawable) {
                myShapeDrawable.getPaint().setShader(null);
                myShapeDrawable.getPaint().setColor(((ColorDrawable) drawable).getColor());
            }
            myShapeDrawable.invalidateSelf();
            return myShapeDrawable;
        }
        return drawable;
    }

    @Override // com.taobao.uikit.feature.features.AbsFeature
    public void setHost(ImageView imageView) {
        super.setHost(imageView);
        if (this.mShape instanceof OvalShape) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
    }
}
