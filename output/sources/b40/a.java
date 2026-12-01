package b40;

import aj1.j;
import c40.l;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements m30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m30.a
    public final void a(String str, Map map, HashMap map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791484627")) {
            iSurgeon.surgeon$dispatch("791484627", new Object[]{this, str, map, map2});
            return;
        }
        if (map == null) {
            try {
                map = new HashMap();
            } catch (Exception e12) {
                l.a("AppMonitorAdapter_stat", e12);
                t30.f.a(ah1.d.a(e12, new StringBuilder("app monitor stat exception: ")), new Object[0]);
                return;
            }
        }
        if (!map.containsKey("popTrackTag")) {
            map.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        }
        j.e(str, map);
        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
        dimensionValueSetCreate.setMap(map);
        MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
        for (Map.Entry entry : map2.entrySet()) {
            measureValueSetCreate.setValue((String) entry.getKey(), ((Double) entry.getValue()).doubleValue());
        }
        AppMonitor.Stat.commit("PopLayer", str, dimensionValueSetCreate, measureValueSetCreate);
    }
}
