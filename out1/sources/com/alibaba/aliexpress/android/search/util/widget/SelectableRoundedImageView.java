package com.alibaba.aliexpress.android.search.util.widget;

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
        public final RectF f7526a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RectF f7527b = new RectF();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f7528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f7530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f7531f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Paint f7532g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final BitmapShader f7533h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float[] f7534i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f7535j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f7536k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f7537l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public ColorStateList f7538m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public ImageView.ScaleType f7539n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final Path f7540o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final Bitmap f7541p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f7542q;

        public a(Resources resources, Bitmap bitmap) {
            RectF rectF = new RectF();
            this.f7528c = rectF;
            this.f7534i = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            this.f7535j = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            this.f7536k = false;
            this.f7537l = 0.0f;
            this.f7538m = ColorStateList.valueOf(-16777216);
            this.f7539n = ImageView.ScaleType.FIT_CENTER;
            this.f7540o = new Path();
            this.f7542q = false;
            this.f7541p = bitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.f7533h = bitmapShader;
            if (bitmap != null) {
                this.f7529d = bitmap.getScaledWidth(resources.getDisplayMetrics());
                this.f7530e = bitmap.getScaledHeight(resources.getDisplayMetrics());
            } else {
                this.f7530e = -1;
                this.f7529d = -1;
            }
            rectF.set(0.0f, 0.0f, this.f7529d, this.f7530e);
            Paint paint = new Paint(1);
            this.f7531f = paint;
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(bitmapShader);
            Paint paint2 = new Paint(1);
            this.f7532g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(this.f7538m.getColorForState(getState(), -16777216));
            paint2.setStrokeWidth(this.f7537l);
        }

        public static a c(Resources resources, Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-911403738")) {
                return (a) iSurgeon.surgeon$dispatch("-911403738", new Object[]{bitmap, resources});
            }
            if (bitmap != null) {
                return new a(resources, bitmap);
            }
            return null;
        }

        public static Drawable d(Drawable drawable, Resources resources) {
            Bitmap bitmapCreateBitmap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "303773314")) {
                return (Drawable) iSurgeon.surgeon$dispatch("303773314", new Object[]{drawable, resources});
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
            if (InstrumentAPI.support(iSurgeon2, "-1845172217")) {
                bitmapCreateBitmap = (Bitmap) iSurgeon2.surgeon$dispatch("-1845172217", new Object[]{drawable});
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
            if (InstrumentAPI.support(iSurgeon, "310432822")) {
                iSurgeon.surgeon$dispatch("310432822", new Object[]{this, canvas});
                return;
            }
            float[] fArr = new float[9];
            canvas.getMatrix().getValues(fArr);
            float f10 = fArr[0];
            float f11 = fArr[4];
            float f12 = fArr[2];
            float f13 = fArr[5];
            RectF rectF = this.f7526a;
            float fWidth = rectF.width();
            float fWidth2 = rectF.width();
            float f14 = this.f7537l;
            float f15 = fWidth / ((fWidth2 + f14) + f14);
            float fHeight = rectF.height();
            float fHeight2 = rectF.height();
            float f16 = this.f7537l;
            float f17 = fHeight / ((fHeight2 + f16) + f16);
            canvas.scale(f15, f17);
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_START;
            ImageView.ScaleType scaleType2 = this.f7539n;
            if (scaleType == scaleType2 || ImageView.ScaleType.FIT_END == scaleType2 || ImageView.ScaleType.FIT_XY == scaleType2 || ImageView.ScaleType.FIT_CENTER == scaleType2 || ImageView.ScaleType.CENTER_INSIDE == scaleType2 || ImageView.ScaleType.MATRIX == scaleType2) {
                float f18 = this.f7537l;
                canvas.translate(f18, f18);
            } else if (ImageView.ScaleType.CENTER == scaleType2 || ImageView.ScaleType.CENTER_CROP == scaleType2) {
                canvas.translate((-f12) / (f15 * f10), (-f13) / (f17 * f11));
                float f19 = rectF.left;
                float f20 = this.f7537l;
                canvas.translate(-(f19 - f20), -(rectF.top - f20));
            }
        }

        public final void b(Matrix matrix) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "848364797")) {
                iSurgeon.surgeon$dispatch("848364797", new Object[]{this, matrix});
                return;
            }
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f7534i;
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
            if (InstrumentAPI.support(iSurgeon, "140121724")) {
                iSurgeon.surgeon$dispatch("140121724", new Object[]{this, canvas});
                return;
            }
            canvas.save();
            boolean z10 = this.f7542q;
            float[] fArr = this.f7535j;
            float[] fArr2 = this.f7534i;
            RectF rectF = this.f7527b;
            Paint paint = this.f7532g;
            RectF rectF2 = this.f7526a;
            if (!z10) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1549210019")) {
                    iSurgeon2.surgeon$dispatch("1549210019", new Object[]{this, canvas});
                } else {
                    Rect clipBounds = canvas.getClipBounds();
                    Matrix matrix = canvas.getMatrix();
                    ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
                    ImageView.ScaleType scaleType2 = this.f7539n;
                    if (scaleType == scaleType2) {
                        rectF2.set(clipBounds);
                    } else if (ImageView.ScaleType.CENTER_CROP == scaleType2) {
                        b(matrix);
                        rectF2.set(clipBounds);
                    } else {
                        ImageView.ScaleType scaleType3 = ImageView.ScaleType.FIT_XY;
                        RectF rectF3 = this.f7528c;
                        if (scaleType3 == scaleType2) {
                            Matrix matrix2 = new Matrix();
                            matrix2.setRectToRect(rectF3, new RectF(clipBounds), Matrix.ScaleToFit.FILL);
                            this.f7533h.setLocalMatrix(matrix2);
                            rectF2.set(clipBounds);
                        } else if (ImageView.ScaleType.FIT_START == scaleType2 || ImageView.ScaleType.FIT_END == scaleType2 || ImageView.ScaleType.FIT_CENTER == scaleType2 || ImageView.ScaleType.CENTER_INSIDE == scaleType2 || ImageView.ScaleType.MATRIX == scaleType2) {
                            b(matrix);
                            rectF2.set(rectF3);
                        }
                    }
                }
                if (this.f7537l > 0.0f) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1726030395")) {
                        iSurgeon3.surgeon$dispatch("-1726030395", new Object[]{this, canvas});
                    } else {
                        float[] fArr3 = new float[9];
                        canvas.getMatrix().getValues(fArr3);
                        float fWidth = (rectF2.width() * this.f7537l) / ((rectF2.width() * fArr3[0]) - (this.f7537l * 2.0f));
                        this.f7537l = fWidth;
                        paint.setStrokeWidth(fWidth);
                        rectF.set(rectF2);
                        float f10 = (-this.f7537l) / 2.0f;
                        rectF.inset(f10, f10);
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1944317434")) {
                        iSurgeon4.surgeon$dispatch("-1944317434", new Object[]{this});
                    } else {
                        for (int i10 = 0; i10 < fArr2.length; i10++) {
                            float f11 = fArr2[i10];
                            if (f11 > 0.0f) {
                                fArr[i10] = f11;
                                fArr2[i10] = fArr2[i10] - this.f7537l;
                            }
                        }
                    }
                }
                this.f7542q = true;
            }
            boolean z11 = this.f7536k;
            Paint paint2 = this.f7531f;
            Path path = this.f7540o;
            if (z11) {
                if (this.f7537l > 0.0f) {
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
            } else if (this.f7537l > 0.0f) {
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
            return InstrumentAPI.support(iSurgeon, "-1601523777") ? ((Integer) iSurgeon.surgeon$dispatch("-1601523777", new Object[]{this})).intValue() : this.f7538m.getDefaultColor();
        }

        public ColorStateList getBorderColors() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2122224393") ? (ColorStateList) iSurgeon.surgeon$dispatch("2122224393", new Object[]{this}) : this.f7538m;
        }

        public float getBorderWidth() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1935143545") ? ((Float) iSurgeon.surgeon$dispatch("1935143545", new Object[]{this})).floatValue() : this.f7537l;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-592578390") ? ((Integer) iSurgeon.surgeon$dispatch("-592578390", new Object[]{this})).intValue() : this.f7530e;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "862543609") ? ((Integer) iSurgeon.surgeon$dispatch("862543609", new Object[]{this})).intValue() : this.f7529d;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "637448395")) {
                return ((Integer) iSurgeon.surgeon$dispatch("637448395", new Object[]{this})).intValue();
            }
            Bitmap bitmap = this.f7541p;
            return (bitmap == null || bitmap.hasAlpha() || this.f7531f.getAlpha() < 255) ? -3 : -1;
        }

        public ImageView.ScaleType getScaleType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1885619697") ? (ImageView.ScaleType) iSurgeon.surgeon$dispatch("1885619697", new Object[]{this}) : this.f7539n;
        }

        @Override // android.graphics.drawable.Drawable
        public final boolean isStateful() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-163051909") ? ((Boolean) iSurgeon.surgeon$dispatch("-163051909", new Object[]{this})).booleanValue() : this.f7538m.isStateful();
        }

        @Override // android.graphics.drawable.Drawable
        public final boolean onStateChange(int[] iArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-128851987")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-128851987", new Object[]{this, iArr})).booleanValue();
            }
            int colorForState = this.f7538m.getColorForState(iArr, 0);
            Paint paint = this.f7532g;
            if (paint.getColor() == colorForState) {
                return super.onStateChange(iArr);
            }
            paint.setColor(colorForState);
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-41227790")) {
                iSurgeon.surgeon$dispatch("-41227790", new Object[]{this, Integer.valueOf(i10)});
            } else {
                this.f7531f.setAlpha(i10);
                invalidateSelf();
            }
        }

        public void setBorderColor(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1482533333")) {
                iSurgeon.surgeon$dispatch("-1482533333", new Object[]{this, Integer.valueOf(i10)});
            } else {
                setBorderColor(ColorStateList.valueOf(i10));
            }
        }

        public void setBorderWidth(float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "779968459")) {
                iSurgeon.surgeon$dispatch("779968459", new Object[]{this, Float.valueOf(f10)});
            } else {
                this.f7537l = f10;
                this.f7532g.setStrokeWidth(f10);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1521226380")) {
                iSurgeon.surgeon$dispatch("1521226380", new Object[]{this, colorFilter});
            } else {
                this.f7531f.setColorFilter(colorFilter);
                invalidateSelf();
            }
        }

        public void setCornerRadii(float[] fArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "673598266")) {
                iSurgeon.surgeon$dispatch("673598266", new Object[]{this, fArr});
                return;
            }
            if (fArr == null) {
                return;
            }
            if (fArr.length != 8) {
                throw new ArrayIndexOutOfBoundsException("radii[] needs 8 values");
            }
            for (int i10 = 0; i10 < fArr.length; i10++) {
                this.f7534i[i10] = fArr[i10];
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2117987967")) {
                iSurgeon.surgeon$dispatch("2117987967", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f7531f.setDither(z10);
                invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1559762656")) {
                iSurgeon.surgeon$dispatch("-1559762656", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f7531f.setFilterBitmap(z10);
                invalidateSelf();
            }
        }

        public void setOval(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2068270293")) {
                iSurgeon.surgeon$dispatch("-2068270293", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f7536k = z10;
            }
        }

        public void setScaleType(ImageView.ScaleType scaleType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-470319611")) {
                iSurgeon.surgeon$dispatch("-470319611", new Object[]{this, scaleType});
            } else {
                if (scaleType == null) {
                    return;
                }
                this.f7539n = scaleType;
            }
        }

        public void setBorderColor(ColorStateList colorStateList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "145635926")) {
                iSurgeon.surgeon$dispatch("145635926", new Object[]{this, colorStateList});
                return;
            }
            Paint paint = this.f7532g;
            if (colorStateList != null) {
                this.f7538m = colorStateList;
                paint.setColor(colorStateList.getColorForState(getState(), -16777216));
            } else {
                this.f7537l = 0.0f;
                this.f7538m = ColorStateList.valueOf(0);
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
        if (InstrumentAPI.support(iSurgeon, "-475709620")) {
            iSurgeon.surgeon$dispatch("-475709620", new Object[]{this});
            return;
        }
        Drawable drawable = this.K;
        if (drawable != null && (drawable instanceof a)) {
            ((a) drawable).setScaleType(this.D);
            ((a) this.K).setCornerRadii(this.L);
            ((a) this.K).setBorderWidth(this.H);
            ((a) this.K).setBorderColor(this.I);
            ((a) this.K).setOval(this.J);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815144846")) {
            iSurgeon.surgeon$dispatch("-1815144846", new Object[]{this});
        } else {
            super.drawableStateChanged();
            invalidate();
        }
    }

    public int getBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1310076891") ? ((Integer) iSurgeon.surgeon$dispatch("-1310076891", new Object[]{this})).intValue() : this.I.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1537996911") ? (ColorStateList) iSurgeon.surgeon$dispatch("1537996911", new Object[]{this}) : this.I;
    }

    public float getBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2068376865") ? ((Float) iSurgeon.surgeon$dispatch("-2068376865", new Object[]{this})).floatValue() : this.H;
    }

    public float getCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2102687094") ? ((Float) iSurgeon.surgeon$dispatch("-2102687094", new Object[]{this})).floatValue() : this.E;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1710142901") ? (ImageView.ScaleType) iSurgeon.surgeon$dispatch("-1710142901", new Object[]{this}) : this.D;
    }

    public boolean isOval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1447957787") ? ((Boolean) iSurgeon.surgeon$dispatch("1447957787", new Object[]{this})).booleanValue() : this.J;
    }

    public void setBorderColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037614459")) {
            iSurgeon.surgeon$dispatch("-1037614459", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setBorderColor(ColorStateList.valueOf(i10));
        }
    }

    public void setBorderWidthDP(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1106495537")) {
            iSurgeon.surgeon$dispatch("1106495537", new Object[]{this, Float.valueOf(f10)});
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
        if (InstrumentAPI.support(iSurgeon, "-1324544247")) {
            iSurgeon.surgeon$dispatch("-1324544247", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13)});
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
        if (InstrumentAPI.support(iSurgeon, "1427581187")) {
            iSurgeon.surgeon$dispatch("1427581187", new Object[]{this, bitmap});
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
        if (InstrumentAPI.support(iSurgeon, "-1425655392")) {
            iSurgeon.surgeon$dispatch("-1425655392", new Object[]{this, drawable});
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
        if (InstrumentAPI.support(iSurgeon, "679897463")) {
            iSurgeon.surgeon$dispatch("679897463", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.C != i10) {
            this.C = i10;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-110522499")) {
                drawableD = (Drawable) iSurgeon2.surgeon$dispatch("-110522499", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "-1128477501")) {
            iSurgeon.surgeon$dispatch("-1128477501", new Object[]{this, uri});
        } else {
            super.setImageURI(uri);
            setImageDrawable(getDrawable());
        }
    }

    public void setOval(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383700497")) {
            iSurgeon.surgeon$dispatch("1383700497", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.J = z10;
        c();
        invalidate();
    }

    public void setRadius(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1802025088")) {
            iSurgeon.surgeon$dispatch("1802025088", new Object[]{this, Integer.valueOf(i10)});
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
        if (InstrumentAPI.support(iSurgeon, "-269810453")) {
            iSurgeon.surgeon$dispatch("-269810453", new Object[]{this, scaleType});
            return;
        }
        super.setScaleType(scaleType);
        this.D = scaleType;
        c();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438591556")) {
            iSurgeon.surgeon$dispatch("-438591556", new Object[]{this, colorStateList});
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
