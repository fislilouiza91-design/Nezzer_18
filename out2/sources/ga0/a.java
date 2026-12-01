package ga0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.business.cpm.AdModel;
import java.util.HashMap;
import java.util.Map;
import ke.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a a = new a();

    public final void a(@Nullable AdModel adModel, @Nullable String str, @Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329585288")) {
            iSurgeon.surgeon$dispatch("1329585288", new Object[]{this, adModel, str, num});
            return;
        }
        HashMap map = new HashMap();
        map.put("trace", String.valueOf(adModel != null ? adModel.getTrace() : null));
        map.put("cachedStatus", adModel != null ? adModel.getCachedStatus() : null);
        map.put("retryCount", String.valueOf(num));
        i.u(str, map);
    }

    public final void b(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929684537")) {
            iSurgeon.surgeon$dispatch("-929684537", new Object[]{this, str, str2, num, map});
            return;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.put("requestArgs", map.toString());
        }
        map2.put("afTraceInfo", str);
        map2.put("retryCount", String.valueOf(num));
        i.u(str2, map2);
    }

    public final void c(@Nullable AdModel adModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739350088")) {
            iSurgeon.surgeon$dispatch("-739350088", new Object[]{this, adModel});
            return;
        }
        HashMap map = new HashMap();
        map.put("trace", String.valueOf(adModel.getTrace()));
        map.put("cachedStatus", adModel.getCachedStatus());
        i.g("Banner_P4P_Exposure_Event", map);
    }
}
