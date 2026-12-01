package b90;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    public b(@NotNull String str) {
        i.f(str, "productDetailTitle");
        this.a = str;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072548672")) {
            iSurgeon.surgeon$dispatch("-2072548672", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        new a90.d(4).a(jSONObject, iVar, aVar);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("title", this.a);
        l lVar = l.a;
        jSONObject3.put("viewGroupDetail", jSONObject4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("imageUrl", jSONObject.getString("skuImg"));
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("current", iVar.e());
        String string = jSONObject.getString("stock");
        if (string == null) {
            string = "10";
        }
        jSONObject6.put("max", string);
        jSONObject6.put("min", "1");
        jSONObject6.put("disableDelete", Boolean.TRUE);
        JSONObject jSONObjectB = com.aliexpress.android.aehome.page.f.b(jSONObject5, jSONObject6, "quantity");
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        JSONObject jSONObject9 = jSONObject.getJSONObject("price");
        jSONObject8.put("formattedAmount", jSONObject9 != null ? jSONObject9.get("formatedAmount") : null);
        JSONObject jSONObject10 = jSONObject.getJSONObject("originalPrice");
        jSONObject8.put("formattedOriginalAmount", jSONObject10 != null ? jSONObject10.get("formatedAmount") : null);
        JSONObject jSONObject11 = new JSONObject();
        jSONObject11.put("color", CssStyle.DEFAULT_TEXT_COLOR);
        jSONObject11.put("fontSize", "12");
        jSONObject11.put("bold", "true");
        jSONObject8.put("cssStyle", jSONObject11);
        jSONObject7.put("retailPrice", jSONObject8);
        jSONObjectB.put("children", jSONObject7);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.add("retailPrice");
        jSONObjectB.put("displayPriceKeys", jSONArray2);
        jSONObject5.put("prices", jSONObjectB);
        jSONArray.add(jSONObject5);
        jSONObject3.put("intentionOrderList", jSONArray);
        jSONObject2.put("id", "12351");
        jSONObject2.put("tag", "aeg_group_info");
        jSONObject2.put("type", "aeg_group_info");
        jSONObject2.put("compName", "aeg_group_info_std");
        jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject2, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        List<jt.b> listC = aVar.c();
        i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listC);
        poDMComponent.setFloorIndex(4);
        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
        new a90.f(4).a(jSONObject, iVar, aVar);
    }
}
