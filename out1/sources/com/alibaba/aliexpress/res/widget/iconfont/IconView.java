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
    public Drawable f8038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f8042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8043f;

    public IconView(Context context) {
        this(context, null);
    }

    public final void a() {
        Drawable drawable = this.f8038a;
        if (drawable == null) {
            float f10 = this.f8039b;
            this.f8040c = (int) f10;
            this.f8041d = (int) f10;
            return;
        }
        this.f8041d = (int) this.f8039b;
        if (drawable.getIntrinsicHeight() == this.f8038a.getIntrinsicWidth()) {
            this.f8040c = (int) this.f8039b;
            return;
        }
        if (this.f8038a.getIntrinsicWidth() * this.f8038a.getIntrinsicHeight() != 0) {
            this.f8040c = (int) ((this.f8039b / this.f8038a.getIntrinsicHeight()) * this.f8038a.getIntrinsicWidth());
        } else {
            this.f8040c = (int) this.f8039b;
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
        Drawable drawable = this.f8038a;
        if (drawable != null) {
            if (drawable.isStateful()) {
                this.f8038a.setState(getDrawableState());
            }
            ColorStateList colorStateList = this.f8042e;
            if (colorStateList != null) {
                this.f8038a.setColorFilter(colorStateList.getColorForState(getDrawableState(), this.f8042e.getDefaultColor()), PorterDuff.Mode.SRC_IN);
            }
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            int paddingLeft = (((getPaddingLeft() + width) - getPaddingRight()) - this.f8040c) / 2;
            int paddingTop = (getPaddingTop() + height) - getPaddingBottom();
            int i10 = this.f8041d;
            int i11 = (paddingTop - i10) / 2;
            this.f8038a.setBounds(paddingLeft, i11, this.f8040c + paddingLeft, i10 + i11);
            this.f8038a.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (mode != 1073741824) {
            int iMax = Math.max(paddingLeft + paddingRight + this.f8040c, getSuggestedMinimumWidth());
            size = mode == Integer.MIN_VALUE ? Math.min(size, iMax) : iMax;
        }
        if (mode2 != 1073741824) {
            int iMax2 = Math.max(paddingTop + paddingBottom + this.f8041d, getSuggestedMinimumHeight());
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(iMax2, size2) : iMax2;
        }
        setMeasuredDimension(size, size2);
    }

    public void setColorFilter(ColorStateList colorStateList) {
        this.f8042e = colorStateList;
        invalidate();
    }

    public void setColorFilterResource(@ColorRes int i10) {
        setColorFilter(AppCompatResources.getColorStateList(getContext(), i10));
    }

    public void setDrawable(Drawable drawable) {
        if (drawable != null) {
            this.f8038a = drawable.mutate();
        } else {
            this.f8038a = null;
        }
        a();
        invalidate();
    }

    public void setDrawableResource(@DrawableRes int i10) {
        setDrawable(AppCompatResources.getDrawable(getContext(), i10));
    }

    public void setSize(float f10) {
        this.f8039b = f10;
        a();
        invalidate();
    }

    public IconView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"RestrictedApi"})
    public IconView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(TintContextWrapper.wrap(context), attributeSet, i10);
        this.f8043f = -1;
        this.f8039b = o.b(context, 1, 14.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.I1, i10, 0);
            try {
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i11 = 0; i11 < indexCount; i11++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i11);
                    if (index == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
                        if (resourceId != -1) {
                            Drawable drawable = AppCompatResources.getDrawable(getContext(), resourceId);
                            if (drawable != null) {
                                this.f8038a = drawable.mutate();
                            } else {
                                this.f8038a = null;
                            }
                        }
                    } else if (index == 2) {
                        this.f8039b = typedArrayObtainStyledAttributes.getDimension(index, this.f8039b);
                    } else if (index == 0) {
                        this.f8042e = typedArrayObtainStyledAttributes.getColorStateList(index);
                    } else if (index == 3) {
                        this.f8043f = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        a();
        int i12 = this.f8043f;
        if (i12 >= 0) {
            post(new b(this, i12));
        }
    }

    public void setColorFilter(@ColorInt int i10) {
        setColorFilter(ColorStateList.valueOf(i10));
    }
}
