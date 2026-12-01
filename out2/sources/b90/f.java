package b90;

import androidx.core.app.q;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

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

    public f(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        i.f(str, "shippingCostLabel");
        i.f(str2, "freeShippingText");
        i.f(str3, "deliveryCompanyText");
        i.f(str4, "deliveryDateText");
        i.f(str5, "shippingMethodTitle");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        String string;
        String str;
        String str2;
        String strA;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872560697")) {
            iSurgeon.surgeon$dispatch("-1872560697", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("shippingFeeColor", "#191919");
        JSONObject jSONObjectC = iVar.c();
        JSONObject jSONObject4 = jSONObjectC != null ? jSONObjectC.getJSONObject("bizData") : null;
        JSONObject jSONObjectC2 = iVar.c();
        JSONArray jSONArray = jSONObjectC2 != null ? jSONObjectC2.getJSONArray("contentLayout") : null;
        String strP = this.e;
        String str3 = this.b;
        if (jSONObject4 == null || jSONArray == null) {
            string = null;
            str = null;
            str2 = null;
        } else {
            String string3 = jSONObject4.getString("shippingFee");
            String string4 = jSONObject4.getString("meetLogisticsComposeThreshold");
            if (string4 == null) {
                string4 = "false";
            }
            if (i.a(string3, "charge") && string4.equals("false")) {
                StringBuilder sbB = q.b(str3, ' ');
                sbB.append(jSONObject4.getString("formattedAmount"));
                strA = sbB.toString();
            } else {
                boolean zA = i.a(string3, "free");
                String str4 = this.c;
                strA = (zA || (i.a(string3, "charge") && string4.equals("yes"))) ? ah1.e.a(' ', str3, str4) : (i.a(jSONObject4.get("solutionBusinessType"), "local_supply") && "yes".equals(jSONObject4.getString("smfst"))) ? ah1.e.a(' ', str3, str4) : null;
            }
            String string5 = jSONObject4.getString("etaVersionDisplayType");
            if (i.a(string5, "deliveryDate")) {
                StringBuilder sbB2 = q.b(strP, ' ');
                sbB2.append(jSONObject4.getString("deliveryDate"));
                string2 = sbB2.toString();
            } else if (i.a(string5, "deliveryDateInterval")) {
                StringBuilder sbB3 = q.b(strP, ' ');
                sbB3.append(jSONObject4.getString("displayEtaMinDate"));
                sbB3.append(" - ");
                sbB3.append(jSONObject4.getString("displayEtaMaxDate"));
                string2 = sbB3.toString();
            } else {
                string2 = null;
            }
            if (iVar.g()) {
                StringBuilder sb = new StringBuilder();
                int i = 0;
                for (Object obj : jSONArray) {
                    int i2 = i + 1;
                    if (i < 0) {
                        r.l();
                        throw null;
                    }
                    JSONArray jSONArray2 = obj instanceof JSONArray ? (JSONArray) obj : null;
                    if (jSONArray2 != null) {
                        int i3 = 0;
                        boolean z = false;
                        for (Object obj2 : jSONArray2) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                r.l();
                                throw null;
                            }
                            JSONObject jSONObject5 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                            if (jSONObject5 != null) {
                                if (i.a(jSONObject5.getString("medusaKey"), "Global_Version_CourierCompany@deliveryTime") || i.a(jSONObject5.getString("medusaKey"), "Korean_PDP_Adverse_Courier@deliveryTime")) {
                                    z = true;
                                } else if (z) {
                                    String string6 = jSONObject5.getString("content");
                                    sb.append(string6 != null ? t.p(string6, "height=\"18px\"", "height=\"13px\"") : null);
                                }
                            }
                            i3 = i4;
                        }
                    }
                    i = i2;
                }
                str = string2;
                string = sb.toString();
                str2 = strA;
            } else {
                str = string2;
                str2 = strA;
                string = null;
            }
        }
        if (str2 == null) {
            str2 = str3 + ' ';
        }
        jSONObjectA.put("shippingCostContent", str2);
        if (iVar.g()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.d);
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            sb2.append(string);
            jSONObjectA.put("companyText", sb2.toString());
        }
        if (str != null) {
            strP = t.p(str, "color", "1");
        }
        jSONObjectA.put("deliveryText", strP);
        l lVar = l.a;
        jSONObject3.put("selectedFreightService", jSONObjectA);
        if (iVar.g()) {
            jSONObject3.put("disableShippingClick", "true");
            jSONObject3.put("title", this.f);
        }
        jSONObject2.put("id", "12347");
        jSONObject2.put("tag", "aeg_shipping_options_std");
        jSONObject2.put("type", "aeg_shipping_options_std");
        jSONObject2.put("compName", "aeg_shipping_options_std");
        jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject2, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        List<jt.b> listC = aVar.c();
        i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listC);
        poDMComponent.setFloorIndex(this.a);
        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
    }
}
