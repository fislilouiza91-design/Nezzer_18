package yl;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeResult;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterResult;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile m a;

    public static m b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234807730")) {
            return (m) iSurgeon.surgeon$dispatch("1234807730", new Object[0]);
        }
        if (a == null) {
            synchronized (o.class) {
                try {
                    if (a == null) {
                        a = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static void c(int i, PhoneRegisterResult phoneRegisterResult, String str, m0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449310775")) {
            iSurgeon.surgeon$dispatch("-1449310775", new Object[]{Integer.valueOf(i), str, phoneRegisterResult, aVar});
        } else {
            aVar.a(i, str, phoneRegisterResult);
        }
    }

    public final void a(FragmentActivity fragmentActivity, PhoneRegisterParamsCheckInputParams phoneRegisterParamsCheckInputParams, i0.a aVar) {
        String apdidToken;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "621550755")) {
            iSurgeon.surgeon$dispatch("621550755", new Object[]{this, fragmentActivity, phoneRegisterParamsCheckInputParams, aVar});
            return;
        }
        bm.c0 c0Var = new bm.c0("phoneRegisterParamsCheck", "mtop.aliexpress.account.register.params.cellphone.check", "1.0", NetType.POST);
        c0Var.putRequest("cellphone", phoneRegisterParamsCheckInputParams.cellphone);
        if (com.aliexpress.service.utils.x.f(phoneRegisterParamsCheckInputParams.safeTicket)) {
            c0Var.putRequest("safeTicket", phoneRegisterParamsCheckInputParams.safeTicket);
        }
        if (com.aliexpress.service.utils.x.f(phoneRegisterParamsCheckInputParams.ncToken)) {
            c0Var.putRequest("ncToken", phoneRegisterParamsCheckInputParams.ncToken);
        }
        if (com.aliexpress.service.utils.x.f(phoneRegisterParamsCheckInputParams.ncSessionId)) {
            c0Var.putRequest("ncSessionId", phoneRegisterParamsCheckInputParams.ncSessionId);
        }
        if (com.aliexpress.service.utils.x.f(phoneRegisterParamsCheckInputParams.ncSig)) {
            c0Var.putRequest("ncSig", phoneRegisterParamsCheckInputParams.ncSig);
        }
        if (com.aliexpress.service.utils.x.f(phoneRegisterParamsCheckInputParams.countryCode)) {
            c0Var.putRequest("countryCode", phoneRegisterParamsCheckInputParams.countryCode);
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null && (apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken()) != null) {
            c0Var.putRequest("alipayToken", apdidToken);
        }
        c0Var.setUmidToken(com.alibaba.aliexpress.gundam.ocean.h.f(fragmentActivity));
        c0Var.b(com.alibaba.aliexpress.gundam.ocean.h.g(fragmentActivity));
        PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult = null;
        try {
            e = null;
            phoneRegisterParamsCheckResult = (PhoneRegisterParamsCheckResult) c0Var.request();
        } catch (Exception e) {
            e = e;
            dm.j.a("AePhoneRegisterAoi_CheckAndSendCode_Request_Error", e);
        }
        if (phoneRegisterParamsCheckResult != null) {
            aVar.a(phoneRegisterParamsCheckResult);
            return;
        }
        if (!(e instanceof GdmOceanServerHeaderException)) {
            aVar.onFailed(2099, InitSecurityBridge.BLANK_STRING);
            return;
        }
        GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e;
        if (!"500".equals(gdmOceanServerHeaderException.code)) {
            aVar.onFailed(2099, InitSecurityBridge.BLANK_STRING);
            return;
        }
        try {
            aVar.onFailed(Integer.parseInt(gdmOceanServerHeaderException.serverErrorCode), gdmOceanServerHeaderException.getMessage());
        } catch (NumberFormatException e2) {
            aVar.onFailed(2099, InitSecurityBridge.BLANK_STRING);
            dm.j.a("AePhoneRegisterAoi_CheckAndSendCode_ParseInt_Error", e2);
        }
    }

    public final void d(FragmentActivity fragmentActivity, PhoneRegisterInputParams phoneRegisterInputParams, HashMap map, m0.a aVar) {
        GdmOceanServerHeaderException gdmOceanServerHeaderException;
        PhoneRegisterResult phoneRegisterResult;
        String apdidToken;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473645442")) {
            iSurgeon.surgeon$dispatch("1473645442", new Object[]{this, fragmentActivity, phoneRegisterInputParams, map, aVar});
            return;
        }
        bm.b0 b0Var = new bm.b0("phoneRegister", "mtop.aliexpress.account.register.phone.registerAndLogin", "1.0", NetType.POST);
        b0Var.putRequest("cellphone", phoneRegisterInputParams.cellphone);
        if (com.aliexpress.service.utils.x.f(phoneRegisterInputParams.password)) {
            b0Var.putRequest("password", phoneRegisterInputParams.password);
        }
        b0Var.putRequest("verificationTicket", phoneRegisterInputParams.verificationTicket);
        b0Var.putRequest("safeTicket", phoneRegisterInputParams.safeTicket);
        b0Var.putRequest("phoneCountryNum", phoneRegisterInputParams.registerCountryCode);
        b0Var.putRequest("countryCode", phoneRegisterInputParams.registerCountryCode);
        b0Var.putRequest("deviceId", ne.a.c(com.aidc.immortal.a.a));
        b0Var.putRequest("complianceRuleType", phoneRegisterInputParams.complianceRuleType);
        b0Var.putRequest("complianceRuleId", phoneRegisterInputParams.complianceRuleId);
        b0Var.putRequest("complianceSafeTicket", phoneRegisterInputParams.complianceSafeTicket);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null && (apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken()) != null) {
            b0Var.putRequest("alipayToken", apdidToken);
        }
        em.a aVarA = ql.e.b().a();
        if (aVarA != null) {
            b0Var.putRequest("openEuWallet", String.valueOf(aVarA.a()));
        }
        b0Var.setUmidToken(com.alibaba.aliexpress.gundam.ocean.h.f(fragmentActivity));
        b0Var.c(com.alibaba.aliexpress.gundam.ocean.h.g(fragmentActivity));
        b0Var.b(map);
        try {
            phoneRegisterResult = (PhoneRegisterResult) b0Var.request();
            gdmOceanServerHeaderException = null;
        } catch (Exception e) {
            dm.j.a("AePhoneRegisterAoi_PhoneRegister_Request_Error", e);
            gdmOceanServerHeaderException = e;
            phoneRegisterResult = null;
        }
        if (phoneRegisterResult == null) {
            if (!(gdmOceanServerHeaderException instanceof GdmOceanServerHeaderException)) {
                c(2099, null, InitSecurityBridge.BLANK_STRING, aVar);
                return;
            }
            GdmOceanServerHeaderException gdmOceanServerHeaderException2 = gdmOceanServerHeaderException;
            if (!"500".equals(gdmOceanServerHeaderException2.code)) {
                c(2099, null, InitSecurityBridge.BLANK_STRING, aVar);
                return;
            }
            try {
                c(Integer.parseInt(gdmOceanServerHeaderException2.serverErrorCode), null, gdmOceanServerHeaderException2.getMessage(), aVar);
                return;
            } catch (NumberFormatException e2) {
                c(2099, null, InitSecurityBridge.BLANK_STRING, aVar);
                dm.j.a("AePhoneRegisterAoi_OnGetUserInfoSuccess_ParseInt_Error", e2);
                return;
            }
        }
        SafeAuthLoginInfo safeAuthLoginInfo = phoneRegisterResult.returnObject;
        if (safeAuthLoginInfo == null || !com.alibaba.sky.util.e.a(safeAuthLoginInfo.accessToken)) {
            c(2099, phoneRegisterResult, InitSecurityBridge.BLANK_STRING, aVar);
            return;
        }
        safeAuthLoginInfo.isRegister = true;
        ql.a.e().q(safeAuthLoginInfo);
        UserInfo userInfo = safeAuthLoginInfo.accountInfo;
        if (userInfo == null) {
            n0.i().k(null, new l(this, phoneRegisterInputParams, aVar, phoneRegisterResult));
            return;
        }
        userInfo.isRegister = true;
        ql.a.e().y(userInfo);
        e(userInfo, phoneRegisterInputParams);
        ql.a.e().s(fragmentActivity, phoneRegisterInputParams.cellphone);
        try {
            aVar.b(ql.a.e().g());
        } catch (Exception e3) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e3, new Object[0]);
            dm.j.a("AePhoneRegisterAoi_PhoneRegister_GetLoginInfo_Error", e3);
        }
    }

    public final void e(UserInfo userInfo, PhoneRegisterInputParams phoneRegisterInputParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204637768")) {
            iSurgeon.surgeon$dispatch("-204637768", new Object[]{this, userInfo, phoneRegisterInputParams});
            return;
        }
        ReloginConfig reloginConfig = new ReloginConfig();
        reloginConfig.portraitUrl = userInfo.portraitUrl;
        String str = phoneRegisterInputParams.cellphone;
        reloginConfig.accountName = str;
        reloginConfig.countryNum = userInfo.phoneCountryCode;
        reloginConfig.firstName = userInfo.firstName;
        reloginConfig.lastName = userInfo.lastName;
        reloginConfig.loginType = 2;
        reloginConfig.mobileNum = str;
        reloginConfig.userId = userInfo.memberSeq;
        ql.a.e().v(reloginConfig);
    }

    public final void f(FragmentActivity fragmentActivity, PhoneCheckVerificationCodeInputParams phoneCheckVerificationCodeInputParams, k0.a aVar) {
        String apdidToken;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1777182907")) {
            iSurgeon.surgeon$dispatch("-1777182907", new Object[]{this, fragmentActivity, phoneCheckVerificationCodeInputParams, aVar});
            return;
        }
        bm.z zVar = new bm.z("phoneCheckVerificationCode", "mtop.aliexpress.account.register.phone.verificationCode.check", "1.0", NetType.POST);
        zVar.putRequest("cellphone", phoneCheckVerificationCodeInputParams.cellphone);
        zVar.putRequest("verificationCode", phoneCheckVerificationCodeInputParams.verificationCode);
        if (com.aliexpress.service.utils.x.f(phoneCheckVerificationCodeInputParams.safeTicket)) {
            zVar.putRequest("safeTicket", phoneCheckVerificationCodeInputParams.safeTicket);
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null && (apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken()) != null) {
            zVar.putRequest("alipayToken", apdidToken);
        }
        zVar.setUmidToken(com.alibaba.aliexpress.gundam.ocean.h.f(fragmentActivity));
        zVar.b(com.alibaba.aliexpress.gundam.ocean.h.g(fragmentActivity));
        PhoneCheckVerificationCodeResult phoneCheckVerificationCodeResult = null;
        try {
            e = null;
            phoneCheckVerificationCodeResult = (PhoneCheckVerificationCodeResult) zVar.request();
        } catch (Exception e) {
            e = e;
            dm.j.a("AePhoneRegisterAoi_VerifyCode_Request_Error", e);
        }
        if (phoneCheckVerificationCodeResult != null) {
            aVar.b(phoneCheckVerificationCodeResult);
            return;
        }
        if (!(e instanceof GdmOceanServerHeaderException)) {
            aVar.a(2099, InitSecurityBridge.BLANK_STRING);
            return;
        }
        GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e;
        if (!"500".equals(gdmOceanServerHeaderException.code)) {
            aVar.a(2099, InitSecurityBridge.BLANK_STRING);
            return;
        }
        try {
            aVar.a(Integer.parseInt(gdmOceanServerHeaderException.serverErrorCode), gdmOceanServerHeaderException.getMessage());
        } catch (NumberFormatException e2) {
            aVar.a(2099, InitSecurityBridge.BLANK_STRING);
            dm.j.a("AePhoneRegisterAoi_VerifyCode_ParseInt_Error", e2);
        }
    }
}
