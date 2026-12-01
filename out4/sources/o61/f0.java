package o61;

import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVResult;
import android.util.Base64;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndCreateAndLoginRequestBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.taobao.accs.common.Constants;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Boolean a;
    public final /* synthetic */ AEWVPasskey.b b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;

    public static final class a implements m61.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AEWVPasskey.b a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Boolean c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public a(AEWVPasskey.b bVar, String str, Boolean bool, String str2, String str3) {
            this.a = bVar;
            this.b = str;
            this.c = bool;
            this.d = str2;
            this.e = str3;
        }

        @Override // m61.e
        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1824598122")) {
                iSurgeon.surgeon$dispatch("1824598122", new Object[]{this, str});
                return;
            }
            WVResult wVResult = new WVResult();
            wVResult.addData("result", Boolean.FALSE);
            wVResult.addData("errorCode", Integer.valueOf(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR));
            wVResult.addData("errorMsg", str);
            this.a.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", "10001", str);
        }

        @Override // m61.e
        public final void b(@Nullable androidx.credentials.c cVar) {
            Boolean bool = this.c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1017164938")) {
                iSurgeon.surgeon$dispatch("1017164938", new Object[]{this, cVar});
                return;
            }
            AEWVPasskey.b bVar = this.a;
            if (cVar == null) {
                com.aliexpress.sky.user.util.c0.o(AEWVPasskey.TAG, "CreatePasskey_Failed", ag0.i.d("errorCode", "10001", "errorMsg", "CreatePasskey_Failed_NoLoginStatus"));
                AEApp aEApp = com.aidc.immortal.a.a;
                ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
                bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", "9995", "result == null");
                return;
            }
            String string = cVar.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON");
            if (string == null || kotlin.text.w.E(string)) {
                return;
            }
            try {
                JSONObject object = JSON.parseObject(string);
                String string2 = object.getString(ProtocolConst.KEY_ID);
                byte[] bArrDecode = Base64.decode(object.getJSONObject("response").getString("clientDataJSON"), 0);
                kotlin.jvm.internal.i.e(bArrDecode, "decode(resultJsonObject.…taJSON\"), Base64.DEFAULT)");
                String str = new String(bArrDecode, kotlin.text.d.b);
                String string3 = object.getJSONObject("response").getString("attestationObject");
                if (!kotlin.text.w.E(str) && string3 != null && !kotlin.text.w.E(string3)) {
                    PasskeyVerifyAndCreateAndLoginRequestBean passkeyVerifyAndCreateAndLoginRequestBean = new PasskeyVerifyAndCreateAndLoginRequestBean();
                    passkeyVerifyAndCreateAndLoginRequestBean.setIvToken(this.b);
                    passkeyVerifyAndCreateAndLoginRequestBean.setCredentialId(string2);
                    passkeyVerifyAndCreateAndLoginRequestBean.setClientDataJSON(str);
                    passkeyVerifyAndCreateAndLoginRequestBean.setAttestationObject(string3);
                    passkeyVerifyAndCreateAndLoginRequestBean.setCreate(bool.booleanValue());
                    passkeyVerifyAndCreateAndLoginRequestBean.setIdentityType("PASS_KEY");
                    passkeyVerifyAndCreateAndLoginRequestBean.setIdentityScene(this.d);
                    passkeyVerifyAndCreateAndLoginRequestBean.setStartSignal(Constants.KEY_START);
                    passkeyVerifyAndCreateAndLoginRequestBean.setBizSegment("buyer");
                    passkeyVerifyAndCreateAndLoginRequestBean.setUmidToken(this.e);
                    g0.a.d0(passkeyVerifyAndCreateAndLoginRequestBean, bVar, bool);
                    return;
                }
                AEApp aEApp2 = com.aidc.immortal.a.a;
                ToastUtil.b(aEApp2, 0, aEApp2.getString(2131886171));
                com.aliexpress.sky.user.util.c0.o(AEWVPasskey.TAG, "Identify_CreatePasskey_Failed", null);
                bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", "9997", "systemCallBack == null");
            } catch (Exception e) {
                LinkedHashMap linkedHashMapD = ag0.i.d("page", AEWVPasskey.TAG, "errorCode", "9996");
                linkedHashMapD.put("errorMsg", String.valueOf(e.getMessage()));
                com.aliexpress.sky.user.util.c0.o(AEWVPasskey.TAG, "CreatePasskey_Failed", linkedHashMapD);
                AEApp aEApp3 = com.aidc.immortal.a.a;
                ToastUtil.b(aEApp3, 0, aEApp3.getString(2131886171));
                bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", "9996", String.valueOf(e.getMessage()));
            }
        }
    }

    public f0(AEWVPasskey.b bVar, Boolean bool, String str, String str2, String str3, boolean z) {
        this.a = bool;
        this.b = bVar;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = z;
    }

    public static void a(AEWVPasskey.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715073369")) {
            iSurgeon.surgeon$dispatch("-1715073369", new Object[]{bVar});
        } else {
            bVar.a(AEWVPasskey.ERROR_TYPE_CHALLENGE_REQUEST, "", "404", "");
        }
    }

    public static void b(AEWVPasskey.b bVar, PasskeyChallengeResult.ReturnObjectBean returnObjectBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2033214045")) {
            iSurgeon.surgeon$dispatch("-2033214045", new Object[]{bVar, returnObjectBean});
        } else {
            bVar.a(AEWVPasskey.ERROR_TYPE_CHALLENGE_REQUEST, "", returnObjectBean.msgCode, returnObjectBean.msgInfo);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939923043")) {
            iSurgeon.surgeon$dispatch("1939923043", new Object[]{this, "", ""});
            return;
        }
        try {
            WVResult wVResult = new WVResult();
            wVResult.addData("result", Boolean.FALSE);
            wVResult.addData("errorCode", Integer.valueOf(Integer.parseInt("")));
            this.b.a(AEWVPasskey.ERROR_TYPE_CHALLENGE_REQUEST, "", "405", "");
        } catch (Exception e) {
            dm.j.a("AEWBPasskey.create", e);
        }
    }

    public final void d(@Nullable PasskeyChallengeResult.ReturnObjectBean returnObjectBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1426258792")) {
            iSurgeon.surgeon$dispatch("-1426258792", new Object[]{this, returnObjectBean});
            return;
        }
        AEWVPasskey.b bVar = this.b;
        if (returnObjectBean == null) {
            new Handler(Looper.getMainLooper()).post(new androidx.profileinstaller.i(bVar, 3));
            return;
        }
        if (!ConnectionServiceManager.TYPE_NONE.equals(returnObjectBean.msgCode)) {
            new Handler(Looper.getMainLooper()).post(new b30.b(bVar, returnObjectBean, 3));
            return;
        }
        HashMap map = new HashMap();
        Boolean bool = this.a;
        map.put("isCreate", String.valueOf(bool));
        com.aliexpress.sky.user.util.c0.f("passkeyCheckSystemCall", map);
        Boolean bool2 = Boolean.TRUE;
        if (!bool2.equals(bool)) {
            i iVarS = i.s();
            PasskeyChallengeResult passkeyChallengeResult = new PasskeyChallengeResult();
            passkeyChallengeResult.setReturnObject(returnObjectBean);
            iVarS.p(PopLayer.m().r(), com.aidc.immortal.a.a, passkeyChallengeResult, bool2.equals(bool), this.c, this.d, this.e, this.f, bVar);
            return;
        }
        String strR = g0.a.R(returnObjectBean);
        if (com.aliexpress.service.utils.x.c(strR)) {
            bVar.a(AEWVPasskey.ERROR_TYPE_SYSTEM_CALLBACK, "", "9998", "createPasskeyNativeRequestJson == null");
        } else {
            i.s().k(PopLayer.m().r(), com.aidc.immortal.a.a, strR, new a(bVar, this.c, bool, this.d, this.e), androidx.appcompat.widget.k.b("Type", "Passkey_Identify"));
        }
    }
}
