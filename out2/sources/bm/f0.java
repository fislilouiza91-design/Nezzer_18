package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.ui.LogoEntryView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class f0 extends GdmOceanNetScene<SafeAuthLoginInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public f0() {
        String apdidToken;
        super("mtop.aliexpress.member.mobile.register", "mtop.aliexpress.member.mobile.register", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null && (apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken()) != null) {
            putRequest("alipayToken", apdidToken);
        }
        em.a aVarA = ql.e.b().a();
        if (aVarA != null) {
            putRequest("openEuWallet", String.valueOf(aVarA.a()));
        }
        putRequest("locale", Env.findLocale());
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1268774639")) {
            iSurgeon.surgeon$dispatch("-1268774639", new Object[]{this, InitSecurityBridge.BLANK_STRING});
        } else {
            putRequest("ccId", InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864638481")) {
            iSurgeon.surgeon$dispatch("-1864638481", new Object[]{this, "android.Phone.App"});
        } else {
            putRequest("channel", "android.Phone.App");
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178874775")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1178874775", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360611747")) {
            iSurgeon.surgeon$dispatch("-360611747", new Object[]{this, InitSecurityBridge.BLANK_STRING});
        } else {
            putRequest("checkCode", InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93266127")) {
            iSurgeon.surgeon$dispatch("93266127", new Object[]{this, str});
        } else {
            putRequest("phoneCountryNum", str);
            putRequest("countryCode", str);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39534751")) {
            iSurgeon.surgeon$dispatch("-39534751", new Object[]{this, InitSecurityBridge.BLANK_STRING});
        } else {
            putRequest("describe", InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081570267")) {
            iSurgeon.surgeon$dispatch("1081570267", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final String getApiTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1176432306") ? (String) iSurgeon.surgeon$dispatch("1176432306", new Object[]{this}) : "register";
    }

    public final String getNetType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "369635803") ? (String) iSurgeon.surgeon$dispatch("369635803", new Object[]{this}) : NetType.POST;
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739245130")) {
            iSurgeon.surgeon$dispatch("-739245130", new Object[]{this, str});
        } else {
            putRequest("email", str);
        }
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011537879")) {
            iSurgeon.surgeon$dispatch("2011537879", new Object[]{this, InitSecurityBridge.BLANK_STRING});
        } else {
            putRequest("firstName", InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1570280875")) {
            iSurgeon.surgeon$dispatch("1570280875", new Object[]{this, InitSecurityBridge.BLANK_STRING});
        } else {
            putRequest("lastName", InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void k(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1795618807")) {
            iSurgeon.surgeon$dispatch("-1795618807", new Object[]{this, map});
            return;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            putRequest((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515687023")) {
            iSurgeon.surgeon$dispatch("-515687023", new Object[]{this, str});
        } else {
            if (com.aliexpress.service.utils.x.c(str)) {
                return;
            }
            putRequest("password", str);
        }
    }

    public final void m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125453602")) {
            iSurgeon.surgeon$dispatch("-1125453602", new Object[]{this, str});
        } else {
            putRequest("repassword", str);
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041309879")) {
            iSurgeon.surgeon$dispatch("-1041309879", new Object[]{this, LogoEntryView.CONTENT_DESCRIPTION});
        } else {
            putRequest("subChannel", LogoEntryView.CONTENT_DESCRIPTION);
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1540610139")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1540610139", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1685055500")) {
            iSurgeon.surgeon$dispatch("1685055500", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
