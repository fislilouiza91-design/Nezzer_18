package z30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PoplayerCheckResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends va0.a<PoplayerCheckResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "763260551")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("763260551", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
