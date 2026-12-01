package o61;

import android.app.Activity;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.google.GoogleUserPlugin;
import com.alibaba.snsauth.user.google.bean.GoogleUserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements GoogleUserPlugin.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ i c;

    public k(i iVar, long j, String str) {
        this.c = iVar;
        this.a = j;
        this.b = str;
    }

    public final void a(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132892782")) {
            iSurgeon.surgeon$dispatch("1132892782", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getUserInfo onGetUserInfoFailed err_code: " + i + " err_msg: " + str);
        tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getUserInfo need " + (System.currentTimeMillis() - this.a) + "ms");
        i iVar = this.c;
        if (i != 1000) {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = 10019;
            snsAuthErrorInfo.err_msg = "token is invalid reauthorize get user failed token is valid";
            iVar.x(snsAuthErrorInfo);
            return;
        }
        tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getUserInfo onGetUserInfoFailed token is expired");
        try {
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken begin");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Activity activityQ = iVar.q();
            if (activityQ != null) {
                com.google.android.gms.auth.a.h(activityQ, this.b);
            }
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken need " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken end");
        } catch (Exception e) {
            new HashMap().put("reason", e.getMessage());
            dm.j.a("clearToken_Exception", e);
        }
        SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
        snsAuthErrorInfo2.err_code = 10018;
        snsAuthErrorInfo2.err_msg = "token is invalid reauthorize get user failed token is invalid";
        iVar.x(snsAuthErrorInfo2);
    }

    public final void b(GoogleUserInfo googleUserInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152103449")) {
            iSurgeon.surgeon$dispatch("-1152103449", new Object[]{this, googleUserInfo});
            return;
        }
        tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getUserInfo onGetUserInfoSuccess userInfo: " + googleUserInfo);
        tm.a.b("GoogleCredentialManager", "handleTokenIsInvalid getUserInfo need " + (System.currentTimeMillis() - this.a) + "ms");
        i.i(this.c, googleUserInfo);
    }
}
