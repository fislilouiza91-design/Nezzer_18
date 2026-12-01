package v40;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.ui.perf.DxDisplayResult;
import com.aliexpress.android.home.base.ui.perf.DxTemplateStatus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "405214803")) {
            iSurgeon.surgeon$dispatch("405214803", new Object[]{this, str});
            return;
        }
        i.f(str, "countryCode");
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            DxDisplayResult dxDisplayResult = new DxDisplayResult();
            dxDisplayResult.setName((String) entry.getKey());
            dxDisplayResult.setValue(((DxTemplateStatus) entry.getValue()).getEventStr());
            ISurgeon iSurgeon2 = $surgeonFlag;
            e.j(InstrumentAPI.support(iSurgeon2, "-1241465436") ? (String) iSurgeon2.surgeon$dispatch("-1241465436", new Object[]{this}) : "DxTemplateMonitor", new Object[]{"name:" + ((String) entry.getKey()) + ",value:" + ((DxTemplateStatus) entry.getValue()).getEventStr()});
            l lVar = l.a;
            arrayList.add(dxDisplayResult);
        }
        try {
            String jSONString = JSON.toJSONString(arrayList);
            i.e(jSONString, "toJSONString(resultArray)");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("ship2Country", str);
            linkedHashMap2.put("dxStatus", jSONString);
            ke.i.u("AE_Home_Dx_Exp_Status", linkedHashMap2);
            linkedHashMap.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
