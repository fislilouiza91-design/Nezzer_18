package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.ui.LogoEntryView;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class h extends GdmOceanNetScene<SafeAuthLoginInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public h() {
        String apdidToken;
        super("mtop.aliexpress.account.register.email.verificationCode.check", "mtop.aliexpress.account.register.email.verificationCode.check", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null && (apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken()) != null) {
            putRequest("alipayToken", apdidToken);
        }
        em.a aVarA = ql.e.b().a();
        if (aVarA != null) {
            putRequest("openEuWallet", String.valueOf(aVarA.a()));
        }
        putRequest("umidToken", com.alibaba.aliexpress.gundam.ocean.h.f(baseInitApplication));
        putRequest("wua", com.alibaba.aliexpress.gundam.ocean.h.g(baseInitApplication));
        putRequest("locale", Env.findLocale());
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668477797")) {
            iSurgeon.surgeon$dispatch("-1668477797", new Object[]{this, "android.Phone.App"});
        } else {
            putRequest("channel", "android.Phone.App");
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178736507")) {
            iSurgeon.surgeon$dispatch("1178736507", new Object[]{this, str});
        } else {
            putRequest("phoneCountryNum", str);
            putRequest("countryCode", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361382421")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1361382421", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427383121")) {
            iSurgeon.surgeon$dispatch("-1427383121", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031905634")) {
            iSurgeon.surgeon$dispatch("2031905634", new Object[]{this, str});
        } else {
            putRequest("email", str);
        }
    }

    public final void f(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550278475")) {
            iSurgeon.surgeon$dispatch("-550278475", new Object[]{this, map});
            return;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            putRequest((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270326885")) {
            iSurgeon.surgeon$dispatch("1270326885", new Object[]{this, str});
        } else {
            if (com.aliexpress.service.utils.x.c(str)) {
                return;
            }
            putRequest("password", str);
        }
    }

    public final String getApiTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-347384226") ? (String) iSurgeon.surgeon$dispatch("-347384226", new Object[]{this}) : "verifyEmailAndRegister";
    }

    public final String getNetType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "375963567") ? (String) iSurgeon.surgeon$dispatch("375963567", new Object[]{this}) : NetType.POST;
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452766343")) {
            iSurgeon.surgeon$dispatch("452766343", new Object[]{this, str});
        } else {
            putRequest("safeTicket", str);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626104605")) {
            iSurgeon.surgeon$dispatch("1626104605", new Object[]{this, LogoEntryView.CONTENT_DESCRIPTION});
        } else {
            putRequest("subChannel", LogoEntryView.CONTENT_DESCRIPTION);
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915818632")) {
            iSurgeon.surgeon$dispatch("-915818632", new Object[]{this, str});
        } else {
            putRequest("verificationCode", str);
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012855687")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2012855687", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
