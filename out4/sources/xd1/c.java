package xd1;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lxd1/c;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c extends va0.a<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public c() {
        super("mtop.ae.gop.render.pad", "mtop.ae.gop.render.pad", "1.0", "GET");
        AEApp aEApp = com.aidc.immortal.a.a;
        if (aEApp != null) {
            putRequest("timeZone", qj.a.a.a.c(aEApp));
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713144583")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("713144583", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174739423")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("174739423", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2033766585")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2033766585", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
