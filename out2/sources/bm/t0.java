package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class t0 extends GdmOceanNetScene<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public t0() {
        super("mtop.aliexpress.member.virtual.email.checkVerificationCode", "mtop.aliexpress.member.virtual.email.checkVerificationCode", "1.0", NetType.POST);
        putRequest("lang", LanguageUtil.getAppLanguage(com.aidc.immortal.a.a));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021761283")) {
            iSurgeon.surgeon$dispatch("2021761283", new Object[]{this, str});
        } else {
            putRequest("changeEmail", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-203853325")) {
            iSurgeon.surgeon$dispatch("-203853325", new Object[]{this, str});
        } else {
            putRequest("safeTicket", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188717367")) {
            iSurgeon.surgeon$dispatch("1188717367", new Object[]{this, str});
        } else {
            putRequest("verificationCode", str);
        }
    }
}
