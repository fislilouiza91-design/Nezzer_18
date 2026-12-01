package com.alibaba.felin.optional.gestrueimageview;

import android.R;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.etao.feimagesearch.model.ModelConstant;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GestureImageView extends RemoteImageView {
    public static final String GLOBAL_NS = "http://schemas.android.com/apk/res/android";
    public static final String LOCAL_NS = "http://schemas.polites.com/android";
    public final Semaphore C;
    public boolean C0;
    public com.alibaba.felin.optional.gestrueimageview.b D;
    public Drawable E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public float J;
    public final float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public boolean R0;
    public Float S;
    public int S0;
    public Float T;
    public int T0;
    public int U0;
    public int V;
    public ColorFilter V0;
    public int W;
    public int W0;
    public int X0;
    public f Y0;
    public View.OnTouchListener Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public View.OnClickListener f12800a1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f12801c0;
    c myZoomedLister;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            GestureImageView gestureImageView = GestureImageView.this;
            if (gestureImageView.Z0 != null) {
                gestureImageView.Z0.onTouch(view, motionEvent);
            }
            gestureImageView.Y0.onTouch(view, motionEvent);
            return true;
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12803a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f12803a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12803a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12803a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface c {
    }

    public GestureImageView(Context context, AttributeSet attributeSet, int i12) {
        this(context, attributeSet);
        this.defaultDrawableId = R.drawable.ic_menu_gallery;
    }

    public void animationStart(com.alibaba.felin.optional.gestrueimageview.a aVar) {
        com.alibaba.felin.optional.gestrueimageview.b bVar = this.D;
        if (bVar != null) {
            if (bVar.f12807d) {
                bVar.f12807d = false;
            }
            bVar.f12805b = aVar;
            synchronized (bVar) {
                bVar.f12808e = System.currentTimeMillis();
                bVar.f12807d = true;
                bVar.notifyAll();
            }
        }
    }

    public void animationStop() {
        com.alibaba.felin.optional.gestrueimageview.b bVar = this.D;
        if (bVar != null) {
            bVar.f12807d = false;
        }
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    public RequestParams buildRequestParams(String str) {
        return super.buildRequestParams(str).l();
    }

    public void computeCropScale(int i12, int i13, int i14, int i15) {
        this.N = i14 / i12;
        this.O = i15 / i13;
    }

    public void computeStartingScale(int i12, int i13, int i14, int i15) {
        int i16 = b.f12803a[getScaleType().ordinal()];
        if (i16 == 1) {
            this.J = 1.0f;
        } else if (i16 == 2) {
            this.J = Math.max(i15 / i13, i14 / i12);
        } else {
            if (i16 != 3) {
                return;
            }
            this.J = Math.min(this.N, this.O);
        }
    }

    public float getCenterX() {
        return this.Q;
    }

    public float getCenterY() {
        return this.R;
    }

    public Drawable getDefaultImageDrawable() {
        Drawable drawable = this.mDefaultDrawable;
        return drawable == null ? getContext().getDrawable(RemoteImageView.DEFAULT_DRAWABLE_RES_ID) : drawable;
    }

    public int getDeviceOrientation() {
        return this.W0;
    }

    @Override // android.widget.ImageView
    public Drawable getDrawable() {
        return this.E;
    }

    public e getGestureImageViewListener() {
        return null;
    }

    public int getImageHeight() {
        Drawable drawable = this.E;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
        return super.getImageMatrix();
    }

    public int getImageWidth() {
        Drawable drawable = this.E;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 0;
    }

    public float getImageX() {
        return this.F;
    }

    public float getImageY() {
        return this.G;
    }

    public float getScale() {
        return this.I;
    }

    public int getScaledHeight() {
        return Math.round(getScale() * getImageHeight());
    }

    public int getScaledWidth() {
        return Math.round(getScale() * getImageWidth());
    }

    public void initImage() {
        Drawable drawable = this.E;
        if (drawable != null) {
            drawable.setAlpha(this.U0);
            this.E.setFilterBitmap(true);
            ColorFilter colorFilter = this.V0;
            if (colorFilter != null) {
                this.E.setColorFilter(colorFilter);
            }
            this.H = false;
            this.J = -1.0f;
        }
        if (this.H) {
            return;
        }
        requestLayout();
        reset();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
        super.invalidateDrawable(drawable);
    }

    public boolean isInitState() {
        return this.I == Math.min(this.N, this.O);
    }

    public boolean isLandscape() {
        return getImageWidth() >= getImageHeight();
    }

    public boolean isMultiTouch() {
        f fVar = this.Y0;
        if (fVar != null) {
            return fVar.D;
        }
        return false;
    }

    public boolean isOrientationAligned() {
        int i12 = this.W0;
        if (i12 == 2) {
            return isLandscape();
        }
        if (i12 == 1) {
            return isPortrait();
        }
        return true;
    }

    public boolean isPortrait() {
        return getImageWidth() <= getImageHeight();
    }

    public boolean isRecycle() {
        return this.C0;
    }

    public boolean isRecycled() {
        Bitmap bitmap;
        Drawable drawable = this.E;
        if (drawable == null || !(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null) {
            return false;
        }
        return bitmap.isRecycled();
    }

    public boolean isStrict() {
        return this.R0;
    }

    public boolean isZoomed() {
        f fVar = this.Y0;
        if (fVar != null) {
            return fVar.f12824k;
        }
        return false;
    }

    public void load(String str, String str2) {
        te.g.n().q(this, buildRequestParams(str2).F0(str));
    }

    public void moveBy(float f12, float f13) {
        this.F += f12;
        this.G += f13;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        com.alibaba.felin.optional.gestrueimageview.b bVar = new com.alibaba.felin.optional.gestrueimageview.b("GestureImageViewAnimator");
        bVar.f12806c = false;
        bVar.f12807d = false;
        bVar.f12808e = -1L;
        bVar.f12804a = new WeakReference<>(this);
        this.D = bVar;
        bVar.start();
        int i12 = this.f12801c0;
        if (i12 >= 0 && this.E == null) {
            setImageResource(i12);
        }
        super.onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i12) {
        if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
        return super.onCreateDrawableState(i12);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com.alibaba.felin.optional.gestrueimageview.b bVar = this.D;
        if (bVar != null) {
            synchronized (bVar) {
                bVar.f12806c = false;
                bVar.f12807d = false;
                bVar.notifyAll();
            }
        }
        if (this.C0 && this.E != null && !isRecycled()) {
            recycle();
            this.E = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.H) {
            if (this.E != null && !isRecycled()) {
                canvas.save();
                float f12 = this.K * this.I;
                canvas.translate(this.F, this.G);
                float f13 = this.P;
                if (f13 != 0.0f) {
                    canvas.rotate(f13);
                }
                if (f12 != 1.0f) {
                    canvas.scale(f12, f12);
                }
                try {
                    this.E.draw(canvas);
                } catch (Throwable unused) {
                }
                Drawable drawable = this.E;
                if (drawable instanceof TransitionDrawable) {
                    ((TransitionDrawable) drawable).startTransition(200);
                }
                canvas.restore();
            }
            Semaphore semaphore = this.C;
            if (semaphore.availablePermits() <= 0) {
                semaphore.release();
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        if (z12 || !this.H) {
            setupCanvas(this.T0, this.S0, getResources().getConfiguration().orientation);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i12, int i13) {
        if (this.E == null) {
            this.S0 = View.MeasureSpec.getSize(i13);
            this.T0 = View.MeasureSpec.getSize(i12);
        } else if (getResources().getConfiguration().orientation == 2) {
            this.S0 = View.MeasureSpec.getSize(i13);
            if (getLayoutParams().width == -2) {
                this.T0 = Math.round(this.S0 * (getImageWidth() / getImageHeight()));
            } else {
                this.T0 = View.MeasureSpec.getSize(i12);
            }
        } else {
            this.T0 = View.MeasureSpec.getSize(i12);
            if (getLayoutParams().height == -2) {
                this.S0 = Math.round(this.T0 * (getImageHeight() / getImageWidth()));
            } else {
                this.S0 = View.MeasureSpec.getSize(i13);
            }
        }
        setMeasuredDimension(this.T0, this.S0);
    }

    public void recycle() {
        Drawable drawable;
        if (this.C0 && (drawable = this.E) != null && (drawable instanceof BitmapDrawable)) {
            drawable.setCallback(null);
        }
    }

    public void redraw() {
        postInvalidate();
    }

    public void reset() {
        this.F = this.Q;
        this.G = this.R;
        this.I = this.J;
        redraw();
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z12) {
        if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
        super.setAdjustViewBounds(z12);
    }

    @Override // android.widget.ImageView
    public void setAlpha(int i12) {
        this.U0 = i12;
        Drawable drawable = this.E;
        if (drawable != null) {
            drawable.setAlpha(i12);
        }
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        this.V0 = colorFilter;
        Drawable drawable = this.E;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    public void setGestureImageViewListener(e eVar) {
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.E = new BitmapDrawable(getResources(), bitmap);
        initImage();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        Drawable drawable2 = this.E;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        if (drawable != null) {
            this.E = drawable.getConstantState().newDrawable().mutate();
        }
        initImage();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageLevel(int i12) {
        if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
        super.setImageLevel(i12);
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i12) {
        if (this.E != null) {
            recycle();
        }
        if (i12 >= 0) {
            this.f12801c0 = i12;
            setImageDrawable(getContext().getResources().getDrawable(i12));
        }
    }

    @Override // android.widget.ImageView
    public void setImageState(int[] iArr, boolean z12) {
        if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        Uri uri2;
        if ("content".equals(uri.getScheme())) {
            try {
                String[] strArr = {ModelConstant.KEY_ORIENTATION};
                uri2 = uri;
                try {
                    Cursor cursorQuery = getContext().getContentResolver().query(uri2, strArr, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        this.X0 = cursorQuery.getInt(cursorQuery.getColumnIndex(strArr[0]));
                    }
                    InputStream inputStream = null;
                    try {
                        InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri2);
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                        if (this.X0 != 0) {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(this.X0);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
                            bitmapDecodeStream.recycle();
                            setImageDrawable(new BitmapDrawable(getResources(), bitmapCreateBitmap));
                        } else {
                            setImageDrawable(new BitmapDrawable(getResources(), bitmapDecodeStream));
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Throwable th2) {
                        if (0 != 0) {
                            inputStream.close();
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th2;
                    }
                } catch (Exception unused) {
                    uri2.toString();
                }
            } catch (Exception unused2) {
                uri2 = uri;
            }
        } else {
            uri2 = uri;
            setImageDrawable(Drawable.createFromPath(uri2.toString()));
        }
        if (this.E == null) {
            uri2.toString();
        }
    }

    public void setMaxScale(float f12) {
        this.L = f12;
        f fVar = this.Y0;
        if (fVar != null) {
            fVar.f12832s = f12 * this.J;
        }
    }

    public void setMinScale(float f12) {
        this.M = f12;
        f fVar = this.Y0;
        if (fVar != null) {
            fVar.f12833t = Math.min(this.N, this.O) * f12;
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f12800a1 = onClickListener;
        f fVar = this.Y0;
        if (fVar != null) {
            fVar.f12815b = onClickListener;
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.Z0 = onTouchListener;
    }

    public void setPosition(float f12, float f13) {
        this.F = f12;
        this.G = f13;
    }

    public void setRecycle(boolean z12) {
        this.C0 = z12;
    }

    @Override // android.view.View
    public void setRotation(float f12) {
        this.P = f12;
    }

    public void setScale(float f12) {
        this.I = f12;
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.CENTER_CROP || scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            super.setScaleType(scaleType);
        } else if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setSelected(boolean z12) {
        if (this.R0) {
            throw new UnsupportedOperationException("Not supported");
        }
        super.setSelected(z12);
    }

    public void setStartingPosition(float f12, float f13) {
        this.S = Float.valueOf(f12);
        this.T = Float.valueOf(f13);
    }

    public void setStartingScale(float f12) {
        this.J = f12;
    }

    public void setStrict(boolean z12) {
        this.R0 = z12;
    }

    public void setZoomedLister(c cVar) {
    }

    public void setupCanvas(int i12, int i13, int i14) {
        if (this.W0 != i14) {
            this.H = false;
            this.W0 = i14;
        }
        if (this.E == null || this.H) {
            return;
        }
        int imageWidth = getImageWidth();
        int imageHeight = getImageHeight();
        this.V = Math.round(imageWidth / 2.0f);
        this.W = Math.round(imageHeight / 2.0f);
        int paddingRight = i12 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i13 - (getPaddingBottom() + getPaddingTop());
        computeCropScale(imageWidth, imageHeight, paddingRight, paddingBottom);
        if (this.J <= 0.0f) {
            computeStartingScale(imageWidth, imageHeight, paddingRight, paddingBottom);
        }
        this.I = this.J;
        float f12 = paddingRight / 2.0f;
        this.Q = f12;
        this.R = paddingBottom / 2.0f;
        Float f13 = this.S;
        if (f13 == null) {
            this.F = f12;
        } else {
            this.F = f13.floatValue();
        }
        Float f14 = this.T;
        if (f14 == null) {
            this.G = this.R;
        } else {
            this.G = f14.floatValue();
        }
        f fVar = new f(this, paddingRight, paddingBottom);
        this.Y0 = fVar;
        fVar.f12833t = Math.min(this.N, this.O) * this.M;
        f fVar2 = this.Y0;
        fVar2.f12832s = this.L * this.J;
        fVar2.f12834u = this.N;
        fVar2.f12835v = this.O;
        fVar2.f12836w = paddingRight;
        fVar2.f12837x = paddingBottom;
        fVar2.f12815b = this.f12800a1;
        Drawable drawable = this.E;
        int i15 = this.V;
        int i16 = this.W;
        drawable.setBounds(-i15, -i16, i15, i16);
        super.setOnTouchListener(new a());
        this.H = true;
    }

    public boolean waitForDraw(long j12) throws InterruptedException {
        return this.C.tryAcquire(j12, TimeUnit.MILLISECONDS);
    }

    public void zoomFromCenter() {
        float fMax = Math.max(this.N, this.O);
        f fVar = this.Y0;
        if (fVar != null) {
            fVar.g(fMax);
        }
    }

    public void zoomToCenter() {
        float fMin = Math.min(this.N, this.O);
        f fVar = this.Y0;
        if (fVar != null) {
            fVar.g(fMin);
        }
    }

    public GestureImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.C = new Semaphore(0);
        this.F = 0.0f;
        this.G = 0.0f;
        this.H = false;
        this.I = 1.0f;
        this.J = -1.0f;
        this.K = 1.0f;
        this.L = 10.0f;
        this.M = 0.75f;
        this.N = 1.0f;
        this.O = 1.0f;
        this.P = 0.0f;
        this.f12801c0 = -1;
        this.C0 = false;
        this.R0 = false;
        this.U0 = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        this.W0 = -1;
        this.defaultDrawableId = R.drawable.ic_menu_gallery;
        String attributeValue = attributeSet.getAttributeValue(GLOBAL_NS, "scaleType");
        if (attributeValue == null || attributeValue.trim().length() == 0) {
            setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        String attributeValue2 = attributeSet.getAttributeValue(LOCAL_NS, "start-x");
        String attributeValue3 = attributeSet.getAttributeValue(LOCAL_NS, "start-y");
        if (attributeValue2 != null && attributeValue2.trim().length() > 0) {
            this.S = Float.valueOf(Float.parseFloat(attributeValue2));
        }
        if (attributeValue3 != null && attributeValue3.trim().length() > 0) {
            this.T = Float.valueOf(Float.parseFloat(attributeValue3));
        }
        setStartingScale(attributeSet.getAttributeFloatValue(LOCAL_NS, "start-scale", this.J));
        setMinScale(attributeSet.getAttributeFloatValue(LOCAL_NS, "min-scale", this.M));
        setMaxScale(attributeSet.getAttributeFloatValue(LOCAL_NS, "max-scale", this.L));
        setStrict(attributeSet.getAttributeBooleanValue(LOCAL_NS, "strict", this.R0));
        setRecycle(attributeSet.getAttributeBooleanValue(LOCAL_NS, "recycle", this.C0));
        initImage();
    }

    public GestureImageView(Context context) {
        super(context);
        this.C = new Semaphore(0);
        this.F = 0.0f;
        this.G = 0.0f;
        this.H = false;
        this.I = 1.0f;
        this.J = -1.0f;
        this.K = 1.0f;
        this.L = 10.0f;
        this.M = 0.75f;
        this.N = 1.0f;
        this.O = 1.0f;
        this.P = 0.0f;
        this.f12801c0 = -1;
        this.C0 = false;
        this.R0 = false;
        this.U0 = CommonSearchBar.STROKE_ALPHA_OPAQUE;
        this.W0 = -1;
        this.defaultDrawableId = R.drawable.ic_menu_gallery;
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        initImage();
    }
}
