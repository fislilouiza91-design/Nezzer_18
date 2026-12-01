package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.shape.MaterialShapeDrawable;
import lj1.c;
import oj1.n;
import oj1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ShapeableImageView extends AppCompatImageView implements p {
    public final n a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final Paint e;
    public final Path f;

    @Nullable
    public ColorStateList g;

    @Nullable
    public MaterialShapeDrawable h;
    public com.google.android.material.shape.a i;

    @Dimension
    public float j;
    public final Path k;

    @Dimension
    public int l;

    @Dimension
    public int m;

    @Dimension
    public int n;

    @Dimension
    public int o;

    @Dimension
    public int p;

    @Dimension
    public int q;
    public boolean r;

    @TargetApi(21)
    public class a extends ViewOutlineProvider {
        public final Rect a = new Rect();

        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ShapeableImageView shapeableImageView = ShapeableImageView.this;
            if (shapeableImageView.i == null) {
                return;
            }
            if (shapeableImageView.h == null) {
                shapeableImageView.h = new MaterialShapeDrawable(shapeableImageView.i);
            }
            RectF rectF = shapeableImageView.b;
            Rect rect = this.a;
            rectF.round(rect);
            shapeableImageView.h.setBounds(rect);
            shapeableImageView.h.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a() {
        return getLayoutDirection() == 1;
    }

    public final void b(int i, int i2) {
        RectF rectF = this.b;
        rectF.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        com.google.android.material.shape.a aVar = this.i;
        Path path = this.f;
        this.a.a(aVar, 1.0f, rectF, null, path);
        Path path2 = this.k;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.c;
        rectF2.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, i, i2);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    @Dimension
    public int getContentPaddingBottom() {
        return this.o;
    }

    @Dimension
    public final int getContentPaddingEnd() {
        int i = this.q;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return a() ? this.l : this.n;
    }

    @Dimension
    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (this.p != Integer.MIN_VALUE || this.q != Integer.MIN_VALUE) {
            if (a() && (i2 = this.q) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!a() && (i = this.p) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.l;
    }

    @Dimension
    public int getContentPaddingRight() {
        int i;
        int i2;
        if (this.p != Integer.MIN_VALUE || this.q != Integer.MIN_VALUE) {
            if (a() && (i2 = this.p) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!a() && (i = this.q) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.n;
    }

    @Dimension
    public final int getContentPaddingStart() {
        int i = this.p;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return a() ? this.n : this.l;
    }

    @Dimension
    public int getContentPaddingTop() {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Dimension
    public int getPaddingBottom() {
        return super/*android.widget.ImageView*/.getPaddingBottom() - getContentPaddingBottom();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Dimension
    public int getPaddingEnd() {
        return super/*android.widget.ImageView*/.getPaddingEnd() - getContentPaddingEnd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Dimension
    public int getPaddingLeft() {
        return super/*android.widget.ImageView*/.getPaddingLeft() - getContentPaddingLeft();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Dimension
    public int getPaddingRight() {
        return super/*android.widget.ImageView*/.getPaddingRight() - getContentPaddingRight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Dimension
    public int getPaddingStart() {
        return super/*android.widget.ImageView*/.getPaddingStart() - getContentPaddingStart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Dimension
    public int getPaddingTop() {
        return super/*android.widget.ImageView*/.getPaddingTop() - getContentPaddingTop();
    }

    @Override // oj1.p
    @NonNull
    public com.google.android.material.shape.a getShapeAppearanceModel() {
        return this.i;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.g;
    }

    @Dimension
    public float getStrokeWidth() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.widget.ImageView*/.onAttachedToWindow();
        setLayerType(2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        setLayerType(0, null);
        super/*android.widget.ImageView*/.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        super/*android.widget.ImageView*/.onDraw(canvas);
        canvas.drawPath(this.k, this.e);
        if (this.g == null) {
            return;
        }
        Paint paint = this.d;
        paint.setStrokeWidth(this.j);
        int colorForState = this.g.getColorForState(getDrawableState(), this.g.getDefaultColor());
        if (this.j <= BitmapDescriptorFactory.HUE_RED || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int i, int i2) {
        super/*android.widget.ImageView*/.onMeasure(i, i2);
        if (!this.r && isLayoutDirectionResolved()) {
            this.r = true;
            if (!isPaddingRelative() && this.p == Integer.MIN_VALUE && this.q == Integer.MIN_VALUE) {
                setPadding(super/*android.widget.ImageView*/.getPaddingLeft(), super/*android.widget.ImageView*/.getPaddingTop(), super/*android.widget.ImageView*/.getPaddingRight(), super/*android.widget.ImageView*/.getPaddingBottom());
            } else {
                setPaddingRelative(super/*android.widget.ImageView*/.getPaddingStart(), super/*android.widget.ImageView*/.getPaddingTop(), super/*android.widget.ImageView*/.getPaddingEnd(), super/*android.widget.ImageView*/.getPaddingBottom());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super/*android.widget.ImageView*/.onSizeChanged(i, i2, i3, i4);
        b(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentPadding(@Dimension int i, @Dimension int i2, @Dimension int i3, @Dimension int i4) {
        this.p = Integer.MIN_VALUE;
        this.q = Integer.MIN_VALUE;
        super/*android.widget.ImageView*/.setPadding((super/*android.widget.ImageView*/.getPaddingLeft() - this.l) + i, (super/*android.widget.ImageView*/.getPaddingTop() - this.m) + i2, (super/*android.widget.ImageView*/.getPaddingRight() - this.n) + i3, (super/*android.widget.ImageView*/.getPaddingBottom() - this.o) + i4);
        this.l = i;
        this.m = i2;
        this.n = i3;
        this.o = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @RequiresApi(17)
    public void setContentPaddingRelative(@Dimension int i, @Dimension int i2, @Dimension int i3, @Dimension int i4) {
        super/*android.widget.ImageView*/.setPaddingRelative((super/*android.widget.ImageView*/.getPaddingStart() - getContentPaddingStart()) + i, (super/*android.widget.ImageView*/.getPaddingTop() - this.m) + i2, (super/*android.widget.ImageView*/.getPaddingEnd() - getContentPaddingEnd()) + i3, (super/*android.widget.ImageView*/.getPaddingBottom() - this.o) + i4);
        this.l = a() ? i3 : i;
        this.m = i2;
        if (!a()) {
            i = i3;
        }
        this.n = i;
        this.o = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPadding(@Dimension int i, @Dimension int i2, @Dimension int i3, @Dimension int i4) {
        super/*android.widget.ImageView*/.setPadding(getContentPaddingLeft() + i, getContentPaddingTop() + i2, getContentPaddingRight() + i3, getContentPaddingBottom() + i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPaddingRelative(@Dimension int i, @Dimension int i2, @Dimension int i3, @Dimension int i4) {
        super/*android.widget.ImageView*/.setPaddingRelative(getContentPaddingStart() + i, getContentPaddingTop() + i2, getContentPaddingEnd() + i3, getContentPaddingBottom() + i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oj1.p
    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.a aVar) {
        this.i = aVar;
        MaterialShapeDrawable materialShapeDrawable = this.h;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(aVar);
        }
        b(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        this.g = colorStateList;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeColorResource(@ColorRes int i) {
        setStrokeColor(AppCompatResources.getColorStateList(getContext(), i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeWidth(@Dimension float f) {
        if (this.j != f) {
            this.j = f;
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeWidthResource(@DimenRes int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(qj1.a.a(context, attributeSet, i, 2131952966), attributeSet, i);
        this.a = n.a.a;
        this.f = new Path();
        this.r = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.b = new RectF();
        this.c = new RectF();
        this.k = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, d.n3, i, 2131952966);
        this.g = c.a(context2, typedArrayObtainStyledAttributes, 9);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.l = dimensionPixelSize;
        this.m = dimensionPixelSize;
        this.n = dimensionPixelSize;
        this.o = dimensionPixelSize;
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.i = com.google.android.material.shape.a.b(context2, attributeSet, i, 2131952966).a();
        setOutlineProvider(new a());
    }
}
