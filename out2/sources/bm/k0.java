package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeRequestResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class k0 extends GdmOceanNetScene<SMSLoginCodeRequestResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-4063082")) {
            iSurgeon.surgeon$dispatch("-4063082", new Object[]{this, str});
        } else {
            putRequest("wua", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274004976")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-274004976", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818684130")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-818684130", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634059827")) {
            iSurgeon.surgeon$dispatch("1634059827", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
