package hv;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Override // hv.b
    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "343459132")) {
            return (Map) iSurgeon.surgeon$dispatch("343459132", new Object[]{this});
        }
        HashMap map = new HashMap();
        String jSONString = JSON.toJSONString(com.aliexpress.android.aeflash.monitor.page.a.a.a());
        i.e(jSONString, "toJSONString(PageMonitor.allActivityRecorder)");
        map.put("ActivityStack", jSONString);
        return map;
    }
}
