package com.aliexpress.sky.user.ui.passkey;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountBean;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.u;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.util.c0;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import dm.j;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import m61.d;
import m61.e;
import m61.f;
import o61.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public d a;

    @Nullable
    public InterfaceC0008a b;

    @NotNull
    public final WeakReference<SkyBaseTrackFragment> c;

    @Nullable
    public PasskeyCreateAccountBean d;

    @Nullable
    public PasskeyChallengeResult e;

    /* JADX INFO: renamed from: com.aliexpress.sky.user.ui.passkey.a$a, reason: collision with other inner class name */
    public interface InterfaceC0008a {
        void onPasskeyCreateAccountSuccess(@NotNull LoginInfo loginInfo);
    }

    public static final class b implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // m61.f
        public final void a(@NotNull PasskeyChallengeResult passkeyChallengeResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "650359654")) {
                iSurgeon.surgeon$dispatch("650359654", new Object[]{this, passkeyChallengeResult});
                return;
            }
            i.f(passkeyChallengeResult, "result");
            a aVar = a.this;
            SkyBaseTrackFragment skyBaseTrackFragmentD = aVar.d();
            if (skyBaseTrackFragmentD == null) {
                return;
            }
            o61.i.s().o(skyBaseTrackFragmentD.getActivity(), skyBaseTrackFragmentD.getActivity(), passkeyChallengeResult, aVar.a);
        }

        @Override // m61.f
        public final void onFailed(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1862759860")) {
                iSurgeon.surgeon$dispatch("1862759860", new Object[]{this, str, str2});
            } else {
                ToastUtil.g(com.aidc.immortal.a.a, str2, ToastUtil.ToastType.INFO);
            }
        }
    }

    public static final class c implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.sky.user.ui.passkey.a$c$a, reason: collision with other inner class name */
        public static final class C0009a implements e {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ a a;

            public C0009a(a aVar) {
                this.a = aVar;
            }

            @Override // m61.e
            public final void a(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-828620392")) {
                    iSurgeon.surgeon$dispatch("-828620392", new Object[]{this, str});
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                SkyBaseTrackFragment skyBaseTrackFragmentD = this.a.d();
                linkedHashMap.put("page", skyBaseTrackFragmentD != null ? skyBaseTrackFragmentD.getPage() : null);
                linkedHashMap.put("errorCode", "10004");
                linkedHashMap.put("errorMsg", String.valueOf(str));
                c0.o(skyBaseTrackFragmentD != null ? skyBaseTrackFragmentD.getPage() : null, "passkey_register_fail", linkedHashMap);
                if (skyBaseTrackFragmentD == null || !skyBaseTrackFragmentD.isAdded()) {
                    return;
                }
                skyBaseTrackFragmentD.isAlive();
            }

            @Override // m61.e
            public final void b(@Nullable androidx.credentials.c cVar) {
                PasskeyChallengeResult.ReturnObjectBean returnObject;
                PasskeyChallengeResult.ReturnObjectBean returnObject2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1432483528")) {
                    iSurgeon.surgeon$dispatch("-1432483528", new Object[]{this, cVar});
                    return;
                }
                a aVar = this.a;
                SkyBaseTrackFragment skyBaseTrackFragmentD = aVar.d();
                if (skyBaseTrackFragmentD != null && skyBaseTrackFragmentD.isAdded() && skyBaseTrackFragmentD.isAlive()) {
                    if (cVar == null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("page", skyBaseTrackFragmentD.getPage());
                        linkedHashMap.put("errorCode", "10003");
                        linkedHashMap.put("errorMsg", "CreatePasskey_Failed_NoLoginStatus");
                        c0.o(skyBaseTrackFragmentD.getPage(), "passkey_register_fail", linkedHashMap);
                        AEApp aEApp = com.aidc.immortal.a.a;
                        ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
                        return;
                    }
                    aVar.g(cVar);
                    String string = cVar.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON");
                    if (string == null || w.E(string)) {
                        return;
                    }
                    try {
                        JSONObject object = JSON.parseObject(string);
                        object.getString(ProtocolConst.KEY_ID);
                        byte[] bArrDecode = Base64.decode(object.getJSONObject("response").getString("clientDataJSON"), 0);
                        i.e(bArrDecode, "decode(resultJsonObject.…taJSON\"), Base64.DEFAULT)");
                        String str = new String(bArrDecode, kotlin.text.d.b);
                        String string2 = object.getJSONObject("response").getString("attestationObject");
                        if (!w.E(str) && string2 != null && !w.E(string2)) {
                            PasskeyChallengeResult passkeyChallengeResult = aVar.e;
                            String str2 = null;
                            Long lValueOf = (passkeyChallengeResult == null || (returnObject2 = passkeyChallengeResult.getReturnObject()) == null) ? null : Long.valueOf(returnObject2.getUserId());
                            String selectedCountryCode = skyBaseTrackFragmentD.getSelectedCountryCode();
                            i.e(selectedCountryCode, "frag.selectedCountryCode");
                            PasskeyChallengeResult passkeyChallengeResult2 = aVar.e;
                            if (passkeyChallengeResult2 != null && (returnObject = passkeyChallengeResult2.getReturnObject()) != null) {
                                str2 = returnObject.displayName;
                            }
                            String str3 = str2;
                            if (lValueOf != null && !x.c(selectedCountryCode) && !x.c(str3) && !x.c("PASSKEY")) {
                                aVar.f(new PasskeyCreateAccountBean(lValueOf.longValue(), selectedCountryCode, str3, "PASSKEY", str, string2));
                                a.a(aVar);
                                return;
                            }
                            AEApp aEApp2 = com.aidc.immortal.a.a;
                            ToastUtil.b(aEApp2, 0, aEApp2.getString(2131886171));
                            return;
                        }
                        AEApp aEApp3 = com.aidc.immortal.a.a;
                        ToastUtil.b(aEApp3, 0, aEApp3.getString(2131886171));
                        HashMap map = new HashMap();
                        map.put("errorMsg", "result is null");
                        c0.o(skyBaseTrackFragmentD.getPage(), "passkey_register_fail", map);
                    } catch (Exception e) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("page", skyBaseTrackFragmentD.getPage());
                        linkedHashMap2.put("errorCode", "10002");
                        linkedHashMap2.put("errorMsg", String.valueOf(e.getMessage()));
                        c0.o(skyBaseTrackFragmentD.getPage(), "passkey_register_fail", linkedHashMap2);
                        AEApp aEApp4 = com.aidc.immortal.a.a;
                        ToastUtil.b(aEApp4, 0, aEApp4.getString(2131886171));
                        j.a("passkey_register_fail", e);
                    }
                }
            }
        }

        public c() {
        }

        public static void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "181603941")) {
                iSurgeon.surgeon$dispatch("181603941", new Object[0]);
            } else {
                AEApp aEApp = com.aidc.immortal.a.a;
                ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
            }
        }

        @Override // m61.f
        public final void a(@Nullable PasskeyChallengeResult passkeyChallengeResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "290448226")) {
                iSurgeon.surgeon$dispatch("290448226", new Object[]{this, passkeyChallengeResult});
                return;
            }
            a aVar = a.this;
            SkyBaseTrackFragment skyBaseTrackFragmentD = aVar.d();
            if (skyBaseTrackFragmentD != null && skyBaseTrackFragmentD.isAdded() && skyBaseTrackFragmentD.isAlive()) {
                aVar.e = passkeyChallengeResult;
                LinkedHashMap linkedHashMapC = d1.c("Type", "PasskeyCreateAccount");
                String strP = g0.a.P(aVar.e);
                if (x.c(strP)) {
                    new Handler(Looper.getMainLooper()).post(new u(1));
                } else {
                    o61.i.s().k(skyBaseTrackFragmentD.getActivity(), skyBaseTrackFragmentD.getActivity(), strP, new C0009a(aVar), linkedHashMapC);
                }
            }
        }

        @Override // m61.f
        public final void onFailed(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "599161776")) {
                iSurgeon.surgeon$dispatch("599161776", new Object[]{this, str, str2});
                return;
            }
            SkyBaseTrackFragment skyBaseTrackFragmentD = a.this.d();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("page", skyBaseTrackFragmentD != null ? skyBaseTrackFragmentD.getPage() : null);
            linkedHashMap.put("errorCode", str);
            linkedHashMap.put("errorMsg", str2);
            c0.o(skyBaseTrackFragmentD != null ? skyBaseTrackFragmentD.getPage() : null, "passkey_register_fail", linkedHashMap);
            ToastUtil.b(com.aidc.immortal.a.a, 0, str2);
        }
    }

    public a(@NotNull SkyBaseTrackFragment skyBaseTrackFragment, @Nullable d dVar, @Nullable InterfaceC0008a interfaceC0008a) {
        this.a = dVar;
        this.b = interfaceC0008a;
        this.c = new WeakReference<>(skyBaseTrackFragment);
    }

    public static final void a(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273721925")) {
            iSurgeon.surgeon$dispatch("-273721925", new Object[]{aVar});
            return;
        }
        PasskeyCreateAccountBean passkeyCreateAccountBean = aVar.d;
        if (passkeyCreateAccountBean != null) {
            g0.a.O(passkeyCreateAccountBean, new com.aliexpress.sky.user.ui.passkey.b(aVar));
        }
    }

    public static final void b(a aVar, SafeAuthLoginInfo safeAuthLoginInfo) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351018152")) {
            iSurgeon.surgeon$dispatch("1351018152", new Object[]{aVar, safeAuthLoginInfo});
            return;
        }
        safeAuthLoginInfo.isRegister = true;
        ql.a.e().q(safeAuthLoginInfo);
        UserInfo userInfo = safeAuthLoginInfo.accountInfo;
        userInfo.isRegister = true;
        ql.a.e().y(userInfo);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "725485041")) {
            iSurgeon2.surgeon$dispatch("725485041", new Object[]{aVar, userInfo});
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
        reloginConfig.userId = userInfo.memberSeq;
        ql.a.e().v(reloginConfig);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885449671")) {
            iSurgeon.surgeon$dispatch("-1885449671", new Object[]{this});
            return;
        }
        this.c.clear();
        this.a = null;
        this.b = null;
        this.e = null;
        this.d = null;
        o61.i.s().j();
    }

    public final SkyBaseTrackFragment d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1042450517") ? (SkyBaseTrackFragment) iSurgeon.surgeon$dispatch("1042450517", new Object[]{this}) : this.c.get();
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1833256991")) {
            iSurgeon.surgeon$dispatch("-1833256991", new Object[]{this});
        } else {
            d();
            g0.a.b0("webauthn.get", null, new b());
        }
    }

    public final void f(@Nullable PasskeyCreateAccountBean passkeyCreateAccountBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334098518")) {
            iSurgeon.surgeon$dispatch("334098518", new Object[]{this, passkeyCreateAccountBean});
        } else {
            this.d = passkeyCreateAccountBean;
        }
    }

    public final void g(@Nullable androidx.credentials.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323719288")) {
            iSurgeon.surgeon$dispatch("323719288", new Object[]{this, cVar});
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574329187")) {
            iSurgeon.surgeon$dispatch("-1574329187", new Object[]{this});
            return;
        }
        SkyBaseTrackFragment skyBaseTrackFragmentD = d();
        HashMap<String, String> map = new HashMap<>();
        map.put(CommonConstant.KEY_COUNTRY_CODE, skyBaseTrackFragmentD != null ? skyBaseTrackFragmentD.getSelectedCountryCode() : null);
        g0.a.b0("webauthn.register", map, new c());
    }
}
