package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class j extends GdmOceanNetScene<RegisterCheckRules> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public j() {
        super("NSCheckRulesRequest", "mtop.aliexpress.account.register.getRegisterRule", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
        putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889451992")) {
            iSurgeon.surgeon$dispatch("-889451992", new Object[]{this, str});
        } else {
            putRequest("countryCode", str);
        }
    }
}
