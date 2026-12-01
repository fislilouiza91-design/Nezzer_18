package t2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.felin.optional.gestrueimageview.GestureImageView;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import n1.i;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends t2.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PorterDuff.Mode f16004j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f16005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f16006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f16007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f16010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f16011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f16012i;

    public static class a extends e {
    }

    public static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n1.d f16013d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n1.d f16015f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f16014e = 0.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f16016g = 1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f16017h = 1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f16018i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f16019j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f16020k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Paint.Cap f16021l = Paint.Cap.BUTT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Paint.Join f16022m = Paint.Join.MITER;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f16023n = 4.0f;

        @Override // t2.h.d
        public final boolean a() {
            return this.f16015f.b() || this.f16013d.b();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        @Override // t2.h.d
        public final boolean b(int[] iArr) {
            boolean z10;
            n1.d dVar = this.f16015f;
            boolean z11 = false;
            if (dVar.b()) {
                ColorStateList colorStateList = dVar.f14779b;
                int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
                if (colorForState != dVar.f14780c) {
                    dVar.f14780c = colorForState;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            n1.d dVar2 = this.f16013d;
            if (dVar2.b()) {
                ColorStateList colorStateList2 = dVar2.f14779b;
                int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                if (colorForState2 != dVar2.f14780c) {
                    dVar2.f14780c = colorForState2;
                    z11 = true;
                }
            }
            return z10 | z11;
        }

        public float getFillAlpha() {
            return this.f16017h;
        }

        @ColorInt
        public int getFillColor() {
            return this.f16015f.f14780c;
        }

        public float getStrokeAlpha() {
            return this.f16016g;
        }

        @ColorInt
        public int getStrokeColor() {
            return this.f16013d.f14780c;
        }

        public float getStrokeWidth() {
            return this.f16014e;
        }

        public float getTrimPathEnd() {
            return this.f16019j;
        }

        public float getTrimPathOffset() {
            return this.f16020k;
        }

        public float getTrimPathStart() {
            return this.f16018i;
        }

        public void setFillAlpha(float f10) {
            this.f16017h = f10;
        }

        public void setFillColor(int i10) {
            this.f16015f.f14780c = i10;
        }

        public void setStrokeAlpha(float f10) {
            this.f16016g = f10;
        }

        public void setStrokeColor(int i10) {
            this.f16013d.f14780c = i10;
        }

        public void setStrokeWidth(float f10) {
            this.f16014e = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f16019j = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f16020k = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f16018i = f10;
        }
    }

    public static abstract class d {
        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    public static class g extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f f16055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f16056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f16057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f16058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f16059f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f16060g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f16061h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f16062i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f16063j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f16064k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Paint f16065l;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f16054a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new h(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(Resources resources) {
            return new h(this);
        }
    }

    public h() {
        this.f16009f = true;
        this.f16010g = new float[9];
        this.f16011h = new Matrix();
        this.f16012i = new Rect();
        g gVar = new g();
        gVar.f16056c = null;
        gVar.f16057d = f16004j;
        gVar.f16055b = new f();
        this.f16005b = gVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f16003a;
        if (drawable == null) {
            return false;
        }
        p1.a.b.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f16012i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f16007d;
        if (colorFilter == null) {
            colorFilter = this.f16006c;
        }
        Matrix matrix = this.f16011h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f16010g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && p1.a.b(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        g gVar = this.f16005b;
        Bitmap bitmap = gVar.f16059f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != gVar.f16059f.getHeight()) {
            gVar.f16059f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            gVar.f16064k = true;
        }
        if (this.f16009f) {
            g gVar2 = this.f16005b;
            if (gVar2.f16064k || gVar2.f16060g != gVar2.f16056c || gVar2.f16061h != gVar2.f16057d || gVar2.f16063j != gVar2.f16058e || gVar2.f16062i != gVar2.f16055b.getRootAlpha()) {
                g gVar3 = this.f16005b;
                gVar3.f16059f.eraseColor(0);
                Canvas canvas2 = new Canvas(gVar3.f16059f);
                f fVar = gVar3.f16055b;
                fVar.a(fVar.f16045g, f.f16038p, canvas2, iMin, iMin2);
                g gVar4 = this.f16005b;
                gVar4.f16060g = gVar4.f16056c;
                gVar4.f16061h = gVar4.f16057d;
                gVar4.f16062i = gVar4.f16055b.getRootAlpha();
                gVar4.f16063j = gVar4.f16058e;
                gVar4.f16064k = false;
            }
        } else {
            g gVar5 = this.f16005b;
            gVar5.f16059f.eraseColor(0);
            Canvas canvas3 = new Canvas(gVar5.f16059f);
            f fVar2 = gVar5.f16055b;
            fVar2.a(fVar2.f16045g, f.f16038p, canvas3, iMin, iMin2);
        }
        g gVar6 = this.f16005b;
        if (gVar6.f16055b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (gVar6.f16065l == null) {
                Paint paint2 = new Paint();
                gVar6.f16065l = paint2;
                paint2.setFilterBitmap(true);
            }
            gVar6.f16065l.setAlpha(gVar6.f16055b.getRootAlpha());
            gVar6.f16065l.setColorFilter(colorFilter);
            paint = gVar6.f16065l;
        }
        canvas.drawBitmap(gVar6.f16059f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f16003a;
        return drawable != null ? p1.a.C0174a.a(drawable) : this.f16005b.f16055b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f16005b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f16003a;
        return drawable != null ? p1.a.b.c(drawable) : this.f16007d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f16003a != null && Build.VERSION.SDK_INT >= 24) {
            return new C0193h(this.f16003a.getConstantState());
        }
        this.f16005b.f16054a = getChangingConfigurations();
        return this.f16005b;
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f16005b.f16055b.f16047i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f16005b.f16055b.f16046h;
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public float getPixelSize() {
        f fVar;
        g gVar = this.f16005b;
        if (gVar == null || (fVar = gVar.f16055b) == null) {
            return 1.0f;
        }
        float f10 = fVar.f16046h;
        if (f10 == 0.0f) {
            return 1.0f;
        }
        float f11 = fVar.f16047i;
        if (f11 == 0.0f) {
            return 1.0f;
        }
        float f12 = fVar.f16049k;
        if (f12 == 0.0f) {
            return 1.0f;
        }
        float f13 = fVar.f16048j;
        if (f13 == 0.0f) {
            return 1.0f;
        }
        return Math.min(f13 / f10, f12 / f11);
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f16003a;
        return drawable != null ? p1.a.C0174a.d(drawable) : this.f16005b.f16058e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        g gVar = this.f16005b;
        if (gVar == null) {
            return false;
        }
        f fVar = gVar.f16055b;
        if (fVar.f16052n == null) {
            fVar.f16052n = Boolean.valueOf(fVar.f16045g.a());
        }
        if (fVar.f16052n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f16005b.f16056c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f16008e && super.mutate() == this) {
            g gVar = this.f16005b;
            g gVar2 = new g();
            gVar2.f16056c = null;
            gVar2.f16057d = f16004j;
            if (gVar != null) {
                gVar2.f16054a = gVar.f16054a;
                f fVar = new f(gVar.f16055b);
                gVar2.f16055b = fVar;
                if (gVar.f16055b.f16043e != null) {
                    fVar.f16043e = new Paint(gVar.f16055b.f16043e);
                }
                if (gVar.f16055b.f16042d != null) {
                    gVar2.f16055b.f16042d = new Paint(gVar.f16055b.f16042d);
                }
                gVar2.f16056c = gVar.f16056c;
                gVar2.f16057d = gVar.f16057d;
                gVar2.f16058e = gVar.f16058e;
            }
            this.f16005b = gVar2;
            this.f16008e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        g gVar = this.f16005b;
        ColorStateList colorStateList = gVar.f16056c;
        if (colorStateList == null || (mode = gVar.f16057d) == null) {
            z10 = false;
        } else {
            this.f16006c = a(colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        f fVar = gVar.f16055b;
        if (fVar.f16052n == null) {
            fVar.f16052n = Boolean.valueOf(fVar.f16045g.a());
        }
        if (fVar.f16052n.booleanValue()) {
            boolean zB = gVar.f16055b.f16045g.b(iArr);
            gVar.f16064k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    public void setAllowCaching(boolean z10) {
        this.f16009f = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f16005b.f16055b.getRootAlpha() != i10) {
            this.f16005b.f16055b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.C0174a.e(drawable, z10);
        } else {
            this.f16005b.f16058e = z10;
        }
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f16007d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // t2.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.g(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.h(drawable, colorStateList);
            return;
        }
        g gVar = this.f16005b;
        if (gVar.f16056c != colorStateList) {
            gVar.f16056c = colorStateList;
            this.f16006c = a(colorStateList, gVar.f16057d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.i(drawable, mode);
            return;
        }
        g gVar = this.f16005b;
        if (gVar.f16057d != mode) {
            gVar.f16057d = mode;
            this.f16006c = a(gVar.f16056c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f16003a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: t2.h$h, reason: collision with other inner class name */
    @RequiresApi(24)
    public static class C0193h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f16066a;

        public C0193h(Drawable.ConstantState constantState) {
            this.f16066a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            return this.f16066a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f16066a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            h hVar = new h();
            hVar.f16003a = (VectorDrawable) this.f16066a.newDrawable();
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            h hVar = new h();
            hVar.f16003a = (VectorDrawable) this.f16066a.newDrawable(resources);
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            h hVar = new h();
            hVar.f16003a = (VectorDrawable) this.f16066a.newDrawable(resources, theme);
            return hVar;
        }
    }

    public static abstract class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o1.d.a[] f16035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f16036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16037c;

        public e() {
            this.f16035a = null;
            this.f16037c = 0;
        }

        public o1.d.a[] getPathData() {
            return this.f16035a;
        }

        public String getPathName() {
            return this.f16036b;
        }

        public void setPathData(o1.d.a[] aVarArr) {
            if (!o1.d.a(this.f16035a, aVarArr)) {
                this.f16035a = o1.d.e(aVarArr);
                return;
            }
            o1.d.a[] aVarArr2 = this.f16035a;
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                aVarArr2[i10].f14920a = aVarArr[i10].f14920a;
                int i11 = 0;
                while (true) {
                    float[] fArr = aVarArr[i10].f14921b;
                    if (i11 < fArr.length) {
                        aVarArr2[i10].f14921b[i11] = fArr[i11];
                        i11++;
                    }
                }
            }
        }

        public e(e eVar) {
            this.f16035a = null;
            this.f16037c = 0;
            this.f16036b = eVar.f16036b;
            this.f16035a = o1.d.e(eVar.f16035a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        f fVar;
        int i10;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f16003a;
        if (drawable != null) {
            p1.a.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        g gVar = this.f16005b;
        gVar.f16055b = new f();
        TypedArray typedArrayD = i.d(resources, theme, attributeSet, t2.a.f15975a);
        g gVar2 = this.f16005b;
        f fVar2 = gVar2.f16055b;
        int i11 = !i.c(xmlPullParser, "tintMode") ? -1 : typedArrayD.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i11 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i11 != 5) {
            if (i11 != 9) {
                switch (i11) {
                    case JSONToken.LBRACKET /* 14 */:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        gVar2.f16057d = mode;
        ColorStateList colorStateListA = null;
        if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayD.getValue(1, typedValue);
            int i12 = typedValue.type;
            if (i12 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i12 >= 28 && i12 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayD.getResources();
                int resourceId = typedArrayD.getResourceId(1, 0);
                ThreadLocal<TypedValue> threadLocal = n1.c.f14777a;
                try {
                    colorStateListA = n1.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception unused) {
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            gVar2.f16056c = colorStateList;
        }
        boolean z10 = gVar2.f16058e;
        if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "autoMirrored") != null) {
            z10 = typedArrayD.getBoolean(5, z10);
        }
        gVar2.f16058e = z10;
        float f10 = fVar2.f16048j;
        if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "viewportWidth") != null) {
            f10 = typedArrayD.getFloat(7, f10);
        }
        fVar2.f16048j = f10;
        float f11 = fVar2.f16049k;
        if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "viewportHeight") != null) {
            f11 = typedArrayD.getFloat(8, f11);
        }
        fVar2.f16049k = f11;
        if (fVar2.f16048j <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f11 > 0.0f) {
            fVar2.f16046h = typedArrayD.getDimension(3, fVar2.f16046h);
            float dimension = typedArrayD.getDimension(2, fVar2.f16047i);
            fVar2.f16047i = dimension;
            if (fVar2.f16046h <= 0.0f) {
                throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = fVar2.getAlpha();
                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "alpha") != null) {
                    alpha = typedArrayD.getFloat(4, alpha);
                }
                fVar2.setAlpha(alpha);
                String string = typedArrayD.getString(0);
                if (string != null) {
                    fVar2.f16051m = string;
                    fVar2.f16053o.put(string, fVar2);
                }
                typedArrayD.recycle();
                gVar.f16054a = getChangingConfigurations();
                gVar.f16064k = true;
                g gVar3 = this.f16005b;
                f fVar3 = gVar3.f16055b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(fVar3.f16045g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z11 = true;
                for (int i13 = 1; eventType != i13 && (xmlPullParser.getDepth() >= depth || eventType != 3); i13 = 1) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        c cVar = (c) arrayDeque.peek();
                        boolean zEquals = "path".equals(name);
                        androidx.collection.a<String, Object> aVar = fVar3.f16053o;
                        fVar = fVar3;
                        i10 = depth;
                        if (zEquals) {
                            b bVar = new b();
                            TypedArray typedArrayD2 = i.d(resources, theme, attributeSet, t2.a.f15977c);
                            if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "pathData") != null) {
                                String string2 = typedArrayD2.getString(0);
                                if (string2 != null) {
                                    bVar.f16036b = string2;
                                }
                                String string3 = typedArrayD2.getString(2);
                                if (string3 != null) {
                                    bVar.f16035a = o1.d.c(string3);
                                }
                                bVar.f16015f = i.a(typedArrayD2, xmlPullParser, theme, "fillColor", 1);
                                float f12 = bVar.f16017h;
                                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "fillAlpha") != null) {
                                    f12 = typedArrayD2.getFloat(12, f12);
                                }
                                bVar.f16017h = f12;
                                int i14 = xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "strokeLineCap") != null ? typedArrayD2.getInt(8, -1) : -1;
                                Paint.Cap cap2 = bVar.f16021l;
                                if (i14 == 0) {
                                    cap = Paint.Cap.BUTT;
                                } else if (i14 != 1) {
                                    cap = i14 != 2 ? cap2 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                bVar.f16021l = cap;
                                int i15 = xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "strokeLineJoin") != null ? typedArrayD2.getInt(9, -1) : -1;
                                Paint.Join join2 = bVar.f16022m;
                                if (i15 == 0) {
                                    join = Paint.Join.MITER;
                                } else if (i15 != 1) {
                                    join = i15 != 2 ? join2 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                bVar.f16022m = join;
                                float f13 = bVar.f16023n;
                                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "strokeMiterLimit") != null) {
                                    f13 = typedArrayD2.getFloat(10, f13);
                                }
                                bVar.f16023n = f13;
                                bVar.f16013d = i.a(typedArrayD2, xmlPullParser, theme, "strokeColor", 3);
                                float f14 = bVar.f16016g;
                                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "strokeAlpha") != null) {
                                    f14 = typedArrayD2.getFloat(11, f14);
                                }
                                bVar.f16016g = f14;
                                float f15 = bVar.f16014e;
                                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "strokeWidth") != null) {
                                    f15 = typedArrayD2.getFloat(4, f15);
                                }
                                bVar.f16014e = f15;
                                float f16 = bVar.f16019j;
                                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "trimPathEnd") != null) {
                                    f16 = typedArrayD2.getFloat(6, f16);
                                }
                                bVar.f16019j = f16;
                                float f17 = bVar.f16020k;
                                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "trimPathOffset") != null) {
                                    f17 = typedArrayD2.getFloat(7, f17);
                                }
                                bVar.f16020k = f17;
                                float f18 = bVar.f16018i;
                                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "trimPathStart") != null) {
                                    f18 = typedArrayD2.getFloat(5, f18);
                                }
                                bVar.f16018i = f18;
                                int i16 = bVar.f16037c;
                                if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "fillType") != null) {
                                    i16 = typedArrayD2.getInt(13, i16);
                                }
                                bVar.f16037c = i16;
                            }
                            typedArrayD2.recycle();
                            cVar.f16025b.add(bVar);
                            if (bVar.getPathName() != null) {
                                aVar.put(bVar.getPathName(), bVar);
                            }
                            gVar3.f16054a = gVar3.f16054a;
                            z11 = false;
                        } else if ("clip-path".equals(name)) {
                            a aVar2 = new a();
                            if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "pathData") != null) {
                                TypedArray typedArrayD3 = i.d(resources, theme, attributeSet, t2.a.f15978d);
                                String string4 = typedArrayD3.getString(0);
                                if (string4 != null) {
                                    aVar2.f16036b = string4;
                                }
                                String string5 = typedArrayD3.getString(1);
                                if (string5 != null) {
                                    aVar2.f16035a = o1.d.c(string5);
                                }
                                aVar2.f16037c = !i.c(xmlPullParser, "fillType") ? 0 : typedArrayD3.getInt(2, 0);
                                typedArrayD3.recycle();
                            }
                            cVar.f16025b.add(aVar2);
                            if (aVar2.getPathName() != null) {
                                aVar.put(aVar2.getPathName(), aVar2);
                            }
                            gVar3.f16054a = gVar3.f16054a;
                        } else if ("group".equals(name)) {
                            c cVar2 = new c();
                            TypedArray typedArrayD4 = i.d(resources, theme, attributeSet, t2.a.f15976b);
                            float f19 = cVar2.f16026c;
                            if (i.c(xmlPullParser, "rotation")) {
                                f19 = typedArrayD4.getFloat(5, f19);
                            }
                            cVar2.f16026c = f19;
                            cVar2.f16027d = typedArrayD4.getFloat(1, cVar2.f16027d);
                            cVar2.f16028e = typedArrayD4.getFloat(2, cVar2.f16028e);
                            float f20 = cVar2.f16029f;
                            if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "scaleX") != null) {
                                f20 = typedArrayD4.getFloat(3, f20);
                            }
                            cVar2.f16029f = f20;
                            float f21 = cVar2.f16030g;
                            if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "scaleY") != null) {
                                f21 = typedArrayD4.getFloat(4, f21);
                            }
                            cVar2.f16030g = f21;
                            float f22 = cVar2.f16031h;
                            if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "translateX") != null) {
                                f22 = typedArrayD4.getFloat(6, f22);
                            }
                            cVar2.f16031h = f22;
                            float f23 = cVar2.f16032i;
                            if (xmlPullParser.getAttributeValue(GestureImageView.GLOBAL_NS, "translateY") != null) {
                                f23 = typedArrayD4.getFloat(7, f23);
                            }
                            cVar2.f16032i = f23;
                            String string6 = typedArrayD4.getString(0);
                            if (string6 != null) {
                                cVar2.f16034k = string6;
                            }
                            cVar2.c();
                            typedArrayD4.recycle();
                            cVar.f16025b.add(cVar2);
                            arrayDeque.push(cVar2);
                            if (cVar2.getGroupName() != null) {
                                aVar.put(cVar2.getGroupName(), cVar2);
                            }
                            gVar3.f16054a = gVar3.f16054a;
                        }
                    } else {
                        fVar = fVar3;
                        i10 = depth;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    fVar3 = fVar;
                    depth = i10;
                }
                if (!z11) {
                    this.f16006c = a(gVar.f16056c, gVar.f16057d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public static class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f16024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<d> f16025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f16026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f16027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f16028e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f16029f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f16030g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f16031h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f16032i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Matrix f16033j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f16034k;

        public c() {
            this.f16024a = new Matrix();
            this.f16025b = new ArrayList<>();
            this.f16026c = 0.0f;
            this.f16027d = 0.0f;
            this.f16028e = 0.0f;
            this.f16029f = 1.0f;
            this.f16030g = 1.0f;
            this.f16031h = 0.0f;
            this.f16032i = 0.0f;
            this.f16033j = new Matrix();
            this.f16034k = null;
        }

        @Override // t2.h.d
        public final boolean a() {
            int i10 = 0;
            while (true) {
                ArrayList<d> arrayList = this.f16025b;
                if (i10 >= arrayList.size()) {
                    return false;
                }
                if (arrayList.get(i10).a()) {
                    return true;
                }
                i10++;
            }
        }

        @Override // t2.h.d
        public final boolean b(int[] iArr) {
            int i10 = 0;
            boolean zB = false;
            while (true) {
                ArrayList<d> arrayList = this.f16025b;
                if (i10 >= arrayList.size()) {
                    return zB;
                }
                zB |= arrayList.get(i10).b(iArr);
                i10++;
            }
        }

        public final void c() {
            Matrix matrix = this.f16033j;
            matrix.reset();
            matrix.postTranslate(-this.f16027d, -this.f16028e);
            matrix.postScale(this.f16029f, this.f16030g);
            matrix.postRotate(this.f16026c, 0.0f, 0.0f);
            matrix.postTranslate(this.f16031h + this.f16027d, this.f16032i + this.f16028e);
        }

        public String getGroupName() {
            return this.f16034k;
        }

        public Matrix getLocalMatrix() {
            return this.f16033j;
        }

        public float getPivotX() {
            return this.f16027d;
        }

        public float getPivotY() {
            return this.f16028e;
        }

        public float getRotation() {
            return this.f16026c;
        }

        public float getScaleX() {
            return this.f16029f;
        }

        public float getScaleY() {
            return this.f16030g;
        }

        public float getTranslateX() {
            return this.f16031h;
        }

        public float getTranslateY() {
            return this.f16032i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f16027d) {
                this.f16027d = f10;
                c();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f16028e) {
                this.f16028e = f10;
                c();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f16026c) {
                this.f16026c = f10;
                c();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f16029f) {
                this.f16029f = f10;
                c();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f16030g) {
                this.f16030g = f10;
                c();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f16031h) {
                this.f16031h = f10;
                c();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f16032i) {
                this.f16032i = f10;
                c();
            }
        }

        public c(c cVar, androidx.collection.a<String, Object> aVar) {
            e aVar2;
            this.f16024a = new Matrix();
            this.f16025b = new ArrayList<>();
            this.f16026c = 0.0f;
            this.f16027d = 0.0f;
            this.f16028e = 0.0f;
            this.f16029f = 1.0f;
            this.f16030g = 1.0f;
            this.f16031h = 0.0f;
            this.f16032i = 0.0f;
            Matrix matrix = new Matrix();
            this.f16033j = matrix;
            this.f16034k = null;
            this.f16026c = cVar.f16026c;
            this.f16027d = cVar.f16027d;
            this.f16028e = cVar.f16028e;
            this.f16029f = cVar.f16029f;
            this.f16030g = cVar.f16030g;
            this.f16031h = cVar.f16031h;
            this.f16032i = cVar.f16032i;
            String str = cVar.f16034k;
            this.f16034k = str;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(cVar.f16033j);
            ArrayList<d> arrayList = cVar.f16025b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                d dVar = arrayList.get(i10);
                if (dVar instanceof c) {
                    this.f16025b.add(new c((c) dVar, aVar));
                } else {
                    if (dVar instanceof b) {
                        b bVar = (b) dVar;
                        b bVar2 = new b(bVar);
                        bVar2.f16014e = 0.0f;
                        bVar2.f16016g = 1.0f;
                        bVar2.f16017h = 1.0f;
                        bVar2.f16018i = 0.0f;
                        bVar2.f16019j = 1.0f;
                        bVar2.f16020k = 0.0f;
                        bVar2.f16021l = Paint.Cap.BUTT;
                        bVar2.f16022m = Paint.Join.MITER;
                        bVar2.f16023n = 4.0f;
                        bVar2.f16013d = bVar.f16013d;
                        bVar2.f16014e = bVar.f16014e;
                        bVar2.f16016g = bVar.f16016g;
                        bVar2.f16015f = bVar.f16015f;
                        bVar2.f16037c = bVar.f16037c;
                        bVar2.f16017h = bVar.f16017h;
                        bVar2.f16018i = bVar.f16018i;
                        bVar2.f16019j = bVar.f16019j;
                        bVar2.f16020k = bVar.f16020k;
                        bVar2.f16021l = bVar.f16021l;
                        bVar2.f16022m = bVar.f16022m;
                        bVar2.f16023n = bVar.f16023n;
                        aVar2 = bVar2;
                    } else if (dVar instanceof a) {
                        aVar2 = new a((a) dVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f16025b.add(aVar2);
                    String str2 = aVar2.f16036b;
                    if (str2 != null) {
                        aVar.put(str2, aVar2);
                    }
                }
            }
        }
    }

    public h(@NonNull g gVar) {
        this.f16009f = true;
        this.f16010g = new float[9];
        this.f16011h = new Matrix();
        this.f16012i = new Rect();
        this.f16005b = gVar;
        this.f16006c = a(gVar.f16056c, gVar.f16057d);
    }

    public static class f {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Matrix f16038p = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f16039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f16040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f16041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f16042d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f16043e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PathMeasure f16044f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final c f16045g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f16046h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f16047i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f16048j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f16049k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f16050l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f16051m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Boolean f16052n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final androidx.collection.a<String, Object> f16053o;

        public f() {
            this.f16041c = new Matrix();
            this.f16046h = 0.0f;
            this.f16047i = 0.0f;
            this.f16048j = 0.0f;
            this.f16049k = 0.0f;
            this.f16050l = 255;
            this.f16051m = null;
            this.f16052n = null;
            this.f16053o = new androidx.collection.a<>();
            this.f16045g = new c();
            this.f16039a = new Path();
            this.f16040b = new Path();
        }

        public final void a(c cVar, Matrix matrix, Canvas canvas, int i10, int i11) {
            float f10;
            int i12;
            float f11;
            c cVar2 = cVar;
            char c10 = 1;
            cVar2.f16024a.set(matrix);
            Matrix matrix2 = cVar2.f16024a;
            matrix2.preConcat(cVar2.f16033j);
            canvas.save();
            char c11 = 0;
            int i13 = 0;
            while (true) {
                ArrayList<d> arrayList = cVar2.f16025b;
                if (i13 >= arrayList.size()) {
                    canvas.restore();
                    return;
                }
                d dVar = arrayList.get(i13);
                if (dVar instanceof c) {
                    a((c) dVar, matrix2, canvas, i10, i11);
                } else {
                    if (dVar instanceof e) {
                        e eVar = (e) dVar;
                        float f12 = i10 / this.f16048j;
                        float f13 = i11 / this.f16049k;
                        float fMin = Math.min(f12, f13);
                        Matrix matrix3 = this.f16041c;
                        matrix3.set(matrix2);
                        matrix3.postScale(f12, f13);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix2.mapVectors(fArr);
                        float fHypot = (float) Math.hypot(fArr[c11], fArr[c10]);
                        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f14 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                        float fMax = Math.max(fHypot, fHypot2);
                        float fAbs = fMax > 0.0f ? Math.abs(f14) / fMax : 0.0f;
                        if (fAbs != 0.0f) {
                            eVar.getClass();
                            Path path = this.f16039a;
                            path.reset();
                            o1.d.a[] aVarArr = eVar.f16035a;
                            if (aVarArr != null) {
                                o1.d.a.b(aVarArr, path);
                            }
                            Path path2 = this.f16040b;
                            path2.reset();
                            if (eVar instanceof a) {
                                path2.setFillType(eVar.f16037c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                path2.addPath(path, matrix3);
                                canvas.clipPath(path2);
                            } else {
                                b bVar = (b) eVar;
                                float f15 = bVar.f16018i;
                                if (f15 != 0.0f || bVar.f16019j != 1.0f) {
                                    float f16 = bVar.f16020k;
                                    float f17 = (f15 + f16) % 1.0f;
                                    float f18 = (bVar.f16019j + f16) % 1.0f;
                                    if (this.f16044f == null) {
                                        this.f16044f = new PathMeasure();
                                    }
                                    this.f16044f.setPath(path, false);
                                    float length = this.f16044f.getLength();
                                    float f19 = f17 * length;
                                    float f20 = f18 * length;
                                    path.reset();
                                    if (f19 > f20) {
                                        this.f16044f.getSegment(f19, length, path, true);
                                        f10 = 0.0f;
                                        this.f16044f.getSegment(0.0f, f20, path, true);
                                    } else {
                                        f10 = 0.0f;
                                        this.f16044f.getSegment(f19, f20, path, true);
                                    }
                                    path.rLineTo(f10, f10);
                                }
                                path2.addPath(path, matrix3);
                                n1.d dVar2 = bVar.f16015f;
                                if ((dVar2.f14778a == null && dVar2.f14780c == 0) ? false : true) {
                                    if (this.f16043e == null) {
                                        i12 = AHEWidgetNode.MEASURED_SIZE_MASK;
                                        Paint paint = new Paint(1);
                                        this.f16043e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    } else {
                                        i12 = AHEWidgetNode.MEASURED_SIZE_MASK;
                                    }
                                    Paint paint2 = this.f16043e;
                                    Shader shader = dVar2.f14778a;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix3);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(bVar.f16017h * 255.0f));
                                        f11 = 255.0f;
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        int i14 = dVar2.f14780c;
                                        float f21 = bVar.f16017h;
                                        PorterDuff.Mode mode = h.f16004j;
                                        f11 = 255.0f;
                                        paint2.setColor((i14 & i12) | (((int) (Color.alpha(i14) * f21)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    path2.setFillType(bVar.f16037c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(path2, paint2);
                                } else {
                                    i12 = AHEWidgetNode.MEASURED_SIZE_MASK;
                                    f11 = 255.0f;
                                }
                                n1.d dVar3 = bVar.f16013d;
                                if (dVar3.f14778a != null || dVar3.f14780c != 0) {
                                    if (this.f16042d == null) {
                                        Paint paint3 = new Paint(1);
                                        this.f16042d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    }
                                    Paint paint4 = this.f16042d;
                                    Paint.Join join = bVar.f16022m;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = bVar.f16021l;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(bVar.f16023n);
                                    Shader shader2 = dVar3.f14778a;
                                    if (shader2 != null) {
                                        shader2.setLocalMatrix(matrix3);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(bVar.f16016g * f11));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(255);
                                        int i15 = dVar3.f14780c;
                                        float f22 = bVar.f16016g;
                                        PorterDuff.Mode mode2 = h.f16004j;
                                        paint4.setColor((i15 & i12) | (((int) (Color.alpha(i15) * f22)) << 24));
                                    }
                                    paint4.setColorFilter(null);
                                    paint4.setStrokeWidth(bVar.f16014e * fMin * fAbs);
                                    canvas.drawPath(path2, paint4);
                                }
                            }
                        }
                    }
                    i13++;
                    cVar2 = cVar;
                    c10 = 1;
                    c11 = 0;
                }
                i13++;
                cVar2 = cVar;
                c10 = 1;
                c11 = 0;
            }
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f16050l;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f16050l = i10;
        }

        public f(f fVar) {
            this.f16041c = new Matrix();
            this.f16046h = 0.0f;
            this.f16047i = 0.0f;
            this.f16048j = 0.0f;
            this.f16049k = 0.0f;
            this.f16050l = 255;
            this.f16051m = null;
            this.f16052n = null;
            androidx.collection.a<String, Object> aVar = new androidx.collection.a<>();
            this.f16053o = aVar;
            this.f16045g = new c(fVar.f16045g, aVar);
            this.f16039a = new Path(fVar.f16039a);
            this.f16040b = new Path(fVar.f16040b);
            this.f16046h = fVar.f16046h;
            this.f16047i = fVar.f16047i;
            this.f16048j = fVar.f16048j;
            this.f16049k = fVar.f16049k;
            this.f16050l = fVar.f16050l;
            this.f16051m = fVar.f16051m;
            String str = fVar.f16051m;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f16052n = fVar.f16052n;
        }
    }
}
