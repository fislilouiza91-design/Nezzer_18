package yl;

import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements zl.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PhoneLoginInputParams a;
    public final /* synthetic */ n0.a.C0245a b;
    public final /* synthetic */ PhoneLoginResult c;
    public final /* synthetic */ k d;

    public i(k kVar, PhoneLoginInputParams phoneLoginInputParams, n0.a.C0245a c0245a, PhoneLoginResult phoneLoginResult) {
        this.d = kVar;
        this.a = phoneLoginInputParams;
        this.b = c0245a;
        this.c = phoneLoginResult;
    }

    @Override // zl.c
    public final void a(Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073704699")) {
            iSurgeon.surgeon$dispatch("-1073704699", new Object[]{this, Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR), InitSecurityBridge.BLANK_STRING, serializable});
        } else {
            this.d.b(2099, this.c, InitSecurityBridge.BLANK_STRING, this.b);
        }
    }

    @Override // zl.c
    public final void b(UserInfo userInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122699681")) {
            iSurgeon.surgeon$dispatch("-122699681", new Object[]{this, userInfo, serializable});
            return;
        }
        n0.a.C0245a c0245a = this.b;
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        this.d.e(userInfo, this.a);
        try {
            c0245a.a(ql.a.e().g());
        } catch (Exception e) {
            dm.j.a("AePhoneLoginApi_PhoneLogin_OnGetUserInfoSuccess_Error", e);
        }
    }
}
