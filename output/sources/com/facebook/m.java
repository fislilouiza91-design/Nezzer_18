package com.facebook;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.placeorder.biz.ui.half.PlaceOrderHalfScreenActivity;
import com.facebook.internal.FeatureManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class m implements FeatureManager.a, g0 {
    public static String a(long j12, long j13, StringBuilder sb2) {
        sb2.append(j12 - j13);
        return sb2.toString();
    }

    public static String c(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static void d(Exception exc, HashMap map, String str, String str2, HashMap map2) {
        map.put(str, exc.getMessage());
        aj1.j.g(str2, map2);
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            p.f42896o = true;
        }
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return PlaceOrderHalfScreenActivity.L(view, windowInsetsCompat);
    }
}
