package p50;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitGroup;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.HashMap;
import ke.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final boolean a(@Nullable SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626427204")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("626427204", new Object[]{this, selectedShippingInfo})).booleanValue();
        }
        return selectedShippingInfo == null || selectedShippingInfo.getUnreachable();
    }

    public final void b(@Nullable SelectedShippingInfo selectedShippingInfo, @NotNull String str, int i, @Nullable String str2, boolean z) {
        HashMap map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989437382")) {
            iSurgeon.surgeon$dispatch("989437382", new Object[]{this, selectedShippingInfo, "Page_Detail", str, Integer.valueOf(i), str2, Boolean.valueOf(z)});
            return;
        }
        HashMap map2 = new HashMap();
        if (selectedShippingInfo != null) {
            String utParams = selectedShippingInfo.getUtParams();
            if (utParams == null) {
                utParams = InitSecurityBridge.BLANK_STRING;
            }
            try {
                map = (HashMap) JSON.parseObject(utParams, new TypeReference<HashMap<String, String>>() { // from class: com.aliexpress.android.moduleaidetail.legacy.smartsku.biz.track.ShippingTrackHelper$trackShippingInfoV2$utParamsMap$1
                }, new Feature[0]);
            } catch (Exception unused) {
                map = null;
            }
            if (map != null) {
                map2.putAll(map);
            }
        }
        if (str2 != null) {
            map2.put("stock", str2);
        }
        String strConcat = "a1z65.detail.delivery.".concat(z ? ReachLimitGroup.GROUP_TYPE_UNAVAILABLE : "0");
        if (i == 0) {
            i.E("Page_Detail", str, strConcat, map2);
        } else if (x50.a.a.b()) {
            i.e("Page_Detail", str, strConcat, map2);
        }
    }
}
