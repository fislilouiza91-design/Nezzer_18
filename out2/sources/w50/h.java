package w50;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lw50/h;", "Lva0/c;", InitSecurityBridge.BLANK_STRING, "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class h extends va0.c<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j, long j2, @NotNull String str, boolean z) {
        super("aiFlowDetail", "mtop.aliexpress.pdp.main.query", "1.0", NetType.POST);
        kotlin.jvm.internal.i.f(str, "productId");
        try {
            putRequest("productId", str);
            putRequest("timeZone", ug0.j.f());
            putRequest("clientType", "android");
            putRequest("openStream", String.valueOf(z));
            putRequest("needReal", "true");
            String strN = ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING);
            if (!TextUtils.isEmpty(strN)) {
                putRequest("originalUrl", strN);
            }
            putRequest("isTrafficSessionValid", String.valueOf(gg0.h.c()));
            setCachePolicyType(GdmOceanNetScene.GdmOceanNetSceneCachePolicyTypeEnum.SERVER_SETTING);
            setStreamModeSocketTimeout((int) j, (int) j2);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768424268")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1768424268", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
