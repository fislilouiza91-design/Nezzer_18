package yl;

import android.content.Context;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.AccountActiveInfo;
import com.alibaba.sky.auth.user.pojo.EmailVerifyResult;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile o a;

    public static o d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308003248")) {
            return (o) iSurgeon.surgeon$dispatch("-1308003248", new Object[0]);
        }
        if (a == null) {
            synchronized (o.class) {
                try {
                    if (a == null) {
                        a = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static void e(int i, String str, g1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452669359")) {
            iSurgeon.surgeon$dispatch("-452669359", new Object[]{Integer.valueOf(i), str, null, aVar});
        }
        if (i == 2015) {
            h(2015, str, aVar);
            return;
        }
        if (i == 2099) {
            h(2099, str, aVar);
            return;
        }
        switch (i) {
            case 2000:
                h(2000, str, aVar);
                break;
            case 2001:
                h(2001, str, aVar);
                break;
            case SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_PAGE_NOT_MATCH /* 2002 */:
                h(SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_PAGE_NOT_MATCH, str, aVar);
                break;
            default:
                switch (i) {
                    case 2005:
                        h(2005, str, aVar);
                        break;
                    case 2006:
                        h(2006, str, aVar);
                        break;
                    case 2007:
                        h(2007, str, aVar);
                        break;
                    default:
                        h(2099, str, aVar);
                        break;
                }
                break;
        }
    }

    public static void f(int i, String str, HashMap map, zl.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394246577")) {
            iSurgeon.surgeon$dispatch("394246577", new Object[]{Integer.valueOf(i), str, map, iVar});
        }
        if (i < 2000 || i > 2099) {
            switch (i) {
                case 3003:
                    i(3003, str, null, map, iVar);
                    break;
                case 40013:
                    i(3001, str, null, map, iVar);
                    break;
                case 40099:
                    i(SecExceptionCode.SEC_ERROR_ORANGE, str, VerificationCodeInfo.from(str), map, iVar);
                    break;
                case 60000:
                    i(60000, str, null, map, iVar);
                    break;
                case SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_JSON_PARSE_FAILED /* 60003 */:
                    i(2030, str, null, map, iVar);
                    break;
                default:
                    i(3099, str, null, map, iVar);
                    break;
            }
        }
        if (i == 2012) {
            i(2012, str, VerificationCodeInfo.from(str), map, iVar);
            return;
        }
        if (i == 2013) {
            i(2013, str, VerificationCodeInfo.from(str), map, iVar);
            return;
        }
        if (i == 2099) {
            i(2099, str, null, map, iVar);
            return;
        }
        switch (i) {
            case 2000:
                i(2000, str, null, map, iVar);
                break;
            case 2001:
                i(2001, str, null, map, iVar);
                break;
            case SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_PAGE_NOT_MATCH /* 2002 */:
                i(SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_PAGE_NOT_MATCH, str, null, map, iVar);
                break;
            case SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_NO_MEMORY /* 2003 */:
                i(SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_NO_MEMORY, str, null, map, iVar);
                break;
            case 2004:
                i(2004, str, null, map, iVar);
                break;
            case 2005:
                i(2005, str, null, map, iVar);
                break;
            case 2006:
                i(2006, str, null, map, iVar);
                break;
            case 2007:
                i(2007, str, null, map, iVar);
                break;
            case 2008:
                i(2008, str, null, map, iVar);
                break;
            case 2009:
                i(2009, str, null, map, iVar);
                break;
            case 2010:
                i(2010, str, null, map, iVar);
                break;
            default:
                i(2099, str, null, map, iVar);
                break;
        }
    }

    public static void h(int i, String str, g1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448046825")) {
            iSurgeon.surgeon$dispatch("-448046825", new Object[]{Integer.valueOf(i), str, null, aVar});
        } else {
            aVar.a(i, str);
        }
    }

    public static void i(int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable, zl.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557461029")) {
            iSurgeon.surgeon$dispatch("557461029", new Object[]{Integer.valueOf(i), str, verificationCodeInfo, serializable, iVar});
        } else {
            iVar.b(i, str, verificationCodeInfo, serializable);
        }
    }

    public final void a(String str, String str2, String str3, HashMap map, g1.a aVar) {
        AccountActiveInfo accountActiveInfo = null;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891294805")) {
            iSurgeon.surgeon$dispatch("-891294805", new Object[]{this, str, str2, str3, map, null, aVar});
            return;
        }
        bm.e eVar = new bm.e();
        eVar.b(str);
        eVar.c(str2);
        eVar.e(str3);
        eVar.d(map);
        try {
            accountActiveInfo = (AccountActiveInfo) eVar.request();
            e = null;
        } catch (Exception e) {
            e = e;
            dm.j.a("AeRegisterApi_ActivateGuestAccount_Request_Error", e);
        }
        if (accountActiveInfo != null && accountActiveInfo.activated) {
            aVar.b(accountActiveInfo);
            return;
        }
        if (!(e instanceof GdmOceanServerHeaderException)) {
            h(2099, InitSecurityBridge.BLANK_STRING, aVar);
            return;
        }
        GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e;
        if (!"500".equals(gdmOceanServerHeaderException.code)) {
            h(2099, InitSecurityBridge.BLANK_STRING, aVar);
            return;
        }
        try {
            e(Integer.parseInt(gdmOceanServerHeaderException.serverErrorCode), gdmOceanServerHeaderException.getMessage(), aVar);
        } catch (NumberFormatException e2) {
            h(2099, InitSecurityBridge.BLANK_STRING, aVar);
            dm.j.a("AeRegisterApi_ActivateGuestAccount_ParseInt_Error", e2);
        }
    }

    public final void b(String str, String str2, String str3, String str4, String str5, String str6, @Nullable HashMap map, d1.a aVar) {
        SafeAuthLoginInfo safeAuthLoginInfo;
        Exception exc;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171760839")) {
            iSurgeon.surgeon$dispatch("-171760839", new Object[]{this, str, str2, str3, str4, str5, str6, map, null, aVar});
            return;
        }
        bm.h hVar = new bm.h();
        hVar.e(str);
        hVar.g(str2);
        hVar.c(str3);
        hVar.d(str4);
        hVar.h(str5);
        hVar.j(str6);
        hVar.b("android.Phone.App");
        hVar.i();
        hVar.f(map);
        try {
            exc = null;
            safeAuthLoginInfo = (SafeAuthLoginInfo) hVar.request();
        } catch (Exception e) {
            dm.j.a("AeRegisterApi_CheckEmailCodeAndRegister_Error", e);
            safeAuthLoginInfo = null;
            exc = e;
        }
        g(null, aVar, safeAuthLoginInfo, exc, com.alibaba.sky.util.e.a(str2));
    }

    public final void c(String str, String str2, String str3, String str4, a1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59250523")) {
            iSurgeon.surgeon$dispatch("59250523", new Object[]{this, str, str2, str3, str4, aVar});
            return;
        }
        bm.k kVar = new bm.k();
        kVar.b(str, str2, str3, str4);
        try {
            EmailVerifyResult emailVerifyResult = (EmailVerifyResult) kVar.request();
            if (emailVerifyResult == null) {
                aVar.onFailed(0, "emailRegisterVerifyCode_result_is_empty");
            } else if (emailVerifyResult.getSuccess()) {
                aVar.onSuccess(emailVerifyResult);
            } else {
                aVar.onFailed(emailVerifyResult.getCode().intValue(), emailVerifyResult.getCodeInfo());
            }
        } catch (Exception e) {
            e.getMessage();
            dm.j.a("AeRegisterApi_EmailRegisterVerifyCode_Error", e);
        }
    }

    public final void g(HashMap map, zl.i iVar, SafeAuthLoginInfo safeAuthLoginInfo, Exception exc, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944115571")) {
            iSurgeon.surgeon$dispatch("944115571", new Object[]{this, map, iVar, safeAuthLoginInfo, exc, Boolean.valueOf(z)});
            return;
        }
        if (safeAuthLoginInfo == null || !com.alibaba.sky.util.e.a(safeAuthLoginInfo.accessToken)) {
            if (!(exc instanceof GdmOceanServerHeaderException)) {
                i(2099, InitSecurityBridge.BLANK_STRING, null, map, iVar);
                return;
            }
            GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) exc;
            if (!"500".equals(gdmOceanServerHeaderException.code)) {
                i(2099, InitSecurityBridge.BLANK_STRING, null, map, iVar);
                return;
            }
            try {
                f(Integer.parseInt(gdmOceanServerHeaderException.serverErrorCode), gdmOceanServerHeaderException.getMessage(), map, iVar);
                return;
            } catch (NumberFormatException e) {
                if (gdmOceanServerHeaderException.getMessage() != null) {
                    i(2099, gdmOceanServerHeaderException.getMessage(), null, map, iVar);
                } else {
                    i(2099, InitSecurityBridge.BLANK_STRING, null, map, iVar);
                }
                dm.j.a("AeRegisterApi_HandleRegisterResult_ParseInt_Error", e);
                return;
            }
        }
        safeAuthLoginInfo.isRegister = true;
        ql.a.e().q(safeAuthLoginInfo);
        UserInfo userInfo = safeAuthLoginInfo.accountInfo;
        if (userInfo == null) {
            n0.i().k(map, new n(this, z, iVar));
            return;
        }
        userInfo.isRegister = true;
        ql.a.e().y(userInfo);
        k(userInfo, z);
        try {
            iVar.a(ql.a.e().g(), map);
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
            dm.j.a("AeRegisterApi_HandleRegisterResult_Error", e2);
        }
    }

    public final void j(String str, String str2, String str3, String str4, HashMap map, @Nullable HashMap map2, y0.a aVar) {
        SafeAuthLoginInfo safeAuthLoginInfo;
        Exception exc;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172741837")) {
            iSurgeon.surgeon$dispatch("172741837", new Object[]{this, str, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, str2, str3, str4, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, map, map2, aVar});
            return;
        }
        bm.f0 f0Var = new bm.f0();
        f0Var.h(str);
        f0Var.i(InitSecurityBridge.BLANK_STRING);
        f0Var.j(InitSecurityBridge.BLANK_STRING);
        f0Var.l(str2);
        f0Var.m(str2);
        f0Var.f();
        f0Var.e(str3);
        f0Var.g(str4);
        Context contextA = ql.d.a();
        if (contextA != null) {
            f0Var.setUmidToken(com.alibaba.aliexpress.gundam.ocean.h.f(contextA));
        }
        if (com.alibaba.sky.util.e.a(InitSecurityBridge.BLANK_STRING) && com.alibaba.sky.util.e.a(InitSecurityBridge.BLANK_STRING)) {
            f0Var.b(InitSecurityBridge.BLANK_STRING);
            f0Var.d(InitSecurityBridge.BLANK_STRING);
        }
        f0Var.c("android.Phone.App");
        f0Var.n();
        f0Var.k(map2);
        try {
            exc = null;
            safeAuthLoginInfo = (SafeAuthLoginInfo) f0Var.request();
        } catch (Exception e) {
            dm.j.a("AeRegisterApi_Register_Error", e);
            safeAuthLoginInfo = null;
            exc = e;
        }
        g(map, aVar, safeAuthLoginInfo, exc, com.alibaba.sky.util.e.a(str2));
    }

    public final void k(UserInfo userInfo, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009752835")) {
            iSurgeon.surgeon$dispatch("-1009752835", new Object[]{this, userInfo, Boolean.valueOf(z)});
            return;
        }
        ReloginConfig reloginConfig = new ReloginConfig();
        if (z) {
            reloginConfig.loginType = 0;
        } else {
            reloginConfig.loginType = 4;
        }
        reloginConfig.firstName = userInfo.firstName;
        reloginConfig.lastName = userInfo.lastName;
        reloginConfig.accountName = userInfo.email;
        reloginConfig.portraitUrl = userInfo.portraitUrl;
        reloginConfig.mobileNum = userInfo.loginMobile;
        reloginConfig.userId = userInfo.memberSeq;
        ql.a.e().v(reloginConfig);
    }
}
