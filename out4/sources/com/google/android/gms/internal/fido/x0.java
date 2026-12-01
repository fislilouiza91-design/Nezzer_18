package com.google.android.gms.internal.fido;

import com.facebook.AuthenticationTokenClaims;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x0 {
    public static final r0 a = new r0(ProtocolConst.KEY_ID);
    public static final r0 b = new r0("type");

    static {
        s0.h("transports");
        s0.h(AuthenticationTokenClaims.JSON_KEY_NAME);
        s0.h("icon");
        s0.h(CommonConstant.KEY_DISPLAY_NAME);
        s0.h("alg");
        s0.h("plat");
        s0.h("rk");
        s0.h("clientPin");
        s0.h("up");
        s0.h("uv");
        s0.h("alwaysUv");
        s0.h("credMgmt");
        s0.h("authnrCfg");
        s0.h("bioEnroll");
        s0.h("largeBlobs");
        s0.h("pinUvAuthToken");
        s0.h("noMcGaPermissionsWithClientPin");
        s0.h("ep");
        s0.h("uvBioEnroll");
        s0.h("uvAcfg");
        s0.h("setMinPINLength");
        s0.h("makeCredUvNotRqd");
        s0.h("credentialMgmtPreview");
        s0.h("userVerificationMgmtPreview");
        s0.h("uvm");
        s0.h("multiAssertion");
        s0.h("sessionId");
        s0.h("google_userVerificationOrigin");
    }
}
