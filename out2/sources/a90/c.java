package a90;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.List;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    public c(int i, @NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.i.f(str, "clearanceTitle");
        kotlin.jvm.internal.i.f(str2, "clearanceTip");
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214932269")) {
            iSurgeon.surgeon$dispatch("1214932269", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectA = y80.c.a.a();
        if (jSONObjectA == null) {
            jSONObjectA = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("title", this.b);
            l lVar = l.a;
            JSONObject jSONObjectB = com.aliexpress.android.aehome.page.f.b(jSONObjectA, jSONObject3, "title");
            jSONObjectB.put("content", this.c);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("color", "#2490DF");
            jSONObjectB.put("style", jSONObject4);
            jSONObjectA.put("content", jSONObjectB);
        }
        jSONObject2.put("id", "12350");
        jSONObject2.put("tag", "aeg_clearance_content");
        jSONObject2.put("type", "aeg_clearance_content");
        jSONObject2.put("compName", "aeg_clearance_content_std");
        jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObjectA);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject2, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        List<jt.b> listC = aVar.c();
        kotlin.jvm.internal.i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listC);
        poDMComponent.setFloorIndex(this.a);
        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
    }
}
