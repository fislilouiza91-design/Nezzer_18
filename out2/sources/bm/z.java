package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class z extends GdmOceanNetScene<PhoneCheckVerificationCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568295408")) {
            iSurgeon.surgeon$dispatch("1568295408", new Object[]{this, str});
        } else {
            putRequest("wua", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311462122")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1311462122", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449217284")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1449217284", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722197491")) {
            iSurgeon.surgeon$dispatch("-722197491", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
