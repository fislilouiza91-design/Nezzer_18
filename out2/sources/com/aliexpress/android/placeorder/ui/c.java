package com.aliexpress.android.placeorder.ui;

import android.text.TextUtils;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.alibaba.fastjson.JSON;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements g0, d61.f.a, zg0.c, zg0.d {
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return PlaceOrderActivity.A(view, windowInsetsCompat);
    }

    public void onConfigUpdate(String str) {
        uw.a.a(str);
    }

    public Object run(d61.f.b bVar) {
        return com.aliexpress.app.optimize.startup.abtest.a.a((d61.f.e) bVar);
    }

    public void onConfigUpdate(String str, Map map) {
        if (TextUtils.equals("ae_launch_traffic", str)) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                String str2 = (String) map.get("gabPriceTags");
                ib0.a.c().A("gabPriceTags", str2);
                String str3 = (String) map.get("gabPriceTagsExclude");
                ib0.a.c().A("gabPriceTagsExclude", str3);
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                HashSet hashSet = eu0.a.a;
                if (zIsEmpty) {
                    hashSet.add("s.click.aliexpress.com");
                    hashSet.add("aff_platform");
                    hashSet.add("aff_short_key");
                } else {
                    List array = JSON.parseArray(str2, String.class);
                    if (array != null) {
                        hashSet.addAll(array);
                    }
                }
                boolean zIsEmpty2 = TextUtils.isEmpty(str3);
                HashSet hashSet2 = eu0.a.b;
                if (zIsEmpty2) {
                    hashSet2.add("sns_Copy");
                } else {
                    List array2 = JSON.parseArray(str3, String.class);
                    if (array2 != null) {
                        hashSet2.addAll(array2);
                    }
                }
                String str4 = (String) map.get("gabPriceExpireTime");
                Objects.requireNonNull(str4);
                eu0.a.c = Float.parseFloat(str4);
                ib0.a.c().v("gabPriceExpireTime", eu0.a.c);
                String str5 = (String) map.get("gabPriceForceToClose");
                Objects.requireNonNull(str5);
                eu0.a.d = Boolean.parseBoolean(str5);
                ib0.a.c().u("gabPriceForceToClose", eu0.a.d);
            } catch (Exception e) {
                eu0.i.a("configCallBack", e);
                e.printStackTrace();
            }
        }
    }
}
