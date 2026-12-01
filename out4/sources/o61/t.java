package o61;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.SkyShellActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i a;

    public t(i iVar) {
        this.a = iVar;
    }

    public final void a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546800122")) {
            iSurgeon.surgeon$dispatch("-1546800122", new Object[]{this, str, str2});
        } else {
            com.aliexpress.sky.user.util.c0.o(this.a.i, "LoginPasskey_Failed", android.taobao.windvane.jsbridge.c.a("errCode", str, "errMsg", str2));
            ToastUtil.b(com.aidc.immortal.a.a, 0, com.aliexpress.sky.user.util.d0.a(str, str2));
        }
    }

    public final void b(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190495377")) {
            iSurgeon.surgeon$dispatch("-190495377", new Object[]{this, loginInfo});
            return;
        }
        i iVar = this.a;
        m61.d dVar = iVar.h;
        if (dVar != null) {
            dVar.onPasskeyLoginSuccess(loginInfo);
        } else {
            SkyShellActivity.saveUserLoginHistoryRecords(com.aidc.immortal.a.a, loginInfo);
            SkyConfigManager.l().x(PopLayer.m().r(), iVar.i);
        }
        com.aliexpress.sky.user.util.c0.o(iVar.i, "LoginPasskey_Success", null);
        loginInfo.toString();
    }
}
