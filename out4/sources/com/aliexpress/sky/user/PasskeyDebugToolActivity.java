package com.aliexpress.sky.user;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.credentials.d1;
import av0.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountBean;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SkyBindPhoneVerifyCodeResult;
import com.alibaba.sky.auth.user.pojo.SkyPhonePrecheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescriptionTitleCreator;
import com.aliexpress.android.moduleaisku.ui.p1;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.cart.biz.components.beans.TagInfo;
import com.aliexpress.module.home.debug.f0;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.PasskeyDebugToolActivity;
import com.aliexpress.sky.user.manager.r;
import com.aliexpress.sky.user.util.c0;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import m61.j;
import m61.k;
import o61.g0;
import o61.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00108\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010<\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107R\u001a\u0010B\u001a\u00020=8\u0006X\u0086D¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR$\u0010J\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010N\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR$\u0010R\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u00103\u001a\u0004\bP\u00105\"\u0004\bQ\u00107R$\u0010V\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u00103\u001a\u0004\bT\u00105\"\u0004\bU\u00107R$\u0010Z\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010E\u001a\u0004\bX\u0010G\"\u0004\bY\u0010IR$\u0010^\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010E\u001a\u0004\b\\\u0010G\"\u0004\b]\u0010IR$\u0010c\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010?\u001a\u0004\b`\u0010A\"\u0004\ba\u0010bR$\u0010g\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010?\u001a\u0004\be\u0010A\"\u0004\bf\u0010bR$\u0010k\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010?\u001a\u0004\bi\u0010A\"\u0004\bj\u0010b¨\u0006l"}, d2 = {"Lcom/aliexpress/sky/user/PasskeyDebugToolActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "a", "Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "getLoginInfo", "()Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "setLoginInfo", "(Lcom/alibaba/sky/auth/user/pojo/LoginInfo;)V", "loginInfo", "Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "b", "Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "getReloginConfig", "()Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "setReloginConfig", "(Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;)V", "reloginConfig", "Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "c", "Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "getMPasskeyChallengeResult", "()Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "setMPasskeyChallengeResult", "(Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;)V", "mPasskeyChallengeResult", "Landroidx/credentials/c;", "d", "Landroidx/credentials/c;", "getMPasskeyCreateNativeResponse", "()Landroidx/credentials/c;", "setMPasskeyCreateNativeResponse", "(Landroidx/credentials/c;)V", "mPasskeyCreateNativeResponse", "Lcom/alibaba/sky/auth/user/pojo/PasskeyCreateAccountBean;", "e", "Lcom/alibaba/sky/auth/user/pojo/PasskeyCreateAccountBean;", "getMPasskeyCreateAccountBean", "()Lcom/alibaba/sky/auth/user/pojo/PasskeyCreateAccountBean;", "setMPasskeyCreateAccountBean", "(Lcom/alibaba/sky/auth/user/pojo/PasskeyCreateAccountBean;)V", "mPasskeyCreateAccountBean", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "getPasskey_test_is_support_passkey", "()Landroid/widget/TextView;", "setPasskey_test_is_support_passkey", "(Landroid/widget/TextView;)V", "passkey_test_is_support_passkey", "g", "getPasskey_test_type", "setPasskey_test_type", "passkey_test_type", "", "h", "Ljava/lang/String;", "getPage", "()Ljava/lang/String;", "page", "Landroid/widget/Button;", "i", "Landroid/widget/Button;", "getSendCodeButton", "()Landroid/widget/Button;", "setSendCodeButton", "(Landroid/widget/Button;)V", "sendCodeButton", "j", "getSendCodeButtonPhone", "setSendCodeButtonPhone", "sendCodeButtonPhone", "k", "getSendCodeResult", "setSendCodeResult", "sendCodeResult", "l", "getVerifyCodeResult", "setVerifyCodeResult", "verifyCodeResult", "m", "getVerifyCodeButton", "setVerifyCodeButton", "verifyCodeButton", "n", "getVerifyPhoneCodeButton", "setVerifyPhoneCodeButton", "verifyPhoneCodeButton", "o", "getMSecurityTicket", "setMSecurityTicket", "(Ljava/lang/String;)V", "mSecurityTicket", "p", "getMEmail", "setMEmail", "mEmail", "q", "getMPhone", "setMPhone", "mPhone", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PasskeyDebugToolActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public LoginInfo loginInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public ReloginConfig reloginConfig;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public PasskeyChallengeResult mPasskeyChallengeResult;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public androidx.credentials.c mPasskeyCreateNativeResponse;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public PasskeyCreateAccountBean mPasskeyCreateAccountBean;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public TextView passkey_test_is_support_passkey;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public TextView passkey_test_type;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Button sendCodeButton;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Button sendCodeButtonPhone;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TextView sendCodeResult;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public TextView verifyCodeResult;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Button verifyCodeButton;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Button verifyPhoneCodeButton;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String page = "PasskeyDebugToolsActivity";

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String mSecurityTicket = "";

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public String mEmail = "";

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public String mPhone = "";

    public static final class a implements m61.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // m61.f
        public final void a(@Nullable PasskeyChallengeResult passkeyChallengeResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-226696440")) {
                iSurgeon.surgeon$dispatch("-226696440", new Object[]{this, passkeyChallengeResult});
                return;
            }
            PasskeyDebugToolActivity passkeyDebugToolActivity = PasskeyDebugToolActivity.this;
            ((TextView) passkeyDebugToolActivity.findViewById(2131363676)).setText(passkeyChallengeResult != null ? passkeyChallengeResult.toString() : null);
            passkeyDebugToolActivity.setMPasskeyChallengeResult(passkeyChallengeResult);
        }

        @Override // m61.f
        public final void onFailed(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1546078806")) {
                iSurgeon.surgeon$dispatch("1546078806", new Object[]{this, str, str2});
                return;
            }
            ((TextView) PasskeyDebugToolActivity.this.findViewById(2131363676)).setText(str + ": " + str2);
        }
    }

    public static final class b implements m61.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, com.aliexpress.sky.user.PasskeyDebugToolActivity] */
        @Override // m61.e
        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1024888950")) {
                iSurgeon.surgeon$dispatch("-1024888950", new Object[]{this, str});
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ?? r2 = PasskeyDebugToolActivity.this;
            linkedHashMap.put("page", r2.getPage());
            linkedHashMap.put("errorCode", "10004");
            linkedHashMap.put("errorMsg", String.valueOf(str));
            c0.o(r2.getPage(), "CreatePasskey_Failed", linkedHashMap);
            if (r2.isFinishing()) {
                return;
            }
            r2.isDestroyed();
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Activity, androidx.appcompat.app.AppCompatActivity, com.aliexpress.sky.user.PasskeyDebugToolActivity] */
        @Override // m61.e
        public final void b(@Nullable androidx.credentials.c cVar) {
            PasskeyChallengeResult.ReturnObjectBean returnObject;
            PasskeyChallengeResult.ReturnObjectBean returnObject2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1989426262")) {
                iSurgeon.surgeon$dispatch("-1989426262", new Object[]{this, cVar});
                return;
            }
            ?? r4 = PasskeyDebugToolActivity.this;
            if (r4.isFinishing() || r4.isDestroyed()) {
                return;
            }
            if (cVar == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("page", r4.getPage());
                linkedHashMap.put("errorCode", "10003");
                linkedHashMap.put("errorMsg", "CreatePasskey_Failed_NoLoginStatus");
                c0.o(r4.getPage(), "CreatePasskey_Failed", linkedHashMap);
                AEApp aEApp = com.aidc.immortal.a.a;
                ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
                return;
            }
            r4.setMPasskeyCreateNativeResponse(cVar);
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
                String str2 = null;
                if (!w.E(str) && string2 != null && !w.E(string2)) {
                    PasskeyChallengeResult mPasskeyChallengeResult = r4.getMPasskeyChallengeResult();
                    Long lValueOf = (mPasskeyChallengeResult == null || (returnObject2 = mPasskeyChallengeResult.getReturnObject()) == null) ? null : Long.valueOf(returnObject2.getUserId());
                    String strG = tg0.e.q().g();
                    PasskeyChallengeResult mPasskeyChallengeResult2 = r4.getMPasskeyChallengeResult();
                    if (mPasskeyChallengeResult2 != null && (returnObject = mPasskeyChallengeResult2.getReturnObject()) != null) {
                        str2 = returnObject.displayName;
                    }
                    String str3 = str2;
                    if (lValueOf != null && !x.c(strG) && !x.c(str3) && !x.c("PASSKEY")) {
                        r4.setMPasskeyCreateAccountBean(new PasskeyCreateAccountBean(lValueOf.longValue(), strG, str3, "PASSKEY", str, string2));
                        ((TextView) r4.findViewById(2131365770)).setText(String.valueOf(r4.getMPasskeyCreateAccountBean()));
                        PasskeyDebugToolActivity.access$passkeyRegisterAccount(r4);
                        return;
                    }
                    AEApp aEApp2 = com.aidc.immortal.a.a;
                    ToastUtil.b(aEApp2, 0, aEApp2.getString(2131886171));
                    return;
                }
                AEApp aEApp3 = com.aidc.immortal.a.a;
                ToastUtil.b(aEApp3, 0, aEApp3.getString(2131886171));
                c0.o(r4.getPage(), "SettingPasskey_Failed", null);
            } catch (Exception e) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("page", r4.getPage());
                linkedHashMap2.put("errorCode", "10002");
                linkedHashMap2.put("errorMsg", String.valueOf(e.getMessage()));
                c0.o(r4.getPage(), "CreatePasskey_Failed", linkedHashMap2);
                AEApp aEApp4 = com.aidc.immortal.a.a;
                ToastUtil.b(aEApp4, 0, aEApp4.getString(2131886171));
            }
        }
    }

    public static final class c implements m61.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // m61.i
        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2010706890")) {
                iSurgeon.surgeon$dispatch("2010706890", new Object[]{this, str});
                return;
            }
            TextView sendCodeResult = PasskeyDebugToolActivity.this.getSendCodeResult();
            if (sendCodeResult == null) {
                return;
            }
            sendCodeResult.setText(str);
        }

        @Override // m61.i
        public final void onSuccess(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1234796788")) {
                iSurgeon.surgeon$dispatch("1234796788", new Object[]{this, str});
                return;
            }
            PasskeyDebugToolActivity passkeyDebugToolActivity = PasskeyDebugToolActivity.this;
            TextView sendCodeResult = passkeyDebugToolActivity.getSendCodeResult();
            if (sendCodeResult != null) {
                sendCodeResult.setText(str);
            }
            passkeyDebugToolActivity.setMSecurityTicket(str);
        }
    }

    public static final class d implements j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // m61.j
        public final void onFailed(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-441378445")) {
                iSurgeon.surgeon$dispatch("-441378445", new Object[]{this, str, str2});
                return;
            }
            String strA = ah1.e.a(':', str, str2);
            TextView verifyCodeResult = PasskeyDebugToolActivity.this.getVerifyCodeResult();
            if (verifyCodeResult == null) {
                return;
            }
            verifyCodeResult.setText(strA);
        }

        @Override // m61.j
        public final void onSuccess(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1334689611")) {
                iSurgeon.surgeon$dispatch("-1334689611", new Object[]{this, str});
                return;
            }
            TextView verifyCodeResult = PasskeyDebugToolActivity.this.getVerifyCodeResult();
            if (verifyCodeResult == null) {
                return;
            }
            verifyCodeResult.setText(str);
        }
    }

    public static final class e implements m61.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public static final class a implements m61.i {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ PasskeyDebugToolActivity a;

            public a(PasskeyDebugToolActivity passkeyDebugToolActivity) {
                this.a = passkeyDebugToolActivity;
            }

            @Override // m61.i
            public final void a(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2104722597")) {
                    iSurgeon.surgeon$dispatch("-2104722597", new Object[]{this, str});
                    return;
                }
                TextView textView = (TextView) this.a.findViewById(2131366324);
                if (textView == null) {
                    return;
                }
                textView.setText(str);
            }

            @Override // m61.i
            public final void onSuccess(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1789465725")) {
                    iSurgeon.surgeon$dispatch("-1789465725", new Object[]{this, str});
                    return;
                }
                PasskeyDebugToolActivity passkeyDebugToolActivity = this.a;
                passkeyDebugToolActivity.setMSecurityTicket(str);
                TextView textView = (TextView) passkeyDebugToolActivity.findViewById(2131366324);
                if (textView == null) {
                    return;
                }
                textView.setText(str);
            }
        }

        public e(String str) {
            this.b = str;
        }

        @Override // m61.a
        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-233276408")) {
                iSurgeon.surgeon$dispatch("-233276408", new Object[]{this, str});
                return;
            }
            TextView textView = (TextView) PasskeyDebugToolActivity.this.findViewById(2131362748);
            if (textView == null) {
                return;
            }
            textView.setText(str);
        }

        @Override // m61.a
        public final void b(@Nullable SkyPhonePrecheckResult skyPhonePrecheckResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-702175673")) {
                iSurgeon.surgeon$dispatch("-702175673", new Object[]{this, skyPhonePrecheckResult});
                return;
            }
            PasskeyDebugToolActivity passkeyDebugToolActivity = PasskeyDebugToolActivity.this;
            TextView textView = (TextView) passkeyDebugToolActivity.findViewById(2131362748);
            if (textView != null) {
                textView.setText(String.valueOf(skyPhonePrecheckResult));
            }
            r.a.v(this.b, new a(passkeyDebugToolActivity));
        }
    }

    public static final class f implements k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // m61.k
        public final void a(@Nullable SkyBindPhoneVerifyCodeResult skyBindPhoneVerifyCodeResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1856315166")) {
                iSurgeon.surgeon$dispatch("-1856315166", new Object[]{this, skyBindPhoneVerifyCodeResult});
                return;
            }
            TextView textView = (TextView) PasskeyDebugToolActivity.this.findViewById(2131368277);
            if (textView == null) {
                return;
            }
            textView.setText(String.valueOf(skyBindPhoneVerifyCodeResult));
        }

        @Override // m61.k
        public final void onFailed(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1096961585")) {
                iSurgeon.surgeon$dispatch("1096961585", new Object[]{this, str, str2});
                return;
            }
            String strA = ah1.e.a(':', str, str2);
            TextView textView = (TextView) PasskeyDebugToolActivity.this.findViewById(2131368277);
            if (textView == null) {
                return;
            }
            textView.setText(strA);
        }
    }

    public static final void access$passkeyRegisterAccount(PasskeyDebugToolActivity passkeyDebugToolActivity) {
        passkeyDebugToolActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830018325")) {
            iSurgeon.surgeon$dispatch("1830018325", new Object[]{passkeyDebugToolActivity});
            return;
        }
        PasskeyCreateAccountBean passkeyCreateAccountBean = passkeyDebugToolActivity.mPasskeyCreateAccountBean;
        if (passkeyCreateAccountBean != null) {
            g0.a.O(passkeyCreateAccountBean, new k61.d(passkeyDebugToolActivity));
        }
    }

    public static void k(PasskeyDebugToolActivity passkeyDebugToolActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1302288356")) {
            iSurgeon.surgeon$dispatch("-1302288356", new Object[]{passkeyDebugToolActivity, view});
            return;
        }
        EditText editText = (EditText) passkeyDebugToolActivity.findViewById(2131363228);
        String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
        passkeyDebugToolActivity.mEmail = strValueOf;
        r.a.w(strValueOf, passkeyDebugToolActivity.new c());
    }

    public static void l(HashMap map, PasskeyDebugToolActivity passkeyDebugToolActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555959584")) {
            iSurgeon.surgeon$dispatch("555959584", new Object[]{map, passkeyDebugToolActivity, view});
        } else {
            g0.a.b0("webauthn.register", map, passkeyDebugToolActivity.new a());
        }
    }

    public static void m(PasskeyDebugToolActivity passkeyDebugToolActivity, LinkedHashMap linkedHashMap, View view) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "276208068")) {
            iSurgeon.surgeon$dispatch("276208068", new Object[]{passkeyDebugToolActivity, linkedHashMap, view});
            return;
        }
        String strP = g0.a.P(passkeyDebugToolActivity.mPasskeyChallengeResult);
        if (x.c(strP)) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: k61.c
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            PasskeyDebugToolActivity.s();
                            break;
                        default:
                            sf.i.b();
                            break;
                    }
                }
            });
        } else {
            o61.i.s().k(passkeyDebugToolActivity, passkeyDebugToolActivity, strP, passkeyDebugToolActivity.new b(), linkedHashMap);
        }
    }

    public static void n(PasskeyDebugToolActivity passkeyDebugToolActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126115103")) {
            iSurgeon.surgeon$dispatch("126115103", new Object[]{passkeyDebugToolActivity, view});
        } else {
            EditText editText = (EditText) passkeyDebugToolActivity.findViewById(2131365396);
            r.a.y(passkeyDebugToolActivity.mPhone, passkeyDebugToolActivity.mSecurityTicket, String.valueOf(editText != null ? editText.getText() : null), passkeyDebugToolActivity.new f());
        }
    }

    public static void o(PasskeyDebugToolActivity passkeyDebugToolActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037157661")) {
            iSurgeon.surgeon$dispatch("2037157661", new Object[]{passkeyDebugToolActivity, view});
        } else {
            EditText editText = (EditText) passkeyDebugToolActivity.findViewById(2131363226);
            r.a.x(passkeyDebugToolActivity.mSecurityTicket, String.valueOf(editText != null ? editText.getText() : null), passkeyDebugToolActivity.mEmail, passkeyDebugToolActivity.new d());
        }
    }

    public static void p(PasskeyDebugToolActivity passkeyDebugToolActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081636382")) {
            iSurgeon.surgeon$dispatch("1081636382", new Object[]{passkeyDebugToolActivity, view});
            return;
        }
        EditText editText = (EditText) passkeyDebugToolActivity.findViewById(2131365400);
        String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
        passkeyDebugToolActivity.mPhone = strValueOf;
        r.a.u(strValueOf, passkeyDebugToolActivity.new e(strValueOf));
    }

    public static void q(PasskeyDebugToolActivity passkeyDebugToolActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829406176")) {
            iSurgeon.surgeon$dispatch("-829406176", new Object[]{passkeyDebugToolActivity, view});
        } else {
            h0.a.d(false);
            passkeyDebugToolActivity.t();
        }
    }

    public static void r(PasskeyDebugToolActivity passkeyDebugToolActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784927455")) {
            iSurgeon.surgeon$dispatch("-1784927455", new Object[]{passkeyDebugToolActivity, view});
        } else {
            h0.a.d(true);
            passkeyDebugToolActivity.t();
        }
    }

    public static void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459444407")) {
            iSurgeon.surgeon$dispatch("1459444407", new Object[0]);
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
        }
    }

    @Nullable
    public final LoginInfo getLoginInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-96179171") ? (LoginInfo) iSurgeon.surgeon$dispatch("-96179171", new Object[]{this}) : this.loginInfo;
    }

    @Nullable
    public final String getMEmail() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1015139316") ? (String) iSurgeon.surgeon$dispatch("-1015139316", new Object[]{this}) : this.mEmail;
    }

    @Nullable
    public final PasskeyChallengeResult getMPasskeyChallengeResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-479231192") ? (PasskeyChallengeResult) iSurgeon.surgeon$dispatch("-479231192", new Object[]{this}) : this.mPasskeyChallengeResult;
    }

    @Nullable
    public final PasskeyCreateAccountBean getMPasskeyCreateAccountBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "253405606") ? (PasskeyCreateAccountBean) iSurgeon.surgeon$dispatch("253405606", new Object[]{this}) : this.mPasskeyCreateAccountBean;
    }

    @Nullable
    public final androidx.credentials.c getMPasskeyCreateNativeResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1423017966") ? (androidx.credentials.c) iSurgeon.surgeon$dispatch("-1423017966", new Object[]{this}) : this.mPasskeyCreateNativeResponse;
    }

    @Nullable
    public final String getMPhone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-592574242") ? (String) iSurgeon.surgeon$dispatch("-592574242", new Object[]{this}) : this.mPhone;
    }

    @Nullable
    public final String getMSecurityTicket() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-749490382") ? (String) iSurgeon.surgeon$dispatch("-749490382", new Object[]{this}) : this.mSecurityTicket;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "19172332") ? (String) iSurgeon.surgeon$dispatch("19172332", new Object[]{this}) : this.page;
    }

    @Nullable
    public final TextView getPasskey_test_is_support_passkey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1383558902") ? (TextView) iSurgeon.surgeon$dispatch("1383558902", new Object[]{this}) : this.passkey_test_is_support_passkey;
    }

    @Nullable
    public final TextView getPasskey_test_type() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "681318085") ? (TextView) iSurgeon.surgeon$dispatch("681318085", new Object[]{this}) : this.passkey_test_type;
    }

    @Nullable
    public final ReloginConfig getReloginConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1372963517") ? (ReloginConfig) iSurgeon.surgeon$dispatch("1372963517", new Object[]{this}) : this.reloginConfig;
    }

    @Nullable
    public final Button getSendCodeButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1010228080") ? (Button) iSurgeon.surgeon$dispatch("-1010228080", new Object[]{this}) : this.sendCodeButton;
    }

    @Nullable
    public final Button getSendCodeButtonPhone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "229339284") ? (Button) iSurgeon.surgeon$dispatch("229339284", new Object[]{this}) : this.sendCodeButtonPhone;
    }

    @Nullable
    public final TextView getSendCodeResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "641232069") ? (TextView) iSurgeon.surgeon$dispatch("641232069", new Object[]{this}) : this.sendCodeResult;
    }

    @Nullable
    public final Button getVerifyCodeButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1404635775") ? (Button) iSurgeon.surgeon$dispatch("1404635775", new Object[]{this}) : this.verifyCodeButton;
    }

    @Nullable
    public final TextView getVerifyCodeResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2043056884") ? (TextView) iSurgeon.surgeon$dispatch("2043056884", new Object[]{this}) : this.verifyCodeResult;
    }

    @Nullable
    public final Button getVerifyPhoneCodeButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "565703527") ? (Button) iSurgeon.surgeon$dispatch("565703527", new Object[]{this}) : this.verifyPhoneCodeButton;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1646808162")) {
            iSurgeon.surgeon$dispatch("-1646808162", new Object[]{this, savedInstanceState});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(2131558509);
        this.passkey_test_is_support_passkey = (TextView) findViewById(2131365298);
        this.sendCodeButton = (Button) findViewById(2131366322);
        this.sendCodeButtonPhone = (Button) findViewById(2131366325);
        this.sendCodeResult = (TextView) findViewById(2131366321);
        this.verifyCodeResult = (TextView) findViewById(2131368274);
        this.verifyCodeButton = (Button) findViewById(2131366323);
        this.verifyPhoneCodeButton = (Button) findViewById(2131366326);
        t();
        if (j61.a.b().k()) {
            ((TextView) findViewById(2131365299)).setText("true");
            this.loginInfo = ql.a.e().g();
            this.reloginConfig = ql.a.e().i();
            TextView textView = (TextView) findViewById(2131365301);
            LoginInfo loginInfo = this.loginInfo;
            textView.setText(String.valueOf(loginInfo != null ? Long.valueOf(loginInfo.memberSeq) : null));
        } else {
            ((TextView) findViewById(2131365299)).setText("false");
            this.loginInfo = null;
            ((TextView) findViewById(2131365301)).setText("null");
        }
        SharedPreferences sharedPreferences = com.aidc.immortal.a.a.getSharedPreferences(getApplicationContext().getPackageName(), 0);
        i.e(sharedPreferences, "getContext().getSharedPr…onContext.packageName, 0)");
        TextView textView2 = (TextView) findViewById(2131365300);
        if (textView2 != null) {
            textView2.setText(String.valueOf(sharedPreferences.getInt("newPasskeyDevice", 0)));
        }
        final HashMap map = new HashMap();
        map.put(CommonConstant.KEY_COUNTRY_CODE, tg0.e.q().g());
        Button button = (Button) findViewById(2131362579);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: k61.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            PasskeyDebugToolActivity.l((HashMap) map, (PasskeyDebugToolActivity) this, view);
                            break;
                        case 1:
                            AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.X((AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder) map, (JSONObject) this, view);
                            break;
                        default:
                            ol0.m.e((ViewGroup) map, (TagInfo) this, view);
                            break;
                    }
                }
            });
        }
        final LinkedHashMap linkedHashMapC = d1.c("Type", "test");
        Button button2 = (Button) findViewById(2131362580);
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: k61.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PasskeyDebugToolActivity.m(this.a, linkedHashMapC, view);
                }
            });
        }
        Button button3 = this.sendCodeButton;
        if (button3 != null) {
            button3.setOnClickListener(new av0.k(this, 8));
        }
        Button button4 = this.verifyCodeButton;
        if (button4 != null) {
            button4.setOnClickListener(new q(this, 5));
        }
        Button button5 = this.sendCodeButtonPhone;
        if (button5 != null) {
            button5.setOnClickListener(new av0.r(this, 4));
        }
        Button button6 = this.verifyPhoneCodeButton;
        if (button6 != null) {
            button6.setOnClickListener(new f0(this, 2));
        }
        ((Button) findViewById(2131362581)).setOnClickListener(new com.aliexpress.android.aesearch.recommend.module.tabbar.b(this, 4));
        ((Button) findViewById(2131362582)).setOnClickListener(new p1(this, 2));
    }

    public final void setLoginInfo(@Nullable LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269814285")) {
            iSurgeon.surgeon$dispatch("-269814285", new Object[]{this, loginInfo});
        } else {
            this.loginInfo = loginInfo;
        }
    }

    public final void setMEmail(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495327570")) {
            iSurgeon.surgeon$dispatch("1495327570", new Object[]{this, str});
        } else {
            this.mEmail = str;
        }
    }

    public final void setMPasskeyChallengeResult(@Nullable PasskeyChallengeResult passkeyChallengeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1672285668")) {
            iSurgeon.surgeon$dispatch("-1672285668", new Object[]{this, passkeyChallengeResult});
        } else {
            this.mPasskeyChallengeResult = passkeyChallengeResult;
        }
    }

    public final void setMPasskeyCreateAccountBean(@Nullable PasskeyCreateAccountBean passkeyCreateAccountBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288089532")) {
            iSurgeon.surgeon$dispatch("288089532", new Object[]{this, passkeyCreateAccountBean});
        } else {
            this.mPasskeyCreateAccountBean = passkeyCreateAccountBean;
        }
    }

    public final void setMPasskeyCreateNativeResponse(@Nullable androidx.credentials.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534738898")) {
            iSurgeon.surgeon$dispatch("1534738898", new Object[]{this, cVar});
        } else {
            this.mPasskeyCreateNativeResponse = cVar;
        }
    }

    public final void setMPhone(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709942976")) {
            iSurgeon.surgeon$dispatch("1709942976", new Object[]{this, str});
        } else {
            this.mPhone = str;
        }
    }

    public final void setMSecurityTicket(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477551996")) {
            iSurgeon.surgeon$dispatch("-1477551996", new Object[]{this, str});
        } else {
            this.mSecurityTicket = str;
        }
    }

    public final void setPasskey_test_is_support_passkey(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793741962")) {
            iSurgeon.surgeon$dispatch("-1793741962", new Object[]{this, textView});
        } else {
            this.passkey_test_is_support_passkey = textView;
        }
    }

    public final void setPasskey_test_type(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1176000647")) {
            iSurgeon.surgeon$dispatch("1176000647", new Object[]{this, textView});
        } else {
            this.passkey_test_type = textView;
        }
    }

    public final void setReloginConfig(@Nullable ReloginConfig reloginConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346617841")) {
            iSurgeon.surgeon$dispatch("346617841", new Object[]{this, reloginConfig});
        } else {
            this.reloginConfig = reloginConfig;
        }
    }

    public final void setSendCodeButton(@Nullable Button button) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927459468")) {
            iSurgeon.surgeon$dispatch("-1927459468", new Object[]{this, button});
        } else {
            this.sendCodeButton = button;
        }
    }

    public final void setSendCodeButtonPhone(@Nullable Button button) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1978853208")) {
            iSurgeon.surgeon$dispatch("1978853208", new Object[]{this, button});
        } else {
            this.sendCodeButtonPhone = button;
        }
    }

    public final void setSendCodeResult(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045752801")) {
            iSurgeon.surgeon$dispatch("-2045752801", new Object[]{this, textView});
        } else {
            this.sendCodeResult = textView;
        }
    }

    public final void setVerifyCodeButton(@Nullable Button button) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074219109")) {
            iSurgeon.surgeon$dispatch("2074219109", new Object[]{this, button});
        } else {
            this.verifyCodeButton = button;
        }
    }

    public final void setVerifyCodeResult(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428370224")) {
            iSurgeon.surgeon$dispatch("-428370224", new Object[]{this, textView});
        } else {
            this.verifyCodeResult = textView;
        }
    }

    public final void setVerifyPhoneCodeButton(@Nullable Button button) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2115309083")) {
            iSurgeon.surgeon$dispatch("-2115309083", new Object[]{this, button});
        } else {
            this.verifyPhoneCodeButton = button;
        }
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899160373")) {
            iSurgeon.surgeon$dispatch("1899160373", new Object[]{this});
            return;
        }
        if (h0.a.c()) {
            TextView textView = this.passkey_test_is_support_passkey;
            if (textView == null) {
                return;
            }
            textView.setText("true");
            return;
        }
        TextView textView2 = this.passkey_test_is_support_passkey;
        if (textView2 == null) {
            return;
        }
        textView2.setText("false");
    }
}
