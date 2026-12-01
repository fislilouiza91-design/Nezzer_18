package com.aliexpress.component.countrypicker;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements g0 {
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(view.getPaddingLeft(), windowInsetsCompat.a.f(1).b, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }
}
