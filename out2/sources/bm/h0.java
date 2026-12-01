package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.RegisterValidatorCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class h0 extends GdmOceanNetScene<RegisterValidatorCheckResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public h0() {
        super("NSRegisterPasswordFormatCheck", "mtop.aliexpress.account.register.password.validate", "1.0", NetType.POST);
        putRequest("locale", Env.findLocale());
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1384089845")) {
            iSurgeon.surgeon$dispatch("1384089845", new Object[]{this, str});
        } else {
            putRequest("countryCode", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1208629035")) {
            iSurgeon.surgeon$dispatch("1208629035", new Object[]{this, str});
        } else {
            putRequest("password", str);
        }
    }
}
