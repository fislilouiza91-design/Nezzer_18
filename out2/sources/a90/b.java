package a90;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.p;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    public b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        kotlin.jvm.internal.i.f(str, "productDetailTitle");
        kotlin.jvm.internal.i.f(str2, "shippingCostLabel");
        kotlin.jvm.internal.i.f(str3, "freeShippingText");
        kotlin.jvm.internal.i.f(str4, "deliveryCompanyText");
        kotlin.jvm.internal.i.f(str5, "deliveryDateText");
        kotlin.jvm.internal.i.f(str6, "shippingMethodTitle");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        JSONObject jSONObject2;
        String string;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2007535644")) {
            iSurgeon.surgeon$dispatch("-2007535644", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("itemInfos");
        if (jSONObject3 == null) {
            return;
        }
        new d(4).a(jSONObject, iVar, aVar);
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("title", this.a);
        l lVar = l.a;
        jSONObject5.put("viewGroupDetail", jSONObject6);
        JSONArray jSONArray = new JSONArray();
        Iterator it = iVar.a().iterator();
        int iMax = -1;
        JSONObject jSONObject7 = null;
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            JSONObject jSONObject8 = jSONObject3.getJSONObject((String) next);
            if (jSONObject8 != null) {
                JSONObject jSONObject9 = new JSONObject();
                JSONObject jSONObject10 = jSONObject8.getJSONObject("productBaseView");
                if (jSONObject10 == null) {
                    jSONObject10 = jSONObject8.getJSONObject("itemView");
                }
                JSONObject jSONObject11 = jSONObject8.getJSONObject("logisticsView");
                int iIntValue = (jSONObject11 == null || (string = jSONObject11.getString("deliveryDays")) == null || (numH = s.h(string)) == null) ? 0 : numH.intValue();
                if (iIntValue > iMax) {
                    iMax = Math.max(iIntValue, iMax);
                    jSONObject7 = jSONObject8;
                }
                if (jSONObject10 != null) {
                    JSONObject jSONObject12 = jSONObject10.getJSONObject("sku");
                    jSONObject9.put("imageUrl", jSONObject12 != null ? jSONObject12.getString("pictureUrl") : null);
                }
                JSONObject jSONObject13 = jSONObject8.getJSONObject("quantityView");
                if (jSONObject13 != null) {
                    JSONObject jSONObject14 = new JSONObject();
                    jSONObject2 = jSONObject3;
                    jSONObject14.put("current", jSONObject13.getString("current"));
                    jSONObject14.put("max", jSONObject13.getString("max"));
                    jSONObject14.put("min", jSONObject13.getString("min"));
                    jSONObject14.put("origin", jSONObject13.getString("origin"));
                    jSONObject14.put("disableDelete", Boolean.valueOf(jSONObject2.size() == 1));
                    l lVar2 = l.a;
                    jSONObject9.put("quantity", jSONObject14);
                } else {
                    jSONObject2 = jSONObject3;
                }
                JSONArray jSONArray2 = jSONObject8.getJSONArray("priceViews");
                if (jSONArray2 != null) {
                    JSONObject jSONObject15 = new JSONObject();
                    JSONObject jSONObject16 = new JSONObject();
                    JSONObject jSONObject17 = new JSONObject();
                    if (jSONArray2.size() >= 1) {
                        jSONObject17.put("formattedAmount", jSONArray2.getJSONObject(0).getString("formattedAmount"));
                    }
                    if (jSONArray2.size() >= 2) {
                        jSONObject17.put("formattedOriginalAmount", jSONArray2.getJSONObject(1).getString("formattedAmount"));
                    }
                    JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b("color", CssStyle.DEFAULT_TEXT_COLOR, "fontSize", "12");
                    jSONObjectB.put("bold", "true");
                    l lVar3 = l.a;
                    jSONObject17.put("cssStyle", jSONObjectB);
                    jSONObject16.put("retailPrice", jSONObject17);
                    jSONObject15.put("children", jSONObject16);
                    JSONArray jSONArray3 = new JSONArray();
                    jSONArray3.add("retailPrice");
                    jSONObject15.put("displayPriceKeys", jSONArray3);
                    jSONObject9.put("prices", jSONObject15);
                }
                l lVar4 = l.a;
                jSONArray.add(jSONObject9);
                iMax = iMax;
            } else {
                jSONObject2 = jSONObject3;
                it = it;
            }
            i = i2;
            jSONObject3 = jSONObject2;
            it = it;
        }
        l lVar5 = l.a;
        jSONObject5.put("intentionOrderList", jSONArray);
        jSONObject4.put("id", "12351");
        jSONObject4.put("tag", "aeg_group_info");
        jSONObject4.put("type", "aeg_group_info");
        jSONObject4.put("compName", "aeg_group_info_std");
        jSONObject4.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject5);
        JSONObject jSONObject18 = jSONObject7;
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject4, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        List<jt.b> listC = aVar.c();
        kotlin.jvm.internal.i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listC);
        poDMComponent.setFloorIndex(4);
        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
        if (jSONObject18 != null) {
            new h(this.b, this.c, this.d, true, this.e, 4, this.f).a(jSONObject18, iVar, aVar);
        }
        new f(4).a(jSONObject, iVar, aVar);
    }
}
