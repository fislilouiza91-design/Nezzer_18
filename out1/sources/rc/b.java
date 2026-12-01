package rc;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(HashMap map, HashMap map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924633409")) {
            iSurgeon.surgeon$dispatch("-1924633409", new Object[]{"gdmsdk", "gdmStats", map, map2});
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setMap(map);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            for (Map.Entry entry : map2.entrySet()) {
                measureValueSetCreate.setValue((String) entry.getKey(), ((Double) entry.getValue()).doubleValue());
            }
            AppMonitor.Stat.commit("gdmsdk", "gdmStats", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable th2) {
            l.d("GdmAppMonitor", th2, new Object[0]);
        }
    }
}
