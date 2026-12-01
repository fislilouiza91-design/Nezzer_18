package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final z a = new z();

    @NotNull
    public final c1 a(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3, @NotNull AIDetailBottomBarHelper$observePriceLink$1$action$1 aIDetailBottomBarHelper$observePriceLink$1$action$1) {
        Integer numH;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416866813")) {
            return (c1) iSurgeon.surgeon$dispatch("1416866813", new Object[]{this, jSONObject, jSONObject2, jSONObject3, aIDetailBottomBarHelper$observePriceLink$1$action$1});
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper$observePriceLink$1$action$1, "priceFormatter");
        if (com.aliexpress.android.moduleaisku.util.z.a.b0(jSONObject3)) {
            return new c1.b((String) aIDetailBottomBarHelper$observePriceLink$1$action$1.invoke(jSONObject != null ? jSONObject.getString("secondPrice") : null), (String) aIDetailBottomBarHelper$observePriceLink$1$action$1.invoke(jSONObject != null ? jSONObject.getString("displayPrice") : null));
        }
        if (jSONObject2 == null) {
            String string = jSONObject != null ? jSONObject.getString("mainPrice") : null;
            return string == null ? c1.d.a : new c1.a((String) aIDetailBottomBarHelper$observePriceLink$1$action$1.invoke(string));
        }
        String str = (String) aIDetailBottomBarHelper$observePriceLink$1$action$1.invoke(jSONObject2.getString("bulkPrice"));
        String string2 = jSONObject2.getString("subTitle");
        String string3 = jSONObject2.getString("bulkQuantity");
        if (string3 != null && (numH = kotlin.text.s.h(string3)) != null) {
            iIntValue = numH.intValue();
        }
        return new c1.c(str, string2, iIntValue);
    }
}
