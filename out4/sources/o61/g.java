package o61;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.SkyShellActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements zl.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i a;

    public g(i iVar) {
        this.a = iVar;
    }

    public final void a(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304021216")) {
            iSurgeon.surgeon$dispatch("1304021216", new Object[]{this, loginInfo});
            return;
        }
        com.aliexpress.sky.user.util.c.a.s();
        i iVar = this.a;
        m61.d dVar = iVar.h;
        if (dVar != null) {
            dVar.onPhoneAliLoginSuccess(loginInfo);
        } else {
            SkyShellActivity.saveUserLoginHistoryRecords(com.aidc.immortal.a.a, loginInfo);
            SkyConfigManager.l().x(PopLayer.m().r(), iVar.i);
        }
    }

    public final void b(int i, String str, PhoneLoginResult phoneLoginResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279912670")) {
            iSurgeon.surgeon$dispatch("1279912670", new Object[]{this, Integer.valueOf(i), str, phoneLoginResult});
        } else {
            com.aliexpress.sky.user.util.c.a.r(Integer.valueOf(i), str);
            ToastUtil.b(com.aidc.immortal.a.a, 0, com.aliexpress.sky.user.util.d0.a(String.valueOf(i), com.aidc.immortal.a.a.getString(2131890993)));
        }
    }
}
