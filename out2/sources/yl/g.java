package yl;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements zl.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ v0.a a;
    public final /* synthetic */ h b;

    public g(h hVar, v0.a aVar) {
        this.b = hVar;
        this.a = aVar;
    }

    @Override // zl.c
    public final void a(Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593396944")) {
            iSurgeon.surgeon$dispatch("1593396944", new Object[]{this, Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR), InitSecurityBridge.BLANK_STRING, serializable});
        } else {
            this.b.f(10106, "Can't get user info", null, serializable, this.a);
        }
    }

    @Override // zl.c
    public final void b(UserInfo userInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26300876")) {
            iSurgeon.surgeon$dispatch("-26300876", new Object[]{this, userInfo, serializable});
            return;
        }
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        this.b.g(userInfo, 0);
        try {
            this.a.b(ql.a.e().g(), serializable);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            dm.j.a("AeLoginApi_OnGetUserInfoSuccess_Error", e);
        }
    }
}
