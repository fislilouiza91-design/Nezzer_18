package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndLoginRequestBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class y extends GdmOceanNetScene<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public y() {
        super("mtop.global.user.identity.passkey.verify", "mtop.global.user.identity.passkey.verify", "1.0", NetType.POST);
    }

    public final void b(PasskeyVerifyAndLoginRequestBean passkeyVerifyAndLoginRequestBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349800843")) {
            iSurgeon.surgeon$dispatch("1349800843", new Object[]{this, passkeyVerifyAndLoginRequestBean});
            return;
        }
        putRequest("ivToken", passkeyVerifyAndLoginRequestBean.getIvToken());
        putRequest("credentialId", passkeyVerifyAndLoginRequestBean.getCredentialId());
        putRequest("signature", passkeyVerifyAndLoginRequestBean.getSignature());
        putRequest("clientDataJSON", passkeyVerifyAndLoginRequestBean.getClientDataJSON());
        putRequest("authenticatorData", passkeyVerifyAndLoginRequestBean.getAuthenticatorData());
        putRequest("isCreate", String.valueOf(passkeyVerifyAndLoginRequestBean.isCreate));
        putRequest("identityType", passkeyVerifyAndLoginRequestBean.getIdentityType());
        putRequest("identityScene", passkeyVerifyAndLoginRequestBean.getIdentityScene());
        putRequest("startSignal", passkeyVerifyAndLoginRequestBean.getStartSignal());
        putRequest("bizSegment", passkeyVerifyAndLoginRequestBean.getBizSegment());
        putRequest("umidToken", passkeyVerifyAndLoginRequestBean.getUmidToken());
    }
}
