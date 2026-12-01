package com.aliexpress.android.aeaicart.ui;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.alibaba.fastjson.JSONObject;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements g0, zg0.c {
    public final /* synthetic */ int a;

    public static JSONObject a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, str2);
        return jSONObject;
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        switch (this.a) {
            case 0:
                return CartEntryActivity.n(view, windowInsetsCompat);
            case 1:
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.a.f(2).d);
                return windowInsetsCompat;
            default:
                return ol0.a.b(view, windowInsetsCompat);
        }
    }

    public void onConfigUpdate(String str, Map map) {
        k40.b.a(str, map);
    }
}
