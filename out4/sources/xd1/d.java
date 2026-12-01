package xd1;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lxd1/d;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d extends va0.a<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774926926")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1774926926", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962310740")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1962310740", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836932292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1836932292", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
