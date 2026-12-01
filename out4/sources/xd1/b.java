package xd1;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lxd1/b;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends va0.a<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super("mtop.aliexpress.wallet.card.renderCardManage", "mtop.aliexpress.wallet.card.renderCardManage", "1.0", "POST");
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116931534")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1116931534", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511452488")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1511452488", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1720036768")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1720036768", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
