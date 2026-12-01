package f70;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import gg0.h;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import ug0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lf70/g;", "Lva0/a;", InitSecurityBridge.BLANK_STRING, "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class g extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public g(@Nullable Map<String, String> map) {
        Set<Map.Entry<String, String>> setEntrySet;
        super("ultronSkuQuery", "mtop.aliexpress.pdp.sku.query", "1.0", NetType.POST);
        putRequest("timeZone", j.f());
        String strN = ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING);
        if (!TextUtils.isEmpty(strN)) {
            putRequest("originalUrl", strN);
        }
        putRequest("isTrafficSessionValid", String.valueOf(h.c()));
        if (map == null || (setEntrySet = map.entrySet()) == null) {
            return;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getValue() != null) {
                putRequest((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984450488")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1984450488", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
