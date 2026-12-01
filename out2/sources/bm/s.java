package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class s extends GdmOceanNetScene<PasskeyChallengeResult.ReturnObjectBean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public s() {
        super("mtop.global.user.identity.passkey.challenge", "mtop.global.user.identity.passkey.challenge", "1.0", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384983026")) {
            iSurgeon.surgeon$dispatch("-384983026", new Object[]{this, str});
        } else {
            putRequest("ivToken", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696166006")) {
            iSurgeon.surgeon$dispatch("-696166006", new Object[]{this, str});
        } else {
            putRequest("type", str);
        }
    }
}
