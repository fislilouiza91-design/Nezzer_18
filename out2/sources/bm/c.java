package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.EmailSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c extends GdmOceanNetScene<EmailSendCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public c() {
        super("emailVerifyRequest", "mtop.aliexpress.account.register.params.email.check", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
        putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286008644")) {
            iSurgeon.surgeon$dispatch("286008644", new Object[]{this, str});
        } else {
            putRequest("email", str);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256378392")) {
            iSurgeon.surgeon$dispatch("256378392", new Object[]{this});
        } else {
            putRequest("registerType", "EMAIL_LOGIN_SEND_CODE");
        }
    }
}
