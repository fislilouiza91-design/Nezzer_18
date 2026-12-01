package com.alibaba.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import h2.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class FooterBehavior extends CoordinatorLayout.Behavior<View> {
    public static final b b = new b();
    public int a;

    public FooterBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr) {
        if ((i2 > 0 && this.a < 0) || (i2 < 0 && this.a > 0)) {
            view.animate().cancel();
            this.a = 0;
        }
        int i3 = this.a + i2;
        this.a = i3;
        b bVar = b;
        if (i3 > 30) {
            d1 d1VarA = ViewCompat.a(view);
            d1VarA.h(view.getHeight());
            d1VarA.a(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            d1VarA.d(bVar);
            d1VarA.c(200L);
            d1VarA.g();
            return;
        }
        if (i3 < 0) {
            d1 d1VarA2 = ViewCompat.a(view);
            d1VarA2.h(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            d1VarA2.a(1.0f);
            d1VarA2.d(bVar);
            d1VarA2.c(200L);
            d1VarA2.g();
        }
    }

    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
        return (i & 2) != 0;
    }
}
