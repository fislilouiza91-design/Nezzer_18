package com.alibaba.felin.theme.component.grid;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinThemeGridItemView extends FrameLayout {
    public static final int ICON_GRAVITY_END = 1;
    public static final int ICON_GRAVITY_START = 0;
    public static final int VARIANT_ONE_LINE_TEXT = 0;
    public static final int VARIANT_ONE_LINE_TEXT_ICON = 1;
    public static final int VARIANT_TWO_LINE_TEXT = 2;
    public static final int VARIANT_TWO_LINE_TEXT_ICON = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f10947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f10948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f10949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f10950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f10951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f10952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @ColorInt
    public int f10953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ColorInt
    public int f10954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f10955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f10956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10958l;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GridItemVariant {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface IconGravity {
    }

    public FelinThemeGridItemView(Context context) {
        this(context, null);
    }

    @LayoutRes
    private int getOneLineIconLayout() {
        return this.f10958l == 1 ? 2131559228 : 2131559229;
    }

    @LayoutRes
    private int getTwoLineIconLayout() {
        return this.f10958l == 1 ? 2131559231 : 2131559232;
    }

    public final void a(AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, d.V0, i10, i11);
        try {
            setIcon(typedArrayObtainStyledAttributes.getDrawable(0));
            this.f10958l = typedArrayObtainStyledAttributes.getInt(1, 0);
            setVariant(typedArrayObtainStyledAttributes.getInt(2, 0));
            setPrimaryText(typedArrayObtainStyledAttributes.getString(3));
            setSecondaryText(typedArrayObtainStyledAttributes.getString(5));
            int color = typedArrayObtainStyledAttributes.getColor(4, 0);
            if (color != 0) {
                setPrimaryTextColor(color);
            }
            int color2 = typedArrayObtainStyledAttributes.getColor(6, 0);
            if (color2 != 0) {
                setSecondaryTextColor(color2);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @ColorInt
    public int getCurrentPrimaryTextColor() {
        return this.f10947a.getCurrentTextColor();
    }

    @ColorInt
    public int getCurrentSecondaryTextColor() {
        TextView textView = this.f10948b;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return 0;
    }

    public Drawable getIcon() {
        ImageView imageView = this.f10949c;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public int getIconGravity() {
        return this.f10958l;
    }

    public CharSequence getPrimaryText() {
        return this.f10947a.getText();
    }

    public ColorStateList getPrimaryTextColors() {
        return this.f10947a.getTextColors();
    }

    public CharSequence getSecondaryText() {
        TextView textView = this.f10948b;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    public ColorStateList getSecondaryTextColors() {
        TextView textView = this.f10948b;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    public int getVariant() {
        return this.f10957k;
    }

    public void setIcon(@DrawableRes int i10) {
        setIcon(ContextCompat.c.b(getContext(), i10));
    }

    public void setIconGravity(int i10) {
        this.f10958l = i10;
        setVariant(this.f10957k);
    }

    public void setPrimaryText(@StringRes int i10) {
        setPrimaryText(getContext().getString(i10));
    }

    public void setPrimaryTextColor(ColorStateList colorStateList) {
        this.f10955i = colorStateList;
        this.f10947a.setTextColor(colorStateList);
    }

    public void setPrimaryTextColorRes(@ColorRes int i10) {
        setPrimaryTextColor(ContextCompat.b(getContext(), i10));
    }

    public void setSecondaryText(@StringRes int i10) {
        setSecondaryText(getContext().getString(i10));
    }

    public void setSecondaryTextColor(ColorStateList colorStateList) {
        this.f10956j = colorStateList;
        TextView textView = this.f10948b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setSecondaryTextColorRes(@ColorRes int i10) {
        setSecondaryTextColor(ContextCompat.b(getContext(), i10));
    }

    public void setVariant(int i10) {
        int oneLineIconLayout;
        this.f10957k = i10;
        if (i10 == 1) {
            oneLineIconLayout = getOneLineIconLayout();
        } else if (i10 != 2) {
            oneLineIconLayout = i10 != 3 ? 2131559227 : getTwoLineIconLayout();
        } else {
            oneLineIconLayout = 2131559230;
        }
        removeAllViews();
        LayoutInflater.from(getContext()).inflate(oneLineIconLayout, this);
        this.f10947a = (TextView) findViewById(2131363706);
        this.f10948b = (TextView) findViewById(2131363707);
        this.f10949c = (ImageView) findViewById(2131363705);
        setPrimaryText(this.f10950d);
        ColorStateList colorStateList = this.f10955i;
        if (colorStateList != null) {
            setPrimaryTextColor(colorStateList);
        }
        int i11 = this.f10953g;
        if (i11 != 0) {
            setPrimaryTextColor(i11);
        }
        setSecondaryText(this.f10951e);
        ColorStateList colorStateList2 = this.f10956j;
        if (colorStateList2 != null) {
            setSecondaryTextColor(colorStateList2);
        }
        int i12 = this.f10954h;
        if (i12 != 0) {
            setSecondaryTextColor(i12);
        }
        setIcon(this.f10952f);
    }

    public FelinThemeGridItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969352);
    }

    public void setPrimaryText(CharSequence charSequence) {
        this.f10950d = charSequence;
        this.f10947a.setText(charSequence);
    }

    public void setSecondaryText(CharSequence charSequence) {
        this.f10951e = charSequence;
        TextView textView = this.f10948b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public FelinThemeGridItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(attributeSet, i10, 0);
    }

    public void setPrimaryTextColor(@ColorInt int i10) {
        this.f10953g = i10;
        this.f10947a.setTextColor(i10);
    }

    public void setIcon(Drawable drawable) {
        this.f10952f = drawable;
        ImageView imageView = this.f10949c;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setSecondaryTextColor(@ColorInt int i10) {
        this.f10954h = i10;
        TextView textView = this.f10948b;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    @TargetApi(JSONToken.SET)
    public FelinThemeGridItemView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(attributeSet, i10, i11);
    }
}
