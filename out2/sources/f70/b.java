package f70;

import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lf70/b;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends va0.a<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull String str) {
        super(new String[]{"product_autoGetCoupon", "mtop.ae.ump.piggybank.couponCode.send", "1.0", NetType.POST});
        i.f(str, "bizExtension");
        if (tg0.e.q().g() != null) {
            putRequest("shipTo", tg0.e.q().g());
        }
        putRequest("bizExtension", str);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452560411")) {
            iSurgeon.surgeon$dispatch("452560411", new Object[]{this});
            return;
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null) {
            String strF = h.f(baseInitApplication);
            String strG = h.g(baseInitApplication);
            putRequest("umidToken", strF);
            putRequest("wua", strG);
        }
    }
}
