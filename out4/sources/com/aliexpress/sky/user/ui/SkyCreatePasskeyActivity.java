package com.aliexpress.sky.user.ui;

import android.content.Context;
import android.content.Intent;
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
import com.alibaba.aliexpresshd.home.manager.q0;
import com.alibaba.aliexpresshd.home.manager.r0;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.sky.auth.user.pojo.PasskeyRegisterRequestBean;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.provider.AdcManifestProvider;
import com.aliexpress.android.moduleaisku.ui.p1;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.AlgBaseActivity;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import com.aliexpress.sky.user.util.c0;
import java.util.LinkedHashMap;
import java.util.Map;
import k61.o;
import kotlin.Metadata;
import o61.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u000fR\u001a\u0010\"\u001a\u00020\u001d8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010.\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010N\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010V\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010^\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010f\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR$\u0010j\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010a\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR$\u0010n\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010a\u001a\u0004\bl\u0010c\"\u0004\bm\u0010eR$\u0010v\u001a\u0004\u0018\u00010o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006w"}, d2 = {"Lcom/aliexpress/sky/user/ui/SkyCreatePasskeyActivity;", "Lcom/aliexpress/framework/AlgBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", "needTrack", "()Z", "", "getPage", "()Ljava/lang/String;", "", "getKvMap", "()Ljava/util/Map;", "c", "Ljava/lang/String;", "getWEB_AUTHN_CREATE", "WEB_AUTHN_CREATE", "d", "getWEB_AUTHN_GET", "WEB_AUTHN_GET", "e", "getCREATE_PASSKEY_PAGE_CLOSE", "CREATE_PASSKEY_PAGE_CLOSE", "", "f", "I", "getCREATE_PASSKEY_PAGE_CLOSE_ID", "()I", "CREATE_PASSKEY_PAGE_CLOSE_ID", "Landroid/widget/RelativeLayout;", "g", "Landroid/widget/RelativeLayout;", "getCreate_passkey_button", "()Landroid/widget/RelativeLayout;", "setCreate_passkey_button", "(Landroid/widget/RelativeLayout;)V", "create_passkey_button", "h", "getMore_action_button", "setMore_action_button", "more_action_button", "Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "i", "Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "getLoginInfo", "()Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "setLoginInfo", "(Lcom/alibaba/sky/auth/user/pojo/LoginInfo;)V", "loginInfo", "Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "j", "Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "getReloginConfig", "()Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;", "setReloginConfig", "(Lcom/alibaba/sky/auth/user/pojo/ReloginConfig;)V", "reloginConfig", "Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "k", "Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "getMPasskeyChallengeResult", "()Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;", "setMPasskeyChallengeResult", "(Lcom/alibaba/sky/auth/user/pojo/PasskeyChallengeResult;)V", "mPasskeyChallengeResult", "Landroidx/credentials/c;", "l", "Landroidx/credentials/c;", "getMPasskeyCreateNativeResponse", "()Landroidx/credentials/c;", "setMPasskeyCreateNativeResponse", "(Landroidx/credentials/c;)V", "mPasskeyCreateNativeResponse", "Lcom/alibaba/sky/auth/user/pojo/PasskeyRegisterRequestBean;", "m", "Lcom/alibaba/sky/auth/user/pojo/PasskeyRegisterRequestBean;", "getMPasskeyRegisterRequestBean", "()Lcom/alibaba/sky/auth/user/pojo/PasskeyRegisterRequestBean;", "setMPasskeyRegisterRequestBean", "(Lcom/alibaba/sky/auth/user/pojo/PasskeyRegisterRequestBean;)V", "mPasskeyRegisterRequestBean", "Landroid/widget/ProgressBar;", "n", "Landroid/widget/ProgressBar;", "getPb_register_or_login_progressbar", "()Landroid/widget/ProgressBar;", "setPb_register_or_login_progressbar", "(Landroid/widget/ProgressBar;)V", "pb_register_or_login_progressbar", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "getNext_action_text", "()Landroid/widget/TextView;", "setNext_action_text", "(Landroid/widget/TextView;)V", "next_action_text", "p", "getNext_action_action_button_grey_text", "setNext_action_action_button_grey_text", "next_action_action_button_grey_text", "q", "getLearn_more_link", "setLearn_more_link", "learn_more_link", "Landroid/os/Handler;", "r", "Landroid/os/Handler;", "getSMainHandler", "()Landroid/os/Handler;", "setSMainHandler", "(Landroid/os/Handler;)V", "sMainHandler", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyCreatePasskeyActivity extends AlgBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;

    @Nullable
    public String b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String WEB_AUTHN_CREATE = "webauthn.create";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String WEB_AUTHN_GET = "webauthn.get";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String CREATE_PASSKEY_PAGE_CLOSE = "create_passkey_page_close";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int CREATE_PASSKEY_PAGE_CLOSE_ID = 100;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout create_passkey_button;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout more_action_button;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public LoginInfo loginInfo;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public ReloginConfig reloginConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public PasskeyChallengeResult mPasskeyChallengeResult;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public androidx.credentials.c mPasskeyCreateNativeResponse;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public PasskeyRegisterRequestBean mPasskeyRegisterRequestBean;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ProgressBar pb_register_or_login_progressbar;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView next_action_text;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView next_action_action_button_grey_text;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView learn_more_link;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Handler sMainHandler;

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.sky.exception.SkyNeedLoginException */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final void access$createPasskey(final SkyCreatePasskeyActivity skyCreatePasskeyActivity) throws SkyNeedLoginException {
        Handler handler;
        final int i = 0;
        skyCreatePasskeyActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146444647")) {
            iSurgeon.surgeon$dispatch("146444647", new Object[]{skyCreatePasskeyActivity});
            return;
        }
        if (!ql.a.e().l()) {
            Handler handler2 = skyCreatePasskeyActivity.sMainHandler;
            if (handler2 != null) {
                handler2.post(new b());
            }
            Handler handler3 = skyCreatePasskeyActivity.sMainHandler;
            if (handler3 != null) {
                handler3.postDelayed(new com.aliexpress.android.aeflash.utils.f(skyCreatePasskeyActivity, 4), 2000L);
                return;
            }
            return;
        }
        try {
            LoginInfo loginInfoD = o.c().d();
            if (loginInfoD != null) {
                if (((int) loginInfoD.memberSeq) == 0) {
                }
                if (j61.a.b().k() || o.c().d() == null || ql.a.e().i() == null) {
                    handler = skyCreatePasskeyActivity.sMainHandler;
                    if (handler != null) {
                        handler.post(new Runnable() { // from class: com.aliexpress.sky.user.ui.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i) {
                                    case 0:
                                        SkyCreatePasskeyActivity.p((SkyCreatePasskeyActivity) skyCreatePasskeyActivity);
                                        break;
                                    default:
                                        rq.d.e((EventBean) skyCreatePasskeyActivity);
                                        break;
                                }
                            }
                        });
                    }
                }
                String strS = g0.a.S(skyCreatePasskeyActivity.mPasskeyChallengeResult, null);
                if (!x.c(strS)) {
                    o61.i.s().k(skyCreatePasskeyActivity, skyCreatePasskeyActivity, strS, new e(skyCreatePasskeyActivity), skyCreatePasskeyActivity.getKvMap());
                    return;
                }
                Handler handler4 = skyCreatePasskeyActivity.sMainHandler;
                if (handler4 != null) {
                    handler4.post(new com.aliexpress.android.aesearch.recommend.module.pager.b(skyCreatePasskeyActivity, 2));
                    return;
                }
                return;
            }
            Handler handler5 = skyCreatePasskeyActivity.sMainHandler;
            if (handler5 != null) {
                handler5.post(new Runnable() { // from class: com.aliexpress.sky.user.ui.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                SkyCreatePasskeyActivity.k();
                                break;
                            default:
                                AdcManifestProvider.d();
                                break;
                        }
                    }
                });
                return;
            }
            return;
        } catch (Exception e) {
            dm.j.a("createPasskey", e);
        }
        if (j61.a.b().k()) {
        }
        handler = skyCreatePasskeyActivity.sMainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.aliexpress.sky.user.ui.d
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            SkyCreatePasskeyActivity.p((SkyCreatePasskeyActivity) skyCreatePasskeyActivity);
                            break;
                        default:
                            rq.d.e((EventBean) skyCreatePasskeyActivity);
                            break;
                    }
                }
            });
        }
    }

    public static final void access$registerPasskey(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        skyCreatePasskeyActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690650290")) {
            iSurgeon.surgeon$dispatch("-1690650290", new Object[]{skyCreatePasskeyActivity});
            return;
        }
        if (!ql.a.e().l()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("page", skyCreatePasskeyActivity.getPage());
            linkedHashMap.put("errorCode", "10000");
            linkedHashMap.put("errorMsg", "CreatePasskey_Failed_NoLoginStatus");
            c0.o(skyCreatePasskeyActivity.getPage(), "CreatePasskey_Failed", linkedHashMap);
            Handler handler = skyCreatePasskeyActivity.sMainHandler;
            if (handler != null) {
                handler.post(new com.alibaba.global.payment.ui.viewmodel.l(skyCreatePasskeyActivity, 4));
            }
        }
        PasskeyRegisterRequestBean passkeyRegisterRequestBean = skyCreatePasskeyActivity.mPasskeyRegisterRequestBean;
        if (passkeyRegisterRequestBean != null) {
            g0.a.a0(passkeyRegisterRequestBean, new h(skyCreatePasskeyActivity));
        }
    }

    public static void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1706909949")) {
            iSurgeon.surgeon$dispatch("-1706909949", new Object[0]);
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131886172));
        }
    }

    public static void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1706969531")) {
            iSurgeon.surgeon$dispatch("-1706969531", new Object[0]);
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131886172));
        }
    }

    public static void m(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-350510374")) {
            iSurgeon.surgeon$dispatch("-350510374", new Object[]{skyCreatePasskeyActivity});
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        ToastUtil.b(aEApp, 0, aEApp.getString(2131886172));
        Handler handler = skyCreatePasskeyActivity.sMainHandler;
        if (handler != null) {
            handler.postDelayed(new com.aliexpress.android.aeflash.monitor.b(skyCreatePasskeyActivity, 3), 2000L);
        }
    }

    public static void n(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558634284")) {
            iSurgeon.surgeon$dispatch("-558634284", new Object[]{skyCreatePasskeyActivity});
        } else {
            if (skyCreatePasskeyActivity.isFinishing() || skyCreatePasskeyActivity.isDestroyed()) {
                return;
            }
            skyCreatePasskeyActivity.finish();
        }
    }

    public static void o(SkyCreatePasskeyActivity skyCreatePasskeyActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656012991")) {
            iSurgeon.surgeon$dispatch("-656012991", new Object[]{skyCreatePasskeyActivity, view});
        } else {
            c0.o(skyCreatePasskeyActivity.getPage(), "CreatePasskey_NotNow", skyCreatePasskeyActivity.getKvMap());
            skyCreatePasskeyActivity.finish();
        }
    }

    public static void p(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950478178")) {
            iSurgeon.surgeon$dispatch("-1950478178", new Object[]{skyCreatePasskeyActivity});
            return;
        }
        skyCreatePasskeyActivity.y();
        AEApp aEApp = com.aidc.immortal.a.a;
        ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
    }

    public static void q(SkyCreatePasskeyActivity skyCreatePasskeyActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561617407")) {
            iSurgeon.surgeon$dispatch("1561617407", new Object[]{skyCreatePasskeyActivity, view});
        } else {
            c0.o(skyCreatePasskeyActivity.getPage(), "CreatePasskey_Close", skyCreatePasskeyActivity.getKvMap());
            skyCreatePasskeyActivity.finish();
        }
    }

    public static void r(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415004785")) {
            iSurgeon.surgeon$dispatch("-1415004785", new Object[]{skyCreatePasskeyActivity});
            return;
        }
        kotlin.jvm.internal.i.f(skyCreatePasskeyActivity, "this$0");
        RelativeLayout relativeLayout = skyCreatePasskeyActivity.create_passkey_button;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(true);
        }
        ProgressBar progressBar = skyCreatePasskeyActivity.pb_register_or_login_progressbar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = skyCreatePasskeyActivity.next_action_text;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public static void s(SkyCreatePasskeyActivity skyCreatePasskeyActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764828190")) {
            iSurgeon.surgeon$dispatch("-1764828190", new Object[]{skyCreatePasskeyActivity, view});
            return;
        }
        c0.o(skyCreatePasskeyActivity.getPage(), "CreatePasskey_Create", skyCreatePasskeyActivity.getKvMap());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1392645879")) {
            iSurgeon2.surgeon$dispatch("1392645879", new Object[]{skyCreatePasskeyActivity});
        } else {
            Handler handler = skyCreatePasskeyActivity.sMainHandler;
            if (handler != null) {
                handler.post(new com.aliexpress.android.aesearch.recommend.module.pager.c(skyCreatePasskeyActivity, 2));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1248509487")) {
            iSurgeon3.surgeon$dispatch("-1248509487", new Object[]{skyCreatePasskeyActivity});
            return;
        }
        if (ql.a.e().l()) {
            g0.a.b0(skyCreatePasskeyActivity.WEB_AUTHN_CREATE, null, new f(skyCreatePasskeyActivity));
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        ToastUtil.b(aEApp, 0, aEApp.getString(2131886172));
        Handler handler2 = skyCreatePasskeyActivity.sMainHandler;
        if (handler2 != null) {
            handler2.postDelayed(new com.alibaba.aliexpress.android.search.core.ahe.common.a(skyCreatePasskeyActivity, 6), 2000L);
        }
        skyCreatePasskeyActivity.finish();
    }

    public static void t(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311318549")) {
            iSurgeon.surgeon$dispatch("1311318549", new Object[]{skyCreatePasskeyActivity});
            return;
        }
        RelativeLayout relativeLayout = skyCreatePasskeyActivity.create_passkey_button;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        ProgressBar progressBar = skyCreatePasskeyActivity.pb_register_or_login_progressbar;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = skyCreatePasskeyActivity.next_action_text;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public static void u(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-603841399")) {
            iSurgeon.surgeon$dispatch("-603841399", new Object[]{skyCreatePasskeyActivity});
        } else {
            if (skyCreatePasskeyActivity.isFinishing() || skyCreatePasskeyActivity.isDestroyed()) {
                return;
            }
            skyCreatePasskeyActivity.finish();
        }
    }

    public static void v(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619885425")) {
            iSurgeon.surgeon$dispatch("1619885425", new Object[]{skyCreatePasskeyActivity});
        } else {
            if (skyCreatePasskeyActivity.isFinishing() || skyCreatePasskeyActivity.isDestroyed()) {
                return;
            }
            skyCreatePasskeyActivity.finish();
        }
    }

    public static void w(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320019553")) {
            iSurgeon.surgeon$dispatch("-1320019553", new Object[]{skyCreatePasskeyActivity});
            return;
        }
        skyCreatePasskeyActivity.y();
        AEApp aEApp = com.aidc.immortal.a.a;
        ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
    }

    public static void x(SkyCreatePasskeyActivity skyCreatePasskeyActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452802208")) {
            iSurgeon.surgeon$dispatch("452802208", new Object[]{skyCreatePasskeyActivity, view});
        } else {
            skyCreatePasskeyActivity.finish();
        }
    }

    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525344062")) {
            iSurgeon.surgeon$dispatch("1525344062", new Object[]{this});
            return;
        }
        if (kotlin.jvm.internal.i.a(this.b, "create_passkey_normal") && this.a) {
            startActivity(new Intent((Context) this, (Class<?>) SkyPasskeySettingActivity.class));
        } else if (kotlin.jvm.internal.i.a(this.b, "create_passkey_after_register_phone") || kotlin.jvm.internal.i.a(this.b, "create_passkey_after_register_email")) {
            com.aliexpress.sky.user.manager.c.c().d(com.aidc.immortal.a.a);
        }
        super.finish();
        b.b.b(this.CREATE_PASSKEY_PAGE_CLOSE, this.CREATE_PASSKEY_PAGE_CLOSE_ID, EventCenter.b());
    }

    @NotNull
    public final String getCREATE_PASSKEY_PAGE_CLOSE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-380443627") ? (String) iSurgeon.surgeon$dispatch("-380443627", new Object[]{this}) : this.CREATE_PASSKEY_PAGE_CLOSE;
    }

    public final int getCREATE_PASSKEY_PAGE_CLOSE_ID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-404367560") ? ((Integer) iSurgeon.surgeon$dispatch("-404367560", new Object[]{this})).intValue() : this.CREATE_PASSKEY_PAGE_CLOSE_ID;
    }

    @Nullable
    public final RelativeLayout getCreate_passkey_button() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1136172337") ? (RelativeLayout) iSurgeon.surgeon$dispatch("1136172337", new Object[]{this}) : this.create_passkey_button;
    }

    @NotNull
    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211444405")) {
            return (Map) iSurgeon.surgeon$dispatch("-211444405", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (kotlin.jvm.internal.i.a(this.b, "create_passkey_normal")) {
            linkedHashMap.put("Type", "Setting");
            return linkedHashMap;
        }
        if (kotlin.jvm.internal.i.a(this.b, "create_passkey_after_register_phone")) {
            linkedHashMap.put("Type", "PhoneRegister");
            return linkedHashMap;
        }
        if (kotlin.jvm.internal.i.a(this.b, "create_passkey_after_login_phone")) {
            linkedHashMap.put("Type", "PhoneLogin");
            return linkedHashMap;
        }
        if (kotlin.jvm.internal.i.a(this.b, "create_passkey_after_login_email")) {
            linkedHashMap.put("Type", "EmailLogin");
            return linkedHashMap;
        }
        if (kotlin.jvm.internal.i.a(this.b, "create_passkey_after_register_email")) {
            linkedHashMap.put("Type", "EmailRegister");
        }
        return linkedHashMap;
    }

    @Nullable
    public final TextView getLearn_more_link() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-842238958") ? (TextView) iSurgeon.surgeon$dispatch("-842238958", new Object[]{this}) : this.learn_more_link;
    }

    @Nullable
    public final LoginInfo getLoginInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "767567229") ? (LoginInfo) iSurgeon.surgeon$dispatch("767567229", new Object[]{this}) : this.loginInfo;
    }

    @Nullable
    public final PasskeyChallengeResult getMPasskeyChallengeResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1211437624") ? (PasskeyChallengeResult) iSurgeon.surgeon$dispatch("-1211437624", new Object[]{this}) : this.mPasskeyChallengeResult;
    }

    @Nullable
    public final androidx.credentials.c getMPasskeyCreateNativeResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1466700146") ? (androidx.credentials.c) iSurgeon.surgeon$dispatch("1466700146", new Object[]{this}) : this.mPasskeyCreateNativeResponse;
    }

    @Nullable
    public final PasskeyRegisterRequestBean getMPasskeyRegisterRequestBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "990071568") ? (PasskeyRegisterRequestBean) iSurgeon.surgeon$dispatch("990071568", new Object[]{this}) : this.mPasskeyRegisterRequestBean;
    }

    @Nullable
    public final RelativeLayout getMore_action_button() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "158781186") ? (RelativeLayout) iSurgeon.surgeon$dispatch("158781186", new Object[]{this}) : this.more_action_button;
    }

    @Nullable
    public final TextView getNext_action_action_button_grey_text() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1799490351") ? (TextView) iSurgeon.surgeon$dispatch("1799490351", new Object[]{this}) : this.next_action_action_button_grey_text;
    }

    @Nullable
    public final TextView getNext_action_text() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1639300973") ? (TextView) iSurgeon.surgeon$dispatch("1639300973", new Object[]{this}) : this.next_action_text;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-153069940") ? (String) iSurgeon.surgeon$dispatch("-153069940", new Object[]{this}) : "AEPasskeyActivation";
    }

    @Nullable
    public final ProgressBar getPb_register_or_login_progressbar() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1091840118") ? (ProgressBar) iSurgeon.surgeon$dispatch("-1091840118", new Object[]{this}) : this.pb_register_or_login_progressbar;
    }

    @Nullable
    public final ReloginConfig getReloginConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-399369187") ? (ReloginConfig) iSurgeon.surgeon$dispatch("-399369187", new Object[]{this}) : this.reloginConfig;
    }

    @Nullable
    public final Handler getSMainHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1107231937") ? (Handler) iSurgeon.surgeon$dispatch("1107231937", new Object[]{this}) : this.sMainHandler;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @NotNull
    public final String getWEB_AUTHN_CREATE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-903148227") ? (String) iSurgeon.surgeon$dispatch("-903148227", new Object[]{this}) : this.WEB_AUTHN_CREATE;
    }

    @NotNull
    public final String getWEB_AUTHN_GET() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1930889909") ? (String) iSurgeon.surgeon$dispatch("-1930889909", new Object[]{this}) : this.WEB_AUTHN_GET;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101131848")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2101131848", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430414594")) {
            iSurgeon.surgeon$dispatch("-430414594", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131560759);
        this.sMainHandler = new Handler(Looper.getMainLooper());
        com.aliexpress.sky.user.util.x.f(this);
        this.b = getIntent().getStringExtra("create_passkey_type");
        this.learn_more_link = (TextView) findViewById(2131364515);
        this.reloginConfig = ql.a.e().i();
        this.next_action_text = (TextView) findViewById(2131365208);
        this.next_action_action_button_grey_text = (TextView) findViewById(2131365207);
        TextView textView = this.next_action_text;
        if (textView != null) {
            textView.setText(2131886170);
        }
        this.pb_register_or_login_progressbar = (ProgressBar) findViewById(2131365366);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(2131363010);
        this.create_passkey_button = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new p1(this, 1));
        }
        this.more_action_button = (RelativeLayout) findViewById(2131365078);
        if (kotlin.jvm.internal.i.a(this.b, "create_passkey_after_register_email") || kotlin.jvm.internal.i.a(this.b, "create_passkey_after_register_phone")) {
            RelativeLayout relativeLayout2 = this.more_action_button;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            TextView textView2 = this.next_action_action_button_grey_text;
            if (textView2 != null) {
                textView2.setText(2131886176);
            }
            RelativeLayout relativeLayout3 = this.more_action_button;
            if (relativeLayout3 != null) {
                relativeLayout3.setOnClickListener(new q0(this, 2));
            }
        } else if (kotlin.jvm.internal.i.a(this.b, "create_passkey_after_login_phone") || kotlin.jvm.internal.i.a(this.b, "create_passkey_after_login_email")) {
            RelativeLayout relativeLayout4 = this.more_action_button;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(0);
            }
            TextView textView3 = this.next_action_action_button_grey_text;
            if (textView3 != null) {
                textView3.setText(2131886176);
            }
            RelativeLayout relativeLayout5 = this.more_action_button;
            if (relativeLayout5 != null) {
                relativeLayout5.setOnClickListener(new r0(this, 4));
            }
        } else {
            RelativeLayout relativeLayout6 = this.more_action_button;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(8);
            }
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(2131366895);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new aw0.e(this, 4));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1881815238")) {
            iSurgeon2.surgeon$dispatch("-1881815238", new Object[]{this});
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.aidc.immortal.a.a.getString(2131886173));
            spannableStringBuilder.setSpan(new g(this), 0, spannableStringBuilder.length(), 34);
            TextView textView4 = this.learn_more_link;
            if (textView4 != null) {
                textView4.setText(spannableStringBuilder);
            }
            TextView textView5 = this.learn_more_link;
            if (textView5 != null) {
                textView5.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        aj1.j.i(getPage(), "CreatePasskey", getKvMap());
    }

    public final void setCreate_passkey_button(@Nullable RelativeLayout relativeLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391505645")) {
            iSurgeon.surgeon$dispatch("-1391505645", new Object[]{this, relativeLayout});
        } else {
            this.create_passkey_button = relativeLayout;
        }
    }

    public final void setLearn_more_link(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1125036506")) {
            iSurgeon.surgeon$dispatch("1125036506", new Object[]{this, textView});
        } else {
            this.learn_more_link = textView;
        }
    }

    public final void setLoginInfo(@Nullable LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736520339")) {
            iSurgeon.surgeon$dispatch("736520339", new Object[]{this, loginInfo});
        } else {
            this.loginInfo = loginInfo;
        }
    }

    public final void setMPasskeyChallengeResult(@Nullable PasskeyChallengeResult passkeyChallengeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399118716")) {
            iSurgeon.surgeon$dispatch("1399118716", new Object[]{this, passkeyChallengeResult});
        } else {
            this.mPasskeyChallengeResult = passkeyChallengeResult;
        }
    }

    public final void setMPasskeyCreateNativeResponse(@Nullable androidx.credentials.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "921687154")) {
            iSurgeon.surgeon$dispatch("921687154", new Object[]{this, cVar});
        } else {
            this.mPasskeyCreateNativeResponse = cVar;
        }
    }

    public final void setMPasskeyRegisterRequestBean(@Nullable PasskeyRegisterRequestBean passkeyRegisterRequestBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914690684")) {
            iSurgeon.surgeon$dispatch("914690684", new Object[]{this, passkeyRegisterRequestBean});
        } else {
            this.mPasskeyRegisterRequestBean = passkeyRegisterRequestBean;
        }
    }

    public final void setMore_action_button(@Nullable RelativeLayout relativeLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202489606")) {
            iSurgeon.surgeon$dispatch("-202489606", new Object[]{this, relativeLayout});
        } else {
            this.more_action_button = relativeLayout;
        }
    }

    public final void setNext_action_action_button_grey_text(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662272419")) {
            iSurgeon.surgeon$dispatch("-1662272419", new Object[]{this, textView});
        } else {
            this.next_action_action_button_grey_text = textView;
        }
    }

    public final void setNext_action_text(@Nullable TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-59901577")) {
            iSurgeon.surgeon$dispatch("-59901577", new Object[]{this, textView});
        } else {
            this.next_action_text = textView;
        }
    }

    public final void setPb_register_or_login_progressbar(@Nullable ProgressBar progressBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762834328")) {
            iSurgeon.surgeon$dispatch("-762834328", new Object[]{this, progressBar});
        } else {
            this.pb_register_or_login_progressbar = progressBar;
        }
    }

    public final void setReloginConfig(@Nullable ReloginConfig reloginConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238878865")) {
            iSurgeon.surgeon$dispatch("1238878865", new Object[]{this, reloginConfig});
        } else {
            this.reloginConfig = reloginConfig;
        }
    }

    public final void setSMainHandler(@Nullable Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132725751")) {
            iSurgeon.surgeon$dispatch("-2132725751", new Object[]{this, handler});
        } else {
            this.sMainHandler = handler;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-139380944")) {
            iSurgeon.surgeon$dispatch("-139380944", new Object[]{this});
            return;
        }
        Handler handler = this.sMainHandler;
        if (handler != null) {
            handler.post(new com.aliexpress.android.aeaicart.ui.e(this, 4));
        }
    }
}
