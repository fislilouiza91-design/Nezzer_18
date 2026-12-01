package yl;

import android.content.Context;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeRequestResult;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeVerificationResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile k a;

    public static k a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572298608")) {
            return (k) iSurgeon.surgeon$dispatch("-1572298608", new Object[0]);
        }
        if (a == null) {
            synchronized (o.class) {
                try {
                    if (a == null) {
                        a = new k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void b(int i, PhoneLoginResult phoneLoginResult, String str, n0.a.C0245a c0245a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348635977")) {
            iSurgeon.surgeon$dispatch("1348635977", new Object[]{this, Integer.valueOf(i), str, phoneLoginResult, c0245a});
        } else {
            c0245a.b(i, str, phoneLoginResult);
        }
    }

    public final void c(Context context, PhoneLoginInputParams phoneLoginInputParams, n0.a.C0245a c0245a) {
        GdmOceanServerHeaderException gdmOceanServerHeaderException;
        PhoneLoginResult phoneLoginResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780671027")) {
            iSurgeon.surgeon$dispatch("-1780671027", new Object[]{this, context, phoneLoginInputParams, c0245a});
            return;
        }
        bm.a0 a0Var = new bm.a0(phoneLoginInputParams);
        a0Var.setUmidToken(com.alibaba.aliexpress.gundam.ocean.h.f(context));
        a0Var.b(com.alibaba.aliexpress.gundam.ocean.h.g(context));
        try {
            phoneLoginResult = (PhoneLoginResult) a0Var.request();
            gdmOceanServerHeaderException = null;
        } catch (Exception e) {
            dm.j.a("AePhoneLoginApi_phoneLogin_Request_Error", e);
            gdmOceanServerHeaderException = e;
            phoneLoginResult = null;
        }
        if (phoneLoginResult == null) {
            if (!(gdmOceanServerHeaderException instanceof GdmOceanServerHeaderException)) {
                b(2099, null, InitSecurityBridge.BLANK_STRING, c0245a);
                return;
            }
            GdmOceanServerHeaderException gdmOceanServerHeaderException2 = gdmOceanServerHeaderException;
            if (!"500".equals(gdmOceanServerHeaderException2.code)) {
                b(2099, null, InitSecurityBridge.BLANK_STRING, c0245a);
                return;
            }
            try {
                b(Integer.parseInt(gdmOceanServerHeaderException2.serverErrorCode), null, gdmOceanServerHeaderException2.getMessage(), c0245a);
                return;
            } catch (NumberFormatException e2) {
                b(2099, null, InitSecurityBridge.BLANK_STRING, c0245a);
                dm.j.a("AePhoneLoginApi_PhoneLogin_parseInt_Error", e2);
                return;
            }
        }
        int i = phoneLoginResult.code;
        if (i != 0) {
            b(i, phoneLoginResult, phoneLoginResult.codeInfo, c0245a);
            return;
        }
        SafeAuthLoginInfo safeAuthLoginInfo = phoneLoginResult.returnObject;
        if (safeAuthLoginInfo == null || !com.alibaba.sky.util.e.a(safeAuthLoginInfo.accessToken)) {
            return;
        }
        safeAuthLoginInfo.isRegister = false;
        ql.a.e().q(safeAuthLoginInfo);
        UserInfo userInfo = safeAuthLoginInfo.accountInfo;
        if (userInfo == null) {
            n0.i().k(null, new i(this, phoneLoginInputParams, c0245a, phoneLoginResult));
            return;
        }
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        e(userInfo, phoneLoginInputParams);
        ql.a.e().s(context, phoneLoginInputParams.loginAccount);
        try {
            c0245a.a(ql.a.e().g());
        } catch (Exception e3) {
            dm.j.a("AePhoneLoginApi_phoneLogin_GetLoginInfo_Error", e3);
        }
    }

    public final void d(Context context, SMSCodeRequestParam sMSCodeRequestParam, n0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55748424")) {
            iSurgeon.surgeon$dispatch("-55748424", new Object[]{this, context, sMSCodeRequestParam, bVar});
            return;
        }
        bm.k0 k0Var = new bm.k0("SMSLoginCodeRequest", "mtop.aliexpress.account.login.sendVerificationCodeForPhoneLogin", "1.0", NetType.POST);
        if (sMSCodeRequestParam != null) {
            k0Var.putRequest("loginAccount", sMSCodeRequestParam.cellphone);
            k0Var.putRequest("safeTicket", sMSCodeRequestParam.safeTicket);
            k0Var.putRequest("ncSessionId", sMSCodeRequestParam.ncSessionId);
            k0Var.putRequest("ncSig", sMSCodeRequestParam.ncSig);
            k0Var.putRequest("ncToken", sMSCodeRequestParam.ncToken);
        }
        k0Var.setUmidToken(com.alibaba.aliexpress.gundam.ocean.h.f(context));
        k0Var.b(com.alibaba.aliexpress.gundam.ocean.h.g(context));
        SMSLoginCodeRequestResult sMSLoginCodeRequestResult = null;
        try {
            sMSLoginCodeRequestResult = (SMSLoginCodeRequestResult) k0Var.request();
        } catch (GdmOceanServerHeaderException e) {
            if ("500".equals(e.code)) {
                try {
                    bVar.b(Integer.valueOf(e.serverErrorCode).intValue(), e.getMessage(), null);
                } catch (NumberFormatException e2) {
                    com.aliexpress.service.utils.l.b("AePhoneLoginApi", "Error: ", e2, new Object[0]);
                    dm.j.a("AePhoneLoginApi_RequestSMSCode_Error", e);
                    bVar.b(2099, InitSecurityBridge.BLANK_STRING, null);
                }
            } else {
                dm.j.a("AePhoneLoginApi_RequestSMSCode_Error", e);
                bVar.b(2099, InitSecurityBridge.BLANK_STRING, null);
            }
        } catch (Exception e3) {
            bVar.b(2099, InitSecurityBridge.BLANK_STRING, null);
            dm.j.a("AePhoneLoginApi_RequestSMSCode_Error", e3);
        }
        if (sMSLoginCodeRequestResult != null) {
            if (sMSLoginCodeRequestResult.success) {
                bVar.a(sMSLoginCodeRequestResult);
            } else {
                bVar.b(sMSLoginCodeRequestResult.code, sMSLoginCodeRequestResult.codeInfo, sMSLoginCodeRequestResult);
            }
        }
    }

    public final void e(UserInfo userInfo, PhoneLoginInputParams phoneLoginInputParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225574041")) {
            iSurgeon.surgeon$dispatch("1225574041", new Object[]{this, userInfo, phoneLoginInputParams});
            return;
        }
        if (userInfo == null) {
            return;
        }
        ReloginConfig reloginConfig = new ReloginConfig();
        reloginConfig.portraitUrl = userInfo.portraitUrl;
        reloginConfig.firstName = userInfo.firstName;
        reloginConfig.lastName = userInfo.lastName;
        reloginConfig.countryNum = userInfo.phoneCountryCode;
        reloginConfig.accountName = phoneLoginInputParams.loginAccount;
        reloginConfig.loginType = 1;
        reloginConfig.mobileNum = userInfo.loginMobile;
        reloginConfig.userId = userInfo.memberSeq;
        ql.a.e().v(reloginConfig);
    }

    public final void f(UserInfo userInfo, SMSCodeVerificationParam sMSCodeVerificationParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "644599416")) {
            iSurgeon.surgeon$dispatch("644599416", new Object[]{this, userInfo, sMSCodeVerificationParam});
            return;
        }
        ReloginConfig reloginConfig = new ReloginConfig();
        reloginConfig.loginType = 2;
        String str = sMSCodeVerificationParam.cellphone;
        if (str != null && !str.contains("-")) {
            sMSCodeVerificationParam.cellphone = userInfo.phoneCountryCode + "-" + sMSCodeVerificationParam.cellphone;
        }
        reloginConfig.accountName = sMSCodeVerificationParam.cellphone;
        reloginConfig.countryNum = userInfo.phoneCountryCode;
        reloginConfig.firstName = userInfo.firstName;
        reloginConfig.lastName = userInfo.lastName;
        reloginConfig.portraitUrl = userInfo.portraitUrl;
        reloginConfig.mobileNum = userInfo.loginMobile;
        reloginConfig.userId = userInfo.memberSeq;
        ql.a.e().v(reloginConfig);
    }

    public final void g(Context context, SMSCodeVerificationParam sMSCodeVerificationParam, s0 s0Var) {
        SMSLoginCodeVerificationResult sMSLoginCodeVerificationResult;
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1509942048")) {
            iSurgeon.surgeon$dispatch("1509942048", new Object[]{this, context, sMSCodeVerificationParam, s0Var});
            return;
        }
        bm.l0 l0Var = new bm.l0("SMSLoginCodeVerification", "mtop.aliexpress.account.login.phoneLoginWithVerificationCode", "1.0", NetType.POST);
        if (sMSCodeVerificationParam != null) {
            l0Var.putRequest("loginAccount", sMSCodeVerificationParam.cellphone);
            l0Var.putRequest("verificationCode", sMSCodeVerificationParam.verificationCode);
            l0Var.putRequest("safeTicket", sMSCodeVerificationParam.safeTicket);
        }
        l0Var.setUmidToken(com.alibaba.aliexpress.gundam.ocean.h.f(context));
        l0Var.b(com.alibaba.aliexpress.gundam.ocean.h.g(context));
        try {
            sMSLoginCodeVerificationResult = (SMSLoginCodeVerificationResult) l0Var.request();
        } catch (GdmOceanServerHeaderException e) {
            if ("500".equals(e.code)) {
                try {
                    s0Var.b(Integer.valueOf(e.serverErrorCode).intValue(), e.getMessage(), null);
                } catch (NumberFormatException e2) {
                    com.aliexpress.service.utils.l.b("AePhoneLoginApi", "Error: ", e2, new Object[0]);
                    dm.j.a("AePhoneLoginApi_VerifySMSCode_Error", e);
                    s0Var.b(2099, InitSecurityBridge.BLANK_STRING, null);
                }
            } else {
                dm.j.a("AePhoneLoginApi_VerifySMSCode_Error", e);
                s0Var.b(2099, InitSecurityBridge.BLANK_STRING, null);
            }
            sMSLoginCodeVerificationResult = null;
        } catch (Exception e3) {
            s0Var.b(2099, InitSecurityBridge.BLANK_STRING, null);
            dm.j.a("AePhoneLoginApi_VerifySMSCode_Error", e3);
            sMSLoginCodeVerificationResult = null;
        }
        if (sMSLoginCodeVerificationResult == null) {
            com.aliexpress.service.utils.l.c("AePhoneLoginApi", "Unknow Empty Login result: " + sMSCodeVerificationParam.cellphone, new Object[0]);
            return;
        }
        int i = sMSLoginCodeVerificationResult.code;
        if (i != 0) {
            s0Var.b(i, sMSLoginCodeVerificationResult.codeInfo, sMSLoginCodeVerificationResult);
            return;
        }
        SafeAuthLoginInfo safeAuthLoginInfo = sMSLoginCodeVerificationResult.returnObject;
        if (safeAuthLoginInfo == null || !com.alibaba.sky.util.e.a(safeAuthLoginInfo.accessToken)) {
            s0Var.b(sMSLoginCodeVerificationResult.code, sMSLoginCodeVerificationResult.codeInfo, sMSLoginCodeVerificationResult);
            return;
        }
        safeAuthLoginInfo.isRegister = false;
        ql.a.e().q(safeAuthLoginInfo);
        UserInfo userInfo = safeAuthLoginInfo.accountInfo;
        if (userInfo == null) {
            n0.i().k(null, new j(this, sMSCodeVerificationParam, s0Var, sMSLoginCodeVerificationResult));
            com.aliexpress.service.utils.l.c("AePhoneLoginApi", "SMS Login Success But no Account Info: ", new Object[]{sMSLoginCodeVerificationResult});
            s0Var.b(sMSLoginCodeVerificationResult.code, sMSLoginCodeVerificationResult.codeInfo, sMSLoginCodeVerificationResult);
            return;
        }
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        f(userInfo, sMSCodeVerificationParam);
        if (sMSCodeVerificationParam != null) {
            str = sMSCodeVerificationParam.cellphone;
        }
        ql.a.e().s(context, str);
        try {
            s0Var.a(pl.a.h().i());
        } catch (Exception e4) {
            com.aliexpress.service.utils.l.b("AePhoneLoginApi", "Login Required Again", e4, new Object[0]);
            dm.j.a("AePhoneLoginApi_VerifySMSCode_GetLoginInfo_Error", e4);
        }
    }
}
