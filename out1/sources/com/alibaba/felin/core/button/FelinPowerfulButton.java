package com.alibaba.felin.core.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinPowerfulButton extends AppCompatButton {
    public static final int BL_TR = 5;
    public static final int BOTTOM_TOP = 4;
    public static final int BR_TL = 3;
    public static final int BUTTON_TYPE_FLAT_BORDERLESS = 2;
    public static final int BUTTON_TYPE_FLAT_COLOR = 1;
    public static final int BUTTON_TYPE_RAISED = 0;
    public static final int LEFT_RIGHT = 6;
    public static final int RIGHT_LEFT = 2;
    public static final int SHAPE_TYPE_RECTANGLE = 0;
    public static final int SHAPE_TYPE_ROUND_RECT = 1;
    public static final int TL_BR = 7;
    public static final int TOP_BOTTOM = 0;
    public static final int TR_BL = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f9417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[][] f9418i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9419j;
    GradientDrawable.Orientation mGradientOrientation;
    ColorStateList mTextColorStateList;

    public FelinPowerfulButton(Context context) {
        this(context, null);
    }

    public static int a(float f10) {
        return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static int darkenColor(int i10) {
        float[] fArr = new float[3];
        Color.colorToHSV(i10, fArr);
        fArr[2] = fArr[2] * 0.8f;
        return Color.HSVToColor(fArr);
    }

    private void setDefaultRippleColor(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{2130968946});
        typedArrayObtainStyledAttributes.getColor(0, -65536);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onSizeChanged(i10, i11, i13, i13);
        GradientDrawable gradientDrawable = new GradientDrawable();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(this.f9416g);
        int i14 = this.f9413d;
        if (i14 == 2) {
            drawable = (RippleDrawable) ContextCompat.c.b(getContext(), 2131232004);
        } else {
            RippleDrawable rippleDrawable = (RippleDrawable) ContextCompat.c.b(getContext(), 2131232005);
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[][] iArr = this.f9418i;
            stateListDrawable.addState(iArr[1], gradientDrawable);
            stateListDrawable.addState(iArr[2], gradientDrawable2);
            rippleDrawable.setDrawableByLayerId(2131363626, new InsetDrawable((Drawable) stateListDrawable, a(4.0f), a(6.0f), a(4.0f), a(6.0f)));
            gradientDrawable.setShape(0);
            gradientDrawable2.setShape(0);
            if (this.f9414e == 1) {
                float f10 = i11 / 2;
                gradientDrawable.setCornerRadius(f10);
                gradientDrawable2.setCornerRadius(f10);
            } else {
                float f11 = this.f9419j;
                gradientDrawable.setCornerRadius(f11);
                gradientDrawable2.setCornerRadius(f11);
            }
            if (i14 == 2) {
                gradientDrawable.setColor(0);
            } else {
                gradientDrawable.setOrientation(this.mGradientOrientation);
                gradientDrawable.setColors(this.f9417h);
                gradientDrawable.setGradientType(0);
                int i15 = this.f9411b;
                if (i15 > 0) {
                    int i16 = this.f9412c;
                    gradientDrawable.setStroke(i15, i16);
                    gradientDrawable2.setStroke(i15, i16);
                }
                if (this.f9410a) {
                    gradientDrawable.setColor(this.f9415f);
                }
                rippleDrawable.mutate();
            }
            drawable = rippleDrawable;
        }
        setBackgroundDrawable(drawable);
        setPadding(a(8.0f), a(4.0f), a(8.0f), a(4.0f));
    }

    public FelinPowerfulButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130968842);
    }

    public FelinPowerfulButton(Context context, AttributeSet attributeSet, int i10) {
        GradientDrawable.Orientation orientation;
        super(context, attributeSet, i10);
        int[][] iArr = {new int[]{R.attr.state_enabled, R.attr.state_pressed}, new int[]{R.attr.state_enabled}, new int[]{-16842910}};
        this.f9418i = iArr;
        this.f9419j = 0;
        setDefaultRippleColor(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.R0);
        ColorStateList textColors = getTextColors();
        this.mTextColorStateList = textColors;
        int color = typedArrayObtainStyledAttributes.getColor(6, textColors.getColorForState(iArr[1], getCurrentTextColor()));
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{color, color, typedArrayObtainStyledAttributes.getColor(13, -5921114)});
        this.mTextColorStateList = colorStateList;
        setTextColor(colorStateList);
        this.f9416g = typedArrayObtainStyledAttributes.getColor(12, -2105377);
        int i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f9413d = i11;
        this.f9414e = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.f9410a = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f9415f = typedArrayObtainStyledAttributes.getColor(3, -2039584);
        this.f9411b = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        this.f9412c = typedArrayObtainStyledAttributes.getColor(11, Color.parseColor("#bdbdbd"));
        this.f9419j = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, a(2.0f));
        if (i11 == 1 || i11 == 2) {
            setStateListAnimator(null);
        }
        switch (typedArrayObtainStyledAttributes.getInt(7, 0)) {
            case 1:
                orientation = GradientDrawable.Orientation.TR_BL;
                break;
            case 2:
                orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                break;
            case 3:
                orientation = GradientDrawable.Orientation.BR_TL;
                break;
            case 4:
                orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                break;
            case 5:
                orientation = GradientDrawable.Orientation.BL_TR;
                break;
            case 6:
                orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                break;
            case 7:
                orientation = GradientDrawable.Orientation.TL_BR;
                break;
            default:
                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                break;
        }
        this.mGradientOrientation = orientation;
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int[] intArray = getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(5, 0));
            this.f9417h = new int[intArray.length];
            for (int i12 = 0; i12 < intArray.length; i12++) {
                this.f9417h[i12] = ContextCompat.b(context, intArray[i12]);
            }
        } else {
            this.f9417h = new int[]{typedArrayObtainStyledAttributes.getColor(9, -2039584), typedArrayObtainStyledAttributes.getColor(2, -2039584)};
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
