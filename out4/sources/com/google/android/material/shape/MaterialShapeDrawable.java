package com.google.android.material.shape;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;
import oj1.l;
import oj1.n;
import oj1.o;
import oj1.p;
import p1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MaterialShapeDrawable extends Drawable implements e, p {
    public static final Paint w = new Paint(1);
    public b a;
    public final c.g[] b;
    public final c.g[] c;
    public final BitSet d;
    public boolean e;
    public final Matrix f;
    public final Path g;
    public final Path h;
    public final RectF i;
    public final RectF j;
    public final Region k;
    public final Region l;
    public com.google.android.material.shape.a m;
    public final Paint n;
    public final Paint o;
    public final nj1.a p;

    @NonNull
    public final a q;
    public final n r;

    @Nullable
    public PorterDuffColorFilter s;

    @Nullable
    public PorterDuffColorFilter t;

    @NonNull
    public final RectF u;
    public boolean v;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CompatibilityShadowMode {
    }

    public class a {
        public a() {
        }
    }

    public static final class b extends Drawable.ConstantState {

        @NonNull
        public com.google.android.material.shape.a a;

        @Nullable
        public ij1.a b;

        @Nullable
        public ColorStateList c;

        @Nullable
        public ColorStateList d;

        @Nullable
        public ColorStateList e;

        @Nullable
        public ColorStateList f;

        @Nullable
        public PorterDuff.Mode g;

        @Nullable
        public Rect h;
        public float i;
        public float j;
        public float k;
        public int l;
        public float m;
        public float n;
        public float o;
        public int p;
        public int q;
        public int r;
        public int s;
        public boolean t;
        public Paint.Style u;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            materialShapeDrawable.e = true;
            return materialShapeDrawable;
        }
    }

    public MaterialShapeDrawable() {
        this(new com.google.android.material.shape.a());
    }

    @NonNull
    private RectF getBoundsInsetByStroke() {
        RectF rectF = this.j;
        rectF.set(getBoundsAsRectF());
        float strokeInsetLength = getStrokeInsetLength();
        rectF.inset(strokeInsetLength, strokeInsetLength);
        return rectF;
    }

    private float getStrokeInsetLength() {
        return g() ? this.o.getStrokeWidth() / 2.0f : BitmapDescriptorFactory.HUE_RED;
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(@NonNull RectF rectF, @NonNull Path path) {
        b bVar = this.a;
        this.r.a(bVar.a, bVar.j, rectF, this.q, path);
        if (this.a.i != 1.0f) {
            Matrix matrix = this.f;
            matrix.reset();
            float f = this.a.i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.u, true);
    }

    @NonNull
    public final PorterDuffColorFilter c(@Nullable ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, @NonNull Paint paint, boolean z) {
        int color;
        int iD;
        if (colorStateList == null || mode == null) {
            if (!z || (iD = d((color = paint.getColor()))) == color) {
                return null;
            }
            return new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = d(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    @ColorInt
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final int d(@ColorInt int i) {
        float parentAbsoluteElevation = getParentAbsoluteElevation() + getZ();
        ij1.a aVar = this.a.b;
        return aVar != null ? aVar.a(parentAbsoluteElevation, i) : i;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec  */
    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Paint paint;
        int iWidth;
        Paint paint2 = this.n;
        paint2.setColorFilter(this.s);
        int alpha = paint2.getAlpha();
        int i = this.a.l;
        paint2.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        Paint paint3 = this.o;
        paint3.setColorFilter(this.t);
        paint3.setStrokeWidth(this.a.k);
        int alpha2 = paint3.getAlpha();
        int i2 = this.a.l;
        paint3.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.e;
        Path path = this.h;
        Path path2 = this.g;
        if (z) {
            float f = -getStrokeInsetLength();
            com.google.android.material.shape.a shapeAppearanceModel = getShapeAppearanceModel();
            com.google.android.material.shape.a.C0032a c0032aF = shapeAppearanceModel.f();
            oj1.c bVar = shapeAppearanceModel.e;
            if (!(bVar instanceof l)) {
                bVar = new oj1.b(f, bVar);
            }
            c0032aF.e = bVar;
            oj1.c bVar2 = shapeAppearanceModel.f;
            if (!(bVar2 instanceof l)) {
                bVar2 = new oj1.b(f, bVar2);
            }
            c0032aF.f = bVar2;
            oj1.c bVar3 = shapeAppearanceModel.h;
            if (!(bVar3 instanceof l)) {
                bVar3 = new oj1.b(f, bVar3);
            }
            c0032aF.h = bVar3;
            oj1.c bVar4 = shapeAppearanceModel.g;
            if (!(bVar4 instanceof l)) {
                bVar4 = new oj1.b(f, bVar4);
            }
            c0032aF.g = bVar4;
            com.google.android.material.shape.a aVarA = c0032aF.a();
            this.m = aVarA;
            this.r.a(aVarA, this.a.j, getBoundsInsetByStroke(), null, path);
            b(getBoundsAsRectF(), path2);
            this.e = false;
        }
        b bVar5 = this.a;
        int i3 = bVar5.p;
        if (i3 != 1 && bVar5.q > 0) {
            if (i3 != 2) {
                int i4 = Build.VERSION.SDK_INT;
                if (!bVar5.a.e(getBoundsAsRectF()) && !path2.isConvex() && i4 < 29) {
                    canvas.save();
                    canvas.translate(getShadowOffsetX(), getShadowOffsetY());
                    if (!this.v) {
                        RectF rectF = this.u;
                        iWidth = (int) (rectF.width() - getBounds().width());
                        int iHeight = (int) (rectF.height() - getBounds().height());
                        if (iWidth >= 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.a.q * 2) + ((int) rectF.width()) + iWidth, (this.a.q * 2) + ((int) rectF.height()) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f2 = (getBounds().left - this.a.q) - iWidth;
                        float f3 = (getBounds().top - this.a.q) - iHeight;
                        canvas2.translate(-f2, -f3);
                        e(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f2, f3, (Paint) null);
                        bitmapCreateBitmap.recycle();
                        canvas.restore();
                    } else {
                        e(canvas);
                        canvas.restore();
                    }
                }
            } else {
                canvas.save();
                canvas.translate(getShadowOffsetX(), getShadowOffsetY());
                if (!this.v) {
                    RectF rectF2 = this.u;
                    iWidth = (int) (rectF2.width() - getBounds().width());
                    int iHeight2 = (int) (rectF2.height() - getBounds().height());
                    if (iWidth >= 0) {
                    }
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                e(canvas);
                canvas.restore();
            }
        }
        b bVar6 = this.a;
        Paint.Style style = bVar6.u;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            f(canvas, paint2, path2, bVar6.a, getBoundsAsRectF());
        }
        if (g()) {
            paint = paint3;
            f(canvas, paint, path, this.m, getBoundsInsetByStroke());
        } else {
            paint = paint3;
        }
        paint2.setAlpha(alpha);
        paint.setAlpha(alpha2);
    }

    public final void e(@NonNull Canvas canvas) {
        this.d.cardinality();
        int i = this.a.r;
        Path path = this.g;
        nj1.a aVar = this.p;
        if (i != 0) {
            canvas.drawPath(path, aVar.a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            c.g gVar = this.b[i2];
            int i3 = this.a.q;
            Matrix matrix = c.g.a;
            gVar.a(matrix, aVar, i3, canvas);
            this.c[i2].a(matrix, aVar, this.a.q, canvas);
        }
        if (this.v) {
            int shadowOffsetX = getShadowOffsetX();
            int shadowOffsetY = getShadowOffsetY();
            canvas.translate(-shadowOffsetX, -shadowOffsetY);
            canvas.drawPath(path, w);
            canvas.translate(shadowOffsetX, shadowOffsetY);
        }
    }

    public final void f(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull com.google.android.material.shape.a aVar, @NonNull RectF rectF) {
        if (!aVar.e(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = aVar.f.a(rectF) * this.a.j;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public final boolean g() {
        Paint.Style style = this.a.u;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.o.getStrokeWidth() > BitmapDescriptorFactory.HUE_RED;
    }

    public float getBottomLeftCornerResolvedSize() {
        return this.a.a.h.a(getBoundsAsRectF());
    }

    public float getBottomRightCornerResolvedSize() {
        return this.a.a.g.a(getBoundsAsRectF());
    }

    @NonNull
    public RectF getBoundsAsRectF() {
        RectF rectF = this.i;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.a;
    }

    public float getElevation() {
        return this.a.n;
    }

    @Nullable
    public ColorStateList getFillColor() {
        return this.a.c;
    }

    public float getInterpolation() {
        return this.a.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        b bVar = this.a;
        if (bVar.p == 2) {
            return;
        }
        if (bVar.a.e(getBoundsAsRectF())) {
            outline.setRoundRect(getBounds(), getTopLeftCornerResolvedSize() * this.a.j);
            return;
        }
        RectF boundsAsRectF = getBoundsAsRectF();
        Path path = this.g;
        b(boundsAsRectF, path);
        if (path.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.a.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public Paint.Style getPaintStyle() {
        return this.a.u;
    }

    public float getParentAbsoluteElevation() {
        return this.a.m;
    }

    public float getScale() {
        return this.a.i;
    }

    public int getShadowCompatRotation() {
        return this.a.s;
    }

    public int getShadowCompatibilityMode() {
        return this.a.p;
    }

    @Deprecated
    public int getShadowElevation() {
        return (int) getElevation();
    }

    public int getShadowOffsetX() {
        b bVar = this.a;
        return (int) (Math.sin(Math.toRadians(bVar.s)) * ((double) bVar.r));
    }

    public int getShadowOffsetY() {
        b bVar = this.a;
        return (int) (Math.cos(Math.toRadians(bVar.s)) * ((double) bVar.r));
    }

    public int getShadowRadius() {
        return this.a.q;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getShadowVerticalOffset() {
        return this.a.r;
    }

    @Override // oj1.p
    @NonNull
    public com.google.android.material.shape.a getShapeAppearanceModel() {
        return this.a.a;
    }

    @Nullable
    @Deprecated
    public o getShapedViewModel() {
        com.google.android.material.shape.a shapeAppearanceModel = getShapeAppearanceModel();
        if (shapeAppearanceModel instanceof o) {
            return (o) shapeAppearanceModel;
        }
        return null;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.a.d;
    }

    @Nullable
    public ColorStateList getStrokeTintList() {
        return this.a.e;
    }

    public float getStrokeWidth() {
        return this.a.k;
    }

    @Nullable
    public ColorStateList getTintList() {
        return this.a.f;
    }

    public float getTopLeftCornerResolvedSize() {
        return this.a.a.e.a(getBoundsAsRectF());
    }

    public float getTopRightCornerResolvedSize() {
        return this.a.a.f.a(getBoundsAsRectF());
    }

    public float getTranslationZ() {
        return this.a.o;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.k;
        region.set(bounds);
        RectF boundsAsRectF = getBoundsAsRectF();
        Path path = this.g;
        b(boundsAsRectF, path);
        Region region2 = this.l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public float getZ() {
        return getTranslationZ() + getElevation();
    }

    public final void h(Context context) {
        this.a.b = new ij1.a(context);
        k();
    }

    public final boolean i(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.a.c == null || color2 == (colorForState2 = this.a.c.getColorForState(iArr, (color2 = (paint2 = this.n).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.a.d == null || color == (colorForState = this.a.d.getColorForState(iArr, (color = (paint = this.o).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.a.f;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.a.e;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.a.d;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.a.c;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    public final boolean j() {
        PorterDuffColorFilter porterDuffColorFilter = this.s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.t;
        b bVar = this.a;
        this.s = c(bVar.f, bVar.g, this.n, true);
        b bVar2 = this.a;
        this.t = c(bVar2.e, bVar2.g, this.o, false);
        b bVar3 = this.a;
        if (bVar3.t) {
            this.p.a(bVar3.f.getColorForState(getState(), 0));
        }
        return (androidx.core.util.b.a(porterDuffColorFilter, this.s) && androidx.core.util.b.a(porterDuffColorFilter2, this.t)) ? false : true;
    }

    public final void k() {
        float z = getZ();
        this.a.q = (int) Math.ceil(0.75f * z);
        this.a.r = (int) Math.ceil(z * 0.25f);
        j();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        b bVar = this.a;
        b bVar2 = new b();
        bVar2.c = null;
        bVar2.d = null;
        bVar2.e = null;
        bVar2.f = null;
        bVar2.g = PorterDuff.Mode.SRC_IN;
        bVar2.h = null;
        bVar2.i = 1.0f;
        bVar2.j = 1.0f;
        bVar2.l = 255;
        bVar2.m = BitmapDescriptorFactory.HUE_RED;
        bVar2.n = BitmapDescriptorFactory.HUE_RED;
        bVar2.o = BitmapDescriptorFactory.HUE_RED;
        bVar2.p = 0;
        bVar2.q = 0;
        bVar2.r = 0;
        bVar2.s = 0;
        bVar2.t = false;
        bVar2.u = Paint.Style.FILL_AND_STROKE;
        bVar2.a = bVar.a;
        bVar2.b = bVar.b;
        bVar2.k = bVar.k;
        bVar2.c = bVar.c;
        bVar2.d = bVar.d;
        bVar2.g = bVar.g;
        bVar2.f = bVar.f;
        bVar2.l = bVar.l;
        bVar2.i = bVar.i;
        bVar2.r = bVar.r;
        bVar2.p = bVar.p;
        bVar2.t = bVar.t;
        bVar2.j = bVar.j;
        bVar2.m = bVar.m;
        bVar2.n = bVar.n;
        bVar2.o = bVar.o;
        bVar2.q = bVar.q;
        bVar2.s = bVar.s;
        bVar2.e = bVar.e;
        bVar2.u = bVar.u;
        if (bVar.h != null) {
            bVar2.h = new Rect(bVar.h);
        }
        this.a = bVar2;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.k.b
    public boolean onStateChange(int[] iArr) {
        boolean z = i(iArr) || j();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int i) {
        b bVar = this.a;
        if (bVar.l != i) {
            bVar.l = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.a.getClass();
        super.invalidateSelf();
    }

    public void setCornerSize(float f) {
        setShapeAppearanceModel(this.a.a.g(f));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setEdgeIntersectionCheckEnable(boolean z) {
        this.r.l = z;
    }

    public void setElevation(float f) {
        b bVar = this.a;
        if (bVar.n != f) {
            bVar.n = f;
            k();
        }
    }

    public void setFillColor(@Nullable ColorStateList colorStateList) {
        b bVar = this.a;
        if (bVar.c != colorStateList) {
            bVar.c = colorStateList;
            onStateChange(getState());
        }
    }

    public void setInterpolation(float f) {
        b bVar = this.a;
        if (bVar.j != f) {
            bVar.j = f;
            this.e = true;
            invalidateSelf();
        }
    }

    public void setPaintStyle(Paint.Style style) {
        this.a.u = style;
        super.invalidateSelf();
    }

    public void setParentAbsoluteElevation(float f) {
        b bVar = this.a;
        if (bVar.m != f) {
            bVar.m = f;
            k();
        }
    }

    public void setScale(float f) {
        b bVar = this.a;
        if (bVar.i != f) {
            bVar.i = f;
            invalidateSelf();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setShadowBitmapDrawingEnable(boolean z) {
        this.v = z;
    }

    public void setShadowColor(int i) {
        this.p.a(i);
        this.a.t = false;
        super.invalidateSelf();
    }

    public void setShadowCompatRotation(int i) {
        b bVar = this.a;
        if (bVar.s != i) {
            bVar.s = i;
            super.invalidateSelf();
        }
    }

    public void setShadowCompatibilityMode(int i) {
        b bVar = this.a;
        if (bVar.p != i) {
            bVar.p = i;
            super.invalidateSelf();
        }
    }

    @Deprecated
    public void setShadowElevation(int i) {
        setElevation(i);
    }

    @Deprecated
    public void setShadowEnabled(boolean z) {
        setShadowCompatibilityMode(!z ? 1 : 0);
    }

    @Deprecated
    public void setShadowRadius(int i) {
        this.a.q = i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setShadowVerticalOffset(int i) {
        b bVar = this.a;
        if (bVar.r != i) {
            bVar.r = i;
            super.invalidateSelf();
        }
    }

    @Override // oj1.p
    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        this.a.a = aVar;
        invalidateSelf();
    }

    @Deprecated
    public void setShapedViewModel(@NonNull o oVar) {
        setShapeAppearanceModel(oVar);
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        b bVar = this.a;
        if (bVar.d != colorStateList) {
            bVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    public void setStrokeTint(ColorStateList colorStateList) {
        this.a.e = colorStateList;
        j();
        super.invalidateSelf();
    }

    public void setStrokeWidth(float f) {
        this.a.k = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@ColorInt int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.a.f = colorStateList;
        j();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        b bVar = this.a;
        if (bVar.g != mode) {
            bVar.g = mode;
            j();
            super.invalidateSelf();
        }
    }

    public void setTranslationZ(float f) {
        b bVar = this.a;
        if (bVar.o != f) {
            bVar.o = f;
            k();
        }
    }

    public void setUseTintColorForShadow(boolean z) {
        b bVar = this.a;
        if (bVar.t != z) {
            bVar.t = z;
            invalidateSelf();
        }
    }

    public void setZ(float f) {
        setTranslationZ(f - getElevation());
    }

    public MaterialShapeDrawable(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        this(com.google.android.material.shape.a.b(context, attributeSet, i, i2).a());
    }

    public void setCornerSize(@NonNull oj1.c cVar) {
        com.google.android.material.shape.a.C0032a c0032aF = this.a.a.f();
        c0032aF.e = cVar;
        c0032aF.f = cVar;
        c0032aF.g = cVar;
        c0032aF.h = cVar;
        setShapeAppearanceModel(c0032aF.a());
    }

    public MaterialShapeDrawable(@NonNull com.google.android.material.shape.a aVar) {
        b bVar = new b();
        bVar.c = null;
        bVar.d = null;
        bVar.e = null;
        bVar.f = null;
        bVar.g = PorterDuff.Mode.SRC_IN;
        bVar.h = null;
        bVar.i = 1.0f;
        bVar.j = 1.0f;
        bVar.l = 255;
        bVar.m = BitmapDescriptorFactory.HUE_RED;
        bVar.n = BitmapDescriptorFactory.HUE_RED;
        bVar.o = BitmapDescriptorFactory.HUE_RED;
        bVar.p = 0;
        bVar.q = 0;
        bVar.r = 0;
        bVar.s = 0;
        bVar.t = false;
        bVar.u = Paint.Style.FILL_AND_STROKE;
        bVar.a = aVar;
        bVar.b = null;
        this(bVar);
    }

    public void setStrokeTint(@ColorInt int i) {
        setStrokeTint(ColorStateList.valueOf(i));
    }

    public MaterialShapeDrawable(@NonNull b bVar) {
        n nVar;
        this.b = new c.g[4];
        this.c = new c.g[4];
        this.d = new BitSet(8);
        this.f = new Matrix();
        this.g = new Path();
        this.h = new Path();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new Region();
        this.l = new Region();
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.o = paint2;
        this.p = new nj1.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            nVar = n.a.a;
        } else {
            nVar = new n();
        }
        this.r = nVar;
        this.u = new RectF();
        this.v = true;
        this.a = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = w;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        j();
        i(getState());
        this.q = new a();
    }
}
