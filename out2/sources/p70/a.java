package p70;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.moduleaisku.util.s;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.module.product.service.pojo.ProductShippingInfoVO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Bundle a(@Nullable String str, int i, int i2, int i3, @Nullable String str2, @Nullable String str3, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364382382")) {
            return (Bundle) iSurgeon.surgeon$dispatch("-364382382", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str2, str3, jSONObject});
        }
        Bundle bundle = new Bundle();
        bundle.putString("carrierId", str);
        bundle.putInt("quantity", i);
        bundle.putInt("maxLimit", i2);
        bundle.putInt("quantityMax", i3);
        bundle.putInt("fromPageId", 1);
        bundle.putString(LoginRefererHolder.EXT_PARAM, str2);
        bundle.putBoolean("isAEPlus", true);
        bundle.putBoolean("usingNewDXShipping", true);
        ProductShippingInfoVO productShippingInfoVO = new ProductShippingInfoVO();
        productShippingInfoVO.productId = str3;
        productShippingInfoVO.processingTime = jSONObject != null ? jSONObject.getString("processingTime") : null;
        s sVar = s.a;
        Boolean bool = jSONObject != null ? jSONObject.getBoolean("sellByLot") : null;
        productShippingInfoVO.buyingUnit = sVar.a(bool == null ? false : bool.booleanValue());
        ProductDetail.PackageInfo packageInfo = new ProductDetail.PackageInfo();
        Integer integer = jSONObject != null ? jSONObject.getInteger("height") : null;
        packageInfo.height = integer == null ? 0 : integer.intValue();
        Integer integer2 = jSONObject != null ? jSONObject.getInteger("length") : null;
        packageInfo.length = integer2 == null ? 0 : integer2.intValue();
        Integer integer3 = jSONObject != null ? jSONObject.getInteger("width") : null;
        packageInfo.width = integer3 == null ? 0 : integer3.intValue();
        Float f = jSONObject != null ? jSONObject.getFloat("weight") : null;
        packageInfo.weight = f == null ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f.floatValue();
        productShippingInfoVO.packageInfo = packageInfo;
        bundle.putSerializable("extra_shipping_info", productShippingInfoVO);
        bundle.putBoolean("useNewRenderApi", false);
        AEApp aEApp = com.aidc.immortal.a.a;
        SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("detail_working_day", 0) : null;
        bundle.putInt("workingDayViewCount", sharedPreferences != null ? sharedPreferences.getInt("workingDayViewCount", 0) : 0);
        return bundle;
    }
}
