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
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HighlightView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public RectF a;
    public Rect b;
    public Matrix c;
    public RectF d;
    public final CropImageView i;
    public final boolean j;
    public final int k;
    public final HandleMode n;
    public boolean o;
    public float p;
    public float q;
    public float r;
    public boolean s;
    public final int t;
    public final int u;
    public final Paint e = new Paint();
    public final Paint f = new Paint();
    public final Paint g = new Paint();
    public final Paint h = new Paint();
    public final HandleDrawMode l = HandleDrawMode.Rect;
    public ModifyMode m = ModifyMode.None;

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
        this.n = HandleMode.Changing;
        this.i = cropImageView;
        Context context = cropImageView.getContext();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960316833")) {
            iSurgeon.surgeon$dispatch("-1960316833", new Object[]{this, context});
            return;
        }
        this.j = true;
        this.k = -1;
        this.n = HandleMode.Always;
        this.t = (int) b(4.0f);
        this.u = (int) b(20.0f);
    }

    public final Rect a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001907401")) {
            return (Rect) iSurgeon.surgeon$dispatch("-1001907401", new Object[]{this});
        }
        RectF rectF = this.a;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.c.mapRect(rectF2);
        return new Rect(Math.round(rectF2.left), Math.round(rectF2.top), Math.round(rectF2.right), Math.round(rectF2.bottom));
    }

    public final float b(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1000766020") ? ((Float) iSurgeon.surgeon$dispatch("1000766020", new Object[]{this, Float.valueOf(f)})).floatValue() : f * this.i.getResources().getDisplayMetrics().density;
    }

    public final void c(Canvas canvas) {
        Canvas canvas2 = canvas;
        int i = this.t;
        int i2 = this.u;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575707566")) {
            iSurgeon.surgeon$dispatch("575707566", new Object[]{this, canvas2});
            return;
        }
        canvas.save();
        Path path = new Path();
        Paint paint = this.f;
        paint.setStrokeWidth(this.r);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-704372415") ? ((Boolean) iSurgeon2.surgeon$dispatch("-704372415", new Object[]{this})).booleanValue() : this.s)) {
            paint.setColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
            canvas.drawRect(this.b, paint);
            return;
        }
        Rect rect = new Rect();
        this.i.getDrawingRect(rect);
        path.addRect(new RectF(this.b), Path.Direction.CW);
        paint.setColor(this.k);
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon3, "-222603895") ? ((Boolean) iSurgeon3.surgeon$dispatch("-222603895", new Object[]{this, canvas2})).booleanValue() : true;
        Paint paint2 = this.e;
        if (zBooleanValue) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawRect(rect, paint2);
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1400627015")) {
                iSurgeon4.surgeon$dispatch("-1400627015", new Object[]{this, canvas2});
            } else {
                canvas2.drawRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, canvas.getWidth(), this.b.top, paint2);
                canvas.drawRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.b.bottom, canvas.getWidth(), canvas.getHeight(), paint2);
                Rect rect2 = this.b;
                canvas.drawRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, rect2.top, rect2.left, rect2.bottom, paint2);
                Rect rect3 = this.b;
                canvas2 = canvas;
                canvas2.drawRect(rect3.right, rect3.top, canvas.getWidth(), this.b.bottom, paint2);
            }
        }
        canvas.restore();
        canvas.drawPath(path, paint);
        if (this.j) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "207082810")) {
                iSurgeon5.surgeon$dispatch("207082810", new Object[]{this, canvas2});
            } else {
                Paint paint3 = this.g;
                paint3.setStrokeWidth(b(1.0f));
                Rect rect4 = this.b;
                int i3 = rect4.right;
                int i4 = rect4.left;
                float f = (i3 - i4) / 3;
                int i5 = rect4.bottom;
                int i6 = rect4.top;
                float f2 = (i5 - i6) / 3;
                float f3 = i4 + f;
                canvas2.drawLine(f3, i6, f3, i5, paint3);
                Rect rect5 = this.b;
                float f4 = rect5.left + (f * 2.0f);
                canvas.drawLine(f4, rect5.top, f4, rect5.bottom, paint3);
                Rect rect6 = this.b;
                float f5 = rect6.left;
                float f6 = rect6.top + f2;
                canvas.drawLine(f5, f6, rect6.right, f6, paint3);
                Rect rect7 = this.b;
                float f7 = rect7.left;
                float f8 = rect7.top + (f2 * 2.0f);
                float f9 = rect7.right;
                canvas2 = canvas;
                canvas2.drawLine(f7, f8, f9, f8, paint3);
            }
        }
        HandleMode handleMode = this.n;
        if (handleMode == HandleMode.Always || (handleMode == HandleMode.Changing && this.m == ModifyMode.Grow)) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1227968419")) {
                iSurgeon6.surgeon$dispatch("-1227968419", new Object[]{this, canvas2});
                return;
            }
            HandleDrawMode handleDrawMode = HandleDrawMode.Circle;
            Paint paint4 = this.h;
            if (this.l == handleDrawMode) {
                paint4.setStyle(Paint.Style.FILL);
                Rect rect8 = this.b;
                int i7 = rect8.left;
                int iA = androidx.appcompat.widget.a.a(rect8.right, i7, 2, i7);
                int i8 = rect8.top;
                float fA = androidx.appcompat.widget.a.a(rect8.bottom, i8, 2, i8);
                canvas.drawCircle(i7, fA, this.q, paint4);
                float f11 = iA;
                canvas.drawCircle(f11, this.b.top, this.q, paint4);
                canvas.drawCircle(this.b.right, fA, this.q, paint4);
                canvas.drawCircle(f11, this.b.bottom, this.q, paint4);
                return;
            }
            paint4.setStyle(Paint.Style.STROKE);
            paint4.setStrokeWidth(i);
            int i9 = i / 2;
            Rect rect9 = this.b;
            float f12 = rect9.left + i9;
            int i11 = rect9.top;
            canvas2.drawLine(f12, i11, f12, i11 + i2, paint4);
            Rect rect10 = this.b;
            int i12 = rect10.left;
            float f13 = rect10.top + i9;
            canvas.drawLine(i12, f13, i12 + i2, f13, paint4);
            Rect rect11 = this.b;
            int i13 = rect11.right;
            float f14 = rect11.top + i9;
            canvas.drawLine(i13, f14, i13 - i2, f14, paint4);
            Rect rect12 = this.b;
            float f15 = rect12.right - i9;
            int i14 = rect12.top;
            canvas.drawLine(f15, i14, f15, i14 + i2, paint4);
            Rect rect13 = this.b;
            float f16 = rect13.left + i9;
            int i15 = rect13.bottom;
            canvas.drawLine(f16, i15, f16, i15 - i2, paint4);
            Rect rect14 = this.b;
            int i16 = rect14.left;
            float f17 = rect14.bottom - i9;
            canvas.drawLine(i16, f17, i16 + i2, f17, paint4);
            Rect rect15 = this.b;
            float f18 = rect15.right - i9;
            int i17 = rect15.bottom;
            canvas.drawLine(f18, i17, f18, i17 - i2, paint4);
            Rect rect16 = this.b;
            int i18 = rect16.right;
            float f19 = rect16.bottom - i9;
            canvas.drawLine(i18, f19, i18 - i2, f19, paint4);
        }
    }

    public final int d(float f, float f2) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1368909009")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1368909009", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)})).intValue();
        }
        Rect rectA = a();
        float fB = b(15.0f);
        boolean z2 = f2 >= ((float) rectA.top) - fB && f2 < ((float) rectA.bottom) + fB;
        float f3 = rectA.left;
        if (f >= f3 - fB && f < rectA.right + fB) {
            z = true;
        }
        int i = (Math.abs(f3 - f) >= fB || !z2) ? 1 : 3;
        if (Math.abs(rectA.right - f) < fB && z2) {
            i |= 4;
        }
        if (Math.abs(rectA.top - f2) < fB && z) {
            i |= 8;
        }
        if (Math.abs(rectA.bottom - f2) < fB && z) {
            i |= 16;
        }
        if (i == 1 && rectA.contains((int) f, (int) f2)) {
            return 32;
        }
        return i;
    }

    public final Rect e(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367978974")) {
            return (Rect) iSurgeon.surgeon$dispatch("367978974", new Object[]{this, Float.valueOf(f)});
        }
        RectF rectF = this.a;
        return new Rect((int) (rectF.left * f), (int) (rectF.top * f), (int) (rectF.right * f), (int) (rectF.bottom * f));
    }

    public final void f(float f, float f2, int i) {
        int i2 = this.u;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948071046")) {
            iSurgeon.surgeon$dispatch("1948071046", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        Rect rectA = a();
        CropImageView cropImageView = this.i;
        if (i == 32) {
            float fWidth = (this.a.width() / rectA.width()) * f;
            float fHeight = (this.a.height() / rectA.height()) * f2;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1079158803")) {
                iSurgeon2.surgeon$dispatch("1079158803", new Object[]{this, Float.valueOf(fWidth), Float.valueOf(fHeight)});
                return;
            }
            Rect rect = new Rect(this.b);
            this.a.offset(fWidth, fHeight);
            RectF rectF = this.a;
            rectF.offset(Math.max(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.d.left - rectF.left), Math.max(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.d.top - this.a.top));
            RectF rectF2 = this.a;
            rectF2.offset(Math.min(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.d.right - rectF2.right), Math.min(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.d.bottom - this.a.bottom));
            Rect rectA2 = a();
            this.b = rectA2;
            rect.union(rectA2);
            int i3 = -((int) this.q);
            rect.inset(i3, i3);
            cropImageView.invalidate(rect);
            return;
        }
        if ((i & 6) == 0) {
            f = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        }
        if ((i & 24) == 0) {
            f2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        }
        float fWidth2 = (this.a.width() / rectA.width()) * f;
        float fHeight2 = (this.a.height() / rectA.height()) * f2;
        if (!this.o) {
            float f3 = ((i & 2) != 0 ? 1 : 0) * fWidth2;
            float f4 = ((i & 8) != 0 ? 1 : 0) * fHeight2;
            float f5 = ((i & 4) != 0 ? 1 : 0) * fWidth2;
            float f6 = ((i & 16) != 0 ? 1 : 0) * fHeight2;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1566492847")) {
                iSurgeon3.surgeon$dispatch("-1566492847", new Object[]{this, Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), Float.valueOf(f6)});
                return;
            }
            RectF rectF3 = new RectF(this.a);
            float f7 = rectF3.left + f3;
            rectF3.left = f7;
            rectF3.top += f4;
            float f8 = rectF3.right + f5;
            rectF3.right = f8;
            rectF3.bottom += f6;
            if (f7 + (i2 * 2) > f8) {
                if (Math.abs(f3) > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    rectF3.left = rectF3.right - (i2 * 2);
                } else {
                    rectF3.right = rectF3.left + (i2 * 2);
                }
            }
            if (rectF3.top + (i2 * 2) > rectF3.bottom) {
                if (Math.abs(f4) > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    rectF3.top = rectF3.bottom - (i2 * 2);
                } else {
                    rectF3.bottom = rectF3.top + (i2 * 2);
                }
            }
            float f9 = rectF3.left;
            RectF rectF4 = this.d;
            float f11 = rectF4.left;
            if (f9 < f11) {
                rectF3.left = f11;
            } else {
                float f12 = rectF3.right;
                float f13 = rectF4.right;
                if (f12 > f13) {
                    rectF3.right = f13;
                }
            }
            float f14 = rectF3.top;
            float f15 = rectF4.top;
            if (f14 < f15) {
                rectF3.top = f15;
            } else {
                float f16 = rectF3.bottom;
                float f17 = rectF4.bottom;
                if (f16 > f17) {
                    rectF3.bottom = f17;
                }
            }
            this.a.set(rectF3);
            this.b = a();
            cropImageView.invalidate();
            return;
        }
        float fWidth3 = ((i & 2) != 0 ? -1 : 1) * fWidth2;
        float fHeight3 = ((i & 8) == 0 ? 1 : -1) * fHeight2;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-540481135")) {
            iSurgeon4.surgeon$dispatch("-540481135", new Object[]{this, Float.valueOf(fWidth3), Float.valueOf(fHeight3)});
            return;
        }
        if (this.o) {
            if (fWidth3 != CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                fHeight3 = fWidth3 / this.p;
            } else if (fHeight3 != CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                fWidth3 = fHeight3 * this.p;
            }
        }
        RectF rectF5 = new RectF(this.a);
        if (fWidth3 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT && (fWidth3 * 2.0f) + rectF5.width() > this.d.width()) {
            fWidth3 = (this.d.width() - rectF5.width()) / 2.0f;
            if (this.o) {
                fHeight3 = fWidth3 / this.p;
            }
        }
        if (fHeight3 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT && (fHeight3 * 2.0f) + rectF5.height() > this.d.height()) {
            fHeight3 = (this.d.height() - rectF5.height()) / 2.0f;
            if (this.o) {
                fWidth3 = this.p * fHeight3;
            }
        }
        rectF5.inset(-fWidth3, -fHeight3);
        if (rectF5.width() < 25.0f) {
            rectF5.inset((-(25.0f - rectF5.width())) / 2.0f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
        float f18 = this.o ? 25.0f / this.p : 25.0f;
        if (rectF5.height() < f18) {
            rectF5.inset(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, (-(f18 - rectF5.height())) / 2.0f);
        }
        float f19 = rectF5.left;
        RectF rectF6 = this.d;
        float f21 = rectF6.left;
        if (f19 < f21) {
            rectF5.offset(f21 - f19, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        } else {
            float f22 = rectF5.right;
            float f23 = rectF6.right;
            if (f22 > f23) {
                rectF5.offset(-(f22 - f23), CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
        }
        float f24 = rectF5.top;
        RectF rectF7 = this.d;
        float f25 = rectF7.top;
        if (f24 < f25) {
            rectF5.offset(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f25 - f24);
        } else {
            float f26 = rectF5.bottom;
            float f27 = rectF7.bottom;
            if (f26 > f27) {
                rectF5.offset(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, -(f26 - f27));
            }
        }
        this.a.set(rectF5);
        this.b = a();
        cropImageView.invalidate();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329096640")) {
            iSurgeon.surgeon$dispatch("1329096640", new Object[]{this});
        } else {
            this.b = a();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2030104465")) {
            iSurgeon.surgeon$dispatch("-2030104465", new Object[]{this, Boolean.TRUE});
        } else {
            this.s = true;
        }
    }

    public final void i(ModifyMode modifyMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827672898")) {
            iSurgeon.surgeon$dispatch("1827672898", new Object[]{this, modifyMode});
        } else if (modifyMode != this.m) {
            this.m = modifyMode;
            this.i.invalidate();
        }
    }

    public final void j(Matrix matrix, Rect rect, RectF rectF, boolean z) {
        int i = this.k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1081707692")) {
            iSurgeon.surgeon$dispatch("-1081707692", new Object[]{this, matrix, rect, rectF, Boolean.valueOf(z)});
            return;
        }
        this.c = new Matrix(matrix);
        this.a = rectF;
        this.d = new RectF(rect);
        this.o = z;
        this.p = this.a.width() / this.a.height();
        this.b = a();
        this.e.setARGB(SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, 0, 0, 0);
        Paint paint = this.f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.r = b(2.0f);
        Paint paint2 = this.h;
        paint2.setColor(i);
        paint2.setAntiAlias(true);
        this.q = b(6.0f);
        Paint paint3 = this.g;
        paint3.setColor(i);
        paint3.setAlpha(SecExceptionCode.SEC_ERROR_INIT_NO_ANNOTATION);
        paint3.setAntiAlias(true);
        this.m = ModifyMode.None;
    }
}
