package b90;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import d80.i;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull i iVar, @NotNull jt.a aVar) {
        char c;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563064716")) {
            iSurgeon.surgeon$dispatch("1563064716", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "481775252")) {
            iSurgeon2.surgeon$dispatch("481775252", new Object[]{this, iVar, aVar});
            c = 2;
        } else {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            String strF = iVar.f();
            if (strF == null) {
                strF = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject3.put("title", strF);
            c = 2;
            jSONObject3.put("uneidtIcon", "https://ae01.alicdn.com/kf/S67fa9f3437574417840f04cf8762d262N/64x64.png");
            if (iVar.g()) {
                jSONObject3.put(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae01.alicdn.com/kf/S9325d8001af746799f052f96f86b6bb1d/154x64.png");
            }
            jSONObject2.put("id", "12348");
            jSONObject2.put("tag", "aeg_shop_title");
            jSONObject2.put("type", "aeg_shop_title");
            jSONObject2.put("compName", "aeg_shop_title_std");
            jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
            PoDMComponent poDMComponent = new PoDMComponent(jSONObject2, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
            List<jt.b> listC = aVar.c();
            kotlin.jvm.internal.i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
            List listB = p.b(listC);
            poDMComponent.setFloorIndex(3);
            listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1804181130")) {
            Object[] objArr = new Object[4];
            objArr[0] = this;
            objArr[1] = jSONObject;
            objArr[c] = iVar;
            objArr[3] = aVar;
            iSurgeon3.surgeon$dispatch("-1804181130", objArr);
            return;
        }
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("imageUrl", jSONObject.getString("skuImg"));
        jSONObject5.put("title", jSONObject.getString("productTitle"));
        JSONArray jSONArray = jSONObject.getJSONArray("skuProps");
        JSONObject jSONObject6 = new JSONObject();
        StringBuilder sb = new StringBuilder();
        if (jSONArray != null) {
            for (Object obj : jSONArray) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                if (i > 0) {
                    sb.append(",");
                }
                sb.append(obj instanceof String ? (String) obj : null);
                i = i2;
            }
        }
        l lVar = l.a;
        jSONObject6.put("skuinfo", sb.toString());
        JSONObject jSONObjectB = com.aliexpress.android.aehome.page.f.b(jSONObject5, jSONObject6, "sku");
        jSONObjectB.put("current", iVar.e());
        String string = jSONObject.getString("stock");
        if (string == null) {
            string = "10";
        }
        jSONObjectB.put("max", string);
        jSONObjectB.put("min", 1);
        JSONObject jSONObject7 = jSONObject.getJSONObject("quantityView");
        jSONObjectB.put("origin", jSONObject7 != null ? jSONObject7.getString("origin") : null);
        JSONObject jSONObjectB2 = com.aliexpress.android.aehome.page.f.b(jSONObject5, jSONObjectB, "quantity");
        JSONObject jSONObject8 = new JSONObject();
        JSONObject jSONObject9 = new JSONObject();
        JSONObject jSONObject10 = jSONObject.getJSONObject("price");
        jSONObject9.put("formattedAmount", jSONObject10 != null ? jSONObject10.get("formatedAmount") : null);
        JSONObject jSONObject11 = jSONObject.getJSONObject("originalPrice");
        jSONObject9.put("formattedOriginalAmount", jSONObject11 != null ? jSONObject11.get("formatedAmount") : null);
        JSONObject jSONObject12 = new JSONObject();
        jSONObject12.put("color", CssStyle.DEFAULT_TEXT_COLOR);
        jSONObject12.put("fontSize", "16");
        jSONObject12.put("bold", "true");
        jSONObject9.put("cssStyle", jSONObject12);
        jSONObject8.put("retailPrice", jSONObject9);
        jSONObjectB2.put("children", jSONObject8);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.add("retailPrice");
        jSONObjectB2.put("displayPriceKeys", jSONArray2);
        jSONObject5.put("prices", jSONObjectB2);
        jSONObject4.put("id", "12349");
        jSONObject4.put("tag", "aeg_product_checkout_v2");
        jSONObject4.put("type", "aeg_product_checkout_v2");
        jSONObject4.put("compName", "aeg_product_checkout_std");
        jSONObject4.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject5);
        PoDMComponent poDMComponent2 = new PoDMComponent(jSONObject4, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        List<jt.b> listC2 = aVar.c();
        kotlin.jvm.internal.i.d(listC2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB2 = p.b(listC2);
        poDMComponent2.setFloorIndex(4);
        listB2.add(new jt.b(poDMComponent2, null, null, null, 14, null));
    }
}
