package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.SendEmailVerificationCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class n0 extends GdmOceanNetScene<SendEmailVerificationCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public n0() {
        super("mtop.aliexpress.member.virtual.email.sendverificationcode", "mtop.aliexpress.member.virtual.email.sendverificationcode", "1.0", NetType.POST);
        putRequest("lang", LanguageUtil.getAppLanguage(com.aidc.immortal.a.a));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27359634")) {
            iSurgeon.surgeon$dispatch("27359634", new Object[]{this, str});
        } else {
            putRequest("changeEmail", str);
        }
    }
}
