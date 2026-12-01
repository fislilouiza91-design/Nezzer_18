package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.WeakHashMap;
import oj1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public final MaterialButton a;

    @NonNull
    public com.google.android.material.shape.a b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    @Nullable
    public PorterDuff.Mode i;

    @Nullable
    public ColorStateList j;

    @Nullable
    public ColorStateList k;

    @Nullable
    public ColorStateList l;

    @Nullable
    public MaterialShapeDrawable m;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q;
    public RippleDrawable r;
    public int s;

    public a(MaterialButton materialButton, @NonNull com.google.android.material.shape.a aVar) {
        this.a = materialButton;
        this.b = aVar;
    }

    @Nullable
    public final p a() {
        RippleDrawable rippleDrawable = this.r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.r.getNumberOfLayers() > 2 ? (p) this.r.getDrawable(2) : (p) this.r.getDrawable(1);
    }

    @Nullable
    public final MaterialShapeDrawable b(boolean z) {
        RippleDrawable rippleDrawable = this.r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (MaterialShapeDrawable) ((LayerDrawable) ((InsetDrawable) this.r.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(@NonNull com.google.android.material.shape.a aVar) {
        this.b = aVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(aVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(aVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(aVar);
        }
    }

    public final void d(@Dimension int i, @Dimension int i2) {
        WeakHashMap weakHashMap = ViewCompat.a;
        AppCompatButton appCompatButton = this.a;
        int iF = ViewCompat.e.f(appCompatButton);
        int paddingTop = appCompatButton.getPaddingTop();
        int iE = ViewCompat.e.e(appCompatButton);
        int paddingBottom = appCompatButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        ViewCompat.e.k(appCompatButton, iF, (paddingTop + i) - i3, iE, (paddingBottom + i2) - i4);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    public final void e() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.b);
        ?? r2 = this.a;
        materialShapeDrawable.h(r2.getContext());
        p1.a.b.h(materialShapeDrawable, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            p1.a.b.i(materialShapeDrawable, mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        materialShapeDrawable.setStrokeWidth(f);
        materialShapeDrawable.setStrokeColor(colorStateList);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(this.b);
        materialShapeDrawable2.setTint(0);
        float f2 = this.h;
        int iB = this.n ? fj1.a.b(2130968962, r2) : 0;
        materialShapeDrawable2.setStrokeWidth(f2);
        materialShapeDrawable2.setStrokeColor(ColorStateList.valueOf(iB));
        MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(this.b);
        this.m = materialShapeDrawable3;
        p1.a.b.g(materialShapeDrawable3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(mj1.a.b(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable}), this.c, this.e, this.d, this.f), this.m);
        this.r = rippleDrawable;
        r2.setInternalBackground(rippleDrawable);
        MaterialShapeDrawable materialShapeDrawableB = b(false);
        if (materialShapeDrawableB != null) {
            materialShapeDrawableB.setElevation(this.s);
        }
    }

    public final void f() {
        MaterialShapeDrawable materialShapeDrawableB = b(false);
        MaterialShapeDrawable materialShapeDrawableB2 = b(true);
        if (materialShapeDrawableB != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            materialShapeDrawableB.setStrokeWidth(f);
            materialShapeDrawableB.setStrokeColor(colorStateList);
            if (materialShapeDrawableB2 != null) {
                float f2 = this.h;
                int iB = this.n ? fj1.a.b(2130968962, this.a) : 0;
                materialShapeDrawableB2.setStrokeWidth(f2);
                materialShapeDrawableB2.setStrokeColor(ColorStateList.valueOf(iB));
            }
        }
    }
}
