package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndCreateAndLoginRequestBean;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndLoginResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class w extends GdmOceanNetScene<PasskeyVerifyAndLoginResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public w() {
        super("mtop.global.user.identity.passkey.verifyAndlogin", "mtop.global.user.identity.passkey.verifyAndlogin", "1.0", NetType.POST);
    }

    public final void b(PasskeyVerifyAndCreateAndLoginRequestBean passkeyVerifyAndCreateAndLoginRequestBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684384853")) {
            iSurgeon.surgeon$dispatch("-684384853", new Object[]{this, passkeyVerifyAndCreateAndLoginRequestBean});
            return;
        }
        putRequest("ivToken", passkeyVerifyAndCreateAndLoginRequestBean.getIvToken());
        putRequest("credentialId", passkeyVerifyAndCreateAndLoginRequestBean.getCredentialId());
        putRequest("clientDataJSON", passkeyVerifyAndCreateAndLoginRequestBean.getClientDataJSON());
        putRequest("attestationObject", passkeyVerifyAndCreateAndLoginRequestBean.getAttestationObject());
        putRequest("isCreate", String.valueOf(passkeyVerifyAndCreateAndLoginRequestBean.isCreate()));
        putRequest("identityType", passkeyVerifyAndCreateAndLoginRequestBean.getIdentityType());
        putRequest("identityScene", passkeyVerifyAndCreateAndLoginRequestBean.getIdentityScene());
        putRequest("startSignal", passkeyVerifyAndCreateAndLoginRequestBean.getStartSignal());
        putRequest("bizSegment", passkeyVerifyAndCreateAndLoginRequestBean.getBizSegment());
        putRequest("umidToken", passkeyVerifyAndCreateAndLoginRequestBean.getUmidToken());
    }
}
