package bm;

import com.alibaba.sky.auth.user.pojo.SkyBindPhoneSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class o0 extends va0.a<SkyBindPhoneSendCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public o0() {
        super("mtop.aliexpress.member.member.center.sendPhoneVerificationCode", "mtop.aliexpress.member.member.center.sendPhoneVerificationCode", "1.0", NetType.POST);
        putRequest("actionType", "general_bind_phone");
        putRequest("isSeller", "false");
        putRequest("lang", LanguageUtil.getAppLanguage(com.aidc.immortal.a.a));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946197825")) {
            iSurgeon.surgeon$dispatch("946197825", new Object[]{this, str});
        } else {
            putRequest("changeMobile", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708820244")) {
            iSurgeon.surgeon$dispatch("-1708820244", new Object[]{this, "sns_register_bind_phone"});
        } else {
            putRequest("scene", "sns_register_bind_phone");
        }
    }
}
