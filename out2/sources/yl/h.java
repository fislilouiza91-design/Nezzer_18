package yl;

import android.content.Context;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginAfterSnsEmailLinkedResult;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile h a;

    public static h b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1628105438")) {
            return (h) iSurgeon.surgeon$dispatch("-1628105438", new Object[0]);
        }
        if (a == null) {
            synchronized (h.class) {
                try {
                    if (a == null) {
                        a = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, v0.a aVar) {
        Throwable th;
        LoginAfterSnsEmailLinkedResult.LoginResult loginResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340398944")) {
            iSurgeon.surgeon$dispatch("-1340398944", new Object[]{this, str, str2, str3, str4, str5, str6, str7, null, aVar});
            return;
        }
        bm.a aVar2 = new bm.a();
        aVar2.c(str);
        aVar2.d(str2);
        aVar2.b(str3);
        aVar2.h(str4);
        aVar2.g(str5);
        aVar2.e(str6);
        aVar2.f(str7);
        ql.d.a();
        LoginAfterSnsEmailLinkedResult loginAfterSnsEmailLinkedResult = null;
        try {
            th = null;
            loginAfterSnsEmailLinkedResult = (LoginAfterSnsEmailLinkedResult) aVar2.request();
        } catch (Exception e) {
            th = e;
            dm.j.a("AeLoginApi_CheckEmailCodeAndLogin_Error", th);
        }
        if (loginAfterSnsEmailLinkedResult == null || (loginResult = loginAfterSnsEmailLinkedResult.returnObject) == null || !com.alibaba.sky.util.e.a(loginResult.accessToken)) {
            if (!(th instanceof GdmOceanServerHeaderException)) {
                if (loginAfterSnsEmailLinkedResult != null) {
                    f(loginAfterSnsEmailLinkedResult.code, loginAfterSnsEmailLinkedResult.codeInfo, null, null, aVar);
                    return;
                }
                return;
            }
            GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) th;
            if (!"500".equals(gdmOceanServerHeaderException.code)) {
                f(10108, InitSecurityBridge.BLANK_STRING, null, null, aVar);
                return;
            }
            try {
                c(Integer.parseInt(gdmOceanServerHeaderException.serverErrorCode), gdmOceanServerHeaderException.getMessage(), aVar);
                return;
            } catch (NumberFormatException e2) {
                f(10107, InitSecurityBridge.BLANK_STRING, null, null, aVar);
                dm.j.a("AeLoginApi_ParseInt_Error", e2);
                return;
            }
        }
        SafeAuthLoginInfo safeAuthLoginInfo = new SafeAuthLoginInfo();
        LoginAfterSnsEmailLinkedResult.LoginResult loginResult2 = loginAfterSnsEmailLinkedResult.returnObject;
        safeAuthLoginInfo.accessToken = loginResult2.accessToken;
        safeAuthLoginInfo.accessTokenTimeout = loginResult2.accessTokenTimeout;
        safeAuthLoginInfo.accountId = loginResult2.accountId;
        safeAuthLoginInfo.aliId = loginResult2.aliId;
        safeAuthLoginInfo.memberId = loginResult2.memberId;
        safeAuthLoginInfo.refreshToken = loginResult2.refreshToken;
        safeAuthLoginInfo.refreshTokenTimeout = loginResult2.refreshTokenTimeout;
        safeAuthLoginInfo.resourceOwnerId = loginResult2.resourceOwnerId;
        safeAuthLoginInfo.accountInfo = loginResult2.accountInfo;
        safeAuthLoginInfo.isRegister = false;
        ql.a.e().q(safeAuthLoginInfo);
        UserInfo userInfo = safeAuthLoginInfo.accountInfo;
        if (userInfo == null) {
            n0.i().k(null, new g(this, aVar));
            return;
        }
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        g(userInfo, 0);
        try {
            aVar.b(ql.a.e().g(), null);
        } catch (Exception e3) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e3, new Object[0]);
            dm.j.a("AeLoginApi_GetLoginInfo_Error", e3);
        }
    }

    public final void c(int i, String str, zl.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "617565181")) {
            iSurgeon.surgeon$dispatch("617565181", new Object[]{this, Integer.valueOf(i), str, null, dVar});
        }
        switch (i) {
            case 113:
            case 700002:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_REQUEST_CODE_RECOVER_FROM_AUTH_ERROR, str, null, null, dVar);
                break;
            case SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_IS_NULL /* 20002 */:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL, str, null, null, dVar);
                break;
            case SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_RESPONSE_IS_NULL /* 20003 */:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY, str, null, null, dVar);
                break;
            case SnsAuthErrorInfo.TWITTER_AUTH_FAILED_GET_USER_INFO_FAILED /* 40002 */:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_ON_ACTIVITY_RESULT_PICK_ACCOUNT_FAILED, str, null, null, dVar);
                break;
            case 40010:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_ACTIVITY_IS_NULL, str, VerificationCodeInfo.from(str), null, dVar);
                break;
            case 40013:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_NOT_RECOVERY, str, null, null, dVar);
                break;
            case 40014:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_GOOGLE_PLAY_SERVICES_AVAILABILITY_EXCEPTION, str, null, null, dVar);
                break;
            case 40019:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_OTHER_ERROR, str, null, null, dVar);
                break;
            case 40099:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_NETWORK_IS_NOT_OK, str, VerificationCodeInfo.from(str), null, dVar);
                break;
            case 50000:
            case 60006:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED, str, null, null, dVar);
                break;
            case 60000:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED, str, null, null, dVar);
                break;
            case SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_HTTP_REQUEST_FAILED /* 60002 */:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_TOKEN_GOOGLE_AUTH_EXCEPTION, str, null, null, dVar);
                break;
            case 700001:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_OTHER_EXCEPTION, str, null, null, dVar);
                break;
            case 700003:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_REQUEST_CODE_RECOVER_FROM_PLAY_SERVICES_ERROR, str, null, null, dVar);
                break;
            case 700004:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_GOOGLE_AUTH_EXCEPTION, str, null, null, dVar);
                break;
            case 700005:
                f(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_IO_EXCEPTION, str, null, null, dVar);
                break;
            case 700099:
                f(10109, str, null, null, dVar);
                break;
            default:
                f(10110, str, null, null, dVar);
                break;
        }
    }

    public final void d(String str, String str2, String str3, String str4, String str5, r0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2045941948")) {
            iSurgeon.surgeon$dispatch("2045941948", new Object[]{this, str, str2, str3, str4, str5, null, aVar});
        } else {
            e(str, str2, str3, str4, str5, aVar, null);
        }
    }

    public final void e(String str, String str2, String str3, String str4, String str5, zl.d dVar, String str6) {
        Throwable th;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466010502")) {
            iSurgeon.surgeon$dispatch("1466010502", new Object[]{this, str, str2, str3, str4, str5, null, dVar, str6});
            return;
        }
        String message = InitSecurityBridge.BLANK_STRING;
        String strTrim = str4 == null ? InitSecurityBridge.BLANK_STRING : str4.trim();
        String strTrim2 = str3 == null ? InitSecurityBridge.BLANK_STRING : str3.trim();
        bm.m0 m0Var = new bm.m0();
        m0Var.b(str);
        m0Var.g(str2);
        m0Var.f();
        m0Var.e(str5);
        if (com.alibaba.sky.util.e.a(str6)) {
            m0Var.h(str6);
        }
        Context contextA = ql.d.a();
        if (contextA != null) {
            m0Var.setUmidToken(com.alibaba.aliexpress.gundam.ocean.h.f(contextA));
        }
        if (com.alibaba.sky.util.e.a(strTrim)) {
            m0Var.c(strTrim);
        }
        if (com.alibaba.sky.util.e.a(strTrim2)) {
            m0Var.d(strTrim2);
        }
        SafeAuthLoginInfo safeAuthLoginInfo = null;
        try {
            th = null;
            safeAuthLoginInfo = (SafeAuthLoginInfo) m0Var.request();
        } catch (Exception e) {
            th = e;
            dm.j.a("AeLoginApi_Login_Request_Error", th);
        }
        if (safeAuthLoginInfo == null || !com.alibaba.sky.util.e.a(safeAuthLoginInfo.accessToken)) {
            if (!(th instanceof GdmOceanServerHeaderException)) {
                if (th != null) {
                    message = th.getMessage();
                }
                f(10104, message, null, null, dVar);
                return;
            }
            GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) th;
            if (!"500".equals(gdmOceanServerHeaderException.code)) {
                f(10103, InitSecurityBridge.BLANK_STRING, null, null, dVar);
                return;
            }
            try {
                c(Integer.parseInt(gdmOceanServerHeaderException.serverErrorCode), gdmOceanServerHeaderException.getMessage(), dVar);
                return;
            } catch (NumberFormatException e2) {
                f(10102, InitSecurityBridge.BLANK_STRING, null, null, dVar);
                dm.j.a("AeLoginApi_ParseInt_Error", e2);
                return;
            }
        }
        safeAuthLoginInfo.isRegister = false;
        ql.a.e().q(safeAuthLoginInfo);
        UserInfo userInfo = safeAuthLoginInfo.accountInfo;
        if (userInfo == null) {
            n0.i().k(null, new f(this, strTrim2, dVar));
            return;
        }
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        if (com.alibaba.sky.util.e.a(strTrim2)) {
            g(userInfo, 4);
        } else {
            g(userInfo, 0);
        }
        try {
            dVar.b(ql.a.e().g(), null);
        } catch (Exception e3) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e3, new Object[0]);
            dm.j.a("AeLoginApi_Login_GetLoginInfo_Error", e3);
        }
    }

    public final void f(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable, zl.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577694889")) {
            iSurgeon.surgeon$dispatch("-577694889", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable, dVar});
        } else {
            dVar.a(i, str, verificationCodeInfo, serializable);
        }
    }

    public final void g(UserInfo userInfo, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172013353")) {
            iSurgeon.surgeon$dispatch("-1172013353", new Object[]{this, userInfo, Integer.valueOf(i)});
            return;
        }
        ReloginConfig reloginConfig = new ReloginConfig();
        reloginConfig.loginType = i;
        reloginConfig.accountName = userInfo.email;
        reloginConfig.firstName = userInfo.firstName;
        reloginConfig.lastName = userInfo.lastName;
        reloginConfig.portraitUrl = userInfo.portraitUrl;
        reloginConfig.mobileNum = userInfo.loginMobile;
        reloginConfig.userId = userInfo.memberSeq;
        ql.a.e().v(reloginConfig);
    }
}
