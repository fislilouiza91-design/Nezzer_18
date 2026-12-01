package com.aliexpress.component.photopicker.crop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HighlightView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RectF f26569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f26570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f26571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f26572d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CropImageView f26577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f26578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f26579k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HandleMode f26582n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f26583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f26584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f26585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f26586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f26588t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f26589u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f26573e = new Paint();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f26574f = new Paint();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f26575g = new Paint();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f26576h = new Paint();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HandleDrawMode f26580l = HandleDrawMode.Rect;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ModifyMode f26581m = ModifyMode.None;

    public enum HandleDrawMode {
        Rect,
        Circle
    }

    public enum HandleMode {
        Changing,
        Always,
        Never
    }

    public enum ModifyMode {
        None,
        Move,
        Grow
    }

    public HighlightView(CropImageView cropImageView) {
        this.f26582n = HandleMode.Changing;
        this.f26577i = cropImageView;
        Context context = cropImageView.getContext();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960316833")) {
            iSurgeon.surgeon$dispatch("-1960316833", new Object[]{this, context});
            return;
        }
        this.f26578j = true;
        this.f26579k = -1;
        this.f26582n = HandleMode.Always;
        this.f26588t = (int) b(4.0f);
        this.f26589u = (int) b(20.0f);
    }

    public final Rect a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001907401")) {
            return (Rect) iSurgeon.surgeon$dispatch("-1001907401", new Object[]{this});
        }
        RectF rectF = this.f26569a;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.f26571c.mapRect(rectF2);
        return new Rect(Math.round(rectF2.left), Math.round(rectF2.top), Math.round(rectF2.right), Math.round(rectF2.bottom));
    }

    public final float b(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1000766020") ? ((Float) iSurgeon.surgeon$dispatch("1000766020", new Object[]{this, Float.valueOf(f12)})).floatValue() : f12 * this.f26577i.getResources().getDisplayMetrics().density;
    }

    public final void c(Canvas canvas) {
        Canvas canvas2 = canvas;
        int i12 = this.f26588t;
        int i13 = this.f26589u;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575707566")) {
            iSurgeon.surgeon$dispatch("575707566", new Object[]{this, canvas2});
            return;
        }
        canvas.save();
        Path path = new Path();
        Paint paint = this.f26574f;
        paint.setStrokeWidth(this.f26586r);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-704372415") ? ((Boolean) iSurgeon2.surgeon$dispatch("-704372415", new Object[]{this})).booleanValue() : this.f26587s)) {
            paint.setColor(-16777216);
            canvas.drawRect(this.f26570b, paint);
            return;
        }
        Rect rect = new Rect();
        this.f26577i.getDrawingRect(rect);
        path.addRect(new RectF(this.f26570b), Path.Direction.CW);
        paint.setColor(this.f26579k);
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon3, "-222603895") ? ((Boolean) iSurgeon3.surgeon$dispatch("-222603895", new Object[]{this, canvas2})).booleanValue() : true;
        Paint paint2 = this.f26573e;
        if (zBooleanValue) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawRect(rect, paint2);
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1400627015")) {
                iSurgeon4.surgeon$dispatch("-1400627015", new Object[]{this, canvas2});
            } else {
                canvas2.drawRect(0.0f, 0.0f, canvas.getWidth(), this.f26570b.top, paint2);
                canvas.drawRect(0.0f, this.f26570b.bottom, canvas.getWidth(), canvas.getHeight(), paint2);
                Rect rect2 = this.f26570b;
                canvas.drawRect(0.0f, rect2.top, rect2.left, rect2.bottom, paint2);
                Rect rect3 = this.f26570b;
                canvas2 = canvas;
                canvas2.drawRect(rect3.right, rect3.top, canvas.getWidth(), this.f26570b.bottom, paint2);
            }
        }
        canvas.restore();
        canvas.drawPath(path, paint);
        if (this.f26578j) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "207082810")) {
                iSurgeon5.surgeon$dispatch("207082810", new Object[]{this, canvas2});
            } else {
                Paint paint3 = this.f26575g;
                paint3.setStrokeWidth(b(1.0f));
                Rect rect4 = this.f26570b;
                int i14 = rect4.right;
                int i15 = rect4.left;
                float f12 = (i14 - i15) / 3;
                int i16 = rect4.bottom;
                int i17 = rect4.top;
                float f13 = (i16 - i17) / 3;
                float f14 = i15 + f12;
                canvas2.drawLine(f14, i17, f14, i16, paint3);
                Rect rect5 = this.f26570b;
                float f15 = rect5.left + (f12 * 2.0f);
                canvas.drawLine(f15, rect5.top, f15, rect5.bottom, paint3);
                Rect rect6 = this.f26570b;
                float f16 = rect6.left;
                float f17 = rect6.top + f13;
                canvas.drawLine(f16, f17, rect6.right, f17, paint3);
                Rect rect7 = this.f26570b;
                float f18 = rect7.left;
                float f19 = rect7.top + (f13 * 2.0f);
                float f22 = rect7.right;
                canvas2 = canvas;
                canvas2.drawLine(f18, f19, f22, f19, paint3);
            }
        }
        HandleMode handleMode = this.f26582n;
        if (handleMode == HandleMode.Always || (handleMode == HandleMode.Changing && this.f26581m == ModifyMode.Grow)) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1227968419")) {
                iSurgeon6.surgeon$dispatch("-1227968419", new Object[]{this, canvas2});
                return;
            }
            HandleDrawMode handleDrawMode = HandleDrawMode.Circle;
            Paint paint4 = this.f26576h;
            if (this.f26580l == handleDrawMode) {
                paint4.setStyle(Paint.Style.FILL);
                Rect rect8 = this.f26570b;
                int i18 = rect8.left;
                int iA = androidx.appcompat.widget.a.a(rect8.right, i18, 2, i18);
                int i19 = rect8.top;
                float fA = androidx.appcompat.widget.a.a(rect8.bottom, i19, 2, i19);
                canvas.drawCircle(i18, fA, this.f26585q, paint4);
                float f23 = iA;
                canvas.drawCircle(f23, this.f26570b.top, this.f26585q, paint4);
                canvas.drawCircle(this.f26570b.right, fA, this.f26585q, paint4);
                canvas.drawCircle(f23, this.f26570b.bottom, this.f26585q, paint4);
                return;
            }
            paint4.setStyle(Paint.Style.STROKE);
            paint4.setStrokeWidth(i12);
            int i22 = i12 / 2;
            Rect rect9 = this.f26570b;
            float f24 = rect9.left + i22;
            int i23 = rect9.top;
            canvas2.drawLine(f24, i23, f24, i23 + i13, paint4);
            Rect rect10 = this.f26570b;
            int i24 = rect10.left;
            float f25 = rect10.top + i22;
            canvas.drawLine(i24, f25, i24 + i13, f25, paint4);
            Rect rect11 = this.f26570b;
            int i25 = rect11.right;
            float f26 = rect11.top + i22;
            canvas.drawLine(i25, f26, i25 - i13, f26, paint4);
            Rect rect12 = this.f26570b;
            float f27 = rect12.right - i22;
            int i26 = rect12.top;
            canvas.drawLine(f27, i26, f27, i26 + i13, paint4);
            Rect rect13 = this.f26570b;
            float f28 = rect13.left + i22;
            int i27 = rect13.bottom;
            canvas.drawLine(f28, i27, f28, i27 - i13, paint4);
            Rect rect14 = this.f26570b;
            int i28 = rect14.left;
            float f29 = rect14.bottom - i22;
            canvas.drawLine(i28, f29, i28 + i13, f29, paint4);
            Rect rect15 = this.f26570b;
            float f32 = rect15.right - i22;
            int i29 = rect15.bottom;
            canvas.drawLine(f32, i29, f32, i29 - i13, paint4);
            Rect rect16 = this.f26570b;
            int i32 = rect16.right;
            float f33 = rect16.bottom - i22;
            canvas.drawLine(i32, f33, i32 - i13, f33, paint4);
        }
    }

    public final int d(float f12, float f13) {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1368909009")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1368909009", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)})).intValue();
        }
        Rect rectA = a();
        float fB = b(15.0f);
        boolean z13 = f13 >= ((float) rectA.top) - fB && f13 < ((float) rectA.bottom) + fB;
        float f14 = rectA.left;
        if (f12 >= f14 - fB && f12 < rectA.right + fB) {
            z12 = true;
        }
        int i12 = (Math.abs(f14 - f12) >= fB || !z13) ? 1 : 3;
        if (Math.abs(rectA.right - f12) < fB && z13) {
            i12 |= 4;
        }
        if (Math.abs(rectA.top - f13) < fB && z12) {
            i12 |= 8;
        }
        if (Math.abs(rectA.bottom - f13) < fB && z12) {
            i12 |= 16;
        }
        if (i12 == 1 && rectA.contains((int) f12, (int) f13)) {
            return 32;
        }
        return i12;
    }

    public final Rect e(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367978974")) {
            return (Rect) iSurgeon.surgeon$dispatch("367978974", new Object[]{this, Float.valueOf(f12)});
        }
        RectF rectF = this.f26569a;
        return new Rect((int) (rectF.left * f12), (int) (rectF.top * f12), (int) (rectF.right * f12), (int) (rectF.bottom * f12));
    }

    public final void f(float f12, float f13, int i12) {
        int i13 = this.f26589u;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948071046")) {
            iSurgeon.surgeon$dispatch("1948071046", new Object[]{this, Integer.valueOf(i12), Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        Rect rectA = a();
        CropImageView cropImageView = this.f26577i;
        if (i12 == 32) {
            float fWidth = (this.f26569a.width() / rectA.width()) * f12;
            float fHeight = (this.f26569a.height() / rectA.height()) * f13;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1079158803")) {
                iSurgeon2.surgeon$dispatch("1079158803", new Object[]{this, Float.valueOf(fWidth), Float.valueOf(fHeight)});
                return;
            }
            Rect rect = new Rect(this.f26570b);
            this.f26569a.offset(fWidth, fHeight);
            RectF rectF = this.f26569a;
            rectF.offset(Math.max(0.0f, this.f26572d.left - rectF.left), Math.max(0.0f, this.f26572d.top - this.f26569a.top));
            RectF rectF2 = this.f26569a;
            rectF2.offset(Math.min(0.0f, this.f26572d.right - rectF2.right), Math.min(0.0f, this.f26572d.bottom - this.f26569a.bottom));
            Rect rectA2 = a();
            this.f26570b = rectA2;
            rect.union(rectA2);
            int i14 = -((int) this.f26585q);
            rect.inset(i14, i14);
            cropImageView.invalidate(rect);
            return;
        }
        if ((i12 & 6) == 0) {
            f12 = 0.0f;
        }
        if ((i12 & 24) == 0) {
            f13 = 0.0f;
        }
        float fWidth2 = (this.f26569a.width() / rectA.width()) * f12;
        float fHeight2 = (this.f26569a.height() / rectA.height()) * f13;
        if (!this.f26583o) {
            float f14 = ((i12 & 2) != 0 ? 1 : 0) * fWidth2;
            float f15 = ((i12 & 8) != 0 ? 1 : 0) * fHeight2;
            float f16 = ((i12 & 4) != 0 ? 1 : 0) * fWidth2;
            float f17 = ((i12 & 16) != 0 ? 1 : 0) * fHeight2;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1566492847")) {
                iSurgeon3.surgeon$dispatch("-1566492847", new Object[]{this, Float.valueOf(f14), Float.valueOf(f15), Float.valueOf(f16), Float.valueOf(f17)});
                return;
            }
            RectF rectF3 = new RectF(this.f26569a);
            float f18 = rectF3.left + f14;
            rectF3.left = f18;
            rectF3.top += f15;
            float f19 = rectF3.right + f16;
            rectF3.right = f19;
            rectF3.bottom += f17;
            if (f18 + (i13 * 2) > f19) {
                if (Math.abs(f14) > 0.0f) {
                    rectF3.left = rectF3.right - (i13 * 2);
                } else {
                    rectF3.right = rectF3.left + (i13 * 2);
                }
            }
            if (rectF3.top + (i13 * 2) > rectF3.bottom) {
                if (Math.abs(f15) > 0.0f) {
                    rectF3.top = rectF3.bottom - (i13 * 2);
                } else {
                    rectF3.bottom = rectF3.top + (i13 * 2);
                }
            }
            float f22 = rectF3.left;
            RectF rectF4 = this.f26572d;
            float f23 = rectF4.left;
            if (f22 < f23) {
                rectF3.left = f23;
            } else {
                float f24 = rectF3.right;
                float f25 = rectF4.right;
                if (f24 > f25) {
                    rectF3.right = f25;
                }
            }
            float f26 = rectF3.top;
            float f27 = rectF4.top;
            if (f26 < f27) {
                rectF3.top = f27;
            } else {
                float f28 = rectF3.bottom;
                float f29 = rectF4.bottom;
                if (f28 > f29) {
                    rectF3.bottom = f29;
                }
            }
            this.f26569a.set(rectF3);
            this.f26570b = a();
            cropImageView.invalidate();
            return;
        }
        float fWidth3 = ((i12 & 2) != 0 ? -1 : 1) * fWidth2;
        float fHeight3 = ((i12 & 8) == 0 ? 1 : -1) * fHeight2;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-540481135")) {
            iSurgeon4.surgeon$dispatch("-540481135", new Object[]{this, Float.valueOf(fWidth3), Float.valueOf(fHeight3)});
            return;
        }
        if (this.f26583o) {
            if (fWidth3 != 0.0f) {
                fHeight3 = fWidth3 / this.f26584p;
            } else if (fHeight3 != 0.0f) {
                fWidth3 = fHeight3 * this.f26584p;
            }
        }
        RectF rectF5 = new RectF(this.f26569a);
        if (fWidth3 > 0.0f && (fWidth3 * 2.0f) + rectF5.width() > this.f26572d.width()) {
            fWidth3 = (this.f26572d.width() - rectF5.width()) / 2.0f;
            if (this.f26583o) {
                fHeight3 = fWidth3 / this.f26584p;
            }
        }
        if (fHeight3 > 0.0f && (fHeight3 * 2.0f) + rectF5.height() > this.f26572d.height()) {
            fHeight3 = (this.f26572d.height() - rectF5.height()) / 2.0f;
            if (this.f26583o) {
                fWidth3 = this.f26584p * fHeight3;
            }
        }
        rectF5.inset(-fWidth3, -fHeight3);
        if (rectF5.width() < 25.0f) {
            rectF5.inset((-(25.0f - rectF5.width())) / 2.0f, 0.0f);
        }
        float f32 = this.f26583o ? 25.0f / this.f26584p : 25.0f;
        if (rectF5.height() < f32) {
            rectF5.inset(0.0f, (-(f32 - rectF5.height())) / 2.0f);
        }
        float f33 = rectF5.left;
        RectF rectF6 = this.f26572d;
        float f34 = rectF6.left;
        if (f33 < f34) {
            rectF5.offset(f34 - f33, 0.0f);
        } else {
            float f35 = rectF5.right;
            float f36 = rectF6.right;
            if (f35 > f36) {
                rectF5.offset(-(f35 - f36), 0.0f);
            }
        }
        float f37 = rectF5.top;
        RectF rectF7 = this.f26572d;
        float f38 = rectF7.top;
        if (f37 < f38) {
            rectF5.offset(0.0f, f38 - f37);
        } else {
            float f39 = rectF5.bottom;
            float f40 = rectF7.bottom;
            if (f39 > f40) {
                rectF5.offset(0.0f, -(f39 - f40));
            }
        }
        this.f26569a.set(rectF5);
        this.f26570b = a();
        cropImageView.invalidate();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329096640")) {
            iSurgeon.surgeon$dispatch("1329096640", new Object[]{this});
        } else {
            this.f26570b = a();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2030104465")) {
            iSurgeon.surgeon$dispatch("-2030104465", new Object[]{this, Boolean.TRUE});
        } else {
            this.f26587s = true;
        }
    }

    public final void i(ModifyMode modifyMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827672898")) {
            iSurgeon.surgeon$dispatch("1827672898", new Object[]{this, modifyMode});
        } else if (modifyMode != this.f26581m) {
            this.f26581m = modifyMode;
            this.f26577i.invalidate();
        }
    }

    public final void j(Matrix matrix, Rect rect, RectF rectF, boolean z12) {
        int i12 = this.f26579k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1081707692")) {
            iSurgeon.surgeon$dispatch("-1081707692", new Object[]{this, matrix, rect, rectF, Boolean.valueOf(z12)});
            return;
        }
        this.f26571c = new Matrix(matrix);
        this.f26569a = rectF;
        this.f26572d = new RectF(rect);
        this.f26583o = z12;
        this.f26584p = this.f26569a.width() / this.f26569a.height();
        this.f26570b = a();
        this.f26573e.setARGB(125, 0, 0, 0);
        Paint paint = this.f26574f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.f26586r = b(2.0f);
        Paint paint2 = this.f26576h;
        paint2.setColor(i12);
        paint2.setAntiAlias(true);
        this.f26585q = b(6.0f);
        Paint paint3 = this.f26575g;
        paint3.setColor(i12);
        paint3.setAlpha(150);
        paint3.setAntiAlias(true);
        this.f26581m = ModifyMode.None;
    }
}
