package a90;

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
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.p;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements z80.a {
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

    public g(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        kotlin.jvm.internal.i.f(str, "shippingCostLabel");
        kotlin.jvm.internal.i.f(str2, "freeShippingText");
        kotlin.jvm.internal.i.f(str3, "deliveryCompanyText");
        kotlin.jvm.internal.i.f(str4, "deliveryDateText");
        kotlin.jvm.internal.i.f(str5, "shippingMethodTitle");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        boolean z;
        String str;
        char c;
        int i;
        String str2;
        int i2;
        String string;
        JSONObject jSONObject2;
        String string2;
        JSONObject jSONObject3 = jSONObject;
        d80.i iVar2 = iVar;
        jt.a aVar2 = aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291055336")) {
            iSurgeon.surgeon$dispatch("291055336", new Object[]{this, jSONObject3, iVar2, aVar2});
            return;
        }
        JSONObject jSONObject4 = jSONObject3.getJSONObject("itemInfos");
        if (jSONObject4 == null) {
            return;
        }
        Iterator it = iVar2.a().iterator();
        int i3 = 0;
        String str3 = null;
        while (it.hasNext()) {
            Object next = it.next();
            i3++;
            if (i3 < 0) {
                r.l();
                throw null;
            }
            JSONObject jSONObject5 = jSONObject4.getJSONObject((String) next);
            if (jSONObject5 != null) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("shopView");
                if (jSONObject6 == null) {
                    z = false;
                } else {
                    String string3 = jSONObject6.getString("sellerId");
                    if (string3 == null || w.E(string3) || !kotlin.jvm.internal.i.a(str3, string3)) {
                        str3 = string3;
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (i3 <= 0) {
                    str = null;
                    c = 1;
                } else if (z) {
                    str = null;
                    c = 1;
                    new d(4 + i3).a(jSONObject3, iVar2, aVar2);
                } else {
                    str = null;
                    c = 1;
                    new f(4 + i3).a(jSONObject3, iVar2, aVar2);
                }
                String str4 = "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>";
                JSONObject jSONObject7 = jSONObject6;
                boolean z2 = z;
                String strP = InitSecurityBridge.BLANK_STRING;
                JSONObject jSONObject8 = jSONObject4;
                Iterator it2 = it;
                if (z2) {
                    i = i3;
                    str2 = str3;
                } else {
                    if (jSONObject7 == null) {
                        jSONObject7 = new JSONObject();
                    }
                    i = i3;
                    JSONObject jSONObject9 = jSONObject7;
                    str2 = str3;
                    int i4 = 4 + i;
                    boolean zA = kotlin.jvm.internal.i.a(jSONObject5.getString("ceilingTag"), "group_choice");
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1641929377")) {
                        Integer numValueOf = Integer.valueOf(i4);
                        Boolean boolValueOf = Boolean.valueOf(zA);
                        Object[] objArr = new Object[6];
                        objArr[0] = this;
                        objArr[c] = jSONObject9;
                        objArr[2] = iVar;
                        objArr[3] = aVar2;
                        objArr[4] = numValueOf;
                        objArr[5] = boolValueOf;
                        iSurgeon2.surgeon$dispatch("1641929377", objArr);
                    } else {
                        JSONObject jSONObject10 = new JSONObject();
                        JSONObject jSONObject11 = new JSONObject();
                        String string4 = jSONObject9.getString("name");
                        if (string4 == null) {
                            string4 = InitSecurityBridge.BLANK_STRING;
                        }
                        jSONObject11.put("title", string4);
                        jSONObject11.put("uneidtIcon", "https://ae01.alicdn.com/kf/S67fa9f3437574417840f04cf8762d262N/64x64.png");
                        if (zA) {
                            jSONObject11.put(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae01.alicdn.com/kf/S9325d8001af746799f052f96f86b6bb1d/154x64.png");
                        }
                        jSONObject10.put("id", "12348");
                        jSONObject10.put("tag", "aeg_shop_title_std");
                        jSONObject10.put("type", "aeg_shop_title_std");
                        jSONObject10.put("compName", "aeg_shop_title_std");
                        jSONObject10.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject11);
                        PoDMComponent poDMComponent = new PoDMComponent(jSONObject10, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
                        List<jt.b> listC = aVar.c();
                        kotlin.jvm.internal.i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
                        List listB = p.b(listC);
                        poDMComponent.setFloorIndex(i4);
                        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
                    }
                }
                int i5 = 4 + i;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2051089807")) {
                    Integer numValueOf2 = Integer.valueOf(i5);
                    Object[] objArr2 = new Object[5];
                    objArr2[0] = this;
                    objArr2[c] = jSONObject5;
                    objArr2[2] = iVar;
                    objArr2[3] = aVar;
                    objArr2[4] = numValueOf2;
                    iSurgeon3.surgeon$dispatch("-2051089807", objArr2);
                } else {
                    JSONObject jSONObject12 = jSONObject5.getJSONObject("productBaseView");
                    if (jSONObject12 == null) {
                        jSONObject12 = jSONObject5.getJSONObject("itemView");
                    }
                    if (jSONObject12 != null) {
                        JSONArray jSONArray = jSONObject5.getJSONArray("priceViews");
                        JSONObject jSONObject13 = new JSONObject();
                        JSONObject jSONObject14 = new JSONObject();
                        jSONObject14.put("imageUrl", jSONObject12.getJSONObject("sku").getString("pictureUrl"));
                        jSONObject14.put("title", jSONObject12.getString("title"));
                        JSONObject jSONObject15 = new JSONObject();
                        JSONObject jSONObject16 = jSONObject12.getJSONObject("sku");
                        if (jSONObject16 != null && (string2 = jSONObject16.getString("skuInfo")) != null) {
                            strP = t.p(string2, "/", ",");
                        }
                        jSONObject15.put("skuinfo", strP);
                        l lVar = l.a;
                        JSONObject jSONObjectB = com.aliexpress.android.aehome.page.f.b(jSONObject14, jSONObject15, "sku");
                        JSONObject jSONObject17 = jSONObject5.getJSONObject("quantityView");
                        jSONObjectB.put("current", jSONObject17 != null ? jSONObject17.getString("current") : str);
                        JSONObject jSONObject18 = jSONObject5.getJSONObject("quantityView");
                        jSONObjectB.put("max", jSONObject18 != null ? jSONObject18.getString("max") : str);
                        JSONObject jSONObject19 = jSONObject5.getJSONObject("quantityView");
                        jSONObjectB.put("min", jSONObject19 != null ? jSONObject19.getString("min") : str);
                        JSONObject jSONObject20 = jSONObject5.getJSONObject("quantityView");
                        jSONObjectB.put("origin", jSONObject20 != null ? jSONObject20.getString("origin") : str);
                        jSONObject14.put("quantity", jSONObjectB);
                        if (jSONArray != null) {
                            JSONObject jSONObject21 = new JSONObject();
                            JSONObject jSONObject22 = new JSONObject();
                            JSONObject jSONObject23 = new JSONObject();
                            if (!jSONArray.isEmpty()) {
                                jSONObject23.put("formattedAmount", jSONArray.getJSONObject(0).getString("formattedAmount"));
                            }
                            if (jSONArray.size() >= 2) {
                                jSONObject23.put("formattedOriginalAmount", jSONArray.getJSONObject(1).getString("formattedAmount"));
                            }
                            JSONObject jSONObjectB2 = android.taobao.windvane.jsbridge.api.b.b("color", CssStyle.DEFAULT_TEXT_COLOR, "fontSize", "16");
                            jSONObjectB2.put("bold", "true");
                            jSONObject23.put("cssStyle", jSONObjectB2);
                            jSONObject22.put("retailPrice", jSONObject23);
                            jSONObject21.put("children", jSONObject22);
                            JSONArray jSONArray2 = new JSONArray();
                            jSONArray2.add("retailPrice");
                            jSONObject21.put("displayPriceKeys", jSONArray2);
                            jSONObject14.put("prices", jSONObject21);
                        } else {
                            i5 = i5;
                            str4 = "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>";
                        }
                        JSONObject jSONObject24 = jSONObject5.getJSONObject("atmosphereView");
                        String jSONArray3 = (jSONObject24 == null || (jSONObject2 = jSONObject24.getJSONObject("underPriceTextTags")) == null) ? str : jSONObject2.getJSONArray("children");
                        if ((jSONArray3 != null ? jSONArray3.size() : 0) > 0) {
                            Object obj = jSONArray3 != null ? jSONArray3.get(0) : str;
                            String str5 = obj instanceof JSONObject ? (JSONObject) obj : str;
                            if (str5 != null && (string = str5.getString(AEDetailRichTextBannerItem.TYPE_TEXT)) != null) {
                                JSONObject jSONObject25 = new JSONObject();
                                JSONArray jSONArray4 = new JSONArray();
                                JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("richText", string);
                                jSONObjectA.put("maxLines", 1);
                                jSONArray4.add(jSONObjectA);
                                jSONObject25.put("children", jSONArray4);
                                jSONObject14.put("expressTextTags", jSONObject25);
                            }
                            jSONObject13.put("id", "12349");
                            jSONObject13.put("tag", "aeg_product_checkout_v2");
                            jSONObject13.put("type", "aeg_product_checkout_v2");
                            jSONObject13.put("compName", "aeg_product_checkout_std");
                            jSONObject13.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject14);
                            PoDMComponent poDMComponent2 = new PoDMComponent(jSONObject13, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
                            List<jt.b> listC2 = aVar.c();
                            kotlin.jvm.internal.i.d(listC2, str4);
                            List listB2 = p.b(listC2);
                            i2 = i5;
                            poDMComponent2.setFloorIndex(i2);
                            listB2.add(new jt.b(poDMComponent2, null, null, null, 14, null));
                        }
                        jSONObject13.put("id", "12349");
                        jSONObject13.put("tag", "aeg_product_checkout_v2");
                        jSONObject13.put("type", "aeg_product_checkout_v2");
                        jSONObject13.put("compName", "aeg_product_checkout_std");
                        jSONObject13.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject14);
                        PoDMComponent poDMComponent3 = new PoDMComponent(jSONObject13, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
                        List<jt.b> listC3 = aVar.c();
                        kotlin.jvm.internal.i.d(listC3, str4);
                        List listB3 = p.b(listC3);
                        i2 = i5;
                        poDMComponent3.setFloorIndex(i2);
                        listB3.add(new jt.b(poDMComponent3, null, null, null, 14, null));
                    }
                    aVar2 = aVar;
                    new h(this.a, this.b, this.c, kotlin.jvm.internal.i.a(jSONObject5.getString("ceilingTag"), "group_choice"), this.d, i2, this.e).a(jSONObject5, iVar, aVar2);
                    iVar2 = iVar;
                    str3 = str2;
                    jSONObject4 = jSONObject8;
                    it = it2;
                    jSONObject3 = jSONObject;
                }
                i2 = i5;
                aVar2 = aVar;
                new h(this.a, this.b, this.c, kotlin.jvm.internal.i.a(jSONObject5.getString("ceilingTag"), "group_choice"), this.d, i2, this.e).a(jSONObject5, iVar, aVar2);
                iVar2 = iVar;
                str3 = str2;
                jSONObject4 = jSONObject8;
                it = it2;
                jSONObject3 = jSONObject;
            }
        }
        d80.i iVar3 = iVar2;
        new f(iVar3.a().size() + 5).a(jSONObject, iVar3, aVar2);
    }
}
