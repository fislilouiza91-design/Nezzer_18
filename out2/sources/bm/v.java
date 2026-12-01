package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyRegisterResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class v extends GdmOceanNetScene<PasskeyRegisterResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public v() {
        super("mtop.aliexpress.account.passkey.create", "mtop.aliexpress.account.passkey.create", "1.0", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547704171")) {
            iSurgeon.surgeon$dispatch("-547704171", new Object[]{this, str});
        } else {
            putRequest("attestationObject", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918886493")) {
            iSurgeon.surgeon$dispatch("918886493", new Object[]{this, str});
        } else {
            putRequest("clientDataJSON", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87460120")) {
            iSurgeon.surgeon$dispatch("-87460120", new Object[]{this, str});
        } else {
            putRequest("credentialId", str);
        }
    }
}
