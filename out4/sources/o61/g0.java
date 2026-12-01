package o61;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountBean;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountResult;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateNativeRequestBean;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateNativeRequestForLoginBean;
import com.alibaba.sky.auth.user.pojo.PasskeyDeleteResult;
import com.alibaba.sky.auth.user.pojo.PasskeyGetPublicKeyResult;
import com.alibaba.sky.auth.user.pojo.PasskeyLoginResult;
import com.alibaba.sky.auth.user.pojo.PasskeyQueryResult;
import com.alibaba.sky.auth.user.pojo.PasskeyRegisterRequestBean;
import com.alibaba.sky.auth.user.pojo.PasskeyRegisterResult;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndCreateAndLoginRequestBean;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndLoginRequestBean;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndLoginResult;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.RpBean;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.traffic.q0;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.common.Constants;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g0 a = new g0();

    public static void A(PasskeyChallengeResult passkeyChallengeResult, m61.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491553922")) {
            iSurgeon.surgeon$dispatch("-491553922", new Object[]{passkeyChallengeResult, fVar});
            return;
        }
        if (passkeyChallengeResult == null) {
            fVar.onFailed("9999", "result == null");
            return;
        }
        if (!passkeyChallengeResult.isSuccess()) {
            fVar.onFailed(String.valueOf(passkeyChallengeResult.getCode()), passkeyChallengeResult.getCodeInfo().toString());
            return;
        }
        if (passkeyChallengeResult.getReturnObject() == null) {
            fVar.onFailed("9999", "returnObject == null");
            return;
        }
        String challenge = passkeyChallengeResult.getReturnObject().getChallenge();
        if (challenge == null || kotlin.text.w.E(challenge)) {
            fVar.onFailed("9999", "challenge == null");
            return;
        }
        String rpId = passkeyChallengeResult.getReturnObject().getRpId();
        if (rpId == null || kotlin.text.w.E(rpId)) {
            fVar.onFailed("9999", "rp.id == null");
            return;
        }
        String rpName = passkeyChallengeResult.getReturnObject().getRpName();
        if (rpName == null || kotlin.text.w.E(rpName)) {
            fVar.onFailed("9999", "rp.name == null");
            return;
        }
        if (passkeyChallengeResult.getReturnObject().getPubKeyAlgorithm() == -7 || passkeyChallengeResult.getReturnObject().getPubKeyAlgorithm() == -257) {
            fVar.a(passkeyChallengeResult);
            return;
        }
        fVar.onFailed("9999", "pubKeyAlgorithm invalid: " + passkeyChallengeResult.getReturnObject().getPubKeyAlgorithm());
    }

    public static void B(z61.a.C0149a.C0150a c0150a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036266644")) {
            iSurgeon.surgeon$dispatch("1036266644", new Object[]{c0150a});
        } else {
            c0150a.a("9999", "result == null");
        }
    }

    public static kotlin.l C(final m61.g gVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020517733")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-1020517733", new Object[]{gVar, eVar});
        }
        try {
            final PasskeyQueryResult passkeyQueryResult = (PasskeyQueryResult) new bm.u().request();
            if (passkeyQueryResult == null) {
                new Handler(Looper.getMainLooper()).post(new com.alibaba.global.payment.ui.viewmodel.h(gVar, 3));
                return kotlin.l.a;
            }
            if (passkeyQueryResult.isSuccess() && passkeyQueryResult.getCode() == 0) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: o61.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.l(gVar, passkeyQueryResult);
                    }
                });
            } else {
                new Handler(Looper.getMainLooper()).post(new com.google.firebase.concurrent.a(gVar, passkeyQueryResult, 1));
            }
            return kotlin.l.a;
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new androidx.core.app.a(gVar, 6));
            dm.j.a("queryPasskeyList", e);
        }
    }

    public static kotlin.l D(final PasskeyVerifyAndLoginRequestBean passkeyVerifyAndLoginRequestBean, final AEWVPasskey.b bVar, d61.f.e eVar) {
        Object obj;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550382013")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("550382013", new Object[]{passkeyVerifyAndLoginRequestBean, bVar, eVar});
        }
        try {
            bm.x xVar = new bm.x();
            xVar.b(passkeyVerifyAndLoginRequestBean);
            final SafeAuthLoginInfo safeAuthLoginInfo = (PasskeyVerifyAndLoginResult) xVar.request();
            if (safeAuthLoginInfo == null) {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.sky.user.ui.fragments.cpf.a(bVar, passkeyVerifyAndLoginRequestBean, i));
                return kotlin.l.a;
            }
            if (!ConnectionServiceManager.TYPE_NONE.equals(((PasskeyVerifyAndLoginResult) safeAuthLoginInfo).msgCode)) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: o61.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.m(bVar, passkeyVerifyAndLoginRequestBean, safeAuthLoginInfo);
                    }
                });
                return kotlin.l.a;
            }
            if (safeAuthLoginInfo.accountInfo != null) {
                bVar.b(safeAuthLoginInfo);
                g0 g0Var = a;
                g0Var.Z(safeAuthLoginInfo);
                try {
                    obj = Result.constructor-impl(pl.a.h().i());
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                LoginInfo loginInfo = (LoginInfo) obj;
                if (loginInfo != null) {
                    SkyShellActivity.saveUserLoginHistoryRecords(com.aidc.immortal.a.a, loginInfo);
                }
                g0Var.c0();
            } else {
                bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), "9993", "");
            }
        } catch (Exception e) {
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), "9996", "");
            dm.j.a("verifyPasskeyAndLogin", e);
        }
        return kotlin.l.a;
    }

    public static void E(PasskeyChallengeResult.ReturnObjectBean returnObjectBean, f0 f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22116111")) {
            iSurgeon.surgeon$dispatch("-22116111", new Object[]{returnObjectBean, f0Var});
            return;
        }
        if (returnObjectBean == null) {
            f0Var.c();
            return;
        }
        String challenge = returnObjectBean.getChallenge();
        if (challenge == null || kotlin.text.w.E(challenge)) {
            f0Var.c();
        } else {
            f0Var.d(returnObjectBean);
        }
    }

    public static void F(m61.h hVar, PasskeyRegisterResult passkeyRegisterResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762934842")) {
            iSurgeon.surgeon$dispatch("762934842", new Object[]{hVar, passkeyRegisterResult});
        } else {
            hVar.a(passkeyRegisterResult);
        }
    }

    public static void G(f0 f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140338876")) {
            iSurgeon.surgeon$dispatch("140338876", new Object[]{f0Var});
        } else {
            f0Var.c();
        }
    }

    public static void H(m61.c cVar, PasskeyCreateAccountResult passkeyCreateAccountResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421339280")) {
            iSurgeon.surgeon$dispatch("421339280", new Object[]{cVar, passkeyCreateAccountResult});
        } else {
            cVar.a(passkeyCreateAccountResult);
        }
    }

    public static kotlin.l I(PasskeyVerifyAndLoginRequestBean passkeyVerifyAndLoginRequestBean, AEWVPasskey.b bVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713963198")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("1713963198", new Object[]{passkeyVerifyAndLoginRequestBean, bVar, eVar});
        }
        try {
            bm.y yVar = new bm.y();
            yVar.b(passkeyVerifyAndLoginRequestBean);
            String str = (String) yVar.request();
            if (str == null) {
                bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), "9994", "");
                return kotlin.l.a;
            }
            JSONObject object = JSON.parseObject(str);
            String string = object != null ? object.getString("identityResult") : null;
            String string2 = object != null ? object.getString("bizToken") : null;
            if (string != null && string2 != null && string.length() != 0 && string2.length() != 0) {
                if (string.equals("false")) {
                    bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), "9992", "identityResult is false");
                    return kotlin.l.a;
                }
                if (string.equals("true")) {
                    PasskeyVerifyAndLoginResult passkeyVerifyAndLoginResult = new PasskeyVerifyAndLoginResult();
                    ((SafeAuthLoginInfo) passkeyVerifyAndLoginResult).result = str;
                    passkeyVerifyAndLoginResult.bizToken = string2;
                    bVar.b(passkeyVerifyAndLoginResult);
                } else {
                    bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), "9992", "invalid identityResult value");
                }
                return kotlin.l.a;
            }
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), "9994", "identityResult or bizToken is empty or missing");
            return kotlin.l.a;
        } catch (Exception e) {
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), "9996", "");
            dm.j.a("verifyPasskeyAndLogin", e);
        }
    }

    public static void J(z61.a.C0149a.C0150a c0150a, PasskeyDeleteResult passkeyDeleteResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690279435")) {
            iSurgeon.surgeon$dispatch("690279435", new Object[]{c0150a, passkeyDeleteResult});
        } else {
            c0150a.b(passkeyDeleteResult);
        }
    }

    public static kotlin.l K(String str, String str2, Boolean bool, String str3, String str4, boolean z, final AEWVPasskey.b bVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314049717")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-314049717", new Object[]{str, str2, bool, str3, str4, Boolean.valueOf(z), bVar, eVar});
        }
        kotlin.jvm.internal.i.f(str, "$loginJson");
        try {
            Object object = JSON.parseObject(str, PasskeyGetPublicKeyResult.class);
            kotlin.jvm.internal.i.e(object, "parseObject<PasskeyGetPu…ava\n                    )");
            PasskeyGetPublicKeyResult passkeyGetPublicKeyResult = (PasskeyGetPublicKeyResult) object;
            String userHandle = passkeyGetPublicKeyResult.getResponse().getUserHandle();
            g0 g0Var = a;
            kotlin.jvm.internal.i.e(userHandle, "accountIdBase64");
            g0Var.U(userHandle);
            String id = passkeyGetPublicKeyResult.getId();
            String signature = passkeyGetPublicKeyResult.getResponse().getSignature();
            String clientDataJSON = passkeyGetPublicKeyResult.getResponse().getClientDataJSON();
            kotlin.jvm.internal.i.e(clientDataJSON, "passkeyGetPublicKeyResult.response.clientDataJSON");
            String strU = g0Var.U(clientDataJSON);
            String authenticatorData = passkeyGetPublicKeyResult.getResponse().getAuthenticatorData();
            final PasskeyVerifyAndLoginRequestBean passkeyVerifyAndLoginRequestBean = new PasskeyVerifyAndLoginRequestBean();
            passkeyVerifyAndLoginRequestBean.setIvToken(str2);
            passkeyVerifyAndLoginRequestBean.setCredentialId(id);
            passkeyVerifyAndLoginRequestBean.setSignature(signature);
            passkeyVerifyAndLoginRequestBean.setClientDataJSON(strU);
            passkeyVerifyAndLoginRequestBean.setAuthenticatorData(authenticatorData);
            passkeyVerifyAndLoginRequestBean.isCreate = Boolean.TRUE.equals(bool);
            passkeyVerifyAndLoginRequestBean.setIdentityType("PASS_KEY");
            passkeyVerifyAndLoginRequestBean.setIdentityScene(str3);
            passkeyVerifyAndLoginRequestBean.setStartSignal(Constants.KEY_START);
            passkeyVerifyAndLoginRequestBean.setBizSegment("buyer");
            passkeyVerifyAndLoginRequestBean.setUmidToken(str4);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1982919602")) {
                iSurgeon2.surgeon$dispatch("1982919602", new Object[]{g0Var, passkeyVerifyAndLoginRequestBean, Boolean.valueOf(z), bVar});
            } else if (z) {
                d61.e.b().b(new d61.f.a() { // from class: o61.a0
                    public final Object run(d61.f.b bVar2) {
                        return g0.D(passkeyVerifyAndLoginRequestBean, bVar, (d61.f.e) bVar2);
                    }
                });
            } else {
                d61.e.b().b(new com.aliexpress.module.launcher.biz.task.o(passkeyVerifyAndLoginRequestBean, bVar, 1));
            }
            return kotlin.l.a;
        } catch (Exception e) {
            dm.j.a("passkeyLogin", e);
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, "", "9996", e.getMessage());
            return kotlin.l.a;
        }
    }

    public static Object L(String str, HashMap map, m61.f fVar, d61.f.e eVar) {
        boolean zPost;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212946035")) {
            return iSurgeon.surgeon$dispatch("-1212946035", new Object[]{str, map, fVar, eVar});
        }
        kotlin.jvm.internal.i.f(str, "$type");
        try {
            bm.r rVar = new bm.r();
            rVar.c(str);
            if (map != null) {
                rVar.b(map);
            }
            zPost = new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.global.payment.c((PasskeyChallengeResult) rVar.request(), fVar, 2));
        } catch (Exception e) {
            dm.j.a("getPasskeyChallengeResult", e);
            zPost = new Handler(Looper.getMainLooper()).post(new com.alibaba.aliexpress.android.search.core.ahe.holder.g(fVar, e, 6));
        }
        return Boolean.valueOf(zPost);
    }

    public static void M(m61.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-256352104")) {
            iSurgeon.surgeon$dispatch("-256352104", new Object[]{hVar});
        } else {
            hVar.onFailed("9999", "exeption_error");
        }
    }

    public static void N(m61.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559088005")) {
            iSurgeon.surgeon$dispatch("-559088005", new Object[]{hVar});
        } else {
            hVar.onFailed("9999", "result == null");
        }
    }

    public static kotlin.l a(PasskeyCreateAccountBean passkeyCreateAccountBean, m61.c cVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1982522258")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-1982522258", new Object[]{passkeyCreateAccountBean, cVar, eVar});
        }
        kotlin.jvm.internal.i.f(passkeyCreateAccountBean, "$requestParam");
        try {
            bm.p pVar = new bm.p();
            HashMap map = new HashMap();
            map.put("accountId", String.valueOf(passkeyCreateAccountBean.getAccountId()));
            map.put(CommonConstant.KEY_COUNTRY_CODE, passkeyCreateAccountBean.getCountryCode());
            map.put(CommonConstant.KEY_DISPLAY_NAME, passkeyCreateAccountBean.getDisplayName());
            map.put("registerType", passkeyCreateAccountBean.getRegisterType());
            map.put("clientDataJSON", passkeyCreateAccountBean.getClientDataJSON());
            map.put("attestationObject", passkeyCreateAccountBean.getAttestationObject());
            pVar.b(map);
            PasskeyCreateAccountResult passkeyCreateAccountResult = (PasskeyCreateAccountResult) pVar.request();
            if (passkeyCreateAccountResult == null) {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.aeflash.utils.f(cVar, 5));
                return kotlin.l.a;
            }
            if (passkeyCreateAccountResult.isSuccess() && passkeyCreateAccountResult.getCode() == 0) {
                new Handler(Looper.getMainLooper()).post(new com.taobao.tao.log.utils.c(cVar, passkeyCreateAccountResult, 1));
            } else {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.navigation.ahe.m(cVar, passkeyCreateAccountResult, 1));
            }
            return kotlin.l.a;
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.c(cVar, e, 5));
            dm.j.a("registerPasskey", e);
        }
    }

    public static void b(m61.c cVar, PasskeyCreateAccountResult passkeyCreateAccountResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206510127")) {
            iSurgeon.surgeon$dispatch("206510127", new Object[]{cVar, passkeyCreateAccountResult});
        } else {
            cVar.onFailed(String.valueOf(passkeyCreateAccountResult.getCode()), passkeyCreateAccountResult.getCodeInfo());
        }
    }

    public static Object c(String str, t tVar, d61.f.e eVar) {
        Boolean boolValueOf;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13895020")) {
            return iSurgeon.surgeon$dispatch("13895020", new Object[]{str, tVar, eVar});
        }
        kotlin.jvm.internal.i.f(str, "$loginJson");
        try {
            Object object = JSON.parseObject(str, PasskeyGetPublicKeyResult.class);
            kotlin.jvm.internal.i.e(object, "parseObject<PasskeyGetPu…ava\n                    )");
            PasskeyGetPublicKeyResult passkeyGetPublicKeyResult = (PasskeyGetPublicKeyResult) object;
            String userHandle = passkeyGetPublicKeyResult.getResponse().getUserHandle();
            g0 g0Var = a;
            kotlin.jvm.internal.i.e(userHandle, "accountIdBase64");
            String strU = g0Var.U(userHandle);
            String id = passkeyGetPublicKeyResult.getId();
            String signature = passkeyGetPublicKeyResult.getResponse().getSignature();
            String clientDataJSON = passkeyGetPublicKeyResult.getResponse().getClientDataJSON();
            kotlin.jvm.internal.i.e(clientDataJSON, "passkeyGetPublicKeyResult.response.clientDataJSON");
            String strU2 = g0Var.U(clientDataJSON);
            String authenticatorData = passkeyGetPublicKeyResult.getResponse().getAuthenticatorData();
            bm.t tVar2 = new bm.t();
            tVar2.f(strU);
            tVar2.d(id);
            tVar2.e(signature);
            tVar2.c(strU2);
            tVar2.b(authenticatorData);
            PasskeyLoginResult passkeyLoginResult = (PasskeyLoginResult) tVar2.request();
            if (passkeyLoginResult == null) {
                boolValueOf = Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a(tVar, 5)));
            } else if (((PhoneLoginResult) passkeyLoginResult).success && ((PhoneLoginResult) passkeyLoginResult).code == 0) {
                SafeAuthLoginInfo safeAuthLoginInfo = ((PhoneLoginResult) passkeyLoginResult).returnObject;
                if (safeAuthLoginInfo == null || !com.alibaba.sky.util.e.a(safeAuthLoginInfo.accessToken)) {
                    boolValueOf = Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new androidx.lifecycle.d(tVar, 6)));
                } else {
                    g0Var.Z(safeAuthLoginInfo);
                    try {
                        boolValueOf = Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.onboard.b(tVar, ql.a.e().g(), 3)));
                    } catch (Exception e) {
                        dm.j.a("PasskeyLogin_GetLoginInfo_Error", e);
                        boolValueOf = kotlin.l.a;
                    }
                }
            } else {
                boolValueOf = Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new com.google.firebase.concurrent.j(tVar, passkeyLoginResult, i)));
            }
            return boolValueOf;
        } catch (Exception e2) {
            dm.j.a("passkeyLogin", e2);
            return kotlin.l.a;
        }
    }

    public static kotlin.l d(final PasskeyVerifyAndCreateAndLoginRequestBean passkeyVerifyAndCreateAndLoginRequestBean, final AEWVPasskey.b bVar, d61.f.e eVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090334917")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-2090334917", new Object[]{passkeyVerifyAndCreateAndLoginRequestBean, bVar, eVar});
        }
        try {
            bm.w wVar = new bm.w();
            wVar.b(passkeyVerifyAndCreateAndLoginRequestBean);
            final SafeAuthLoginInfo safeAuthLoginInfo = (PasskeyVerifyAndLoginResult) wVar.request();
            if (safeAuthLoginInfo == null) {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.placeorder.service.internal.preload.b(bVar, passkeyVerifyAndCreateAndLoginRequestBean, 3));
                return kotlin.l.a;
            }
            if (!ConnectionServiceManager.TYPE_NONE.equals(((PasskeyVerifyAndLoginResult) safeAuthLoginInfo).msgCode)) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: o61.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.o(bVar, passkeyVerifyAndCreateAndLoginRequestBean, safeAuthLoginInfo);
                    }
                });
                return kotlin.l.a;
            }
            if (safeAuthLoginInfo.accountInfo != null) {
                bVar.b(safeAuthLoginInfo);
                g0 g0Var = a;
                g0Var.Z(safeAuthLoginInfo);
                try {
                    obj = Result.constructor-impl(pl.a.h().i());
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                LoginInfo loginInfo = (LoginInfo) obj;
                if (loginInfo != null) {
                    SkyShellActivity.saveUserLoginHistoryRecords(com.aidc.immortal.a.a, loginInfo);
                }
                g0Var.c0();
            } else {
                bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndCreateAndLoginRequestBean.getCredentialId(), "9993", "");
            }
        } catch (Exception e) {
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndCreateAndLoginRequestBean.getCredentialId(), "9996", "");
            dm.j.a("verifyPasskeyAndLogin", e);
        }
        return kotlin.l.a;
    }

    public static void e(t tVar, LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596868217")) {
            iSurgeon.surgeon$dispatch("596868217", new Object[]{tVar, loginInfo});
        } else {
            tVar.b(loginInfo);
        }
    }

    public static void f(PasskeyVerifyAndLoginRequestBean passkeyVerifyAndLoginRequestBean, AEWVPasskey.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060642355")) {
            iSurgeon.surgeon$dispatch("2060642355", new Object[]{bVar, passkeyVerifyAndLoginRequestBean});
        } else {
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), "9994", "");
        }
    }

    public static void g(m61.c cVar, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561850606")) {
            iSurgeon.surgeon$dispatch("-561850606", new Object[]{cVar, exc});
        } else {
            cVar.onFailed("9999", exc.getMessage());
        }
    }

    public static void h(m61.h hVar, PasskeyRegisterResult passkeyRegisterResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383605671")) {
            iSurgeon.surgeon$dispatch("-383605671", new Object[]{hVar, passkeyRegisterResult});
        } else {
            hVar.onFailed(String.valueOf(passkeyRegisterResult.getCode()), passkeyRegisterResult.getCodeInfo());
        }
    }

    public static Object i(String str, String str2, f0 f0Var, d61.f.e eVar) {
        boolean zPost;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2066968034")) {
            return iSurgeon.surgeon$dispatch("-2066968034", new Object[]{str, str2, f0Var, eVar});
        }
        try {
            bm.s sVar = new bm.s();
            sVar.c(str);
            sVar.b(str2);
            zPost = new Handler(Looper.getMainLooper()).post(new androidx.profileinstaller.h((PasskeyChallengeResult.ReturnObjectBean) sVar.request(), f0Var, 5));
        } catch (Exception e) {
            dm.j.a("getPasskeyChallengeResult", e);
            zPost = new Handler(Looper.getMainLooper()).post(new com.alibaba.aliexpress.android.search.core.ahe.common.a(f0Var, 8));
        }
        return Boolean.valueOf(zPost);
    }

    public static void j(t tVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690360980")) {
            iSurgeon.surgeon$dispatch("-1690360980", new Object[]{tVar});
        } else {
            tVar.a("9999", "result == null");
        }
    }

    public static void k(m61.f fVar, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1556681926")) {
            iSurgeon.surgeon$dispatch("1556681926", new Object[]{fVar, exc});
        } else {
            fVar.onFailed("9999", exc.getMessage());
        }
    }

    public static void l(m61.g gVar, PasskeyQueryResult passkeyQueryResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "955974459")) {
            iSurgeon.surgeon$dispatch("955974459", new Object[]{gVar, passkeyQueryResult});
        } else {
            gVar.a(passkeyQueryResult);
        }
    }

    public static void m(AEWVPasskey.b bVar, PasskeyVerifyAndLoginRequestBean passkeyVerifyAndLoginRequestBean, PasskeyVerifyAndLoginResult passkeyVerifyAndLoginResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2116081875")) {
            iSurgeon.surgeon$dispatch("-2116081875", new Object[]{bVar, passkeyVerifyAndLoginRequestBean, passkeyVerifyAndLoginResult});
        } else {
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndLoginRequestBean.getCredentialId(), passkeyVerifyAndLoginResult.msgCode, passkeyVerifyAndLoginResult.msgInfo);
        }
    }

    public static void n(m61.g gVar, PasskeyQueryResult passkeyQueryResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30608230")) {
            iSurgeon.surgeon$dispatch("-30608230", new Object[]{gVar, passkeyQueryResult});
        } else {
            gVar.onFailed(String.valueOf(passkeyQueryResult.getCode()), passkeyQueryResult.getCodeInfo());
        }
    }

    public static void o(AEWVPasskey.b bVar, PasskeyVerifyAndCreateAndLoginRequestBean passkeyVerifyAndCreateAndLoginRequestBean, PasskeyVerifyAndLoginResult passkeyVerifyAndLoginResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968760691")) {
            iSurgeon.surgeon$dispatch("968760691", new Object[]{bVar, passkeyVerifyAndCreateAndLoginRequestBean, passkeyVerifyAndLoginResult});
        } else {
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndCreateAndLoginRequestBean.getCredentialId(), passkeyVerifyAndLoginResult.msgCode, "");
        }
    }

    public static void p(f0 f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531957133")) {
            iSurgeon.surgeon$dispatch("-531957133", new Object[]{f0Var});
        } else {
            f0Var.c();
        }
    }

    public static Object q(String str, z61.a.C0149a.C0150a c0150a, d61.f.e eVar) {
        boolean zPost;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037015786")) {
            return iSurgeon.surgeon$dispatch("-2037015786", new Object[]{str, c0150a, eVar});
        }
        try {
            bm.q qVar = new bm.q();
            qVar.b(str);
            PasskeyDeleteResult passkeyDeleteResult = (PasskeyDeleteResult) qVar.request();
            if (passkeyDeleteResult == null) {
                zPost = new Handler(Looper.getMainLooper()).post(new com.alibaba.aliexpresshd.home.splash.k(c0150a, 3));
            } else {
                zPost = (passkeyDeleteResult.isSuccess() && passkeyDeleteResult.getCode() == 0) ? new Handler(Looper.getMainLooper()).post(new ng1.h(c0150a, passkeyDeleteResult, i)) : new Handler(Looper.getMainLooper()).post(new com.lazada.msg.ui.view.guide.a(c0150a, passkeyDeleteResult, i));
            }
            return Boolean.valueOf(zPost);
        } catch (Exception e) {
            dm.j.a("deletePasskey", e);
            return kotlin.l.a;
        }
    }

    public static void r(m61.f fVar, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685232613")) {
            iSurgeon.surgeon$dispatch("-1685232613", new Object[]{fVar, exc});
        } else {
            fVar.onFailed("9999", exc.getMessage());
        }
    }

    public static kotlin.l s(PasskeyRegisterRequestBean passkeyRegisterRequestBean, final m61.h hVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919509742")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-919509742", new Object[]{passkeyRegisterRequestBean, hVar, eVar});
        }
        kotlin.jvm.internal.i.f(passkeyRegisterRequestBean, "$requestParam");
        try {
            bm.v vVar = new bm.v();
            vVar.d(passkeyRegisterRequestBean.getCredentialId());
            vVar.c(passkeyRegisterRequestBean.getClientDataJSON());
            vVar.b(passkeyRegisterRequestBean.getAttestationObject());
            final PasskeyRegisterResult passkeyRegisterResult = (PasskeyRegisterResult) vVar.request();
            if (passkeyRegisterResult == null) {
                new Handler(Looper.getMainLooper()).post(new com.lazada.msg.ui.view.guide.b(hVar, 2));
                return kotlin.l.a;
            }
            if (passkeyRegisterResult.isSuccess() && passkeyRegisterResult.getCode() == 0) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: o61.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.F(hVar, passkeyRegisterResult);
                    }
                });
            } else {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.aehome.modules.searchBar.ui.a(hVar, passkeyRegisterResult, 2));
            }
            return kotlin.l.a;
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new q0(hVar, 1));
            dm.j.a("registerPasskey", e);
        }
    }

    public static void t(z61.a.C0149a.C0150a c0150a, PasskeyDeleteResult passkeyDeleteResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1772087722")) {
            iSurgeon.surgeon$dispatch("1772087722", new Object[]{c0150a, passkeyDeleteResult});
        } else {
            c0150a.a(String.valueOf(passkeyDeleteResult.getCode()), passkeyDeleteResult.getCodeInfo());
        }
    }

    public static void u(t tVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74714493")) {
            iSurgeon.surgeon$dispatch("-74714493", new Object[]{tVar});
        } else {
            tVar.a("9999", "result invalid");
        }
    }

    public static void v(m61.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-826831950")) {
            iSurgeon.surgeon$dispatch("-826831950", new Object[]{gVar});
        } else {
            gVar.onFailed("9999", "result == null");
        }
    }

    public static void w(AEWVPasskey.b bVar, PasskeyVerifyAndCreateAndLoginRequestBean passkeyVerifyAndCreateAndLoginRequestBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1260595076")) {
            iSurgeon.surgeon$dispatch("-1260595076", new Object[]{bVar, passkeyVerifyAndCreateAndLoginRequestBean});
        } else {
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_MTOP_FAIL, passkeyVerifyAndCreateAndLoginRequestBean.getCredentialId(), "9994", "");
        }
    }

    public static void x(m61.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1934222513")) {
            iSurgeon.surgeon$dispatch("1934222513", new Object[]{cVar});
        } else {
            cVar.onFailed("9999", "result == null");
        }
    }

    public static void y(t tVar, PasskeyLoginResult passkeyLoginResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033975962")) {
            iSurgeon.surgeon$dispatch("-1033975962", new Object[]{tVar, passkeyLoginResult});
        } else {
            tVar.a(String.valueOf(((PhoneLoginResult) passkeyLoginResult).code), ((PhoneLoginResult) passkeyLoginResult).codeInfo);
        }
    }

    public static void z(m61.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576759471")) {
            iSurgeon.surgeon$dispatch("1576759471", new Object[]{gVar});
        } else {
            gVar.onFailed("9999", "result == null");
        }
    }

    public final void O(@NotNull final PasskeyCreateAccountBean passkeyCreateAccountBean, @Nullable final m61.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729380524")) {
            iSurgeon.surgeon$dispatch("1729380524", new Object[]{this, passkeyCreateAccountBean, cVar});
        } else {
            kotlin.jvm.internal.i.f(passkeyCreateAccountBean, "requestParam");
            d61.e.b().b(new d61.f.a() { // from class: o61.v
                public final Object run(d61.f.b bVar) {
                    return g0.a(passkeyCreateAccountBean, cVar, (d61.f.e) bVar);
                }
            });
        }
    }

    @Nullable
    public final String P(@Nullable PasskeyChallengeResult passkeyChallengeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375166318")) {
            return (String) iSurgeon.surgeon$dispatch("-1375166318", new Object[]{this, passkeyChallengeResult, null});
        }
        PasskeyCreateNativeRequestBean passkeyCreateNativeRequestBean = new PasskeyCreateNativeRequestBean();
        if (passkeyChallengeResult != null && passkeyChallengeResult.getReturnObject() != null && passkeyChallengeResult.getReturnObject().displayName != null) {
            passkeyCreateNativeRequestBean.setChallenge(passkeyChallengeResult.getReturnObject().getChallenge());
            passkeyCreateNativeRequestBean.setRp(new RpBean(passkeyChallengeResult.getReturnObject().getRpName(), passkeyChallengeResult.getReturnObject().getRpId()));
            passkeyCreateNativeRequestBean.setUser(new PasskeyCreateNativeRequestBean.UserBean(W(String.valueOf(passkeyChallengeResult.getReturnObject().getUserId())), passkeyChallengeResult.getReturnObject().displayName, passkeyChallengeResult.getReturnObject().displayName));
            passkeyCreateNativeRequestBean.setPubKeyCredParams(kotlin.collections.r.c(new PasskeyCreateNativeRequestBean.PubKeyCredParamsBean[]{new PasskeyCreateNativeRequestBean.PubKeyCredParamsBean("public-key", passkeyChallengeResult.getReturnObject().getPubKeyAlgorithm())}));
            passkeyCreateNativeRequestBean.setTimeout(1800000);
            passkeyCreateNativeRequestBean.setAttestation(DevicePublicKeyStringDef.DIRECT);
            passkeyCreateNativeRequestBean.setAuthenticatorSelection(new PasskeyCreateNativeRequestBean.AuthenticatorSelectionBean("platform", true, "required", "required"));
            String jSONString = JSON.toJSONString(passkeyCreateNativeRequestBean);
            if (jSONString != null && !kotlin.text.w.E(jSONString)) {
                return jSONString;
            }
        }
        return null;
    }

    @Nullable
    public final String Q(@Nullable PasskeyChallengeResult passkeyChallengeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660388235")) {
            return (String) iSurgeon.surgeon$dispatch("660388235", new Object[]{this, passkeyChallengeResult});
        }
        PasskeyCreateNativeRequestForLoginBean passkeyCreateNativeRequestForLoginBean = new PasskeyCreateNativeRequestForLoginBean();
        if (passkeyChallengeResult != null) {
            passkeyCreateNativeRequestForLoginBean.setChallenge(passkeyChallengeResult.getReturnObject().getChallenge());
            passkeyCreateNativeRequestForLoginBean.setTimeout(1800000);
            passkeyCreateNativeRequestForLoginBean.setUserVerification("required");
            passkeyCreateNativeRequestForLoginBean.setRpId(passkeyChallengeResult.getReturnObject().getRpId());
            String jSONString = JSON.toJSONString(passkeyCreateNativeRequestForLoginBean);
            if (jSONString != null && !kotlin.text.w.E(jSONString)) {
                return jSONString;
            }
        }
        return null;
    }

    @Nullable
    public final String R(@Nullable PasskeyChallengeResult.ReturnObjectBean returnObjectBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972341105")) {
            return (String) iSurgeon.surgeon$dispatch("-1972341105", new Object[]{this, returnObjectBean, null});
        }
        PasskeyCreateNativeRequestBean passkeyCreateNativeRequestBean = new PasskeyCreateNativeRequestBean();
        if (returnObjectBean != null) {
            passkeyCreateNativeRequestBean.setChallenge(returnObjectBean.getChallenge());
            passkeyCreateNativeRequestBean.setRp(new RpBean(returnObjectBean.getRpName(), returnObjectBean.getRpId()));
            passkeyCreateNativeRequestBean.setUser(new PasskeyCreateNativeRequestBean.UserBean(W(String.valueOf(returnObjectBean.getUserId())), returnObjectBean.getName(), returnObjectBean.getName()));
            passkeyCreateNativeRequestBean.setPubKeyCredParams(kotlin.collections.r.c(new PasskeyCreateNativeRequestBean.PubKeyCredParamsBean[]{new PasskeyCreateNativeRequestBean.PubKeyCredParamsBean("public-key", returnObjectBean.getPubKeyAlgorithm())}));
            passkeyCreateNativeRequestBean.setTimeout(1800000);
            passkeyCreateNativeRequestBean.setAttestation(DevicePublicKeyStringDef.DIRECT);
            passkeyCreateNativeRequestBean.setAuthenticatorSelection(new PasskeyCreateNativeRequestBean.AuthenticatorSelectionBean("platform", true, "required", "required"));
            String jSONString = JSON.toJSONString(passkeyCreateNativeRequestBean);
            if (jSONString != null && !kotlin.text.w.E(jSONString)) {
                return jSONString;
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.sky.exception.SkyNeedLoginException */
    @Nullable
    public final String S(@Nullable PasskeyChallengeResult passkeyChallengeResult, @Nullable List<? extends PasskeyQueryResult.SkyPasskeyListItem> list) throws SkyNeedLoginException {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523951486")) {
            return (String) iSurgeon.surgeon$dispatch("-523951486", new Object[]{this, passkeyChallengeResult, list});
        }
        ReloginConfig reloginConfigI = ql.a.e().i();
        LoginInfo loginInfoD = k61.o.c().d();
        PasskeyCreateNativeRequestBean passkeyCreateNativeRequestBean = new PasskeyCreateNativeRequestBean();
        if (passkeyChallengeResult == null) {
            return null;
        }
        passkeyCreateNativeRequestBean.setChallenge(passkeyChallengeResult.getReturnObject().getChallenge());
        passkeyCreateNativeRequestBean.setRp(new RpBean(passkeyChallengeResult.getReturnObject().getRpName(), passkeyChallengeResult.getReturnObject().getRpId()));
        if (reloginConfigI.loginType == 3 && com.aliexpress.service.utils.x.f(reloginConfigI.firstName)) {
            String strW = W(String.valueOf(loginInfoD.memberSeq));
            String str2 = reloginConfigI.firstName;
            passkeyCreateNativeRequestBean.setUser(new PasskeyCreateNativeRequestBean.UserBean(strW, str2, str2));
        } else {
            if (com.aliexpress.service.utils.x.f(reloginConfigI.accountName)) {
                str = reloginConfigI.accountName;
                kotlin.jvm.internal.i.e(str, "reloginConfig.accountName");
            } else {
                str = "AEUser";
            }
            passkeyCreateNativeRequestBean.setUser(new PasskeyCreateNativeRequestBean.UserBean(W(String.valueOf(loginInfoD.memberSeq)), str, str));
        }
        passkeyCreateNativeRequestBean.setPubKeyCredParams(kotlin.collections.r.c(new PasskeyCreateNativeRequestBean.PubKeyCredParamsBean[]{new PasskeyCreateNativeRequestBean.PubKeyCredParamsBean("public-key", passkeyChallengeResult.getReturnObject().getPubKeyAlgorithm())}));
        passkeyCreateNativeRequestBean.setTimeout(1800000);
        passkeyCreateNativeRequestBean.setAttestation(DevicePublicKeyStringDef.DIRECT);
        passkeyCreateNativeRequestBean.setAuthenticatorSelection(new PasskeyCreateNativeRequestBean.AuthenticatorSelectionBean("platform", true, "required", "required"));
        List<? extends PasskeyQueryResult.SkyPasskeyListItem> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (PasskeyQueryResult.SkyPasskeyListItem skyPasskeyListItem : list) {
                String credentialId = skyPasskeyListItem.getCredentialId();
                if (credentialId != null && !kotlin.text.w.E(credentialId)) {
                    PasskeyCreateNativeRequestBean.ExcludeCredentialsBean excludeCredentialsBean = new PasskeyCreateNativeRequestBean.ExcludeCredentialsBean();
                    excludeCredentialsBean.setId(skyPasskeyListItem.getCredentialId());
                    excludeCredentialsBean.setType("public-key");
                    arrayList.add(excludeCredentialsBean);
                }
            }
            passkeyCreateNativeRequestBean.setExcludeCredentials(arrayList);
        }
        String jSONString = JSON.toJSONString(passkeyCreateNativeRequestBean);
        if (jSONString == null || kotlin.text.w.E(jSONString)) {
            return null;
        }
        return jSONString;
    }

    @Nullable
    public final androidx.credentials.h T(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823659016")) {
            return (androidx.credentials.h) iSurgeon.surgeon$dispatch("-823659016", new Object[]{this, str, Boolean.FALSE});
        }
        kotlin.jvm.internal.i.f(str, "requestJson");
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        return new androidx.credentials.h(str);
    }

    public final String U(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667870516")) {
            return (String) iSurgeon.surgeon$dispatch("1667870516", new Object[]{this, str});
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        kotlin.jvm.internal.i.e(bArrDecode, "decodedBytes");
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.i.e(charsetForName, "forName(\"UTF-8\")");
        return new String(bArrDecode, charsetForName);
    }

    public final void V(@Nullable final String str, @Nullable final z61.a.C0149a.C0150a c0150a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456991159")) {
            iSurgeon.surgeon$dispatch("1456991159", new Object[]{this, str, c0150a});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: o61.d0
                public final Object run(d61.f.b bVar) {
                    return g0.q(str, c0150a, (d61.f.e) bVar);
                }
            });
        }
    }

    public final String W(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1140701907")) {
            return (String) iSurgeon.surgeon$dispatch("-1140701907", new Object[]{this, str});
        }
        if (str == null || kotlin.text.w.E(str)) {
            return null;
        }
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.i.e(charsetForName, "forName(\"UTF-8\")");
        byte[] bytes = str.getBytes(charsetForName);
        kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
        return Base64.encodeToString(bytes, 0);
    }

    public final void X(@NotNull final String str, @Nullable final t tVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45201995")) {
            iSurgeon.surgeon$dispatch("45201995", new Object[]{this, str, tVar});
        } else {
            kotlin.jvm.internal.i.f(str, "loginJson");
            d61.e.b().b(new d61.f.a() { // from class: o61.e0
                public final Object run(d61.f.b bVar) {
                    return g0.c(str, tVar, (d61.f.e) bVar);
                }
            });
        }
    }

    public final void Y(@Nullable m61.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1536395329")) {
            iSurgeon.surgeon$dispatch("-1536395329", new Object[]{this, gVar});
        } else {
            d61.e.b().b(new androidx.credentials.playservices.i(gVar));
        }
    }

    public final void Z(SafeAuthLoginInfo safeAuthLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866052490")) {
            iSurgeon.surgeon$dispatch("-1866052490", new Object[]{this, safeAuthLoginInfo});
            return;
        }
        safeAuthLoginInfo.isRegister = false;
        ql.a.e().q(safeAuthLoginInfo);
        UserInfo userInfo = safeAuthLoginInfo.accountInfo;
        userInfo.isRegister = false;
        ql.a.e().y(userInfo);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1746157667")) {
            iSurgeon2.surgeon$dispatch("1746157667", new Object[]{this, userInfo});
            return;
        }
        ReloginConfig reloginConfig = new ReloginConfig();
        reloginConfig.portraitUrl = userInfo.portraitUrl;
        reloginConfig.firstName = userInfo.firstName;
        reloginConfig.lastName = userInfo.lastName;
        reloginConfig.countryNum = userInfo.phoneCountryCode;
        reloginConfig.accountName = userInfo.firstName + userInfo.lastName;
        reloginConfig.loginType = 5;
        reloginConfig.mobileNum = userInfo.loginMobile;
        reloginConfig.email = userInfo.email;
        reloginConfig.userId = userInfo.memberSeq;
        ql.a.e().v(reloginConfig);
    }

    public final void a0(@NotNull PasskeyRegisterRequestBean passkeyRegisterRequestBean, @Nullable m61.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-841766251")) {
            iSurgeon.surgeon$dispatch("-841766251", new Object[]{this, passkeyRegisterRequestBean, hVar});
        } else {
            kotlin.jvm.internal.i.f(passkeyRegisterRequestBean, "requestParam");
            d61.e.b().b(new com.aliexpress.android.aehome.page.j(passkeyRegisterRequestBean, hVar));
        }
    }

    public final void b0(@NotNull final String str, @Nullable final HashMap<String, String> map, @Nullable final m61.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269829863")) {
            iSurgeon.surgeon$dispatch("-269829863", new Object[]{this, str, map, fVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "type");
        try {
            d61.e.b().b(new d61.f.a() { // from class: o61.c0
                public final Object run(d61.f.b bVar) {
                    return g0.L(str, map, fVar, (d61.f.e) bVar);
                }
            });
        } catch (Exception e) {
            dm.j.a("getPasskeyChallengeResult", e);
            new Handler(Looper.getMainLooper()).post(new a40.d(2, e, fVar));
        }
    }

    public final void c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142078743")) {
            iSurgeon.surgeon$dispatch("2142078743", new Object[]{this});
        } else {
            b.b.b("AccountEventNew", 107, EventCenter.b());
        }
    }

    public final void d0(@NotNull PasskeyVerifyAndCreateAndLoginRequestBean passkeyVerifyAndCreateAndLoginRequestBean, @Nullable AEWVPasskey.b bVar, @Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128017811")) {
            iSurgeon.surgeon$dispatch("128017811", new Object[]{this, passkeyVerifyAndCreateAndLoginRequestBean, bVar, bool});
            return;
        }
        HashMap map = new HashMap();
        map.put("isCreate", String.valueOf(bool));
        map.put("credentialID", passkeyVerifyAndCreateAndLoginRequestBean.getCredentialId());
        com.aliexpress.sky.user.util.c0.f("passkeyCheckSystemCallbackSuccessAndMtopCall", map);
        d61.e.b().b(new fm.a(passkeyVerifyAndCreateAndLoginRequestBean, bVar, 1));
    }

    public final void e0(@Nullable AEWVPasskey.b bVar, @Nullable Boolean bool, @Nullable final String str, @Nullable String str2, @Nullable String str3, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212207876")) {
            iSurgeon.surgeon$dispatch("212207876", new Object[]{this, bool, str, str2, str3, Boolean.valueOf(z), bVar});
            return;
        }
        if (!h0.a.c()) {
            bVar.a(AEWVPasskey.ERROR_TYPE_VERIFY_PARAM_OR_SYSTEM_FAIL, "", "404", "Current device don't support passkey");
            return;
        }
        final String str4 = Boolean.TRUE.equals(bool) ? "webauthn.create" : "webauthn.get";
        HashMap map = new HashMap();
        map.put("isCreate", String.valueOf(bool));
        com.aliexpress.sky.user.util.c0.f("passkeyCheckChallengeMtopCall", map);
        final f0 f0Var = new f0(bVar, bool, str, str2, str3, z);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "501501318")) {
            iSurgeon2.surgeon$dispatch("501501318", new Object[]{this, str4, str, f0Var});
            return;
        }
        try {
            d61.e.b().b(new d61.f.a() { // from class: o61.x
                public final Object run(d61.f.b bVar2) {
                    f0 f0Var2 = f0Var;
                    return g0.i(str4, str, f0Var2, (d61.f.e) bVar2);
                }
            });
        } catch (Exception e) {
            dm.j.a("getPasskeyChallengeResult", e);
            new Handler(Looper.getMainLooper()).post(new com.alibaba.aliexpress.android.search.core.pop.feedback.k(f0Var, 5));
        }
    }

    public final void f0(@Nullable final AEWVPasskey.b bVar, @Nullable final Boolean bool, @NotNull final String str, @Nullable final String str2, @Nullable final String str3, @Nullable final String str4, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444540262")) {
            iSurgeon.surgeon$dispatch("-1444540262", new Object[]{this, str, bool, str2, str3, str4, Boolean.valueOf(z), bVar});
        } else {
            kotlin.jvm.internal.i.f(str, "loginJson");
            d61.e.b().b(new d61.f.a() { // from class: o61.z
                public final Object run(d61.f.b bVar2) {
                    AEWVPasskey.b bVar3 = bVar;
                    return g0.K(str, str2, bool, str3, str4, z, bVar3, (d61.f.e) bVar2);
                }
            });
        }
    }
}
