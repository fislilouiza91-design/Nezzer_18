package qm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.snsauth.user.pojo.SnsVerifyResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends GdmOceanNetScene<SnsVerifyResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        super("mtop.global.user.identity.verifyThirdParty", "mtop.global.user.identity.verifyThirdParty", "1.0", NetType.POST);
        putRequest("bizSegment", "BUYER");
        putRequest("identityType", "THIRD_PARTY");
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402547590")) {
            iSurgeon.surgeon$dispatch("402547590", new Object[]{this, str});
        } else {
            putRequest("identityScene", str);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899057766")) {
            iSurgeon.surgeon$dispatch("1899057766", new Object[]{this, str});
        } else {
            putRequest("oauthCredential", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736608308")) {
            iSurgeon.surgeon$dispatch("-736608308", new Object[]{this, str});
        } else {
            putRequest("oauthCredentialType", str);
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660321943")) {
            iSurgeon.surgeon$dispatch("660321943", new Object[]{this, str});
        } else {
            putRequest("relateType", str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1607048741")) {
            iSurgeon.surgeon$dispatch("-1607048741", new Object[]{this, str});
        } else {
            putRequest(INoCaptchaComponent.token, str);
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679579108")) {
            iSurgeon.surgeon$dispatch("679579108", new Object[]{this, str});
        } else {
            putRequest(InitSecurityBridge.ARGS_USER_ID, str);
        }
    }
}
