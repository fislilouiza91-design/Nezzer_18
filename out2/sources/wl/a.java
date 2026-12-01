package wl;

import aj1.j;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.snsuser.bean.internal.SnsLoginErrorInfo;
import com.alibaba.sky.auth.snsuser.interf.SnsContextProvider;
import com.alibaba.sky.util.d;
import com.alibaba.sky.util.e;
import com.alibaba.snsauth.user.bean.AuthErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.x;
import dm.h;
import em.b;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final SnsContextProvider b;

    public a(String str, @Nullable SnsContextProvider snsContextProvider) {
        if (str != null) {
            this.a = str;
        } else {
            this.a = InitSecurityBridge.BLANK_STRING;
        }
        this.b = snsContextProvider;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public static String b(String str) {
        byte b = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557825858")) {
            return (String) iSurgeon.surgeon$dispatch("1557825858", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1240244679:
                if (!str.equals("google")) {
                    b = -1;
                }
                break;
            case -1128905083:
                if (!str.equals("klarna")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -916346253:
                if (!str.equals("twitter")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 103438:
                if (!str.equals("hms")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 3321844:
                if (!str.equals("line")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 28903346:
                if (!str.equals("instagram")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 101812419:
                if (!str.equals("kakao")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 104593680:
                if (!str.equals("naver")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 497130182:
                if (!str.equals("facebook")) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return "SnsSignInGoogle";
            case 1:
                return "SnsSignInKlarna";
            case 2:
                return "SnsSignInTwitter";
            case 3:
                return "SnsSignInHuawei";
            case 4:
                return "SnsSignInLine";
            case 5:
                return "SnsSignInInstagram";
            case 6:
                return "SnsSignInKakao";
            case 7:
                return "SnsSignInNaver";
            case 8:
                return "SnsSignInFacebook";
            default:
                return "UnknowSns";
        }
    }

    @NonNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391783535")) {
            return (String) iSurgeon.surgeon$dispatch("-1391783535", new Object[]{this});
        }
        SnsContextProvider snsContextProvider = this.b;
        return snsContextProvider != null ? h.d(snsContextProvider.getParentPage()) : h.d(null);
    }

    public final void c(AuthErrorInfo authErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769290246")) {
            iSurgeon.surgeon$dispatch("769290246", new Object[]{this, authErrorInfo});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("deviceid", this.a);
            map.put("errCode", String.valueOf(authErrorInfo.err_code));
            map.put("errMsg", authErrorInfo.err_msg);
            map.put("snsParentPage", a());
            map.put("snsType", authErrorInfo.from);
            j.d(a(), "AEMemberSNSAuthFailed", map);
        } catch (Exception e) {
            dm.j.a("SkyUserTrack_onSnsAuthFailed", e);
        }
    }

    public final void d(SnsAuthInfo snsAuthInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709950452")) {
            iSurgeon.surgeon$dispatch("-709950452", new Object[]{this, snsAuthInfo});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("snsType", x.f(snsAuthInfo.from) ? snsAuthInfo.from : "unknown");
            map.put("snsParentPage", a());
            j.d(a(), "AEMemberSNSAuthSuccess", map);
        } catch (Exception e) {
            dm.j.a("SkyUserTrack_onSnsAuthSuccess", e);
        }
    }

    public final void e(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856862440")) {
            iSurgeon.surgeon$dispatch("-856862440", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            try {
                HashMap map = new HashMap();
                if (snsLoginErrorInfo != null) {
                    map.put("errCode", String.valueOf(snsLoginErrorInfo.err_code));
                    map.put("errMsg", snsLoginErrorInfo.err_msg);
                    map.put("snsType", snsLoginErrorInfo.snsAuthInfo.from);
                }
                map.put("deviceid", this.a);
                map.put("snsParentPage", a());
                j.d(a(), "AEMemberSNSRegisterFailed", map);
            } catch (Exception e) {
                dm.j.a("SkyUserTrack_onSnsLoginFailed", e);
            }
        }
    }

    public final void f(SnsAuthInfo snsAuthInfo, SnsLoginInfo snsLoginInfo) {
        String strValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613192966")) {
            iSurgeon.surgeon$dispatch("613192966", new Object[]{this, snsAuthInfo, snsLoginInfo});
            return;
        }
        try {
            HashMap map = new HashMap();
            String str = "unknown";
            if (snsLoginInfo != null) {
                strValueOf = String.valueOf(snsLoginInfo.newSnsRegister);
                map.put("memberid", String.valueOf(snsLoginInfo.userInfo.memberSeq));
            } else {
                strValueOf = "unknown";
            }
            if (snsAuthInfo != null && x.f(snsAuthInfo.from)) {
                str = snsAuthInfo.from;
            }
            map.put("newSnsRegister", strValueOf);
            map.put("snsParentPage", a());
            map.put("snsType", str);
            map.put("deviceid", this.a);
            j.d(a(), "AEMemberSNSRegisterSuccess", map);
        } catch (Exception e) {
            dm.j.a("SkyUserTrack_onSnsRegisterSuccess", e);
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137144503")) {
            iSurgeon.surgeon$dispatch("-137144503", new Object[]{this, str});
            return;
        }
        String str2 = b(str) + "_Auth";
        if (e.a(str2)) {
            try {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("deviceId", this.a);
                map.put("snsParentPage", a());
                b bVarC = ql.e.b().c();
                if (bVarC != null) {
                    bVarC.a(str2, map);
                }
            } catch (Throwable th) {
                dm.j.a("trackSnsAuth", th);
            }
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506270865")) {
            iSurgeon.surgeon$dispatch("-1506270865", new Object[]{this, str});
            return;
        }
        String str2 = b(str) + "_AuthCancel";
        if (e.a(str2)) {
            try {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("deviceId", this.a);
                map.put("snsParentPage", a());
                b bVarC = ql.e.b().c();
                if (bVarC != null) {
                    bVarC.a(str2, map);
                }
            } catch (Exception e) {
                dm.j.a("trackSnsAuthCancel", e);
            }
        }
    }

    public final void i(AuthErrorInfo authErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488101124")) {
            iSurgeon.surgeon$dispatch("-1488101124", new Object[]{this, authErrorInfo});
            return;
        }
        String str = b(authErrorInfo.from) + "_AuthFailed";
        if (e.a(str)) {
            try {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("deviceId", this.a);
                map.put("err_code", String.valueOf(authErrorInfo.err_code));
                map.put("err_msg", authErrorInfo.err_msg);
                map.put("desc", d.b(authErrorInfo).replace(",", ";"));
                map.put("snsParentPage", a());
                b bVarC = ql.e.b().c();
                if (bVarC != null) {
                    bVarC.a(str, map);
                }
            } catch (Throwable th) {
                dm.j.a("trackSnsAuthFailed", th);
            }
        }
    }

    public final void j(SnsAuthInfo snsAuthInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849629782")) {
            iSurgeon.surgeon$dispatch("1849629782", new Object[]{this, snsAuthInfo});
            return;
        }
        String str = b(snsAuthInfo.from) + "_AuthSuccess";
        if (e.a(str)) {
            try {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("deviceId", this.a);
                map.put("desc", d.b(snsAuthInfo).replace(",", ";"));
                map.put("snsParentPage", a());
                b bVarC = ql.e.b().c();
                if (bVarC != null) {
                    bVarC.a(str, map);
                }
            } catch (Throwable th) {
                dm.j.a("trackSnsAuthSuccess", th);
            }
        }
    }

    public final void k(SnsAuthInfo snsAuthInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456254642")) {
            iSurgeon.surgeon$dispatch("1456254642", new Object[]{this, snsAuthInfo});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("snsParentPage", a());
            map.put("loginType", x.f(snsAuthInfo.from) ? snsAuthInfo.from : "unknown");
            b bVarC = ql.e.b().c();
            if (bVarC != null) {
                bVarC.a("AEMemberLoginRegisterGuideSNSAuthSuccess", map);
            }
        } catch (Throwable th) {
            dm.j.a("trackSnsAuthSuccessV2", th);
        }
    }

    public final void l(SnsAuthInfo snsAuthInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699458774")) {
            iSurgeon.surgeon$dispatch("699458774", new Object[]{this, snsAuthInfo});
            return;
        }
        String str = b(snsAuthInfo.from) + "_AuthSuccess_EmailInvalid";
        if (e.a(str)) {
            try {
                HashMap map = new HashMap();
                map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                map.put("deviceId", this.a);
                map.put("desc", d.b(snsAuthInfo).replace(",", ";"));
                map.put("snsParentPage", a());
                b bVarC = ql.e.b().c();
                if (bVarC != null) {
                    bVarC.a(str, map);
                }
            } catch (Throwable th) {
                dm.j.a("trackSnsAuthSuccess_EmailInvalid", th);
            }
        }
    }

    public final void m(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520458782")) {
            iSurgeon.surgeon$dispatch("-1520458782", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    if (snsLoginErrorInfo != null) {
                        map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                        map.put("err_code", String.valueOf(snsLoginErrorInfo.err_code));
                        map.put("err_msg", snsLoginErrorInfo.err_msg);
                    }
                    map.put("deviceId", this.a);
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed", th);
                }
            }
        }
    }

    public final void n(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649159252")) {
            iSurgeon.surgeon$dispatch("649159252", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_PleaseVerifyPasswordToBind";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_EmailAlreadyExistPleaseVerifyPasswordToBind", th);
                }
            }
        }
    }

    public final void o(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023462781")) {
            iSurgeon.surgeon$dispatch("2023462781", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_EmailHasBeenRegistered";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_EmailHasBeenRegistered", th);
                }
            }
        }
    }

    public final void p(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39136412")) {
            iSurgeon.surgeon$dispatch("-39136412", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_DeviceExceedMaxRegisterTimes";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_ExceedMaxRegisterTimes", th);
                }
            }
        }
    }

    public final void q(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113595799")) {
            iSurgeon.surgeon$dispatch("113595799", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_LoginException";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_LoginException", th);
                }
            }
        }
    }

    public final void r(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "461923981")) {
            iSurgeon.surgeon$dispatch("461923981", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_OtherServiceException";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_OtherServiceException", th);
                }
            }
        }
    }

    public final void s(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-45336914")) {
            iSurgeon.surgeon$dispatch("-45336914", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_RegisterOrBindServiceException";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_RegisterOrBindServiceException", th);
                }
            }
        }
    }

    public final void t(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "582075437")) {
            iSurgeon.surgeon$dispatch("582075437", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_RequestParamError";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_RequestParamError", th);
                }
            }
        }
    }

    public final void u(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899572466")) {
            iSurgeon.surgeon$dispatch("1899572466", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_SaasException";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("err_code", String.valueOf(snsLoginErrorInfo.err_code));
                    map.put("err_msg", snsLoginErrorInfo.err_msg);
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_SaasException", th);
                }
            }
        }
    }

    public final void v(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553142001")) {
            iSurgeon.surgeon$dispatch("553142001", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_ServerRequestGetUserInfoFailed";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_ServerRequestGetUserInfoFailed", th);
                }
            }
        }
    }

    public final void w(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092278695")) {
            iSurgeon.surgeon$dispatch("-1092278695", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_SnsTokenInvalid";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_SnsTokenInvalid", th);
                }
            }
        }
    }

    public final void x(SnsAuthInfo snsAuthInfo, SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989652452")) {
            iSurgeon.surgeon$dispatch("1989652452", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginFailed_UserIdAndTokenDoesNotMatch";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("desc", d.b(snsLoginErrorInfo).replace(",", ";"));
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                    }
                } catch (Throwable th) {
                    dm.j.a("trackSnsLoginFailed_UserIdAndTokenDoesNotMatch", th);
                }
            }
        }
    }

    public final void y(SnsAuthInfo snsAuthInfo, SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445123418")) {
            iSurgeon.surgeon$dispatch("-1445123418", new Object[]{this, snsAuthInfo, snsLoginInfo});
            return;
        }
        if (snsAuthInfo != null) {
            String str = b(snsAuthInfo.from) + "_LoginSuccess";
            if (e.a(str)) {
                try {
                    HashMap map = new HashMap();
                    map.put("time", InitSecurityBridge.BLANK_STRING + System.currentTimeMillis());
                    map.put("deviceId", this.a);
                    map.put("newSnsRegister", snsLoginInfo != null ? String.valueOf(snsLoginInfo.newSnsRegister) : "unknown");
                    map.put("snsParentPage", a());
                    b bVarC = ql.e.b().c();
                    if (bVarC != null) {
                        bVarC.a(str, map);
                        bVarC.d(a(), str, new HashMap(map));
                    }
                } catch (Exception e) {
                    dm.j.a("trackSnsLoginSuccess", e);
                }
            }
        }
    }

    public final void z(SnsAuthInfo snsAuthInfo, SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079870398")) {
            iSurgeon.surgeon$dispatch("-2079870398", new Object[]{this, snsAuthInfo, snsLoginInfo});
            return;
        }
        try {
            HashMap map = new HashMap();
            String str = "unknown";
            String strValueOf = snsLoginInfo != null ? String.valueOf(snsLoginInfo.newSnsRegister) : "unknown";
            if (snsAuthInfo != null && x.f(snsAuthInfo.from)) {
                str = snsAuthInfo.from;
            }
            map.put("newSnsRegister", strValueOf);
            map.put("snsParentPage", a());
            map.put("loginType", str);
            map.put("deviceid", ne.a.c(com.aidc.immortal.a.a));
            map.put("memberid", String.valueOf(snsLoginInfo.userInfo.memberSeq));
            b bVarC = ql.e.b().c();
            if (bVarC != null) {
                bVarC.a("AEMemberLoginRegisterGuideSNSRegisterSuccess", map);
            }
        } catch (Exception e) {
            dm.j.a("trackSnsLoginSuccessV2", e);
        }
    }
}
