package yz;

import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.shopcart.service.IShopCartService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.ranges.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    @Nullable
    public final Pair<Integer, JSONObject> a(@NotNull List<? extends JSONObject> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371383693")) {
            return (Pair) iSurgeon.surgeon$dispatch("-371383693", new Object[]{this, list});
        }
        i.f(list, "elements");
        for (JSONObject jSONObject : list) {
            if (i.a(jSONObject.getString("code"), "fusionBar") || i.a(jSONObject.getString("type"), "fusionBar")) {
                if (i < 0) {
                    return null;
                }
                return new Pair<>(Integer.valueOf(i), list.get(i));
            }
            i++;
        }
        i = -1;
        if (i < 0) {
            return null;
        }
        return new Pair<>(Integer.valueOf(i), list.get(i));
    }

    @NotNull
    public final List<JSONObject> b(@NotNull List<? extends JSONObject> list, int i, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744257016")) {
            return (List) iSurgeon.surgeon$dispatch("-744257016", new Object[]{this, list, Integer.valueOf(i), jSONObject});
        }
        i.f(list, "elements");
        i.f(jSONObject, AHEWrapperView.DATA);
        ArrayList arrayListJ0 = y.j0(list);
        arrayListJ0.add(h.b(i, 0, arrayListJ0.size()), jSONObject);
        return y.i0(arrayListJ0);
    }

    public final boolean c(@NotNull List<? extends JSONObject> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "855640140")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("855640140", new Object[]{this, list})).booleanValue();
        }
        i.f(list, "elements");
        return list.isEmpty();
    }

    @NotNull
    public final List<JSONObject> d(@NotNull List<? extends JSONObject> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475451520")) {
            return (List) iSurgeon.surgeon$dispatch("1475451520", new Object[]{this, list});
        }
        i.f(list, "elements");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            JSONObject jSONObject = (JSONObject) obj;
            if (!i.a(jSONObject.getString("code"), "fusionBar") && !i.a(jSONObject.getString("type"), "fusionBar")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public final Map<String, String> e(@NotNull JSONObject jSONObject) {
        IShopCartService serviceInstance;
        JSONObject floatingbarData;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212280392")) {
            return (Map) iSurgeon.surgeon$dispatch("-212280392", new Object[]{this, jSONObject});
        }
        i.f(jSONObject, "fusionBarElement");
        String string = jSONObject.getString("excludedPromotion");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (string.length() == 0 || (serviceInstance = c.getServiceInstance(IShopCartService.class)) == null || (floatingbarData = serviceInstance.getFloatingbarData(i0.i(new Pair[]{new Pair("scene", "fusionBar"), new Pair("hostPage", OrderSearchActivity.CLICK_CONTROL_SPM), new Pair("style", "compact")}))) == null || (jSONObject2 = floatingbarData.getJSONObject("guideProgressAtmos")) == null) {
            return null;
        }
        String string2 = jSONObject2.getString("promotionId");
        if (string2 != null) {
            str = string2;
        }
        if (str.length() == 0 || string.equals(str)) {
            return null;
        }
        return i0.i(new Pair[]{new Pair("scene", "fusionBar"), new Pair("hostPage", OrderSearchActivity.CLICK_CONTROL_SPM), new Pair("style", "compact"), new Pair("promotionId", str)});
    }
}
