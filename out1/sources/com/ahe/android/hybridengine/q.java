package com.ahe.android.hybridengine;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class q implements androidx.core.view.g0 {
    public static com.aliexpress.adc.utils.l.a a(String str) {
        return new com.aliexpress.adc.utils.l.a().b(str);
    }

    public static void b(String str, String str2, int i10, ArrayList arrayList) {
        arrayList.add(new h.a(str, str2, i10));
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return PlaceOrderActivity.C(view, windowInsetsCompat);
    }
}
