package hv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @Override // hv.b
    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036995594")) {
            return (Map) iSurgeon.surgeon$dispatch("2036995594", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("UserLogInfo", InitSecurityBridge.BLANK_STRING);
        return map;
    }
}
