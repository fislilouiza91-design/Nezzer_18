package com.alibaba.felin.theme.component.list;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinThemeListItemView extends FrameLayout {
    public static final int VARIANT_ONE_LINE_TEXT = 0;
    public static final int VARIANT_ONE_LINE_TEXT_AVATAR = 2;
    public static final int VARIANT_ONE_LINE_TEXT_ICON = 1;
    public static final int VARIANT_ONE_LINE_TEXT_ICON_AVATAR = 3;
    public static final int VARIANT_THREE_LINE_TEXT = 8;
    public static final int VARIANT_THREE_LINE_TEXT_AVATAR = 10;
    public static final int VARIANT_THREE_LINE_TEXT_ICON = 9;
    public static final int VARIANT_THREE_LINE_TEXT_ICON_AVATAR = 11;
    public static final int VARIANT_TWO_LINE_TEXT = 4;
    public static final int VARIANT_TWO_LINE_TEXT_AVATAR = 6;
    public static final int VARIANT_TWO_LINE_TEXT_ICON = 5;
    public static final int VARIANT_TWO_LINE_TEXT_ICON_AVATAR = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f10959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f10960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f10961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f10962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f10963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f10964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f10965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f10966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f10967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f10968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10969k;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ListItemVariant {
    }

    public FelinThemeListItemView(Context context) {
        this(context, null);
    }

    public final void a(AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, d.W0, i10, i11);
        try {
            setVariant(typedArrayObtainStyledAttributes.getInt(2, 0));
            setPrimaryText(typedArrayObtainStyledAttributes.getString(3));
            setSecondaryText(typedArrayObtainStyledAttributes.getString(4));
            setTertiaryText(typedArrayObtainStyledAttributes.getString(5));
            setIcon(typedArrayObtainStyledAttributes.getDrawable(1));
            setAvatar(typedArrayObtainStyledAttributes.getDrawable(0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Nullable
    public Drawable getAvatar() {
        ImageView imageView = this.f10963e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    @Nullable
    public Drawable getIcon() {
        ImageView imageView = this.f10962d;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getPrimaryText() {
        return this.f10959a.getText();
    }

    @Nullable
    public CharSequence getSecondaryText() {
        TextView textView = this.f10960b;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    @Nullable
    public CharSequence getTertiaryText() {
        TextView textView = this.f10961c;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    public int getVariant() {
        return this.f10969k;
    }

    public void setAvatar(@DrawableRes int i10) {
        setAvatar(ContextCompat.c.b(getContext(), i10));
    }

    public void setIcon(@DrawableRes int i10) {
        setIcon(ContextCompat.c.b(getContext(), i10));
    }

    public void setPrimaryText(@StringRes int i10) {
        setPrimaryText(getContext().getString(i10));
    }

    public void setSecondaryText(@StringRes int i10) {
        setSecondaryText(getContext().getString(i10));
    }

    public void setTertiaryText(@StringRes int i10) {
        setTertiaryText(getContext().getString(i10));
    }

    public void setVariant(int i10) {
        int i11;
        this.f10969k = i10;
        switch (i10) {
            case 1:
                i11 = 2131559236;
                break;
            case 2:
                i11 = 2131559234;
                break;
            case 3:
                i11 = 2131559235;
                break;
            case 4:
                i11 = 2131559241;
                break;
            case 5:
                i11 = 2131559244;
                break;
            case 6:
                i11 = 2131559242;
                break;
            case 7:
                i11 = 2131559243;
                break;
            case 8:
                i11 = 2131559237;
                break;
            case 9:
                i11 = 2131559240;
                break;
            case 10:
                i11 = 2131559238;
                break;
            case 11:
                i11 = 2131559239;
                break;
            default:
                i11 = 2131559233;
                break;
        }
        removeAllViews();
        LayoutInflater.from(getContext()).inflate(i11, this);
        this.f10959a = (TextView) findViewById(2131364552);
        this.f10960b = (TextView) findViewById(2131364553);
        this.f10961c = (TextView) findViewById(2131364554);
        this.f10962d = (ImageView) findViewById(2131364550);
        this.f10963e = (ImageView) findViewById(2131364549);
        setPrimaryText(this.f10964f);
        setSecondaryText(this.f10965g);
        setTertiaryText(this.f10966h);
        setIcon(this.f10967i);
        setAvatar(this.f10968j);
    }

    public FelinThemeListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969356);
    }

    public void setPrimaryText(CharSequence charSequence) {
        this.f10964f = charSequence;
        this.f10959a.setText(charSequence);
    }

    public void setSecondaryText(CharSequence charSequence) {
        this.f10965g = charSequence;
        TextView textView = this.f10960b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setTertiaryText(CharSequence charSequence) {
        this.f10966h = charSequence;
        TextView textView = this.f10961c;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public FelinThemeListItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(attributeSet, i10, 0);
    }

    public void setAvatar(Drawable drawable) {
        this.f10968j = drawable;
        ImageView imageView = this.f10963e;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f10967i = drawable;
        ImageView imageView = this.f10962d;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    @TargetApi(JSONToken.SET)
    public FelinThemeListItemView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(attributeSet, i10, i11);
    }
}
