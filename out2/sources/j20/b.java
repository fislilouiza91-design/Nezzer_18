package j20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.rule.DefaultRule;
import com.aliexpress.android.downgrade.util.AppStatesUtils;
import com.aliexpress.android.downgrade.util.FilterHelper;
import java.util.HashMap;
import java.util.Map;
import m20.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final b a = new b();

    public final void a(@NotNull DefaultRule defaultRule) {
        int iK = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259782671")) {
            iSurgeon.surgeon$dispatch("-1259782671", new Object[]{this, defaultRule});
            return;
        }
        FilterHelper filterHelper = FilterHelper.a;
        Map<String, Integer> mapD = filterHelper.d(defaultRule);
        AppStatesUtils.a aVar = AppStatesUtils.f;
        int iG = aVar.a().g();
        if (mapD != null) {
            iK = aVar.a().k(mapD, filterHelper.b(), filterHelper.f(mapD.get("runtime_CPU")), filterHelper.g(), iG);
        }
        HashMap map = new HashMap();
        map.put("hardware_sore", String.valueOf(iG));
        map.put("device_mem_left", String.valueOf(aVar.a().h()));
        map.put("device_mem_percent", String.valueOf(aVar.a().i()));
        map.put("cold_launch_time", String.valueOf(aVar.a().b()));
        new f(aVar.a().n(), String.valueOf(iK), map).a();
    }
}
