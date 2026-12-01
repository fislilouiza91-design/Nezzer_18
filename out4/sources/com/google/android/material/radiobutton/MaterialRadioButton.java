package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.c;
import com.aliexpress.app.d;
import com.google.android.material.internal.n;
import fj1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MaterialRadioButton extends AppCompatRadioButton {
    public static final int[][] c = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    @Nullable
    public ColorStateList a;
    public boolean b;

    public MaterialRadioButton(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.a == null) {
            int iB = a.b(2130968945, this);
            int iB2 = a.b(2130968954, this);
            int iB3 = a.b(2130968962, this);
            this.a = new ColorStateList(c, new int[]{a.e(1.0f, iB3, iB), a.e(0.54f, iB3, iB2), a.e(0.38f, iB3, iB2), a.e(0.38f, iB3, iB2)});
        }
        return this.a;
    }

    public boolean isUseMaterialThemeColors() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.widget.RadioButton*/.onAttachedToWindow();
        if (this.b && c.a.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUseMaterialThemeColors(boolean z) {
        this.b = z;
        if (z) {
            c.a.c(this, getMaterialThemeColorsTintList());
        } else {
            c.a.c(this, (ColorStateList) null);
        }
    }

    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130970116);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(qj1.a.a(context, attributeSet, i, 2131952925), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayD = n.d(context2, attributeSet, d.o2, i, 2131952925, new int[0]);
        if (typedArrayD.hasValue(0)) {
            c.a.c(this, lj1.c.a(context2, typedArrayD, 0));
        }
        this.b = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }
}
