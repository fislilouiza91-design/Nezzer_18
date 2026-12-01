package yl;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeVerificationResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements zl.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SMSCodeVerificationParam a;
    public final /* synthetic */ s0 b;
    public final /* synthetic */ SMSLoginCodeVerificationResult c;
    public final /* synthetic */ k d;

    public j(k kVar, SMSCodeVerificationParam sMSCodeVerificationParam, s0 s0Var, SMSLoginCodeVerificationResult sMSLoginCodeVerificationResult) {
        this.d = kVar;
        this.a = sMSCodeVerificationParam;
        this.b = s0Var;
        this.c = sMSLoginCodeVerificationResult;
    }

    @Override // zl.c
    public final void a(Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413415076")) {
            iSurgeon.surgeon$dispatch("1413415076", new Object[]{this, Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR), InitSecurityBridge.BLANK_STRING, serializable});
        } else {
            this.b.b(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, InitSecurityBridge.BLANK_STRING, this.c);
        }
    }

    @Override // zl.c
    public final void b(UserInfo userInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331941920")) {
            iSurgeon.surgeon$dispatch("-1331941920", new Object[]{this, userInfo, serializable});
            return;
        }
        s0 s0Var = this.b;
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        this.d.f(userInfo, this.a);
        try {
            s0Var.a(ql.a.e().g());
        } catch (Exception e) {
            com.aliexpress.service.utils.l.b("AePhoneLoginApi", "No Login Info: ", e, new Object[0]);
            dm.j.a("AePhoneLoginApi_OnGetUserInfoSuccess_GetLoginInfo_Error", e);
        }
    }
}
