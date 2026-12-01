package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class m0 extends GdmOceanNetScene<SafeAuthLoginInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public m0() {
        String apdidToken;
        super("mtop.aliexpress.member.login", "mtop.aliexpress.member.login", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication == null || (apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken()) == null) {
            return;
        }
        putRequest("alipayToken", apdidToken);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1327370230")) {
            iSurgeon.surgeon$dispatch("-1327370230", new Object[]{this, str});
        } else {
            putRequest("account", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403148844")) {
            iSurgeon.surgeon$dispatch("403148844", new Object[]{this, str});
        } else {
            putRequest("ccId", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990401198")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("990401198", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133064738")) {
            iSurgeon.surgeon$dispatch("1133064738", new Object[]{this, str});
        } else {
            putRequest("checkCode", str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394267274")) {
            iSurgeon.surgeon$dispatch("-394267274", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866984915")) {
            iSurgeon.surgeon$dispatch("866984915", new Object[]{this, "true"});
        } else {
            putRequest("needRefreshToken", "true");
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991524564")) {
            iSurgeon.surgeon$dispatch("-1991524564", new Object[]{this, str});
            return;
        }
        try {
            if (!"true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "rsa_open", "false"))) {
                if (com.aliexpress.service.utils.x.c(str)) {
                    putRequest("password", InitSecurityBridge.BLANK_STRING);
                    return;
                } else {
                    putRequest("password", str);
                    return;
                }
            }
            String strA = dm.e.a(str);
            if (com.aliexpress.service.utils.x.c(strA)) {
                putRequest("password2", InitSecurityBridge.BLANK_STRING);
            } else {
                putRequest("password2", strA);
            }
        } catch (Exception e) {
            if (com.aliexpress.service.utils.x.c(str)) {
                putRequest("password", InitSecurityBridge.BLANK_STRING);
            } else {
                putRequest("password", str);
            }
            new HashMap().put("error", e.getMessage());
            dm.j.a("encryptByPublicKeyFailed", e);
        }
    }

    public final String getApiTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1466452727") ? (String) iSurgeon.surgeon$dispatch("1466452727", new Object[]{this}) : "SafeAuthLogin";
    }

    public final String getNetType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "770334262") ? (String) iSurgeon.surgeon$dispatch("770334262", new Object[]{this}) : NetType.POST;
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139649934")) {
            iSurgeon.surgeon$dispatch("1139649934", new Object[]{this, str});
        } else {
            putRequest("safeTicket", str);
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438860480")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1438860480", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1116235311")) {
            iSurgeon.surgeon$dispatch("-1116235311", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
