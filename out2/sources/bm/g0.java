package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class g0 extends GdmOceanNetScene<SafeAuthLoginInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public g0() {
        super("NSRegisterEmailRegisterAndLoginRequest", "mtop.aliexpress.account.register.emailRegisterAndLogin", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
        putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
        putRequest("locale", Env.findLocale());
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1006234104")) {
            iSurgeon.surgeon$dispatch("1006234104", new Object[]{this, str});
        } else {
            putRequest("complianceRuleId", str);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844806713")) {
            iSurgeon.surgeon$dispatch("1844806713", new Object[]{this, "CPF"});
        } else {
            putRequest("complianceRuleType", "CPF");
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971312778")) {
            iSurgeon.surgeon$dispatch("-1971312778", new Object[]{this, str});
        } else {
            putRequest("complianceSafeTicket", str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1532793231")) {
            iSurgeon.surgeon$dispatch("-1532793231", new Object[]{this, str});
        } else {
            putRequest("countryCode", str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "846518649")) {
            iSurgeon.surgeon$dispatch("846518649", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892318424")) {
            iSurgeon.surgeon$dispatch("892318424", new Object[]{this, str});
        } else {
            putRequest("email", str);
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750738641")) {
            iSurgeon.surgeon$dispatch("-750738641", new Object[]{this, str});
        } else {
            if (com.aliexpress.service.utils.x.c(str)) {
                return;
            }
            putRequest("password", str);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668458765")) {
            iSurgeon.surgeon$dispatch("1668458765", new Object[]{this, "EMAIL_WITH_VERIFY_CODE"});
        } else {
            putRequest("registerType", "EMAIL_WITH_VERIFY_CODE");
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-465986351")) {
            iSurgeon.surgeon$dispatch("-465986351", new Object[]{this, str});
        } else {
            putRequest("safeTicket", str);
        }
    }

    public final void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199503178")) {
            iSurgeon.surgeon$dispatch("-199503178", new Object[]{this, str});
        } else {
            putRequest("verificationSafeTicket", str);
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500557796")) {
            iSurgeon.surgeon$dispatch("-500557796", new Object[]{this, "EMAIL"});
        } else {
            putRequest("verificationSafeTicketType", "EMAIL");
        }
    }
}
