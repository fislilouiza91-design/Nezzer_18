package com.alibaba.aliexpress.res.widget.iconfont;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TintContextWrapper;
import com.ahe.android.hybridengine.widget.o;
import com.aliexpress.app.d;
import of.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class IconView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f10145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f10149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10150f;

    public IconView(Context context) {
        this(context, null);
    }

    public final void a() {
        Drawable drawable = this.f10145a;
        if (drawable == null) {
            float f12 = this.f10146b;
            this.f10147c = (int) f12;
            this.f10148d = (int) f12;
            return;
        }
        this.f10148d = (int) this.f10146b;
        if (drawable.getIntrinsicHeight() == this.f10145a.getIntrinsicWidth()) {
            this.f10147c = (int) this.f10146b;
            return;
        }
        if (this.f10145a.getIntrinsicWidth() * this.f10145a.getIntrinsicHeight() != 0) {
            this.f10147c = (int) ((this.f10146b / this.f10145a.getIntrinsicHeight()) * this.f10145a.getIntrinsicWidth());
        } else {
            this.f10147c = (int) this.f10146b;
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.f10145a;
        if (drawable != null) {
            if (drawable.isStateful()) {
                this.f10145a.setState(getDrawableState());
            }
            ColorStateList colorStateList = this.f10149e;
            if (colorStateList != null) {
                this.f10145a.setColorFilter(colorStateList.getColorForState(getDrawableState(), this.f10149e.getDefaultColor()), PorterDuff.Mode.SRC_IN);
            }
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            int paddingLeft = (((getPaddingLeft() + width) - getPaddingRight()) - this.f10147c) / 2;
            int paddingTop = (getPaddingTop() + height) - getPaddingBottom();
            int i12 = this.f10148d;
            int i13 = (paddingTop - i12) / 2;
            this.f10145a.setBounds(paddingLeft, i13, this.f10147c + paddingLeft, i12 + i13);
            this.f10145a.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int mode = View.MeasureSpec.getMode(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size = View.MeasureSpec.getSize(i12);
        int size2 = View.MeasureSpec.getSize(i13);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (mode != 1073741824) {
            int iMax = Math.max(paddingLeft + paddingRight + this.f10147c, getSuggestedMinimumWidth());
            size = mode == Integer.MIN_VALUE ? Math.min(size, iMax) : iMax;
        }
        if (mode2 != 1073741824) {
            int iMax2 = Math.max(paddingTop + paddingBottom + this.f10148d, getSuggestedMinimumHeight());
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(iMax2, size2) : iMax2;
        }
        setMeasuredDimension(size, size2);
    }

    public void setColorFilter(ColorStateList colorStateList) {
        this.f10149e = colorStateList;
        invalidate();
    }

    public void setColorFilterResource(@ColorRes int i12) {
        setColorFilter(AppCompatResources.getColorStateList(getContext(), i12));
    }

    public void setDrawable(Drawable drawable) {
        if (drawable != null) {
            this.f10145a = drawable.mutate();
        } else {
            this.f10145a = null;
        }
        a();
        invalidate();
    }

    public void setDrawableResource(@DrawableRes int i12) {
        setDrawable(AppCompatResources.getDrawable(getContext(), i12));
    }

    public void setSize(float f12) {
        this.f10146b = f12;
        a();
        invalidate();
    }

    public IconView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"RestrictedApi"})
    public IconView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(TintContextWrapper.wrap(context), attributeSet, i12);
        this.f10150f = -1;
        this.f10146b = o.b(context, 1, 14.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.I1, i12, 0);
            try {
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i13 = 0; i13 < indexCount; i13++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i13);
                    if (index == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
                        if (resourceId != -1) {
                            Drawable drawable = AppCompatResources.getDrawable(getContext(), resourceId);
                            if (drawable != null) {
                                this.f10145a = drawable.mutate();
                            } else {
                                this.f10145a = null;
                            }
                        }
                    } else if (index == 2) {
                        this.f10146b = typedArrayObtainStyledAttributes.getDimension(index, this.f10146b);
                    } else if (index == 0) {
                        this.f10149e = typedArrayObtainStyledAttributes.getColorStateList(index);
                    } else if (index == 3) {
                        this.f10150f = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        a();
        int i14 = this.f10150f;
        if (i14 >= 0) {
            post(new b(this, i14));
        }
    }

    public void setColorFilter(@ColorInt int i12) {
        setColorFilter(ColorStateList.valueOf(i12));
    }
}
