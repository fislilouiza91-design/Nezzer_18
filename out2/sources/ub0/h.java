package ub0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConfigListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements OConfigListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ m4.c a;

    public h(m4.c cVar) {
        this.a = cVar;
    }

    public final void onConfigUpdate(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516363020")) {
            iSurgeon.surgeon$dispatch("1516363020", new Object[]{this, str, map});
        } else {
            this.a.onConfigUpdate(str, map);
        }
    }
}
