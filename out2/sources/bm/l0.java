package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeVerificationResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class l0 extends GdmOceanNetScene<SMSLoginCodeVerificationResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844707430")) {
            iSurgeon.surgeon$dispatch("-1844707430", new Object[]{this, str});
        } else {
            putRequest("wua", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691395092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("691395092", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706309786")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1706309786", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121436617")) {
            iSurgeon.surgeon$dispatch("-2121436617", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
