package w50;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lw50/j;", "Lva0/a;", InitSecurityBridge.BLANK_STRING, "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class j extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull String str, @NotNull Map<String, String> map) {
        super("asyncUltronDetail", "mtop.aliexpress.pdp.main.adjust", "1.0", NetType.POST);
        kotlin.jvm.internal.i.f(str, "productId");
        kotlin.jvm.internal.i.f(map, "bizParams");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            putRequest(entry.getKey(), entry.getValue());
        }
        putRequest("productId", str);
        putRequest("timeZone", ug0.j.f());
        putRequest("clientType", "android");
        ib0.a aVarC = ib0.a.c();
        String str2 = InitSecurityBridge.BLANK_STRING;
        String strN = aVarC.n("outside_original_url", InitSecurityBridge.BLANK_STRING);
        str2 = strN != null ? strN : str2;
        if (!TextUtils.isEmpty(str2)) {
            putRequest("originalUrl", str2);
        }
        putRequest("isTrafficSessionValid", String.valueOf(gg0.h.c()));
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989760888")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1989760888", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
