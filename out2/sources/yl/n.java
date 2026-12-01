package yl;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n implements zl.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ zl.i b;
    public final /* synthetic */ o c;

    public n(o oVar, boolean z, zl.i iVar) {
        this.c = oVar;
        this.a = z;
        this.b = iVar;
    }

    @Override // zl.c
    public final void a(Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113064269")) {
            iSurgeon.surgeon$dispatch("1113064269", new Object[]{this, Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR), InitSecurityBridge.BLANK_STRING, serializable});
        } else {
            o.i(2099, InitSecurityBridge.BLANK_STRING, null, serializable, this.b);
        }
    }

    @Override // zl.c
    public final void b(UserInfo userInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451769111")) {
            iSurgeon.surgeon$dispatch("1451769111", new Object[]{this, userInfo, serializable});
            return;
        }
        zl.i iVar = this.b;
        userInfo.isRegister = true;
        ql.a.e().y(userInfo);
        this.c.k(userInfo, this.a);
        try {
            iVar.a(ql.a.e().g(), serializable);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            dm.j.a("AeRegisterApi_OnGetUserInfoSuccess_Error", e);
        }
    }
}
