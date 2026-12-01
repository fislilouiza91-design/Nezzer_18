package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a0 extends GdmOceanNetScene<PhoneLoginResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a0(PhoneLoginInputParams phoneLoginInputParams) {
        String apdidToken;
        super("phoneLogin", "mtop.aliexpress.account.login.phoneLoginWithPassword", "1.0", NetType.POST);
        putRequest("loginAccount", phoneLoginInputParams.loginAccount);
        putRequest("safeTicket", phoneLoginInputParams.safeTicket);
        putRequest("ncSessionId", phoneLoginInputParams.ncSessionId);
        putRequest("ncSig", phoneLoginInputParams.ncSig);
        putRequest("ncToken", phoneLoginInputParams.ncToken);
        String str = phoneLoginInputParams.password;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1584903369")) {
            iSurgeon.surgeon$dispatch("1584903369", new Object[]{this, str});
        } else {
            try {
                if ("true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "rsa_open", "false"))) {
                    String strA = dm.e.a(str);
                    if (com.aliexpress.service.utils.x.c(strA)) {
                        putRequest("password2", InitSecurityBridge.BLANK_STRING);
                    } else {
                        putRequest("password2", strA);
                    }
                } else if (com.aliexpress.service.utils.x.c(str)) {
                    putRequest("password", InitSecurityBridge.BLANK_STRING);
                } else {
                    putRequest("password", str);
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
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication == null || (apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken()) == null) {
            return;
        }
        putRequest("alipayToken", apdidToken);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1327980809")) {
            iSurgeon.surgeon$dispatch("-1327980809", new Object[]{this, str});
        } else {
            putRequest("wua", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425674191")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1425674191", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102760739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2102760739", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916119084")) {
            iSurgeon.surgeon$dispatch("-1916119084", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
