package yl;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements zl.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ zl.d b;
    public final /* synthetic */ h c;

    public f(h hVar, String str, zl.d dVar) {
        this.c = hVar;
        this.a = str;
        this.b = dVar;
    }

    @Override // zl.c
    public final void a(Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-893722831")) {
            iSurgeon.surgeon$dispatch("-893722831", new Object[]{this, Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR), InitSecurityBridge.BLANK_STRING, serializable});
        } else {
            this.c.f(10101, InitSecurityBridge.BLANK_STRING, null, serializable, this.b);
        }
    }

    @Override // zl.c
    public final void b(UserInfo userInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182941363")) {
            iSurgeon.surgeon$dispatch("1182941363", new Object[]{this, userInfo, serializable});
            return;
        }
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        boolean zA = com.alibaba.sky.util.e.a(this.a);
        h hVar = this.c;
        if (zA) {
            hVar.g(userInfo, 4);
        } else {
            hVar.g(userInfo, 0);
        }
        try {
            this.b.b(ql.a.e().g(), serializable);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            dm.j.a("AeLoginApi_OnGetUserInfoSuccess_Error", e);
        }
    }
}
