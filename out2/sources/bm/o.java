package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class o extends GdmOceanNetScene<CheckIfAccountExistResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public o() {
        super("mtop.aliexpress.account.login.nextProcedureAction.get", "mtop.aliexpress.account.login.nextProcedureAction.get", "1.0", NetType.POST);
        putRequest("platform", "APP");
        putRequest("deviceId", ne.a.c(com.aidc.immortal.a.a));
        putRequest("locale", Env.findLocale());
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(com.aidc.immortal.a.a));
        putRequest("appKey", y51.c.b().c().c());
        putRequest("umidTokenType", "SECURITY_TOKEN");
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672669111")) {
            iSurgeon.surgeon$dispatch("1672669111", new Object[]{this, str});
        } else {
            putRequest("passport", str);
        }
    }
}
