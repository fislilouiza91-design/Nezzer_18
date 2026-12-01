package com.aliexpress.sky.user.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.t;
import androidx.fragment.app.FragmentManager;
import bm.q0;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.BindPhoneParam;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.push.service.INotificationService;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.interf.ISkyUserModule$Command;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.z;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragment;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragmentV2;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyReloginFragment;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.y;
import com.aliexpress.track.TrackHelper;
import com.braintreepayments.api.PayPalPaymentIntent;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.o;
import com.iap.ac.android.common.log.ACMonitor;
import com.taobao.accs.data.Message;
import com.taobao.agoo.control.data.RegisterDO;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.MD5Util;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import o61.g0;
import o61.h0;
import xi1.b0;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyShellActivity extends SkyBaseTrackActivity implements SkyLoginRegisterGuideFragmentV3.b, s61.b, u61.a, SkySnsEmailExistLoginFragmentV2.c, SkyReloginFrameFragment.a, com.aliexpress.sky.user.ui.a, com.aliexpress.sky.user.ui.passkey.a.InterfaceC0008a, m61.d, com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String OBJECT_TAG = "SkyShellActivity";
    public boolean a;
    public long b;
    public String c;

    @Deprecated
    public String d;

    @Deprecated
    public String e;
    public String g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public String m;
    public String n;
    public String o;
    public String r;
    public LoginConfigs v;
    public LoginErrorInfo w;
    public androidx.activity.result.d<IntentSenderRequest> x;
    public n61.a y;
    public final io.reactivex.disposables.a f = new io.reactivex.disposables.a();
    public boolean l = false;
    public String p = "false";
    public String q = "";
    public final boolean s = com.aliexpress.sky.user.util.b.d();
    public boolean t = false;
    public String u = "true";

    public class a implements m61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "836209497")) {
                iSurgeon.surgeon$dispatch("836209497", new Object[]{this});
            } else {
                aj1.j.c("login_register", "user_cancel_login", null);
                SkyShellActivity.this.finish();
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1104373279")) {
                iSurgeon.surgeon$dispatch("1104373279", new Object[]{this});
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-642862619")) {
                iSurgeon.surgeon$dispatch("-642862619", new Object[]{this});
            }
        }
    }

    public class b implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1329290751")) {
                iSurgeon.surgeon$dispatch("1329290751", new Object[]{this, str, map});
            } else if ("utabtest_config".equals(str)) {
                SkyShellActivity.access$002(OrangeConfig.getInstance().getConfig(str, "use_utabtest", "false"));
            }
        }
    }

    public class c implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a(LoginConfigs loginConfigs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2069989574")) {
                iSurgeon.surgeon$dispatch("-2069989574", new Object[]{this, loginConfigs});
            } else {
                SkyShellActivity.this.v = loginConfigs;
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1264422487")) {
                iSurgeon.surgeon$dispatch("-1264422487", new Object[]{this});
            }
        }
    }

    public class d implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "450252403")) {
                return iSurgeon.surgeon$dispatch("450252403", new Object[]{this, bVar});
            }
            q0 q0Var = new q0();
            if (this.a.equals(RegisterDO.JSON_CMD_REGISTER)) {
                q0Var.b("app_phone_register");
            } else {
                q0Var.b("app_phone_signin");
            }
            try {
                JSONObject jSONObject = (JSONObject) q0Var.request();
                if (jSONObject != null && "1".equals(jSONObject.getString("data"))) {
                    c0.e(SkyShellActivity.OBJECT_TAG, "sms_whatsapp_auth_success", null);
                    return null;
                }
            } catch (GdmBaseException e) {
                dm.j.a("SkyShellActivity_OnLoginSuccess_Request_Error", e);
            }
            return null;
        }
    }

    public class e implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;
        public final /* synthetic */ LoginInfo b;

        public e(Context context, LoginInfo loginInfo) {
            this.a = context;
            this.b = loginInfo;
        }

        public final Object run(d61.f.b bVar) {
            LoginInfo loginInfo;
            ArrayList arrayList;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "986957807")) {
                return iSurgeon.surgeon$dispatch("986957807", new Object[]{this, bVar});
            }
            try {
                com.aliexpress.service.utils.l.e(SkyShellActivity.OBJECT_TAG, "saveUserLoginHistoryRecords begin", new Object[0]);
                Context context = this.a;
                if (context != null && (loginInfo = this.b) != null && x.f(loginInfo.email)) {
                    String str = loginInfo.email;
                    SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName(), 0);
                    sharedPreferences.edit().putString("loginName", str).commit();
                    String string = sharedPreferences.getString("CACHE_RECENTLY_LOGIN_NAME", "[]");
                    if (string.equals("[]")) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(str);
                        sharedPreferences.edit().putString("CACHE_RECENTLY_LOGIN_NAME", com.alibaba.sky.util.d.b(arrayList2)).commit();
                    } else {
                        try {
                            arrayList = (ArrayList) com.alibaba.sky.util.d.a(ArrayList.class, string);
                        } catch (JSONException e) {
                            com.aliexpress.service.utils.l.d(SkyShellActivity.OBJECT_TAG, e, new Object[0]);
                            dm.j.a("SkyShellActivity_ParseJson_Error", e);
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            if (arrayList.size() > 5) {
                                arrayList.remove(0);
                            }
                            if (!arrayList.contains(str)) {
                                arrayList.add(str);
                            }
                            sharedPreferences.edit().putString("CACHE_RECENTLY_LOGIN_NAME", com.alibaba.sky.util.d.b(arrayList)).commit();
                        }
                    }
                }
                com.aliexpress.service.utils.l.e(SkyShellActivity.OBJECT_TAG, "saveUserLoginHistoryRecords end", new Object[0]);
            } catch (Exception e2) {
                com.aliexpress.service.utils.l.e(SkyShellActivity.OBJECT_TAG, "saveUserLoginHistoryRecords write to db failed" + e2.toString(), new Object[0]);
                dm.j.a("SkyShellActivity_SaveUserLoginHistoryRecords_Error", e2);
            }
            return null;
        }
    }

    public class f implements m61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "754332229")) {
                iSurgeon.surgeon$dispatch("754332229", new Object[]{this});
            } else {
                aj1.j.c("login_register", "user_cancel_login", null);
                SkyShellActivity.this.finish();
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-837930573")) {
                iSurgeon.surgeon$dispatch("-837930573", new Object[]{this});
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1113909369")) {
                iSurgeon.surgeon$dispatch("1113909369", new Object[]{this});
            }
        }
    }

    static {
        OrangeConfig.getInstance().registerListener(new String[]{"utabtest_config", "login_register"}, new b(), true);
    }

    public static /* synthetic */ String access$002(String str) {
        return str;
    }

    public static void access$200(SkyShellActivity skyShellActivity) {
        skyShellActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784524068")) {
            iSurgeon.surgeon$dispatch("-1784524068", new Object[]{skyShellActivity});
        } else {
            com.aliexpress.sky.user.manager.c.c().d(skyShellActivity);
        }
    }

    public static void saveUserLoginHistoryRecords(Context context, LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194343831")) {
            iSurgeon.surgeon$dispatch("1194343831", new Object[]{context, loginInfo});
        } else {
            d61.e.b().b(new e(context, loginInfo));
        }
    }

    public static void showNotificationDialog(Activity activity) {
        IPushService serviceInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251238645")) {
            iSurgeon.surgeon$dispatch("251238645", new Object[]{activity});
            return;
        }
        INotificationService serviceInstance2 = com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class);
        if (serviceInstance2 == null || activity == null) {
            return;
        }
        boolean zIsSystemPushEnabled = serviceInstance2.isSystemPushEnabled(activity);
        com.aliexpress.service.utils.l.e(OBJECT_TAG, activity.getLocalClassName() + " showNotificationDialog,pushEnabled:" + zIsSystemPushEnabled, new Object[0]);
        if (zIsSystemPushEnabled || (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class)) == null) {
            return;
        }
        serviceInstance.showNotificationDialog();
    }

    public String assembleUrl(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2088022328") ? (String) iSurgeon.surgeon$dispatch("-2088022328", new Object[]{this, str, str2, str3}) : Uri.parse(str).buildUpon().appendQueryParameter("type", str3).appendQueryParameter("source", str2).appendQueryParameter("invitationCode", this.d).appendQueryParameter("invitationScenario", this.e).toString();
    }

    @Override // m61.d
    public void autoGetPhoneNumber(n61.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713060553")) {
            iSurgeon.surgeon$dispatch("-713060553", new Object[]{this, aVar});
            return;
        }
        try {
            this.y = aVar;
            GetPhoneNumberHintIntentRequest.builder().getClass();
            final GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest = new GetPhoneNumberHintIntentRequest(0);
            final com.google.android.gms.internal.p000authapi.i iVarA = com.google.android.gms.auth.api.identity.a.a(this);
            o.a aVarA = o.a();
            aVarA.c = new Feature[]{com.google.android.gms.internal.p000authapi.k.d};
            aVarA.a = new com.google.android.gms.common.api.internal.m() { // from class: com.google.android.gms.internal.auth-api.d
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.m
                public final void a(a.b bVar, h hVar) throws RemoteException {
                    i iVar = iVarA;
                    ((zbv) ((j) bVar).s()).zbd(new zbao(iVar, hVar), getPhoneNumberHintIntentRequest, iVar.k);
                }
            };
            aVarA.d = 1653;
            b0 b0VarB = iVarA.b(0, aVarA.a());
            com.aliexpress.module.cart.anc.engine.f fVar = new com.aliexpress.module.cart.anc.engine.f(this, 2);
            b0VarB.getClass();
            b0VarB.f(xi1.i.a, fVar);
            b0VarB.e(new com.aliexpress.framework.base.i(1));
        } catch (Exception e2) {
            dm.j.a("AutoGetPhoneNumberFailed", e2);
        }
    }

    @Override // com.aliexpress.sky.user.ui.a
    @NonNull
    public String getSelectedCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1107886593") ? (String) iSurgeon.surgeon$dispatch("-1107886593", new Object[]{this}) : this.g;
    }

    public boolean hasAliUserHistoryLoginRecords() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479056803")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1479056803", new Object[]{this})).booleanValue();
        }
        return ql.a.e().i() != null;
    }

    @Override // com.aliexpress.sky.user.ui.a
    public boolean isEnableSelectedCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-681315667") ? ((Boolean) iSurgeon.surgeon$dispatch("-681315667", new Object[]{this})).booleanValue() : this.s;
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1322432177")) {
            iSurgeon.surgeon$dispatch("-1322432177", new Object[]{this});
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = (SkyLoginOrRegisterFragment) supportFragmentManager.B("SkyLoginAndRegisterFragment");
        if (skyLoginOrRegisterFragment == null) {
            skyLoginOrRegisterFragment = new SkyLoginOrRegisterFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("forceLogin", this.h);
        bundle.putBoolean("forceLoginCanExit", this.i);
        bundle.putBoolean("forceLoginTransparent", this.j);
        bundle.putString("source", this.r);
        skyLoginOrRegisterFragment.setArguments(bundle);
        bVarA.j(2131362911, skyLoginOrRegisterFragment, "SkyLoginAndRegisterFragment");
        bVarA.o(false);
    }

    public final void l(FragmentManager fragmentManager, androidx.fragment.app.b bVar, ReloginConfig reloginConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231873683")) {
            iSurgeon.surgeon$dispatch("-231873683", new Object[]{this, fragmentManager, bVar, reloginConfig});
            return;
        }
        int i = reloginConfig.loginType;
        if ((i == 1 || i == 2) && x.f(reloginConfig.accountName) && x.f(reloginConfig.countryNum) && !reloginConfig.accountName.contains("-")) {
            reloginConfig.accountName = reloginConfig.countryNum + "-" + reloginConfig.accountName;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        reloginConfig.accountHavePassword = aEApp.getSharedPreferences(aEApp.getPackageName(), 0).getBoolean("isAccountHavePassword" + reloginConfig.accountName, true);
        SkyReloginFrameFragment skyReloginFrameFragment = (SkyReloginFrameFragment) fragmentManager.B("ReloginFrameFragment");
        if (skyReloginFrameFragment != null) {
            bVar.m(skyReloginFrameFragment);
            bVar.o(false);
        } else {
            Bundle bundle = new Bundle();
            bundle.putSerializable("relogin_key", reloginConfig);
            bVar.j(2131362911, SkyReloginFrameFragment.O2(bundle, this), "ReloginFrameFragment");
            bVar.p();
        }
    }

    public final void m() {
        q61.d dVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527209264")) {
            iSurgeon.surgeon$dispatch("-1527209264", new Object[]{this});
        } else {
            if (TextUtils.isEmpty(this.g) || (dVarC = com.aliexpress.sky.user.manager.c0.g().c()) == null || this.g.equals(dVarC.getCountryCode())) {
                return;
            }
            tg0.e.q().K(this.g, "Login");
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593929606")) {
            iSurgeon.surgeon$dispatch("-593929606", new Object[]{this});
        }
    }

    public final void o(LoginConfigs loginConfigs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377008666")) {
            iSurgeon.surgeon$dispatch("-1377008666", new Object[]{this, loginConfigs});
            return;
        }
        LoginConfigs.NewbieBenefits newbieBenefits = loginConfigs.newbieBenefits;
        if (newbieBenefits == null || newbieBenefits.getImage() == null || isFinishing() || isDestroyed()) {
            return;
        }
        String text = loginConfigs.newbieBenefits.getText();
        String subText = loginConfigs.newbieBenefits.getSubText();
        String string = getResources().getString(2131886904);
        String string2 = getResources().getString(2131890545);
        String image = loginConfigs.newbieBenefits.getImage();
        boolean zEquals = getSelectedCountryCode().equals("US");
        SkyDetainUserDialogFragment.a aVar = SkyDetainUserDialogFragment.n;
        if (zEquals) {
            SkyDetainUserDialogFragmentV2 skyDetainUserDialogFragmentV2 = new SkyDetainUserDialogFragmentV2();
            skyDetainUserDialogFragmentV2.M2(text, subText, image, string, string2);
            skyDetainUserDialogFragmentV2.J2();
            skyDetainUserDialogFragmentV2.I2(new f());
            try {
                if (getSupportFragmentManager() == null || isFinishing() || isDestroyed()) {
                    return;
                }
                skyDetainUserDialogFragmentV2.show(getSupportFragmentManager(), aVar.a());
                getApplication().getSharedPreferences(getPackageName(), 0).edit().putBoolean("CAN_SHOW_RETAIN_USER_DIALOG", false).commit();
                return;
            } catch (Exception e2) {
                dm.j.a("SkyShellActivity_ShowDetainNewUserDialog_If_Error", e2);
                return;
            }
        }
        SkyDetainUserDialogFragment skyDetainUserDialogFragment = new SkyDetainUserDialogFragment();
        skyDetainUserDialogFragment.M2(text, subText, image, string, string2);
        skyDetainUserDialogFragment.J2();
        skyDetainUserDialogFragment.I2(new a());
        try {
            if (getSupportFragmentManager() == null || isFinishing() || isDestroyed()) {
                return;
            }
            skyDetainUserDialogFragment.show(getSupportFragmentManager(), aVar.a());
            getApplication().getSharedPreferences(getPackageName(), 0).edit().putBoolean("CAN_SHOW_RETAIN_USER_DIALOG", false).commit();
        } catch (Exception e3) {
            dm.j.a("SkyShellActivity_ShowDetainNewUserDialog_Else_Error", e3);
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224628933")) {
            iSurgeon.surgeon$dispatch("224628933", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
        } else {
            super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        }
    }

    public void onAliLoginSuccess(@NonNull String str, @NonNull String str2, LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393014665")) {
            iSurgeon.surgeon$dispatch("393014665", new Object[]{this, str, str2, loginInfo});
        } else {
            saveUserLoginHistoryRecords(getApplicationContext(), loginInfo);
            onLoginSuccess(str, str2);
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseActivity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227356677")) {
            iSurgeon.surgeon$dispatch("-1227356677", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onBackPressed", new Object[0]);
        if (this.h) {
            return;
        }
        boolean z = getApplication().getSharedPreferences(getPackageName(), 0).getBoolean("CAN_SHOW_RETAIN_USER_DIALOG", true);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        boolean z2 = supportFragmentManager.B("SkyLoginAndRegisterFragment") != null;
        LoginConfigs loginConfigs = this.v;
        if (loginConfigs != null && loginConfigs.newbieBenefits != null && !this.t && z && z2 && !this.j) {
            try {
                o(loginConfigs);
                this.t = true;
                return;
            } catch (Exception e2) {
                dm.j.a("SkyShellActivity_OnBackPressed_Error", e2);
                return;
            }
        }
        if (this.w != null) {
            onLoginCancel();
            return;
        }
        int iD = supportFragmentManager.D();
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onBackPressed backStackEntryCount: " + iD, new Object[0]);
        if (iD <= 0) {
            com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onBackPressed onLoginCancel", new Object[0]);
            onLoginCancel();
        }
        super.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729922854")) {
            iSurgeon.surgeon$dispatch("-1729922854", new Object[]{this, configuration});
            return;
        }
        super.onConfigurationChanged(configuration);
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onConfigurationChanged", new Object[0]);
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onCreate(Bundle bundle) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1571448604")) {
            iSurgeon.surgeon$dispatch("1571448604", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onCreate", new Object[0]);
        te.g.h(this);
        if (!y51.c.b().a().isDebug()) {
            getWindow().addFlags(Message.FLAG_REQ_BIT2);
        }
        setContentView(2131560755);
        com.aliexpress.sky.user.util.x.e(this);
        Intent intent = getIntent();
        if (bundle != null) {
            this.b = bundle.getLong("TransactionId");
            this.c = bundle.getString("Command");
            this.g = bundle.getString("SelectedCountryCode");
            ql.a.e().z(this.g);
            this.h = bundle.getBoolean("forceLogin");
            this.i = bundle.getBoolean("forceLoginCanExit");
            this.j = bundle.getBoolean("forceLoginTransparent");
            this.k = bundle.getBoolean("forceLoginNormal");
            this.m = bundle.getString("result");
            this.n = bundle.getString("forceLoginPrePageName");
            this.o = bundle.getString("forceLoginPrePageUri");
            this.q = bundle.getString(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE);
            this.r = bundle.getString("source");
            this.u = bundle.getString("doSsoLogin", "true");
            str = "source";
        } else {
            this.b = intent.getLongExtra("TransactionId", -1L);
            this.c = intent.getStringExtra("Command");
            this.h = Boolean.parseBoolean(intent.getStringExtra("forceLogin"));
            this.i = Boolean.parseBoolean(intent.getStringExtra("forceLoginCanExit"));
            this.j = Boolean.parseBoolean(intent.getStringExtra("forceLoginTransparent"));
            this.k = Boolean.parseBoolean(intent.getStringExtra("forceLoginNormal"));
            this.m = intent.getStringExtra("result");
            this.n = intent.getStringExtra("forceLoginPrePageName");
            this.o = intent.getStringExtra("forceLoginPrePageUri");
            this.q = intent.getStringExtra(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE);
            str = "source";
            this.r = intent.getStringExtra(str);
            this.u = intent.getStringExtra("doSsoLogin") != null ? intent.getStringExtra("doSsoLogin") : "true";
        }
        if (this.h || this.i || this.j || this.k) {
            HashMap map = new HashMap();
            map.put("forceLoginPrePageName", this.n);
            map.put("forceLoginPrePageUri", this.o);
            map.put("result", this.m);
            c0.f("ForceLoginPrePageInfo", map);
        }
        this.p = intent.getStringExtra("isNeedLanding");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-392475576")) {
            iSurgeon2.surgeon$dispatch("-392475576", new Object[]{this});
        } else {
            Intent intent2 = getIntent();
            if (intent2 != null) {
                TextUtils.isEmpty(intent2.getStringExtra("scene"));
                this.d = intent2.getStringExtra("invitationCode");
                this.e = intent2.getStringExtra("invitationScenario");
            }
        }
        if (TextUtils.isEmpty(this.g)) {
            this.g = SkyConfigManager.l().n(this.s);
            ql.a.e().z(this.g);
        }
        com.aliexpress.sky.user.util.b.e();
        com.aliexpress.sky.user.manager.c.c().f(this.q);
        com.aliexpress.sky.user.manager.c.c().g(this.p);
        LoginErrorInfo loginErrorInfo = (LoginErrorInfo) intent.getSerializableExtra("loginErrorInfo");
        this.w = loginErrorInfo;
        if (loginErrorInfo != null) {
            y.f(this, loginErrorInfo, null, "Login_Register");
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1436331989")) {
                iSurgeon3.surgeon$dispatch("1436331989", new Object[]{this});
            } else {
                n();
                boolean z = this.i;
                h0 h0Var = h0.a;
                if ((!z || z.a.l() != 2 || !h0Var.c()) && hasAliUserHistoryLoginRecords()) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "856826369")) {
                        iSurgeon4.surgeon$dispatch("856826369", new Object[]{this});
                    } else {
                        com.aliexpress.sky.user.util.c cVar = com.aliexpress.sky.user.util.c.a;
                        if (cVar.b()) {
                            cVar.c(true);
                            o61.i iVarS = o61.i.s();
                            if (h0Var.c() && hasAliUserHistoryLoginRecords()) {
                                g0.a.b0("webauthn.get", null, new k(this, iVarS));
                            } else {
                                iVarS.l(this, this, null, this, this);
                            }
                        } else {
                            cVar.c(false);
                        }
                    }
                }
                int iL = z.a.l();
                boolean z2 = this.i;
                boolean z3 = z2 && (iL == 1 || iL == 2);
                boolean z4 = (this.h || z2 || this.j || this.k || hasAliUserHistoryLoginRecords() || (iL != 1 && iL != 2)) ? false : true;
                if ((z3 || z4) && h0Var.c()) {
                    o61.i.s().D("PasskeyCreateAccount");
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "2141269053")) {
                        iSurgeon5.surgeon$dispatch("2141269053", new Object[]{this});
                    } else {
                        FragmentManager supportFragmentManager = getSupportFragmentManager();
                        androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
                        SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = (SkyPasskeyCreateAccountFragment) supportFragmentManager.B("SkyPasskeyCreateAccountFragment");
                        if (skyPasskeyCreateAccountFragment == null) {
                            skyPasskeyCreateAccountFragment = new SkyPasskeyCreateAccountFragment();
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(str, this.r);
                        bundle2.putString(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, this.q);
                        bundle2.putString("isNeedLanding", this.p);
                        skyPasskeyCreateAccountFragment.setArguments(bundle2);
                        bVarA.j(2131362911, skyPasskeyCreateAccountFragment, "SkyPasskeyCreateAccountFragment");
                        bVarA.o(false);
                    }
                } else if (ISkyUserModule$Command.LOGIN.toString().equals(this.c)) {
                    com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onCreate mTransactionId: " + this.b, new Object[0]);
                    FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager2);
                    if (this.h || this.i || this.j) {
                        o61.i.s().D("Login_Register");
                        k();
                    } else if (hasAliUserHistoryLoginRecords()) {
                        ReloginConfig reloginConfigI = ql.a.e().i();
                        if (h0Var.c() && reloginConfigI.loginType == 5) {
                            o61.i.s().D("Login_Register");
                            ISurgeon iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "-1849013773")) {
                                iSurgeon6.surgeon$dispatch("-1849013773", new Object[]{this});
                            } else {
                                n();
                                FragmentManager supportFragmentManager3 = getSupportFragmentManager();
                                supportFragmentManager3.getClass();
                                androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(supportFragmentManager3);
                                SkyPasskeyReloginFragment skyPasskeyReloginFragmentP2 = (SkyPasskeyReloginFragment) supportFragmentManager3.B("SkyPasskeyReloginFragment");
                                if (skyPasskeyReloginFragmentP2 == null) {
                                    skyPasskeyReloginFragmentP2 = SkyPasskeyReloginFragment.P2(this, this);
                                }
                                bVar2.j(2131362911, skyPasskeyReloginFragmentP2, "SkyPasskeyReloginFragment");
                                bVar2.o(false);
                            }
                        } else {
                            o61.i.s().D("Relogin");
                            l(supportFragmentManager2, bVar, reloginConfigI);
                        }
                    } else {
                        o61.i.s().D("Login_Register");
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "164745513")) {
                            iSurgeon7.surgeon$dispatch("164745513", new Object[]{this, supportFragmentManager2, bVar});
                        } else if (((SkyLoginRegisterGuideBaseFragment) supportFragmentManager2.B("SkyLoginRegisterGuideFragment")) == null) {
                            SkyLoginRegisterGuideBaseFragment skyLoginRegisterGuideBaseFragmentA = s61.a.a();
                            Bundle bundle3 = new Bundle();
                            bundle3.putString(str, this.r);
                            skyLoginRegisterGuideBaseFragmentA.setArguments(bundle3);
                            bVar.j(2131362911, skyLoginRegisterGuideBaseFragmentA, "SkyLoginRegisterGuideFragment");
                            bVar.o(false);
                        }
                    }
                } else if (ISkyUserModule$Command.REGISTER.toString().equals(this.c)) {
                    o61.i.s().D("Login_Register");
                    k();
                }
            }
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-1002950043")) {
            iSurgeon8.surgeon$dispatch("-1002950043", new Object[]{this});
        } else if ("true".equals(OrangeConfig.getInstance().getConfig("ae_sky_business", "auto_get_phone_open", "false"))) {
            this.x = registerForActivityResult(new e1.e(), new com.alibaba.global.payment.ui.widgets.e(this));
        }
        com.alibaba.sky.auth.snsuser.ui.a.a.e();
        EventCenter.b().e(this, new EventType[]{EventType.build(SNSLoginView.SNS_LOGIN_SUCCESS_EVENT_NAME, SNSLoginView.SNS_LOGIN_SUCCESS_EVENT_ID)});
        EventCenter.b().e(this, new EventType[]{EventType.build("AccountEventNew", 107)});
        refreshLoginConfig(null);
        SkyConfigManager.l().z();
        OrangeConfig.getInstance().getConfig("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM");
        OrangeConfig.getInstance().getConfig("ae_sky_ui", "smsAuthoriseCountryList", "US,SA");
        OrangeConfig.getInstance().getConfig("ae_sky_business", "rsa_open", "false");
        OrangeConfig.getInstance().getConfig("ae_sky_business", "isNeedUrgePushOpen", "true");
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "900935516")) {
            iSurgeon.surgeon$dispatch("900935516", new Object[]{this});
            return;
        }
        getApplication().getSharedPreferences(getPackageName(), 0).edit().putBoolean("CAN_SHOW_RETAIN_USER_DIALOG", true).commit();
        super.onDestroy();
        this.f.dispose();
        o61.i.s().C();
        this.y = null;
        long j = this.b;
        if (k61.f.a(j) != null) {
            k61.f.c(j);
        }
        EventCenter.b().f(this);
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onDestroy", new Object[0]);
    }

    @Override // m61.d
    public void onEmailAliLoginSuccess(@Nullable LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245129999")) {
            iSurgeon.surgeon$dispatch("245129999", new Object[]{this, loginInfo});
        } else {
            onAliLoginSuccess("email", "login", loginInfo);
        }
    }

    public void onEventHandler(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746112018")) {
            iSurgeon.surgeon$dispatch("1746112018", new Object[]{this, eventBean});
            return;
        }
        if (eventBean != null && eventBean.getEventId() == 8888) {
            Object obj = eventBean.object;
            if (obj instanceof SnsLoginInfo) {
                onSnsLoginSuccess((SnsLoginInfo) obj);
                return;
            }
        }
        if (eventBean == null || eventBean.getEventId() != 107) {
            return;
        }
        finish();
    }

    public void onLoginCancel() {
        l61.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778473203")) {
            iSurgeon.surgeon$dispatch("778473203", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onLoginCancel mTransactionId: " + this.b, new Object[0]);
        StringBuilder sb = new StringBuilder();
        sb.append(this);
        sb.append(" onLoginCancel begin");
        com.aliexpress.service.utils.l.e(OBJECT_TAG, sb.toString(), new Object[0]);
        aj1.j.c("login_register", "user_cancel_login", null);
        EventCenter.b().d(EventBean.build(EventType.build("AccountEvent", 101)));
        finish();
        overridePendingTransition(0, 2130772161);
        long j = this.b;
        l61.c cVarA = k61.f.a(j);
        k61.f.c(j);
        if (cVarA instanceof l61.a) {
            l61.a aVar = (l61.a) cVarA;
            if (aVar != null) {
                aVar.onLoginCancel(null);
            }
        } else if ((cVarA instanceof l61.b) && (bVar = (l61.b) cVarA) != null) {
            bVar.d();
        }
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onLoginCancel end", new Object[0]);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3.b
    public void onLoginConfigUpdated(LoginConfigs loginConfigs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043766390")) {
            iSurgeon.surgeon$dispatch("1043766390", new Object[]{this, loginConfigs});
        } else {
            this.v = loginConfigs;
            n();
        }
    }

    @Override // s61.b
    public void onLoginFragmentAliLoginSuccess(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315019828")) {
            iSurgeon.surgeon$dispatch("-1315019828", new Object[]{this, loginInfo});
        } else {
            onAliLoginSuccess("email", "login", loginInfo);
        }
    }

    @Override // u61.a
    public void onLoginFragmentBackBtnClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87048650")) {
            iSurgeon.surgeon$dispatch("87048650", new Object[]{this});
        } else {
            onBackPressed();
        }
    }

    @Override // u61.a
    public void onLoginFragmentCloseBtnClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146297225")) {
            iSurgeon.surgeon$dispatch("146297225", new Object[]{this});
        } else {
            onLoginCancel();
        }
    }

    @Override // u61.a
    public void onLoginFragmentRegisterBtnClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-480000370")) {
            iSurgeon.surgeon$dispatch("-480000370", new Object[]{this});
        }
    }

    @Override // u61.a
    public void onLoginFragmentSnsLoginSuccess(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850771312")) {
            iSurgeon.surgeon$dispatch("-1850771312", new Object[]{this, snsLoginInfo});
        } else {
            onSnsLoginSuccess(snsLoginInfo);
        }
    }

    @Override // m61.d
    public void onLoginRegisterCloseBtnClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156356060")) {
            iSurgeon.surgeon$dispatch("1156356060", new Object[]{this});
        } else {
            onBackPressed();
        }
    }

    public void onLoginRegisterFragmentEmailRegisterSuccess(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-366364435")) {
            iSurgeon.surgeon$dispatch("-366364435", new Object[]{this, loginInfo});
        } else {
            m();
            onAliLoginSuccess("email", RegisterDO.JSON_CMD_REGISTER, loginInfo);
        }
    }

    @Override // m61.d
    public void onLoginRegisterFragmentSnsLoginSuccess(@NonNull SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140650899")) {
            iSurgeon.surgeon$dispatch("1140650899", new Object[]{this, snsLoginInfo});
        } else {
            onSnsLoginSuccess(snsLoginInfo);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3.b
    public void onLoginRegisterGuideCloseBtnClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015018814")) {
            iSurgeon.surgeon$dispatch("-1015018814", new Object[]{this});
        } else {
            onLoginCancel();
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3.b
    public void onLoginRegisterGuideRegisterBtnClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1284548939")) {
            iSurgeon.surgeon$dispatch("-1284548939", new Object[]{this});
        } else {
            com.aliexpress.sky.user.util.b0.a(getSupportFragmentManager(), "SkyLoginRegisterGuideFragment", new SkyLoginOrRegisterFragment(), 2131362911, "SkyLoginAndRegisterFragment", "");
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3.b
    public void onLoginRegisterGuideSnsLoginSuccess(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133889417")) {
            iSurgeon.surgeon$dispatch("2133889417", new Object[]{this, snsLoginInfo});
            return;
        }
        if (snsLoginInfo != null && snsLoginInfo.newSnsRegister) {
            m();
        }
        onSnsLoginSuccess(snsLoginInfo);
    }

    public void onLoginSuccess(@NonNull String str, @NonNull String str2) {
        LoginInfo loginInfoI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-571939986")) {
            iSurgeon.surgeon$dispatch("-571939986", new Object[]{this, str, str2});
            return;
        }
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onLoginSuccess mTransactionId: " + this.b, new Object[0]);
        StringBuilder sb = new StringBuilder();
        sb.append(this);
        sb.append(" onLoginSuccess begin");
        com.aliexpress.service.utils.l.e(OBJECT_TAG, sb.toString(), new Object[0]);
        if (str2.equals(RegisterDO.JSON_CMD_REGISTER)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1969313910")) {
                iSurgeon2.surgeon$dispatch("1969313910", new Object[]{this, str});
            } else if (!"passkey".equals(str)) {
                if (!"sns".equals(str)) {
                    AEApp aEApp = com.aidc.immortal.a.a;
                    if (1 != aEApp.getSharedPreferences(aEApp.getPackageName(), 0).getInt("SKY_PASSWORD_MOVE_TO_END", 0) || "passkey".equals(str)) {
                        new Handler(getMainLooper()).post(new m(this));
                    }
                } else if (!SkyConfigManager.l().v(str, this.q, this.g)) {
                    new Handler(getMainLooper()).post(new l(this));
                }
            }
            if (SkyConfigManager.l().v(str, this.q, this.g)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1882881632")) {
                    iSurgeon3.surgeon$dispatch("1882881632", new Object[]{this});
                } else {
                    Intent intent = new Intent((Context) this, (Class<?>) SkyBindPhoneActivity.class);
                    BindPhoneParam bindPhoneParam = new BindPhoneParam();
                    bindPhoneParam.countryCode = this.g;
                    intent.putExtra("bindPhoneParam", (Serializable) bindPhoneParam);
                    startActivity(intent);
                }
            }
        }
        try {
            if (str.equals("mobile") || str.equals("email")) {
                if (str2.equals(RegisterDO.JSON_CMD_REGISTER)) {
                    TrackHelper.r(str);
                } else {
                    TrackHelper.p(str);
                }
                TrackHelper.l(MD5Util.md5(String.valueOf(pl.a.h().i().memberSeq)));
                TrackHelper.m();
            }
        } catch (Exception unused) {
            aj1.j.g("SKY_FirebaseAnalytics", null);
        }
        try {
            if (this.a) {
                d61.e.b().b(new d(str2));
            }
            try {
                String selectedCountryCode = getSelectedCountryCode();
                String strB = com.aliexpress.sky.user.util.b.b();
                if (!TextUtils.isEmpty(selectedCountryCode) && !TextUtils.isEmpty(strB) && strB.contains(selectedCountryCode)) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1556243419")) {
                        iSurgeon4.surgeon$dispatch("1556243419", new Object[0]);
                    } else {
                        x61.c cVar = x61.c.a;
                        String strA = cVar.a();
                        if (x.f(strA)) {
                            cVar.b("");
                            d61.e.b().b(new n(strA));
                        }
                    }
                }
            } catch (Exception e2) {
                dm.j.a("SkyShellActivity_OnLoginSuccess_UpdatePermission_Error", e2);
            }
            if (TextUtils.isEmpty(this.e) || !x.a(this.e, "socialFission")) {
                finish();
                overridePendingTransition(0, 2130772161);
            } else {
                q61.h hVarH = com.aliexpress.sky.user.manager.c0.g().h();
                if (hVarH != null) {
                    hVarH.k(this, assembleUrl("https://sale.aliexpress.com/referral_register_success.htm", str, str2));
                }
            }
            long j = this.b;
            l61.c cVarA = k61.f.a(j);
            k61.f.c(j);
            com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onLoginSuccess callback: " + cVarA, new Object[0]);
            try {
                loginInfoI = pl.a.h().i();
            } catch (SkyNeedLoginException e3) {
                com.aliexpress.service.utils.l.d("", e3, new Object[0]);
                dm.j.a("SkyShellActivity_OnLoginSuccess_GetLoginInfo_Error", e3);
                loginInfoI = null;
            }
            if (loginInfoI != null) {
                SkyConfigManager.l().k(loginInfoI, Boolean.valueOf(true ^ "false".equals(this.u)));
            }
            if (cVarA != null) {
                if (cVarA instanceof l61.a) {
                    l61.a aVar = (l61.a) cVarA;
                    if (loginInfoI != null) {
                        aVar.onLoginSuccess(loginInfoI, null);
                    } else {
                        aVar.onLoginCancel(null);
                    }
                } else if (cVarA instanceof l61.b) {
                    l61.b bVar = (l61.b) cVarA;
                    if (loginInfoI == null) {
                        bVar.d();
                    } else if (RegisterDO.JSON_CMD_REGISTER.equals(str2)) {
                        bVar.a(loginInfoI);
                    } else {
                        bVar.onLoginSuccess(loginInfoI, null);
                    }
                }
            }
            if (RegisterDO.JSON_CMD_REGISTER.equals(str2)) {
                Toast.makeText((Context) this, 2131891060, 0).show();
                EventCenter.b().d(EventBean.build(EventType.build("AEMemberRegisterEventForDownGrade", 106), getSelectedCountryCode()));
            }
            if (this.l) {
                EventCenter.b().d(EventBean.build(EventType.build("AccountEventNew", 100), "needOpenPushUrgeOpenPage"));
                showNotificationDialog(this);
            } else {
                EventCenter.b().d(EventBean.build(EventType.build("AccountEventNew", 100)));
            }
        } catch (Exception e4) {
            com.aliexpress.service.utils.l.b(OBJECT_TAG, " onLoginSuccess error", e4, new Object[0]);
            dm.j.a("SkyShellActivity_OnLoginSuccess_Method_Error", e4);
        }
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onLoginSuccess end", new Object[0]);
    }

    @Override // com.aliexpress.sky.user.ui.passkey.a.InterfaceC0008a
    public void onPasskeyCreateAccountSuccess(@NonNull LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "100789773")) {
            iSurgeon.surgeon$dispatch("100789773", new Object[]{this, loginInfo});
        } else {
            onShellPasskeyCreateAccountSuccess(loginInfo);
        }
    }

    @Override // m61.d
    public void onPasskeyLoginSuccess(@Nullable LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1086163227")) {
            iSurgeon.surgeon$dispatch("-1086163227", new Object[]{this, loginInfo});
        } else {
            onAliLoginSuccess("passkey", "login", loginInfo);
        }
    }

    @Override // m61.d
    public void onPhoneAliLoginSuccess(@Nullable LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197885409")) {
            iSurgeon.surgeon$dispatch("197885409", new Object[]{this, loginInfo});
        } else {
            onAliLoginSuccess("mobile", "login", loginInfo);
        }
    }

    @Override // m61.d
    public void onPhoneRegisterSuccess(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "261924889")) {
            iSurgeon.surgeon$dispatch("261924889", new Object[]{this, loginInfo});
        } else {
            m();
            onAliLoginSuccess("mobile", RegisterDO.JSON_CMD_REGISTER, loginInfo);
        }
    }

    @Override // m61.d
    public void onRegisterEmailFragmentRegisterSuccess(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77290924")) {
            iSurgeon.surgeon$dispatch("-77290924", new Object[]{this, loginInfo});
        } else {
            m();
            onAliLoginSuccess("email", RegisterDO.JSON_CMD_REGISTER, loginInfo);
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity
    public void onResume() {
        ReloginConfig reloginConfigI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349423591")) {
            iSurgeon.surgeon$dispatch("1349423591", new Object[]{this});
            return;
        }
        super.onResume();
        if (ql.a.e().l() && (reloginConfigI = ql.a.e().i()) != null && reloginConfigI.loginType == 5) {
            try {
                onPasskeyLoginSuccess(ql.a.e().g());
            } catch (SkyNeedLoginException e2) {
                dm.j.a("SkyShellOnResume", e2);
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625731581")) {
            iSurgeon.surgeon$dispatch("1625731581", new Object[]{this, bundle});
            return;
        }
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onSaveInstanceState", new Object[0]);
        bundle.putLong("TransactionId", this.b);
        bundle.putString("Command", this.c);
        bundle.putString("SelectedCountryCode", this.g);
        bundle.putBoolean("forceLogin", this.h);
        bundle.putBoolean("forceLogin", this.h);
        bundle.putBoolean("forceLoginCanExit", this.i);
        bundle.putBoolean("forceLoginTransparent", this.j);
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
    }

    public void onShellPasskeyCreateAccountSuccess(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943759301")) {
            iSurgeon.surgeon$dispatch("-943759301", new Object[]{this, loginInfo});
            return;
        }
        if (loginInfo == null) {
            return;
        }
        m();
        if (!PayPalPaymentIntent.ORDER.equals(this.q) && !SkyConfigManager.l().v("passkey", this.q, this.g)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1070918790")) {
                iSurgeon2.surgeon$dispatch("1070918790", new Object[]{this});
            } else {
                Intent intent = new Intent((Context) this, (Class<?>) SkyPasskeyBindActivity.class);
                intent.putExtra("selectedCountryCode", this.g);
                intent.putExtra("isNeedLanding", this.p);
                intent.putExtra("source", this.r);
                intent.putExtra(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, this.q);
                startActivity(intent);
            }
        }
        onAliLoginSuccess("passkey", RegisterDO.JSON_CMD_REGISTER, loginInfo);
    }

    @Override // m61.d
    public void onSmsLoginVerifySuccess(@Nullable LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205220467")) {
            iSurgeon.surgeon$dispatch("205220467", new Object[]{this, loginInfo});
        } else {
            onAliLoginSuccess("mobile", "login", loginInfo);
        }
    }

    @Override // m61.d
    public void onSmsRadioClicked(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077563427")) {
            iSurgeon.surgeon$dispatch("2077563427", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a = z;
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2.c
    public void onSnsEmailExistLoginFragmentAliLoginSuccess(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112356251")) {
            iSurgeon.surgeon$dispatch("2112356251", new Object[]{this, loginInfo});
        } else {
            onAliLoginSuccess("email", "login", loginInfo);
        }
    }

    public void onSnsEmailExistLoginFragmentSnsLoginSuccess(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866644767")) {
            iSurgeon.surgeon$dispatch("1866644767", new Object[]{this, snsLoginInfo});
            return;
        }
        if (snsLoginInfo != null && snsLoginInfo.newSnsRegister) {
            m();
        }
        onSnsLoginSuccess(snsLoginInfo);
    }

    public void onSnsLoginSuccess(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607365753")) {
            iSurgeon.surgeon$dispatch("607365753", new Object[]{this, snsLoginInfo});
            return;
        }
        if (snsLoginInfo == null) {
            return;
        }
        if (snsLoginInfo.newSnsRegister) {
            m();
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131887093));
        }
        this.l = SkyConfigManager.l().w(this.q) && !snsLoginInfo.newSnsRegister;
        onLoginSuccess("sns", (snsLoginInfo.newRegister || snsLoginInfo.newSnsRegister) ? RegisterDO.JSON_CMD_REGISTER : "login");
    }

    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044729804")) {
            iSurgeon.surgeon$dispatch("-2044729804", new Object[]{this});
            return;
        }
        super.onStart();
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onStart", new Object[0]);
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438635598")) {
            iSurgeon.surgeon$dispatch("-1438635598", new Object[]{this});
            return;
        }
        try {
            super.onStop();
        } catch (Exception e2) {
            dm.j.a("SkyShellActivity_OnStop_Error", e2);
        }
        com.aliexpress.service.utils.l.e(OBJECT_TAG, this + " onStop", new Object[0]);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment.a
    public void onSwitchToLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1075249852")) {
            iSurgeon.surgeon$dispatch("1075249852", new Object[]{this});
        } else {
            n();
            k();
        }
    }

    public void refreshLoginConfig(LoginConfigs loginConfigs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "255530679")) {
            iSurgeon.surgeon$dispatch("255530679", new Object[]{this, loginConfigs});
            return;
        }
        if (loginConfigs != null) {
            this.v = loginConfigs;
            return;
        }
        try {
            SkyConfigManager.l().q(true, getSelectedCountryCode(), new c());
        } catch (Exception e2) {
            dm.j.a("SkyShellActivity_RefreshLoginConfig_Error", e2);
        }
    }

    @Override // com.aliexpress.sky.user.ui.a
    public void setSelectedCountryCode(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689943383")) {
            iSurgeon.surgeon$dispatch("1689943383", new Object[]{this, str});
        } else {
            this.g = str;
            ql.a.e().z(this.g);
        }
    }

    @Override // s61.b
    public void onLoginFragmentAliLoginSuccess(LoginInfo loginInfo, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "276214422")) {
            iSurgeon.surgeon$dispatch("276214422", new Object[]{this, loginInfo, str});
            return;
        }
        onAliLoginSuccess(str, "login", loginInfo);
        if (loginInfo.isAccountHavaPasskey) {
            return;
        }
        h0 h0Var = h0.a;
        if (!h0Var.c() || h0Var.b()) {
            return;
        }
        Intent intent = new Intent((Context) this, (Class<?>) SkyCreatePasskeyActivity.class);
        if ("email".equals(str)) {
            intent.putExtra("create_passkey_type", "create_passkey_after_login_email");
            startActivity(intent);
        } else if ("mobile".equals(str)) {
            intent.putExtra("create_passkey_type", "create_passkey_after_login_phone");
            startActivity(intent);
        }
    }
}
