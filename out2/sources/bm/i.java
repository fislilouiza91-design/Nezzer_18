package bm;

import com.alibaba.sky.auth.user.pojo.SkyBindPhoneVerifyCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class i extends va0.a<SkyBindPhoneVerifyCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public i() {
        super("mtop.aliexpress.member.checkPhoneVerificationCodeAndBindPhone", "mtop.aliexpress.member.checkPhoneVerificationCodeAndBindPhone", "1.0", NetType.POST);
        putRequest("actionType", "general_bind_phone");
        putRequest("isSeller", "false");
        putRequest("lang", LanguageUtil.getAppLanguage(com.aidc.immortal.a.a));
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132474381")) {
            iSurgeon.surgeon$dispatch("-2132474381", new Object[]{this, str});
        } else {
            putRequest("changeMobile", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890192549")) {
            iSurgeon.surgeon$dispatch("-1890192549", new Object[]{this, str});
        } else {
            putRequest("safeTicket", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "993761054")) {
            iSurgeon.surgeon$dispatch("993761054", new Object[]{this, "sns_register_bind_phone"});
        } else {
            putRequest("scene", "sns_register_bind_phone");
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716916556")) {
            iSurgeon.surgeon$dispatch("1716916556", new Object[]{this, str});
        } else {
            putRequest("verificationCode", str);
        }
    }
}
