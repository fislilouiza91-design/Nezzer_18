package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.EmailVerifyResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class k extends GdmOceanNetScene<EmailVerifyResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public k() {
        super("NSEmailVerifyCodeRequest", "mtop.aliexpress.account.email.emailRegisterCheckVerificationCode", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
        putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
    }

    public final void b(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666100690")) {
            iSurgeon.surgeon$dispatch("-666100690", new Object[]{this, str, str2, str3, str4});
            return;
        }
        putRequest("email", str);
        putRequest("verificationCode", str2);
        putRequest("safeTicket", str3);
        putRequest("countryCode", str4);
    }
}
