package o61;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements zl.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i a;

    public h(i iVar) {
        this.a = iVar;
    }

    public final void a(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1670200887")) {
            iSurgeon.surgeon$dispatch("-1670200887", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
        } else {
            com.aliexpress.sky.user.util.c.a.g(Integer.valueOf(i), str);
            ToastUtil.b(com.aidc.immortal.a.a, 0, com.aliexpress.sky.user.util.d0.a(String.valueOf(i), com.aidc.immortal.a.a.getString(2131890993)));
        }
    }

    public final void b(LoginInfo loginInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-702241125")) {
            iSurgeon.surgeon$dispatch("-702241125", new Object[]{this, loginInfo, serializable});
            return;
        }
        com.aliexpress.sky.user.util.c.a.h();
        i iVar = this.a;
        m61.d dVar = iVar.h;
        if (dVar != null) {
            dVar.onEmailAliLoginSuccess(loginInfo);
        } else {
            SkyShellActivity.saveUserLoginHistoryRecords(com.aidc.immortal.a.a, loginInfo);
            SkyConfigManager.l().x(PopLayer.m().r(), iVar.i);
        }
    }
}
