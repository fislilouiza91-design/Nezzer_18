package com.facebook;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.placeorder.biz.ui.half.PlaceOrderHalfScreenActivity;
import com.facebook.internal.FeatureManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class m implements FeatureManager.a, g0 {
    public static String a(long j, long j2, StringBuilder sb) {
        sb.append(j - j2);
        return sb.toString();
    }

    public static String c(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static void d(Exception exc, HashMap map, String str, String str2, HashMap map2) {
        map.put(str, exc.getMessage());
        aj1.j.g(str2, map2);
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z) {
        if (z) {
            p.o = true;
        }
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return PlaceOrderHalfScreenActivity.L(view, windowInsetsCompat);
    }
}
