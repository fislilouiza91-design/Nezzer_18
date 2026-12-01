package cm;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.util.SkyRateUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import dm.j;
import em.b;
import java.util.HashMap;
import ql.e;
import zl.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;

    public a(String str) {
        if (str != null) {
            this.a = str;
        } else {
            this.a = InitSecurityBridge.BLANK_STRING;
        }
    }

    public static void a(long j, String str, String str2, String str3, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967578978")) {
            iSurgeon.surgeon$dispatch("-967578978", new Object[]{str, str2, Integer.valueOf(i), Long.valueOf(j), str3});
            return;
        }
        if (SkyRateUtil.a(SkyRateUtil.Rate.RATE_10)) {
            try {
                HashMap map = new HashMap();
                map.put("utDeviceId", str);
                map.put("threadName", str2);
                map.put("priority", InitSecurityBridge.BLANK_STRING + i);
                map.put("consumeTime", j + "ms");
                map.put("stack", str3);
                b bVarC = e.b().c();
                if (bVarC != null) {
                    bVarC.a("AuthCenter_GetInstance", map);
                }
            } catch (Exception e) {
                j.a("AeUserTrack_trackAuthCenterGetInstanceEvent", e);
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626864333")) {
            iSurgeon.surgeon$dispatch("1626864333", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("GuestAccount_Activate", map);
            }
        } catch (Exception e) {
            j.a("trackGuestAccountActivateEvent", e);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-386892859")) {
            iSurgeon.surgeon$dispatch("-386892859", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("GuestAccount_Activate_Failed_Email_Exist", map);
            }
        } catch (Exception e) {
            j.a("trackGuestAccountActivateFailedEmailExistEvent", e);
        }
    }

    public final void d(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "272917795")) {
            iSurgeon.surgeon$dispatch("272917795", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            map.put("errCode", i + InitSecurityBridge.BLANK_STRING);
            map.put("errMsg", str);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("GuestAccount_Activate_Failed", map);
            }
        } catch (Exception e) {
            j.a("trackGuestAccountActivateFailedEvent", e);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183609012")) {
            iSurgeon.surgeon$dispatch("-1183609012", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("GuestAccount_Activate_Success", map);
            }
        } catch (Exception e) {
            j.a("trackGuestAccountActivateSuccessEvent", e);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138065494")) {
            iSurgeon.surgeon$dispatch("1138065494", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("GuestAccount_Logout_WhenTokenIsInvalid_And_RefreshTokenFailed", map);
            }
        } catch (Exception e) {
            j.a("trackGuestAccountLogoutWhenTokenIsInvalidAndRefreshTokenFailedEvent", e);
        }
    }

    public final void g(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883642551")) {
            iSurgeon.surgeon$dispatch("883642551", new Object[]{this, loginInfo});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            if (loginInfo != null) {
                map.put("email", loginInfo.email);
                map.put("loginId", loginInfo.loginId);
            }
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("Logout_UserLogoutTheAccount", map);
            }
        } catch (Exception e) {
            j.a("AeUserTrack_trackLogoutUserLogoutTheAccountEvent", e);
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343222901")) {
            iSurgeon.surgeon$dispatch("-1343222901", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("Logout_WhenTokenIsInvalid_And_RefreshTokenFailed", map);
            }
        } catch (Exception e) {
            j.a("AeUserTrack_trackLogoutWhenTokenIsInvalidAndRefreshTokenFailedEvent", e);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674432867")) {
            iSurgeon.surgeon$dispatch("1674432867", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("RefreshToken", map);
            }
        } catch (Exception e) {
            j.a("AeUserTrack_trackRefreshTokenEvent", e);
        }
    }

    public final void j(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937558861")) {
            iSurgeon.surgeon$dispatch("937558861", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            map.put("exception", str);
            map.put("errCode", g.a.a(i));
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("RefreshTokenFailed", map);
            }
        } catch (Exception e) {
            j.a("AeUserTrack_trackRefreshTokenFailedEvent", e);
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428784650")) {
            iSurgeon.surgeon$dispatch("-428784650", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("utDeviceId", this.a);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("RefreshTokenSuccess", map);
            }
        } catch (Exception e) {
            j.a("AeUserTrack_trackRefreshTokenSuccessEvent", e);
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-783328256")) {
            iSurgeon.surgeon$dispatch("-783328256", new Object[]{this});
            return;
        }
        try {
            if (SkyRateUtil.a(SkyRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("utDeviceId", this.a);
                b bVarC = e.b().c();
                if (bVarC != null) {
                    bVarC.a("TryToRefreshTokenStrategies_CurrentTimeLessThanTokenAuthorizedTime", map);
                }
            }
        } catch (Exception e) {
            j.a("trackTryToRefreshTokenStrategies_CurrentTimeLessThanTokenAuthorizedTimeEvent", e);
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353512297")) {
            iSurgeon.surgeon$dispatch("-1353512297", new Object[]{this});
            return;
        }
        try {
            if (SkyRateUtil.a(SkyRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("utDeviceId", this.a);
                b bVarC = e.b().c();
                if (bVarC != null) {
                    bVarC.a("TryToRefreshTokenStrategies_CurrentTimeMoreThanTokenAuthorizedTime_And_LessThanTokenInvalidExpiredTime", map);
                }
            }
        } catch (Exception e) {
            j.a("trackTryToRefreshTokenStrategies_CurrentTimeMoreThanTokenAuthorizedTime_And_LessThanTokenInvalidExpiredTimeEvent", e);
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628235945")) {
            iSurgeon.surgeon$dispatch("-628235945", new Object[]{this});
            return;
        }
        try {
            if (SkyRateUtil.a(SkyRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("utDeviceId", this.a);
                b bVarC = e.b().c();
                if (bVarC != null) {
                    bVarC.a("TryToRefreshTokenStrategies_CurrentTimeMoreThanTokenInvalidExpiredTime", map);
                }
            }
        } catch (Exception e) {
            j.a("trackTryToRefreshTokenStrategies_CurrentTimeMoreThanTokenInvalidExpiredTimeEvent", e);
        }
    }

    public final void o(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "794854672")) {
            iSurgeon.surgeon$dispatch("794854672", new Object[]{this, Long.valueOf(j)});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
            map.put("remainTime", InitSecurityBridge.BLANK_STRING + j);
            map.put("utDeviceId", this.a);
            b bVarC = e.b().c();
            if (bVarC != null) {
                bVarC.a("TryToRefreshTokenStrategies_TokenWillExpiredSoon", map);
            }
        } catch (Exception e) {
            j.a("trackTryToRefreshTokenStrategies_TokenWillExpiredSoonEvent", e);
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736260373")) {
            iSurgeon.surgeon$dispatch("-736260373", new Object[]{this});
            return;
        }
        try {
            if (SkyRateUtil.a(SkyRateUtil.Rate.RATE_10)) {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("utDeviceId", this.a);
                b bVarC = e.b().c();
                if (bVarC != null) {
                    bVarC.a("TryToRefreshTokenStrategies_TryToRefreshToken", map);
                }
            }
        } catch (Exception e) {
            j.a("AeUserTrack_trackTryToRefreshTokenStrategies_TryToRefreshTokenEvent", e);
        }
    }
}
