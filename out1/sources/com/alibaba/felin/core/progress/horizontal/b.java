package com.alibaba.felin.core.progress.horizontal;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends LayerDrawable implements h, j, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f9913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f9914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f9915d;

    @Override // com.alibaba.felin.core.progress.horizontal.j
    public boolean getShowTrack() {
        return this.f9913b.f9933k;
    }

    @Override // com.alibaba.felin.core.progress.horizontal.h
    public boolean getUseIntrinsicPadding() {
        return this.f9913b.getUseIntrinsicPadding();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.j
    public void setShowTrack(boolean z10) {
        k kVar = this.f9913b;
        boolean z11 = kVar.f9933k;
        if (z11 != z10) {
            if (z11 != z10) {
                kVar.f9933k = z10;
                kVar.invalidateSelf();
            }
            int i10 = this.f9912a;
            if (!z10) {
                i10 *= 2;
            }
            this.f9914c.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"NewApi"})
    public void setTint(@ColorInt int i10) {
        this.f9913b.setTint(i10);
        this.f9914c.setTint(i10);
        this.f9915d.setTint(i10);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.m
    @SuppressLint({"NewApi"})
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f9913b.setTintList(colorStateList);
        this.f9914c.setTintList(colorStateList);
        this.f9915d.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.m
    @SuppressLint({"NewApi"})
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f9913b.setTintMode(mode);
        this.f9914c.setTintMode(mode);
        this.f9915d.setTintMode(mode);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.h
    public void setUseIntrinsicPadding(boolean z10) {
        this.f9913b.setUseIntrinsicPadding(z10);
        this.f9914c.setUseIntrinsicPadding(z10);
        this.f9915d.setUseIntrinsicPadding(z10);
    }
}
