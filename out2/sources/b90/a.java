package b90;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.repo.o;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final o a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    public a(@NotNull o oVar, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        i.f(str, "addressTitle");
        i.f(str2, "clearanceTitle");
        i.f(str3, "clearanceTip");
        this.a = oVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979902558")) {
            iSurgeon.surgeon$dispatch("1979902558", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        JSONObject jSONObjectA = this.a.a();
        JSONObject jSONObject3 = new JSONObject();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1097891940")) {
            jSONObject2 = (JSONObject) iSurgeon2.surgeon$dispatch("-1097891940", new Object[]{this, jSONObjectA});
        } else {
            jSONObject2 = new JSONObject();
            if (jSONObjectA != null) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.add(jSONObjectA);
                jSONObject2.put("addresses", jSONArray);
            }
            jSONObject2.put("bottomDividerUrl", "https://ae01.alicdn.com/kf/Sa19dc6651add48498f18579b6f1c4dd1q/1500x12.png?imgwebptag=0");
            jSONObject2.put("title", this.b);
        }
        jSONObject3.put("id", "12367");
        jSONObject3.put("tag", "aeg_address_checkout_v2");
        jSONObject3.put("type", "aeg_address_checkout_v2");
        jSONObject3.put("compName", "aeg_address_checkout_std");
        jSONObject3.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject2);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject3, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        new a90.f(2).a(jSONObject, iVar, aVar);
        List<jt.b> listC = aVar.c();
        i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listC);
        poDMComponent.setFloorIndex(2);
        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
        new a90.e(2).a(jSONObject, iVar, aVar);
        new a90.f(2).a(jSONObject, iVar, aVar);
        if (!i.a(jSONObjectA != null ? jSONObjectA.getString("countryId") : null, "KR") || iVar.h()) {
            return;
        }
        new a90.c(2, this.c, this.d).a(jSONObject, iVar, aVar);
        new a90.f(2).a(jSONObject, iVar, aVar);
    }
}
