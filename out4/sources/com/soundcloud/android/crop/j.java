package com.soundcloud.android.crop;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.f2;
import androidx.core.view.w1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ a a;

    public j(a aVar) {
        this.a = aVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Rect rect;
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insetsA = w1.a(windowInsets, androidx.window.embedding.d.a() | f2.a());
            rect = new Rect(androidx.appcompat.widget.g.a(insetsA), androidx.appcompat.widget.h.a(insetsA), androidx.appcompat.widget.i.a(insetsA), androidx.appcompat.widget.j.a(insetsA));
        } else {
            rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        a aVar = this.a;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        View view2 = aVar.a;
        view2.setPadding(i, i2, i3, view2.getPaddingBottom());
        return windowInsets;
    }
}
