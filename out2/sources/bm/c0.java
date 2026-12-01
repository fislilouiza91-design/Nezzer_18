package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c0 extends GdmOceanNetScene<PhoneRegisterParamsCheckResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334576543")) {
            iSurgeon.surgeon$dispatch("-334576543", new Object[]{this, str});
        } else {
            putRequest("wua", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36735205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-36735205", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712990387")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("712990387", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "912606654")) {
            iSurgeon.surgeon$dispatch("912606654", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
