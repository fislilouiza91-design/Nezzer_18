package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class r extends GdmOceanNetScene<PasskeyChallengeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public r() {
        super("mtop.aliexpress.account.passkey.challenge", "mtop.aliexpress.account.passkey.challenge", "1.0", NetType.POST);
    }

    public final void b(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861691257")) {
            iSurgeon.surgeon$dispatch("1861691257", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            putRequest(str, map.get(str));
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195138102")) {
            iSurgeon.surgeon$dispatch("1195138102", new Object[]{this, str});
        } else {
            putRequest("type", str);
        }
    }
}
