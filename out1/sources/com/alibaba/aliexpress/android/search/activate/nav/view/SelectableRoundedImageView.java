package com.alibaba.aliexpress.android.search.activate.nav.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SelectableRoundedImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final ImageView.ScaleType[] M = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public static final String TAG = "RoundedImageView";
    public int C;
    public ImageView.ScaleType D;
    public float E;
    public float F;
    public float G;
    public float H;
    public ColorStateList I;
    public boolean J;
    public Drawable K;
    public float[] L;

    public static class a extends Drawable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f6718a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RectF f6719b = new RectF();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f6720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6722e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f6723f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Paint f6724g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final BitmapShader f6725h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float[] f6726i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f6727j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f6728k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f6729l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public ColorStateList f6730m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public ImageView.ScaleType f6731n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final Path f6732o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final Bitmap f6733p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f6734q;

        public a(Resources resources, Bitmap bitmap) {
            RectF rectF = new RectF();
            this.f6720c = rectF;
            this.f6726i = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            this.f6727j = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            this.f6728k = false;
            this.f6729l = 0.0f;
            this.f6730m = ColorStateList.valueOf(-16777216);
            this.f6731n = ImageView.ScaleType.FIT_CENTER;
            this.f6732o = new Path();
            this.f6734q = false;
            this.f6733p = bitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.f6725h = bitmapShader;
            if (bitmap != null) {
                this.f6721d = bitmap.getScaledWidth(resources.getDisplayMetrics());
                this.f6722e = bitmap.getScaledHeight(resources.getDisplayMetrics());
            } else {
                this.f6722e = -1;
                this.f6721d = -1;
            }
            rectF.set(0.0f, 0.0f, this.f6721d, this.f6722e);
            Paint paint = new Paint(1);
            this.f6723f = paint;
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(bitmapShader);
            Paint paint2 = new Paint(1);
            this.f6724g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(this.f6730m.getColorForState(getState(), -16777216));
            paint2.setStrokeWidth(this.f6729l);
        }

        public static a c(Resources resources, Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1400132665")) {
                return (a) iSurgeon.surgeon$dispatch("-1400132665", new Object[]{bitmap, resources});
            }
            if (bitmap != null) {
                return new a(resources, bitmap);
            }
            return null;
        }

        public static Drawable d(Drawable drawable, Resources resources) {
            Bitmap bitmapCreateBitmap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1768059203")) {
                return (Drawable) iSurgeon.surgeon$dispatch("-1768059203", new Object[]{drawable, resources});
            }
            if (drawable == null || (drawable instanceof a)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i10), d(layerDrawable.getDrawable(i10), resources));
                }
                return layerDrawable;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "987329666")) {
                bitmapCreateBitmap = (Bitmap) iSurgeon2.surgeon$dispatch("987329666", new Object[]{drawable});
            } else if (drawable instanceof BitmapDrawable) {
                bitmapCreateBitmap = ((BitmapDrawable) drawable).getBitmap();
            } else {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                } catch (IllegalArgumentException e10) {
                    e10.printStackTrace();
                    bitmapCreateBitmap = null;
                }
            }
            return bitmapCreateBitmap != null ? new a(resources, bitmapCreateBitmap) : drawable;
        }

        public final void a(Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2032261617")) {
                iSurgeon.surgeon$dispatch("2032261617", new Object[]{this, canvas});
                return;
            }
            float[] fArr = new float[9];
            canvas.getMatrix().getValues(fArr);
            float f10 = fArr[0];
            float f11 = fArr[4];
            float f12 = fArr[2];
            float f13 = fArr[5];
            RectF rectF = this.f6718a;
            float fWidth = rectF.width();
            float fWidth2 = rectF.width();
            float f14 = this.f6729l;
            float f15 = fWidth / ((fWidth2 + f14) + f14);
            float fHeight = rectF.height();
            float fHeight2 = rectF.height();
            float f16 = this.f6729l;
            float f17 = fHeight / ((fHeight2 + f16) + f16);
            canvas.scale(f15, f17);
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_START;
            ImageView.ScaleType scaleType2 = this.f6731n;
            if (scaleType == scaleType2 || ImageView.ScaleType.FIT_END == scaleType2 || ImageView.ScaleType.FIT_XY == scaleType2 || ImageView.ScaleType.FIT_CENTER == scaleType2 || ImageView.ScaleType.CENTER_INSIDE == scaleType2 || ImageView.ScaleType.MATRIX == scaleType2) {
                float f18 = this.f6729l;
                canvas.translate(f18, f18);
            } else if (ImageView.ScaleType.CENTER == scaleType2 || ImageView.ScaleType.CENTER_CROP == scaleType2) {
                canvas.translate((-f12) / (f15 * f10), (-f13) / (f17 * f11));
                float f19 = rectF.left;
                float f20 = this.f6729l;
                canvas.translate(-(f19 - f20), -(rectF.top - f20));
            }
        }

        public final void b(Matrix matrix) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1527242696")) {
                iSurgeon.surgeon$dispatch("-1527242696", new Object[]{this, matrix});
                return;
            }
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f6726i;
                if (i10 >= fArr2.length) {
                    return;
                }
                fArr2[i10] = fArr2[i10] / fArr[0];
                i10++;
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1585424543")) {
                iSurgeon.surgeon$dispatch("-1585424543", new Object[]{this, canvas});
                return;
            }
            canvas.save();
            boolean z10 = this.f6734q;
            RectF rectF = this.f6719b;
            Paint paint = this.f6724g;
            RectF rectF2 = this.f6718a;
            float[] fArr = this.f6727j;
            float[] fArr2 = this.f6726i;
            if (!z10) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-89014370")) {
                    iSurgeon2.surgeon$dispatch("-89014370", new Object[]{this, canvas});
                } else {
                    Rect clipBounds = canvas.getClipBounds();
                    Matrix matrix = canvas.getMatrix();
                    ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
                    ImageView.ScaleType scaleType2 = this.f6731n;
                    if (scaleType == scaleType2) {
                        rectF2.set(clipBounds);
                    } else if (ImageView.ScaleType.CENTER_CROP == scaleType2) {
                        b(matrix);
                        rectF2.set(clipBounds);
                    } else {
                        ImageView.ScaleType scaleType3 = ImageView.ScaleType.FIT_XY;
                        RectF rectF3 = this.f6720c;
                        if (scaleType3 == scaleType2) {
                            Matrix matrix2 = new Matrix();
                            matrix2.setRectToRect(rectF3, new RectF(clipBounds), Matrix.ScaleToFit.FILL);
                            this.f6725h.setLocalMatrix(matrix2);
                            rectF2.set(clipBounds);
                        } else if (ImageView.ScaleType.FIT_START == scaleType2 || ImageView.ScaleType.FIT_END == scaleType2 || ImageView.ScaleType.FIT_CENTER == scaleType2 || ImageView.ScaleType.CENTER_INSIDE == scaleType2 || ImageView.ScaleType.MATRIX == scaleType2) {
                            b(matrix);
                            rectF2.set(rectF3);
                        }
                    }
                }
                if (this.f6729l > 0.0f) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1965259478")) {
                        iSurgeon3.surgeon$dispatch("-1965259478", new Object[]{this, canvas});
                    } else {
                        float[] fArr3 = new float[9];
                        canvas.getMatrix().getValues(fArr3);
                        float fWidth = (rectF2.width() * this.f6729l) / ((rectF2.width() * fArr3[0]) - (this.f6729l * 2.0f));
                        this.f6729l = fWidth;
                        paint.setStrokeWidth(fWidth);
                        rectF.set(rectF2);
                        float f10 = (-this.f6729l) / 2.0f;
                        rectF.inset(f10, f10);
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1792359487")) {
                        iSurgeon4.surgeon$dispatch("-1792359487", new Object[]{this});
                    } else {
                        for (int i10 = 0; i10 < fArr2.length; i10++) {
                            float f11 = fArr2[i10];
                            if (f11 > 0.0f) {
                                fArr[i10] = f11;
                                fArr2[i10] = fArr2[i10] - this.f6729l;
                            }
                        }
                    }
                }
                this.f6734q = true;
            }
            boolean z11 = this.f6728k;
            Paint paint2 = this.f6723f;
            Path path = this.f6732o;
            if (z11) {
                if (this.f6729l > 0.0f) {
                    a(canvas);
                    Path.Direction direction = Path.Direction.CW;
                    path.addOval(rectF2, direction);
                    canvas.drawPath(path, paint2);
                    path.reset();
                    path.addOval(rectF, direction);
                    canvas.drawPath(path, paint);
                } else {
                    path.addOval(rectF2, Path.Direction.CW);
                    canvas.drawPath(path, paint2);
                }
            } else if (this.f6729l > 0.0f) {
                a(canvas);
                Path.Direction direction2 = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr2, direction2);
                canvas.drawPath(path, paint2);
                path.reset();
                path.addRoundRect(rectF, fArr, direction2);
                canvas.drawPath(path, paint);
            } else {
                path.addRoundRect(rectF2, fArr2, Path.Direction.CW);
                canvas.drawPath(path, paint2);
            }
            canvas.restore();
        }

        public int getBorderColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1449565830") ? ((Integer) iSurgeon.surgeon$dispatch("-1449565830", new Object[]{this})).intValue() : this.f6730m.getDefaultColor();
        }

        public ColorStateList getBorderColors() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-44022972") ? (ColorStateList) iSurgeon.surgeon$dispatch("-44022972", new Object[]{this}) : this.f6730m;
        }

        public float getBorderWidth() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2087101492") ? ((Float) iSurgeon.surgeon$dispatch("2087101492", new Object[]{this})).floatValue() : this.f6729l;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2001163493") ? ((Integer) iSurgeon.surgeon$dispatch("2001163493", new Object[]{this})).intValue() : this.f6722e;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "946212702") ? ((Integer) iSurgeon.surgeon$dispatch("946212702", new Object[]{this})).intValue() : this.f6721d;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1937147898")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1937147898", new Object[]{this})).intValue();
            }
            Bitmap bitmap = this.f6733p;
            return (bitmap == null || bitmap.hasAlpha() || this.f6723f.getAlpha() < 255) ? -3 : -1;
        }

        public ImageView.ScaleType getScaleType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-572262506") ? (ImageView.ScaleType) iSurgeon.surgeon$dispatch("-572262506", new Object[]{this}) : this.f6731n;
        }

        @Override // android.graphics.drawable.Drawable
        public final boolean isStateful() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1557319094") ? ((Boolean) iSurgeon.surgeon$dispatch("1557319094", new Object[]{this})).booleanValue() : this.f6730m.isStateful();
        }

        @Override // android.graphics.drawable.Drawable
        public final boolean onStateChange(int[] iArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "286877074")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("286877074", new Object[]{this, iArr})).booleanValue();
            }
            int colorForState = this.f6730m.getColorForState(iArr, 0);
            Paint paint = this.f6724g;
            if (paint.getColor() == colorForState) {
                return super.onStateChange(iArr);
            }
            paint.setColor(colorForState);
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1925394601")) {
                iSurgeon.surgeon$dispatch("-1925394601", new Object[]{this, Integer.valueOf(i10)});
            } else {
                this.f6723f.setAlpha(i10);
                invalidateSelf();
            }
        }

        public void setBorderColor(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1066804272")) {
                iSurgeon.surgeon$dispatch("-1066804272", new Object[]{this, Integer.valueOf(i10)});
            } else {
                setBorderColor(ColorStateList.valueOf(i10));
            }
        }

        public void setBorderWidth(float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1195697520")) {
                iSurgeon.surgeon$dispatch("1195697520", new Object[]{this, Float.valueOf(f10)});
            } else {
                this.f6729l = f10;
                this.f6724g.setStrokeWidth(f10);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-809940217")) {
                iSurgeon.surgeon$dispatch("-809940217", new Object[]{this, colorFilter});
            } else {
                this.f6723f.setColorFilter(colorFilter);
                invalidateSelf();
            }
        }

        public void setCornerRadii(float[] fArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "676297269")) {
                iSurgeon.surgeon$dispatch("676297269", new Object[]{this, fArr});
            } else {
                if (fArr == null) {
                    return;
                }
                if (fArr.length != 8) {
                    throw new ArrayIndexOutOfBoundsException("radii[] needs 8 values");
                }
                System.arraycopy(fArr, 0, this.f6726i, 0, fArr.length);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-456608326")) {
                iSurgeon.surgeon$dispatch("-456608326", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f6723f.setDither(z10);
                invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1557063653")) {
                iSurgeon.surgeon$dispatch("-1557063653", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f6723f.setFilterBitmap(z10);
                invalidateSelf();
            }
        }

        public void setOval(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-466481882")) {
                iSurgeon.surgeon$dispatch("-466481882", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f6728k = z10;
            }
        }

        public void setScaleType(ImageView.ScaleType scaleType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "644743424")) {
                iSurgeon.surgeon$dispatch("644743424", new Object[]{this, scaleType});
            } else {
                if (scaleType == null) {
                    return;
                }
                this.f6731n = scaleType;
            }
        }

        public void setBorderColor(ColorStateList colorStateList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2020611439")) {
                iSurgeon.surgeon$dispatch("-2020611439", new Object[]{this, colorStateList});
                return;
            }
            Paint paint = this.f6724g;
            if (colorStateList != null) {
                this.f6730m = colorStateList;
                paint.setColor(colorStateList.getColorForState(getState(), -16777216));
            } else {
                this.f6729l = 0.0f;
                this.f6730m = ColorStateList.valueOf(0);
                paint.setColor(0);
            }
        }
    }

    public SelectableRoundedImageView(Context context) {
        super(context);
        this.C = 0;
        this.D = ImageView.ScaleType.FIT_CENTER;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.H = 0.0f;
        this.I = ColorStateList.valueOf(-16777216);
        this.J = false;
        this.L = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355914503")) {
            iSurgeon.surgeon$dispatch("1355914503", new Object[]{this});
            return;
        }
        Drawable drawable = this.K;
        if (drawable == null) {
            return;
        }
        ((a) drawable).setScaleType(this.D);
        ((a) this.K).setCornerRadii(this.L);
        ((a) this.K).setBorderWidth(this.H);
        ((a) this.K).setBorderColor(this.I);
        ((a) this.K).setOval(this.J);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213269011")) {
            iSurgeon.surgeon$dispatch("-1213269011", new Object[]{this});
        } else {
            super.drawableStateChanged();
            invalidate();
        }
    }

    public int getBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "521547232") ? ((Integer) iSurgeon.surgeon$dispatch("521547232", new Object[]{this})).intValue() : this.I.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-163228502") ? (ColorStateList) iSurgeon.surgeon$dispatch("-163228502", new Object[]{this}) : this.I;
    }

    public float getBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-236752742") ? ((Float) iSurgeon.surgeon$dispatch("-236752742", new Object[]{this})).floatValue() : this.H;
    }

    public float getCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1156914129") ? ((Float) iSurgeon.surgeon$dispatch("-1156914129", new Object[]{this})).floatValue() : this.E;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1294413840") ? (ImageView.ScaleType) iSurgeon.surgeon$dispatch("-1294413840", new Object[]{this}) : this.D;
    }

    public boolean isOval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "491085270") ? ((Boolean) iSurgeon.surgeon$dispatch("491085270", new Object[]{this})).booleanValue() : this.J;
    }

    public void setBorderColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91841494")) {
            iSurgeon.surgeon$dispatch("-91841494", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setBorderColor(ColorStateList.valueOf(i10));
        }
    }

    public void setBorderWidthDP(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538751850")) {
            iSurgeon.surgeon$dispatch("-538751850", new Object[]{this, Float.valueOf(f10)});
            return;
        }
        float f11 = getResources().getDisplayMetrics().density * f10;
        if (this.H == f11) {
            return;
        }
        this.H = f11;
        c();
        invalidate();
    }

    public void setCornerRadiiDP(float f10, float f11, float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722668412")) {
            iSurgeon.surgeon$dispatch("-722668412", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        float f14 = getResources().getDisplayMetrics().density;
        float f15 = f10 * f14;
        float f16 = f11 * f14;
        float f17 = f12 * f14;
        float f18 = f13 * f14;
        this.L = new float[]{f15, f15, f16, f16, f18, f18, f17, f17};
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509420456")) {
            iSurgeon.surgeon$dispatch("509420456", new Object[]{this, bitmap});
            return;
        }
        this.C = 0;
        a aVarC = a.c(getResources(), bitmap);
        this.K = aVarC;
        super.setImageDrawable(aVarC);
        c();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79262491")) {
            iSurgeon.surgeon$dispatch("79262491", new Object[]{this, drawable});
            return;
        }
        this.C = 0;
        Drawable drawableD = a.d(drawable, getResources());
        this.K = drawableD;
        super.setImageDrawable(drawableD);
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        Drawable drawableD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965349924")) {
            iSurgeon.surgeon$dispatch("-965349924", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.C != i10) {
            this.C = i10;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1811747912")) {
                drawableD = (Drawable) iSurgeon2.surgeon$dispatch("-1811747912", new Object[]{this});
            } else {
                Resources resources = getResources();
                Drawable drawable = null;
                if (resources == null) {
                    drawableD = null;
                } else {
                    int i11 = this.C;
                    if (i11 != 0) {
                        try {
                            drawable = resources.getDrawable(i11);
                        } catch (Resources.NotFoundException unused) {
                            this.C = 0;
                        }
                    }
                    drawableD = a.d(drawable, getResources());
                }
            }
            this.K = drawableD;
            super.setImageDrawable(drawableD);
            c();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "97060670")) {
            iSurgeon.surgeon$dispatch("97060670", new Object[]{this, uri});
        } else {
            super.setImageURI(uri);
            setImageDrawable(getDrawable());
        }
    }

    public void setOval(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952213004")) {
            iSurgeon.surgeon$dispatch("952213004", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.J = z10;
        c();
        invalidate();
    }

    public void setRadius(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540595269")) {
            iSurgeon.surgeon$dispatch("-540595269", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        float f10 = i10;
        this.E = f10;
        this.F = f10;
        this.G = f10;
        if (f10 < 0.0f || f10 < 0.0f || f10 < 0.0f || f10 < 0.0f) {
            throw new IllegalArgumentException("radius values cannot be negative.");
        }
        this.L = new float[]{f10, f10, f10, f10, f10, f10, f10, f10};
        c();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267111450")) {
            iSurgeon.surgeon$dispatch("-267111450", new Object[]{this, scaleType});
            return;
        }
        super.setScaleType(scaleType);
        this.D = scaleType;
        c();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2139816969")) {
            iSurgeon.surgeon$dispatch("-2139816969", new Object[]{this, colorStateList});
            return;
        }
        if (this.I.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.I = colorStateList;
        c();
        if (this.H > 0.0f) {
            invalidate();
        }
    }

    public SelectableRoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SelectableRoundedImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        this.C = 0;
        this.D = ImageView.ScaleType.FIT_CENTER;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.H = 0.0f;
        this.I = ColorStateList.valueOf(-16777216);
        this.J = false;
        this.L = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.i3, i10, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(0, -1);
        if (i11 >= 0) {
            setScaleType(M[i11]);
        }
        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        float f10 = this.E;
        if (f10 >= 0.0f) {
            float f11 = this.F;
            if (f11 >= 0.0f) {
                float f12 = this.G;
                if (f12 >= 0.0f && dimensionPixelSize >= 0.0f) {
                    this.L = new float[]{f10, f10, f11, f11, dimensionPixelSize, dimensionPixelSize, f12, f12};
                    float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
                    this.H = dimensionPixelSize2;
                    if (dimensionPixelSize2 >= 0.0f) {
                        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(1);
                        this.I = colorStateList;
                        if (colorStateList == null) {
                            this.I = ColorStateList.valueOf(-16777216);
                        }
                        this.J = typedArrayObtainStyledAttributes.getBoolean(5, false);
                        typedArrayObtainStyledAttributes.recycle();
                        c();
                        return;
                    }
                    throw new IllegalArgumentException("border width cannot be negative.");
                }
            }
        }
        throw new IllegalArgumentException("radius values cannot be negative.");
    }
}
