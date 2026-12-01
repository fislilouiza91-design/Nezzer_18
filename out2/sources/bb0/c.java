package bb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements zg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ b a;

    public c(b bVar) {
        this.a = bVar;
    }

    public final void onConfigUpdate(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868921272")) {
            iSurgeon.surgeon$dispatch("1868921272", new Object[]{this, str, map});
        } else {
            this.a.l(map);
        }
    }
}
