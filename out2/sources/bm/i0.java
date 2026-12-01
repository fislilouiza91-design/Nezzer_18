package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.RegisterValidatorList;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class i0 extends GdmOceanNetScene<RegisterValidatorList> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public i0() {
        super("NSRegisterValidatorList", "mtop.aliexpress.account.register.validator.list", "1.0", NetType.POST);
        putRequest("locale", Env.findLocale());
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690939483")) {
            iSurgeon.surgeon$dispatch("690939483", new Object[]{this, str});
        } else {
            putRequest("countryCode", str);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585886998")) {
            iSurgeon.surgeon$dispatch("585886998", new Object[]{this, "PASSWORD_VALIDATOR"});
        } else {
            putRequest("validationTarget", "PASSWORD_VALIDATOR");
        }
    }
}
