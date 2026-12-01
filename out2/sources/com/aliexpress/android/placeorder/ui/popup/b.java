package com.aliexpress.android.placeorder.ui.popup;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements g0, yu1.g {
    public final /* synthetic */ Object a;

    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel.N0((GalaxyPlaceOrderMainViewModel.checkout.8) this.a, obj);
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return c.a((View) this.a, view, windowInsetsCompat);
    }
}
