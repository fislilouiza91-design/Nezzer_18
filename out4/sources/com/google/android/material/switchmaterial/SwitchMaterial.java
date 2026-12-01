package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.n;
import ij1.a;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SwitchMaterial extends SwitchCompat {
    public static final int[][] e = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    @NonNull
    public final a a;

    @Nullable
    public ColorStateList b;

    @Nullable
    public ColorStateList c;
    public boolean d;

    public SwitchMaterial(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.b == null) {
            int iB = fj1.a.b(2130968962, this);
            int iB2 = fj1.a.b(2130968945, this);
            float dimension = getResources().getDimension(2131166219);
            a aVar = this.a;
            if (aVar.a) {
                float fI = BitmapDescriptorFactory.HUE_RED;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    WeakHashMap weakHashMap = ViewCompat.a;
                    fI += ViewCompat.i.i((View) parent);
                }
                dimension += fI;
            }
            int iA = aVar.a(dimension, iB);
            this.b = new ColorStateList(e, new int[]{fj1.a.e(1.0f, iB, iB2), iA, fj1.a.e(0.38f, iB, iB2), iA});
        }
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.c == null) {
            int iB = fj1.a.b(2130968962, this);
            int iB2 = fj1.a.b(2130968945, this);
            int iB3 = fj1.a.b(2130968954, this);
            this.c = new ColorStateList(e, new int[]{fj1.a.e(0.54f, iB, iB2), fj1.a.e(0.32f, iB, iB3), fj1.a.e(0.12f, iB, iB2), fj1.a.e(0.12f, iB, iB3)});
        }
        return this.c;
    }

    public boolean isUseMaterialThemeColors() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.widget.CompoundButton*/.onAttachedToWindow();
        if (this.d && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.d && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.d = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList((ColorStateList) null);
            setTrackTintList((ColorStateList) null);
        }
    }

    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130970371);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(qj1.a.a(context, attributeSet, i, 2131952926), attributeSet, i);
        Context context2 = getContext();
        this.a = new a(context2);
        int[] iArr = d.C3;
        n.a(context2, attributeSet, i, 2131952926);
        n.b(context2, attributeSet, iArr, i, 2131952926, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, 2131952926);
        this.d = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
