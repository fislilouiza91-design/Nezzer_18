package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyDeleteResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class q extends GdmOceanNetScene<PasskeyDeleteResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public q() {
        super("mtop.aliexpress.account.passkey.delete", "mtop.aliexpress.account.passkey.delete", "1.0", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119542816")) {
            iSurgeon.surgeon$dispatch("119542816", new Object[]{this, str});
        } else {
            putRequest("credentialId", str);
        }
    }
}
