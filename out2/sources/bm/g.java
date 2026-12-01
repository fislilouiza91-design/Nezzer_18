package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.CheckComplianceRuleResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class g extends GdmOceanNetScene<CheckComplianceRuleResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public g() {
        super("NSCheckComplianceRuleRequest", "mtop.aliexpress.account.register.check.checkComplianceRule", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
        putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
        putRequest("locale", Env.findLocale());
        putRequest("local", Env.findLocale());
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1305875614")) {
            iSurgeon.surgeon$dispatch("1305875614", new Object[]{this, str});
        } else {
            putRequest("id", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037488991")) {
            iSurgeon.surgeon$dispatch("2037488991", new Object[]{this, "CPF"});
        } else {
            putRequest("type", "CPF");
        }
    }
}
