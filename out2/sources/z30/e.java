package z30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public e() {
        super("mtop.aliexpress.play.delivery", "mtop.aliexpress.play.delivery", "1.0", NetType.POST);
        putRequest("appVersion", wa0.b.c());
        putRequest("clientType", "android");
        putRequest("shipTo", tg0.e.q().g());
        putRequest("currency", bb0.b.j().getAppCurrencyCode());
        putRequest("appType", "app");
        putRequest("deviceId", ne.a.c(com.aidc.immortal.a.a));
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162951160")) {
            iSurgeon.surgeon$dispatch("-1162951160", new Object[]{this, "shakePop"});
        } else {
            putRequest("positionSign", "shakePop");
        }
    }
}
