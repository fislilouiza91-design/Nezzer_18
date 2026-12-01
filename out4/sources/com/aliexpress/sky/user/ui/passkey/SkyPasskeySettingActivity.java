package com.aliexpress.sky.user.ui.passkey;

import aa0.u0;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.credentials.c;
import androidx.credentials.d1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.featuremanager.k;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.sky.auth.user.pojo.PasskeyQueryResult;
import com.alibaba.sky.auth.user.pojo.PasskeyRegisterRequestBean;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.AlgBaseActivity;
import com.aliexpress.module.home.kr.anc.tab.z;
import com.aliexpress.sky.user.util.b0;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.x;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k61.o;
import kotlin.Metadata;
import kotlin.text.w;
import kv.d;
import o61.g0;
import o61.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z61.q;
import z61.r;
import z61.s;
import z61.t;
import z61.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010E\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010M\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010Y\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010P\u001a\u0004\bW\u0010R\"\u0004\bX\u0010TR$\u0010a\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R$\u0010i\u001a\u0004\u0018\u00010b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010q\u001a\u0004\u0018\u00010j8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010y\u001a\u00020r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lcom/aliexpress/sky/user/ui/passkey/SkyPasskeySettingActivity;", "Lcom/aliexpress/framework/AlgBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "", "needTrack", "()Z", "", "getPage", "()Ljava/lang/String;", "", "getKvMap", "()Ljava/util/Map;", "a", "Ljava/lang/String;", "getWEB_AUTHN_CREATE", "WEB_AUTHN_CREATE", "Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "e", "Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "getLoginInfo", "()Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "setLoginInfo", "(Lcom/alibaba/sky/auth/user/pojo/LoginInfo;)V", "loginInfo", "Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "f", "Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "getReloginConfig", "()Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "setReloginConfig", "(Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;)V", "reloginConfig", "Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "g", "Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "getMPasskeyChallengeResult", "()Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "setMPasskeyChallengeResult", "(Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;)V", "mPasskeyChallengeResult", "Landroidx/credentials/c;", "h", "Landroidx/credentials/c;", "getMPasskeyCreateNativeResponse", "()Landroidx/credentials/c;", "setMPasskeyCreateNativeResponse", "(Landroidx/credentials/c;)V", "mPasskeyCreateNativeResponse", "Lcom/alibaba/sky/auth/user/pojo/PasskeyRegisterRequestBean;", "i", "Lcom/alibaba/sky/auth/user/pojo/PasskeyRegisterRequestBean;", "getMPasskeyRegisterRequestBean", "()Lcom/alibaba/sky/auth/user/pojo/PasskeyRegisterRequestBean;", "setMPasskeyRegisterRequestBean", "(Lcom/alibaba/sky/auth/user/pojo/PasskeyRegisterRequestBean;)V", "mPasskeyRegisterRequestBean", "Landroid/widget/RelativeLayout;", "j", "Landroid/widget/RelativeLayout;", "getCreate_passkey_button", "()Landroid/widget/RelativeLayout;", "setCreate_passkey_button", "(Landroid/widget/RelativeLayout;)V", "create_passkey_button", "Landroid/widget/ProgressBar;", "k", "Landroid/widget/ProgressBar;", "getPb_register_or_login_progressbar", "()Landroid/widget/ProgressBar;", "setPb_register_or_login_progressbar", "(Landroid/widget/ProgressBar;)V", "pb_register_or_login_progressbar", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "getNext_action_text", "()Landroid/widget/TextView;", "setNext_action_text", "(Landroid/widget/TextView;)V", "next_action_text", "m", "getPasskey_setting_intro", "setPasskey_setting_intro", "passkey_setting_intro", "Landroid/widget/LinearLayout;", "n", "Landroid/widget/LinearLayout;", "getPasskey_setting_top_bar_back_btn", "()Landroid/widget/LinearLayout;", "setPasskey_setting_top_bar_back_btn", "(Landroid/widget/LinearLayout;)V", "passkey_setting_top_bar_back_btn", "Landroidx/appcompat/widget/AppCompatTextView;", "o", "Landroidx/appcompat/widget/AppCompatTextView;", "getBack_arrow_back_icon", "()Landroidx/appcompat/widget/AppCompatTextView;", "setBack_arrow_back_icon", "(Landroidx/appcompat/widget/AppCompatTextView;)V", "back_arrow_back_icon", "Landroid/os/Handler;", "p", "Landroid/os/Handler;", "getSMainHandler", "()Landroid/os/Handler;", "setSMainHandler", "(Landroid/os/Handler;)V", "sMainHandler", "", "q", "I", "getCounts", "()I", "setCounts", "(I)V", "counts", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyPasskeySettingActivity extends AlgBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String WEB_AUTHN_CREATE = "webauthn.create";

    @Nullable
    public RecyclerView b;

    @Nullable
    public z61.b c;

    @Nullable
    public List<? extends PasskeyQueryResult.SkyPasskeyListItem> d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public LoginInfo loginInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ReloginConfig reloginConfig;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public PasskeyChallengeResult mPasskeyChallengeResult;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public c mPasskeyCreateNativeResponse;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public PasskeyRegisterRequestBean mPasskeyRegisterRequestBean;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout create_passkey_button;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public ProgressBar pb_register_or_login_progressbar;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public TextView next_action_text;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public TextView passkey_setting_intro;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public LinearLayout passkey_setting_top_bar_back_btn;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public AppCompatTextView back_arrow_back_icon;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Handler sMainHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public volatile int counts;

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.sky.exception.SkyNeedLoginException */
    public static final void access$createPasskey(SkyPasskeySettingActivity skyPasskeySettingActivity) throws SkyNeedLoginException {
        skyPasskeySettingActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274375155")) {
            iSurgeon.surgeon$dispatch("274375155", new Object[]{skyPasskeySettingActivity});
            return;
        }
        if (!ql.a.e().l()) {
            skyPasskeySettingActivity.q();
            Handler handler = skyPasskeySettingActivity.sMainHandler;
            if (handler != null) {
                handler.post(new d(1));
            }
            skyPasskeySettingActivity.finish();
            return;
        }
        if (!j61.a.b().k() || o.c().d() == null || ql.a.e().i() == null) {
            skyPasskeySettingActivity.q();
            ToastUtil.b(com.aidc.immortal.a.a, 0, skyPasskeySettingActivity.getString(2131886171));
            return;
        }
        String strS = g0.a.S(skyPasskeySettingActivity.mPasskeyChallengeResult, skyPasskeySettingActivity.d);
        if (strS != null) {
            i.s().k(skyPasskeySettingActivity, skyPasskeySettingActivity, strS, new q(skyPasskeySettingActivity), skyPasskeySettingActivity.getKvMap());
        } else {
            skyPasskeySettingActivity.q();
            ToastUtil.b(com.aidc.immortal.a.a, 0, skyPasskeySettingActivity.getString(2131886171));
        }
    }

    public static final void access$refreshList(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        skyPasskeySettingActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "106629772")) {
            iSurgeon.surgeon$dispatch("106629772", new Object[]{skyPasskeySettingActivity});
        } else {
            g0.a.Y(new t(skyPasskeySettingActivity));
        }
    }

    public static final void access$registerPasskey(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        skyPasskeySettingActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991483610")) {
            iSurgeon.surgeon$dispatch("991483610", new Object[]{skyPasskeySettingActivity});
            return;
        }
        if (ql.a.e().l()) {
            PasskeyRegisterRequestBean passkeyRegisterRequestBean = skyPasskeySettingActivity.mPasskeyRegisterRequestBean;
            if (passkeyRegisterRequestBean != null) {
                g0.a.a0(passkeyRegisterRequestBean, new u(skyPasskeySettingActivity));
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("page", skyPasskeySettingActivity.getPage());
        linkedHashMap.put("errorCode", "10000");
        linkedHashMap.put("errorMsg", "SettingPasskey_Failed_NoLoginStatus");
        c0.o(skyPasskeySettingActivity.getPage(), "SettingPasskey_Failed", linkedHashMap);
        Handler handler = skyPasskeySettingActivity.sMainHandler;
        if (handler != null) {
            handler.post(new z(skyPasskeySettingActivity, 1));
        }
        skyPasskeySettingActivity.finish();
    }

    public static void k(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954482846")) {
            iSurgeon.surgeon$dispatch("1954482846", new Object[]{skyPasskeySettingActivity});
            return;
        }
        kotlin.jvm.internal.i.f(skyPasskeySettingActivity, "this$0");
        RelativeLayout relativeLayout = skyPasskeySettingActivity.create_passkey_button;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(true);
        }
        ProgressBar progressBar = skyPasskeySettingActivity.pb_register_or_login_progressbar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = skyPasskeySettingActivity.next_action_text;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public static void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440491036")) {
            iSurgeon.surgeon$dispatch("1440491036", new Object[0]);
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131886172));
        }
    }

    public static void m(SkyPasskeySettingActivity skyPasskeySettingActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897460567")) {
            iSurgeon.surgeon$dispatch("1897460567", new Object[]{skyPasskeySettingActivity, view});
            return;
        }
        c0.o(skyPasskeySettingActivity.getPage(), "SettingPasskey_Add", null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1374173973")) {
            iSurgeon2.surgeon$dispatch("-1374173973", new Object[]{skyPasskeySettingActivity});
        } else {
            Handler handler = skyPasskeySettingActivity.sMainHandler;
            if (handler != null) {
                handler.post(new androidx.appcompat.app.a(skyPasskeySettingActivity, 3));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-690898595")) {
            iSurgeon3.surgeon$dispatch("-690898595", new Object[]{skyPasskeySettingActivity});
            return;
        }
        if (ql.a.e().l()) {
            g0.a.b0(skyPasskeySettingActivity.WEB_AUTHN_CREATE, null, new r(skyPasskeySettingActivity));
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        ToastUtil.b(aEApp, 0, aEApp.getString(2131886172));
        skyPasskeySettingActivity.q();
        skyPasskeySettingActivity.finish();
    }

    public static void n(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373115944")) {
            iSurgeon.surgeon$dispatch("-1373115944", new Object[]{skyPasskeySettingActivity});
            return;
        }
        RelativeLayout relativeLayout = skyPasskeySettingActivity.create_passkey_button;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        ProgressBar progressBar = skyPasskeySettingActivity.pb_register_or_login_progressbar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = skyPasskeySettingActivity.next_action_text;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public static void o(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240594278")) {
            iSurgeon.surgeon$dispatch("240594278", new Object[]{skyPasskeySettingActivity});
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        ToastUtil.b(aEApp, 0, aEApp.getString(2131886172));
        skyPasskeySettingActivity.q();
    }

    public static void p(SkyPasskeySettingActivity skyPasskeySettingActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "688218328")) {
            iSurgeon.surgeon$dispatch("688218328", new Object[]{skyPasskeySettingActivity, view});
        } else {
            skyPasskeySettingActivity.finish();
        }
    }

    @Nullable
    public final AppCompatTextView getBack_arrow_back_icon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1228476449") ? (AppCompatTextView) iSurgeon.surgeon$dispatch("1228476449", new Object[]{this}) : this.back_arrow_back_icon;
    }

    public final int getCounts() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "392649918") ? ((Integer) iSurgeon.surgeon$dispatch("392649918", new Object[]{this})).intValue() : this.counts;
    }

    @Nullable
    public final RelativeLayout getCreate_passkey_button() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1362912731") ? (RelativeLayout) iSurgeon.surgeon$dispatch("-1362912731", new Object[]{this}) : this.create_passkey_button;
    }

    @NotNull
    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1358861761") ? (Map) iSurgeon.surgeon$dispatch("-1358861761", new Object[]{this}) : d1.c("Type", "Setting");
    }

    @Nullable
    public final LoginInfo getLoginInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-5785079") ? (LoginInfo) iSurgeon.surgeon$dispatch("-5785079", new Object[]{this}) : this.loginInfo;
    }

    @Nullable
    public final PasskeyChallengeResult getMPasskeyChallengeResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2014765500") ? (PasskeyChallengeResult) iSurgeon.surgeon$dispatch("2014765500", new Object[]{this}) : this.mPasskeyChallengeResult;
    }

    @Nullable
    public final c getMPasskeyCreateNativeResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-616447490") ? (c) iSurgeon.surgeon$dispatch("-616447490", new Object[]{this}) : this.mPasskeyCreateNativeResponse;
    }

    @Nullable
    public final PasskeyRegisterRequestBean getMPasskeyRegisterRequestBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-958002428") ? (PasskeyRegisterRequestBean) iSurgeon.surgeon$dispatch("-958002428", new Object[]{this}) : this.mPasskeyRegisterRequestBean;
    }

    @Nullable
    public final TextView getNext_action_text() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1294422777") ? (TextView) iSurgeon.surgeon$dispatch("1294422777", new Object[]{this}) : this.next_action_text;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "985446016") ? (String) iSurgeon.surgeon$dispatch("985446016", new Object[]{this}) : "AEPasskeySetting";
    }

    @Nullable
    public final TextView getPasskey_setting_intro() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1427483357") ? (TextView) iSurgeon.surgeon$dispatch("-1427483357", new Object[]{this}) : this.passkey_setting_intro;
    }

    @Nullable
    public final LinearLayout getPasskey_setting_top_bar_back_btn() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "252541132") ? (LinearLayout) iSurgeon.surgeon$dispatch("252541132", new Object[]{this}) : this.passkey_setting_top_bar_back_btn;
    }

    @Nullable
    public final ProgressBar getPb_register_or_login_progressbar() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "779395198") ? (ProgressBar) iSurgeon.surgeon$dispatch("779395198", new Object[]{this}) : this.pb_register_or_login_progressbar;
    }

    @Nullable
    public final ReloginConfig getReloginConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2001574743") ? (ReloginConfig) iSurgeon.surgeon$dispatch("-2001574743", new Object[]{this}) : this.reloginConfig;
    }

    @Nullable
    public final Handler getSMainHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "724239285") ? (Handler) iSurgeon.surgeon$dispatch("724239285", new Object[]{this}) : this.sMainHandler;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @NotNull
    public final String getWEB_AUTHN_CREATE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "408100657") ? (String) iSurgeon.surgeon$dispatch("408100657", new Object[]{this}) : this.WEB_AUTHN_CREATE;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865609428")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1865609428", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258305910")) {
            iSurgeon.surgeon$dispatch("-258305910", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131560758);
        this.sMainHandler = new Handler(Looper.getMainLooper());
        i.s().D("Setting");
        x.f(this);
        x.d(this);
        this.passkey_setting_intro = (TextView) findViewById(2131365296);
        this.b = (RecyclerView) findViewById(2131365294);
        this.passkey_setting_top_bar_back_btn = (LinearLayout) findViewById(2131365297);
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        z61.b bVar = new z61.b();
        bVar.b = this;
        bVar.a = arrayList;
        this.c = bVar;
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(bVar);
        }
        this.create_passkey_button = (RelativeLayout) findViewById(2131366347);
        TextView textView = (TextView) findViewById(2131365208);
        this.next_action_text = textView;
        if (textView != null) {
            textView.setText(2131886170);
        }
        this.pb_register_or_login_progressbar = (ProgressBar) findViewById(2131365366);
        this.back_arrow_back_icon = (AppCompatTextView) findViewById(2131362286);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "106629772")) {
            iSurgeon2.surgeon$dispatch("106629772", new Object[]{this});
        } else {
            g0.a.Y(new t(this));
        }
        TextView textView2 = this.passkey_setting_intro;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-189729083")) {
            iSurgeon3.surgeon$dispatch("-189729083", new Object[]{this, textView2});
        } else {
            String string = getString(2131886340);
            kotlin.jvm.internal.i.e(string, "getString(R.string.Setting_YourPasskey_Subtitle)");
            String string2 = getString(2131886173);
            String str = MessageFormat.format(string, string2);
            kotlin.jvm.internal.i.e(str, "intro");
            kotlin.jvm.internal.i.e(string2, "learnMore");
            int iC = w.C(str, string2, 0, false, 6);
            int length = string2.length() + iC;
            if (iC == -1) {
                TextView textView3 = this.passkey_setting_intro;
                if (textView3 != null) {
                    textView3.setText(string);
                }
                c0.o("PasskeySetting", "loadIntroFailed", null);
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new s(this), iC, length, 34);
                TextView textView4 = this.passkey_setting_intro;
                if (textView4 != null) {
                    textView4.setText(spannableStringBuilder);
                }
                TextView textView5 = this.passkey_setting_intro;
                if (textView5 != null) {
                    textView5.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1925834039")) {
            iSurgeon4.surgeon$dispatch("1925834039", new Object[]{this});
        } else if (b0.i()) {
            AppCompatTextView appCompatTextView = this.back_arrow_back_icon;
            if (appCompatTextView != null) {
                appCompatTextView.setText(2131888393);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.back_arrow_back_icon;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(2131888391);
            }
        }
        RelativeLayout relativeLayout = this.create_passkey_button;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new k(this, 7));
        }
        LinearLayout linearLayout = this.passkey_setting_top_bar_back_btn;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new tl0.a(this, 2));
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1149358628")) {
            iSurgeon.surgeon$dispatch("1149358628", new Object[]{this});
            return;
        }
        Handler handler = this.sMainHandler;
        if (handler != null) {
            handler.post(new u0(this, 8));
        }
    }

    public final void setBack_arrow_back_icon(@Nullable AppCompatTextView appCompatTextView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839674395")) {
            iSurgeon.surgeon$dispatch("-1839674395", new Object[]{this, appCompatTextView});
        } else {
            this.back_arrow_back_icon = appCompatTextView;
        }
    }

    public final void setCounts(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61406628")) {
            iSurgeon.surgeon$dispatch("61406628", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.counts = i;
        }
    }

    public final void setCreate_passkey_button(@Nullable RelativeLayout relativeLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553731425")) {
            iSurgeon.surgeon$dispatch("-1553731425", new Object[]{this, relativeLayout});
        } else {
            this.create_passkey_button = relativeLayout;
        }
    }

    public final void setLoginInfo(@Nullable LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762564729")) {
            iSurgeon.surgeon$dispatch("-1762564729", new Object[]{this, loginInfo});
        } else {
            this.loginInfo = loginInfo;
        }
    }

    public final void setMPasskeyChallengeResult(@Nullable PasskeyChallengeResult passkeyChallengeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1667799544")) {
            iSurgeon.surgeon$dispatch("-1667799544", new Object[]{this, passkeyChallengeResult});
        } else {
            this.mPasskeyChallengeResult = passkeyChallengeResult;
        }
    }

    public final void setMPasskeyCreateNativeResponse(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "768619878")) {
            iSurgeon.surgeon$dispatch("768619878", new Object[]{this, cVar});
        } else {
            this.mPasskeyCreateNativeResponse = cVar;
        }
    }

    public final void setMPasskeyRegisterRequestBean(@Nullable PasskeyRegisterRequestBean passkeyRegisterRequestBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "653938952")) {
            iSurgeon.surgeon$dispatch("653938952", new Object[]{this, passkeyRegisterRequestBean});
        } else {
            this.mPasskeyRegisterRequestBean = passkeyRegisterRequestBean;
        }
    }

    public final void setNext_action_text(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133776235")) {
            iSurgeon.surgeon$dispatch("2133776235", new Object[]{this, textView});
        } else {
            this.next_action_text = textView;
        }
    }

    public final void setPasskey_setting_intro(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117700585")) {
            iSurgeon.surgeon$dispatch("2117700585", new Object[]{this, textView});
        } else {
            this.passkey_setting_intro = textView;
        }
    }

    public final void setPasskey_setting_top_bar_back_btn(@Nullable LinearLayout linearLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465892126")) {
            iSurgeon.surgeon$dispatch("1465892126", new Object[]{this, linearLayout});
        } else {
            this.passkey_setting_top_bar_back_btn = linearLayout;
        }
    }

    public final void setPb_register_or_login_progressbar(@Nullable ProgressBar progressBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1410885620")) {
            iSurgeon.surgeon$dispatch("1410885620", new Object[]{this, progressBar});
        } else {
            this.pb_register_or_login_progressbar = progressBar;
        }
    }

    public final void setReloginConfig(@Nullable ReloginConfig reloginConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184853115")) {
            iSurgeon.surgeon$dispatch("-1184853115", new Object[]{this, reloginConfig});
        } else {
            this.reloginConfig = reloginConfig;
        }
    }

    public final void setSMainHandler(@Nullable Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120596075")) {
            iSurgeon.surgeon$dispatch("-1120596075", new Object[]{this, handler});
        } else {
            this.sMainHandler = handler;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
