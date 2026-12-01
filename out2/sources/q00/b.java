package q00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lq00/b;", "Lva0/a;", InitSecurityBridge.BLANK_STRING, "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super("AESearchForbidden", "mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", NetType.POST);
    }

    public final Object parseResponse(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104268957")) {
            return (String) iSurgeon.surgeon$dispatch("2104268957", new Object[]{this, str});
        }
        i.f(str, "response");
        return str;
    }
}
