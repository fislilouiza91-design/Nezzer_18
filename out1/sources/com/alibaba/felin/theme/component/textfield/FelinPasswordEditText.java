package com.alibaba.felin.theme.component.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.aliexpress.app.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinPasswordEditText extends AppCompatEditText {
    public static final int TOGGLE_OPACITY = 0;
    public static final int TOGGLE_STRIKETHROUGH = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f10970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f10971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColorInt
    public int f10972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10973d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ToggleType {
    }

    public FelinPasswordEditText(Context context) {
        this(context, null);
    }

    private void setHiddenIconFromType(int i10) {
        if (i10 == 0) {
            Drawable drawableMutate = ContextCompat.c.b(getContext(), 2131231979).mutate();
            this.f10971b = drawableMutate;
            drawableMutate.setAlpha(96);
        } else if (i10 == 1) {
            Drawable drawableMutate2 = ContextCompat.c.b(getContext(), 2131231980).mutate();
            this.f10971b = drawableMutate2;
            drawableMutate2.setAlpha(137);
        }
    }

    public final void a() {
        if (this.f10973d) {
            setInputType(145);
        } else {
            setInputType(129);
        }
        Drawable[] drawables = getDrawables();
        if (this.f10973d) {
            drawables[2] = this.f10970a;
        } else {
            drawables[2] = this.f10971b;
        }
        Drawable drawable = drawables[0];
        Drawable drawable2 = drawables[1];
        Drawable drawableD = drawables[2];
        if (this.f10972c != 0) {
            drawableD = a.d(drawableD);
            a.b.g(drawableD, this.f10972c);
        }
        TextViewCompat.b.g(this, drawable, drawable2, drawableD, drawables[3]);
    }

    public Drawable[] getDrawables() {
        return getCompoundDrawablesRelative();
    }

    @ColorInt
    public int getTintColor() {
        return this.f10972c;
    }

    public boolean isPasswordVisible() {
        return this.f10973d;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            int x10 = (int) motionEvent.getX();
            Rect bounds = getDrawables()[2].getBounds();
            boolean z10 = false;
            boolean z11 = (getResources().getConfiguration().getLayoutDirection() != 1) && x10 >= getWidth() - bounds.width();
            if (getResources().getConfiguration().getLayoutDirection() == 1 && x10 <= bounds.width()) {
                z10 = true;
            }
            if (z11 || z10) {
                togglePasswordVisibility();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setHiddenDrawable(Drawable drawable) {
        this.f10971b = drawable;
        a();
    }

    @Override // android.widget.TextView
    public void setInputType(int i10) {
        Typeface typeface = getTypeface();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setInputType(i10);
        setTypeface(typeface);
        setSelection(selectionStart, selectionEnd);
    }

    public void setPasswordVisible(boolean z10) {
        this.f10973d = z10;
        a();
    }

    public void setShownDrawable(Drawable drawable) {
        this.f10970a = drawable;
        a();
    }

    public void setTintColor(@ColorInt int i10) {
        this.f10972c = i10;
        a();
    }

    public void setTintColorRes(@ColorRes int i10) {
        this.f10972c = ContextCompat.b(getContext(), i10);
        a();
    }

    public void setToggleType(int i10) {
        Drawable drawableMutate = ContextCompat.c.b(getContext(), 2131231979).mutate();
        this.f10970a = drawableMutate;
        drawableMutate.setAlpha(137);
        setHiddenIconFromType(i10);
        a();
    }

    public void togglePasswordVisibility() {
        setPasswordVisible(!this.f10973d);
    }

    public FelinPasswordEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969357);
    }

    public FelinPasswordEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, d.X0, i10, 0);
        try {
            this.f10970a = typedArrayObtainStyledAttributes.getDrawable(2);
            this.f10971b = typedArrayObtainStyledAttributes.getDrawable(0);
            int i11 = typedArrayObtainStyledAttributes.getInt(4, 0);
            if (this.f10970a == null) {
                Drawable drawableMutate = ContextCompat.c.b(getContext(), 2131231979).mutate();
                this.f10970a = drawableMutate;
                drawableMutate.setAlpha(137);
            }
            if (this.f10971b == null) {
                setHiddenIconFromType(i11);
            }
            this.f10972c = typedArrayObtainStyledAttributes.getColor(3, 0);
            this.f10973d = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
            a();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void setHiddenDrawable(@DrawableRes int i10) {
        this.f10971b = ContextCompat.c.b(getContext(), i10);
        a();
    }

    public void setShownDrawable(@DrawableRes int i10) {
        this.f10970a = ContextCompat.c.b(getContext(), i10);
        a();
    }
}
