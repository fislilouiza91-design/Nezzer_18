package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends b {
    @Override // com.google.android.material.tabs.b
    public final void b(TabLayout tabLayout, View view, View view2, float f, @NonNull Drawable drawable) {
        float fSin;
        float fCos;
        RectF rectFA = b.a(tabLayout, view);
        RectF rectFA2 = b.a(tabLayout, view2);
        if (rectFA.left < rectFA2.left) {
            double d = (((double) f) * 3.141592653589793d) / 2.0d;
            fSin = (float) (1.0d - Math.cos(d));
            fCos = (float) Math.sin(d);
        } else {
            double d2 = (((double) f) * 3.141592653589793d) / 2.0d;
            fSin = (float) Math.sin(d2);
            fCos = (float) (1.0d - Math.cos(d2));
        }
        int i = (int) rectFA.left;
        int i2 = (int) rectFA2.left;
        LinearInterpolator linearInterpolator = aj1.a.a;
        int iRound = Math.round(fSin * (i2 - i)) + i;
        int i3 = drawable.getBounds().top;
        int i4 = (int) rectFA.right;
        drawable.setBounds(iRound, i3, Math.round(fCos * (((int) rectFA2.right) - i4)) + i4, drawable.getBounds().bottom);
    }
}
