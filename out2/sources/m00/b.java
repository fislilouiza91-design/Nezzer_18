package m00;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lm00/b;", "Lcom/alibaba/aliexpress/gundam/ocean/netscene/GdmOceanNetScene;", InitSecurityBridge.BLANK_STRING, "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends GdmOceanNetScene<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super("mtop.relationrecommend.aliexpressrecommend.recommend", "mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", NetType.POST);
    }

    public final Object parseResponse(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960740017")) {
            return (String) iSurgeon.surgeon$dispatch("960740017", new Object[]{this, str});
        }
        i.f(str, "response");
        return str;
    }
}
