package a90;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.List;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    public e(int i) {
        this.a = i;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113445863")) {
            iSurgeon.surgeon$dispatch("-2113445863", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b("id", "12323", "tag", "aeg_divider_rainbow_line");
        JSONObject jSONObjectA = com.aliexpress.framework.pojo.b.a("type", "aeg_divider_rainbow_line", "compName", "aeg_divider_rainbow_line", jSONObjectB);
        jSONObjectA.put("height", "3");
        jSONObjectA.put("rainbowUrl", "https://ae01.alicdn.com/kf/Sa19dc6651add48498f18579b6f1c4dd1q/1500x12.png?imgwebptag=0");
        l lVar = l.a;
        jSONObjectB.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObjectA);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObjectB, "native", null, null, false, 16, null);
        List<jt.b> listC = aVar.c();
        kotlin.jvm.internal.i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listC);
        poDMComponent.setFloorIndex(this.a);
        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
    }
}
