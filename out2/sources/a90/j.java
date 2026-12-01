package a90;

import android.taobao.windvane.extra.uc.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "68952520")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("68952520", new Object[]{j.c});
            }
            JSONObject jSONObjectA = u.a("bold", "true", "color", CssStyle.DEFAULT_TEXT_COLOR);
            jSONObjectA.put("fontSize", "15");
            jSONObjectA.put("fontWeight", "700");
            jSONObjectA.put("strikethrough", "false");
            return jSONObjectA;
        }
    }

    public j(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.i.f(str, "totalTitle");
        kotlin.jvm.internal.i.f(str2, "placeOrderText");
        this.a = str;
        this.b = str2;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "482543189")) {
            iSurgeon.surgeon$dispatch("482543189", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "itemContextJson");
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("title", this.a + ' ');
        jSONObject5.put("titlePrevious", Boolean.FALSE);
        jSONObject5.put("style", a.a());
        l lVar = l.a;
        JSONObject jSONObjectB = com.aliexpress.android.aehome.page.f.b(jSONObject4, jSONObject5, "title");
        JSONObject jSONObject6 = jSONObject.getJSONObject("content");
        if (jSONObject6 == null || (obj = jSONObject6.get("content")) == null) {
            obj = InitSecurityBridge.BLANK_STRING;
        }
        jSONObjectB.put("content", obj);
        jSONObjectB.put("style", a.a());
        jSONObject4.put("content", jSONObjectB);
        jSONArray.add(jSONObject4);
        jSONObject3.put("priceList", jSONArray);
        String str = this.b;
        if (str.length() > 0) {
            jSONObject3.put("placeOrderText", str);
        }
        jSONObject2.put("id", "12345");
        jSONObject2.put("tag", "aeg_order_total_std");
        jSONObject2.put("type", "aeg_order_total_std");
        jSONObject2.put("compName", "aeg_order_total_std");
        jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject2, "native", null, null, true);
        List<jt.b> listD = aVar.d();
        kotlin.jvm.internal.i.d(listD, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listD);
        poDMComponent.setFloorIndex(1);
        listB.add(new o80.g(poDMComponent));
    }
}
