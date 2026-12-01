package yl;

import com.alibaba.sky.auth.user.pojo.PhoneRegisterInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterResult;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements zl.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PhoneRegisterInputParams a;
    public final /* synthetic */ m0.a b;
    public final /* synthetic */ PhoneRegisterResult c;
    public final /* synthetic */ m d;

    public l(m mVar, PhoneRegisterInputParams phoneRegisterInputParams, m0.a aVar, PhoneRegisterResult phoneRegisterResult) {
        this.d = mVar;
        this.a = phoneRegisterInputParams;
        this.b = aVar;
        this.c = phoneRegisterResult;
    }

    @Override // zl.c
    public final void a(Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607579911")) {
            iSurgeon.surgeon$dispatch("-607579911", new Object[]{this, Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR), InitSecurityBridge.BLANK_STRING, serializable});
        } else {
            m.c(2099, this.c, InitSecurityBridge.BLANK_STRING, this.b);
        }
    }

    @Override // zl.c
    public final void b(UserInfo userInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323259883")) {
            iSurgeon.surgeon$dispatch("323259883", new Object[]{this, userInfo, serializable});
            return;
        }
        m0.a aVar = this.b;
        userInfo.isRegister = true;
        ql.a.e().y(userInfo);
        this.d.e(userInfo, this.a);
        try {
            aVar.b(ql.a.e().g());
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            dm.j.a("AePhoneRegisterAoi_PhoneRegister_GetLoginInfo_Error", e);
        }
    }
}
