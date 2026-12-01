package a90;

import androidx.core.app.q;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.List;
import kotlin.jvm.internal.p;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final boolean b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;

    public h(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, int i, @NotNull String str5) {
        kotlin.jvm.internal.i.f(str, "shippingCostLabel");
        kotlin.jvm.internal.i.f(str2, "freeShippingText");
        kotlin.jvm.internal.i.f(str3, "deliveryCompanyText");
        kotlin.jvm.internal.i.f(str4, "deliveryDateText");
        kotlin.jvm.internal.i.f(str5, "shippingMethodTitle");
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330192405")) {
            iSurgeon.surgeon$dispatch("-330192405", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("logisticsView");
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        boolean zA = kotlin.jvm.internal.i.a(jSONObject2 != null ? jSONObject2.getString("freeShipping") : null, "true");
        String str = this.c;
        if (zA) {
            StringBuilder sbB = q.b(str, ' ');
            sbB.append(this.d);
            string = sbB.toString();
        } else {
            String string3 = jSONObject2 != null ? jSONObject2.getString("freightCost") : null;
            if (string3 == null || w.E(string3)) {
                string = str + ' ';
            } else {
                string = jSONObject2 != null ? jSONObject2.getString("freightCost") : null;
                if (string == null) {
                    string = str + ' ';
                }
            }
        }
        jSONObject5.put("shippingCostContent", string);
        jSONObject5.put("shippingFeeColor", "#191919");
        if (this.b) {
            String string4 = jSONObject2 != null ? jSONObject2.getString("companyText") : null;
            if (string4 == null) {
                string4 = this.e;
            }
            jSONObject5.put("companyText", string4);
        }
        jSONObject5.put("deliveryText", (jSONObject2 == null || (string2 = jSONObject2.getString("deliveryText")) == null) ? this.f : t.p(string2, "color", "1"));
        l lVar = l.a;
        jSONObject4.put("selectedFreightService", jSONObject5);
        if (iVar.g()) {
            jSONObject4.put("disableShippingClick", "true");
            jSONObject4.put("title", this.g);
        }
        jSONObject3.put("id", "12347");
        jSONObject3.put("tag", "aeg_shipping_options_std");
        jSONObject3.put("type", "aeg_shipping_options_std");
        jSONObject3.put("compName", "aeg_shipping_options_std");
        jSONObject3.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject4);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject3, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        List<jt.b> listC = aVar.c();
        kotlin.jvm.internal.i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listC);
        poDMComponent.setFloorIndex(this.a);
        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
    }
}
