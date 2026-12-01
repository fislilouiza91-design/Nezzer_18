package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import com.aliexpress.sky.user.widgets.SkySnsGuideView;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.Serializable;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 '2\u00020\u0001:\u0004()*+B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ5\u0010\u0017\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0019j\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011`\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u001f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006,"}, d2 = {"Lcom/aliexpress/sky/user/ui/newloginandregister/view/SNSLoginView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/l;", "onDetachedFromWindow", "()V", "Landroid/widget/TextView;", "getMoreOptionView", "()Landroid/widget/TextView;", "getAgreementView", "Landroid/app/Activity;", "activity", "", DictionaryKeys.V2_PAGENAME, "Lcom/aliexpress/sky/user/ui/newloginandregister/view/SNSLoginView$b;", "countryCodeProvider", "Lcom/aliexpress/sky/user/ui/newloginandregister/view/SNSLoginView$d;", "loginCallback", "setup", "(Landroid/app/Activity;Ljava/lang/String;Lcom/aliexpress/sky/user/ui/newloginandregister/view/SNSLoginView$b;Lcom/aliexpress/sky/user/ui/newloginandregister/view/SNSLoginView$d;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "buildLoginParam", "()Ljava/util/HashMap;", "getCountryCode", "()Ljava/lang/String;", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "getSMainHandler", "()Landroid/os/Handler;", "setSMainHandler", "(Landroid/os/Handler;)V", "sMainHandler", "Companion", "a", "b", "c", "d", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSNSLoginView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SNSLoginView.kt\ncom/aliexpress/sky/user/ui/newloginandregister/view/SNSLoginView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1864#2,3:456\n1#3:459\n*S KotlinDebug\n*F\n+ 1 SNSLoginView.kt\ncom/aliexpress/sky/user/ui/newloginandregister/view/SNSLoginView\n*L\n183#1:456,3\n*E\n"})
public final class SNSLoginView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int SNS_LOGIN_SUCCESS_EVENT_ID = 8888;

    @NotNull
    public static final String SNS_LOGIN_SUCCESS_EVENT_NAME = "SNS_LOGIN_EVENT";

    @NotNull
    public final ArrayList a;

    @NotNull
    public final ViewGroup b;

    @NotNull
    public final TextView c;

    @NotNull
    public final TextView d;

    @NotNull
    public String e;

    @Nullable
    public final c f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Handler sMainHandler;

    @Nullable
    public String h;

    @Nullable
    public Activity i;

    @Nullable
    public d j;

    @Nullable
    public b k;

    public interface b {
        @NotNull
        String getSelectedCountryCode();
    }

    public final class c implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public static void a(SNSLoginView sNSLoginView, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "178646403")) {
                iSurgeon.surgeon$dispatch("178646403", new Object[]{str, sNSLoginView});
            } else {
                if (TextUtils.isEmpty(str) || !kotlin.text.w.u(str, "AEMemberTermAndConditionsWebVCUserConfirmed", false)) {
                    return;
                }
                z0.d.c().f(sNSLoginView.f);
                SNSLoginView.access$onH5ToNativeEvent(sNSLoginView, str);
            }
        }

        @Nullable
        public final z0.c onEvent(int i, @NotNull z0.a aVar, @NotNull Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "613397347")) {
                return (z0.c) iSurgeon.surgeon$dispatch("613397347", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i != 3005) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.String");
            SNSLoginView sNSLoginView = SNSLoginView.this;
            sNSLoginView.getSMainHandler().post(new ca.b((String) obj, sNSLoginView, 1));
            return null;
        }
    }

    public interface d {
        void a(@NotNull String str);

        void b(@NotNull String str, @Nullable SnsLoginInfo snsLoginInfo);

        void c(@NotNull String str);

        void d(@NotNull String str, @Nullable LoginErrorInfo loginErrorInfo);
    }

    public static final class e implements SkySnsGuideView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // com.aliexpress.sky.user.widgets.SkySnsGuideView.a
        public final void a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1948391101")) {
                iSurgeon.surgeon$dispatch("1948391101", new Object[]{this, str});
                return;
            }
            kotlin.jvm.internal.i.f(str, "snsName");
            SNSLoginView sNSLoginView = SNSLoginView.this;
            r61.b.p(str, sNSLoginView.h);
            z0.d.c().f(sNSLoginView.f);
            sNSLoginView.e = str;
            d dVar = sNSLoginView.j;
            if (dVar != null) {
                dVar.a(str);
            }
            if (SNSLoginView.access$navToAgreement(sNSLoginView)) {
                return;
            }
            sNSLoginView.d(sNSLoginView.i, str);
        }
    }

    public static final class f implements tl.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;
        public final /* synthetic */ Activity c;

        public f(String str, Activity activity) {
            this.b = str;
            this.c = activity;
        }

        public final void a(@Nullable LoginErrorInfo loginErrorInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1897454582")) {
                iSurgeon.surgeon$dispatch("1897454582", new Object[]{this, loginErrorInfo});
                return;
            }
            SNSLoginView sNSLoginView = SNSLoginView.this;
            d dVar = sNSLoginView.j;
            if (dVar != null) {
                dVar.d(this.b, loginErrorInfo);
            }
            FragmentActivity fragmentActivity = this.c;
            if (loginErrorInfo != null && loginErrorInfo.err_code == 700005 && (fragmentActivity instanceof FragmentActivity)) {
                com.aliexpress.sky.user.util.h.f(fragmentActivity, loginErrorInfo.err_msg);
                return;
            }
            if (loginErrorInfo != null && loginErrorInfo.err_code == 60002 && (fragmentActivity instanceof FragmentActivity)) {
                FragmentActivity fragmentActivity2 = fragmentActivity;
                if (fragmentActivity2.getSupportFragmentManager() != null) {
                    com.aliexpress.sky.user.util.v.b(fragmentActivity2.getSupportFragmentManager());
                    return;
                }
                return;
            }
            Intent intent = new Intent(sNSLoginView.getContext(), (Class<?>) SkyShellActivity.class);
            intent.putExtra("loginErrorInfo", (Serializable) loginErrorInfo);
            if (fragmentActivity != null) {
                fragmentActivity.startActivity(intent);
            }
        }

        public final void b(@Nullable SnsLoginInfo snsLoginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1430829552")) {
                iSurgeon.surgeon$dispatch("1430829552", new Object[]{this, snsLoginInfo});
                return;
            }
            SNSLoginView sNSLoginView = SNSLoginView.this;
            d dVar = sNSLoginView.j;
            if (dVar != null) {
                dVar.b(this.b, snsLoginInfo);
            }
            Context context = sNSLoginView.getContext();
            kotlin.jvm.internal.i.e(context, "context");
            SNSLoginView.access$onLoginSuccess(sNSLoginView, context, snsLoginInfo);
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2088745134")) {
                iSurgeon.surgeon$dispatch("-2088745134", new Object[]{this});
                return;
            }
            d dVar = SNSLoginView.this.j;
            if (dVar != null) {
                dVar.c(this.b);
            }
        }
    }

    public static final class g implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        public final void a(@Nullable LoginConfigs loginConfigs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "896568047")) {
                iSurgeon.surgeon$dispatch("896568047", new Object[]{this, loginConfigs});
                return;
            }
            SNSLoginView sNSLoginView = SNSLoginView.this;
            if (sNSLoginView.isAttachedToWindow()) {
                sNSLoginView.c();
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-156196002")) {
                iSurgeon.surgeon$dispatch("-156196002", new Object[]{this});
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public SNSLoginView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(SNSLoginView sNSLoginView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068342180")) {
            iSurgeon.surgeon$dispatch("1068342180", new Object[]{sNSLoginView, view});
        } else if (sNSLoginView.i != null) {
            k61.o.c().u(sNSLoginView.i);
        }
    }

    public static final void access$navTo(SNSLoginView sNSLoginView, Context context, String str) {
        sNSLoginView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440372997")) {
            iSurgeon.surgeon$dispatch("-1440372997", new Object[]{sNSLoginView, context, str});
            return;
        }
        Activity activity = sNSLoginView.i;
        if (activity != null) {
            Nav.d(activity).z(str);
        }
    }

    public static final boolean access$navToAgreement(SNSLoginView sNSLoginView) {
        Activity activity;
        PackageManager packageManager;
        sNSLoginView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "522874573")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("522874573", new Object[]{sNSLoginView})).booleanValue();
        }
        try {
            q61.b bVarA = com.aliexpress.sky.user.manager.c0.g().a();
            String countryCode = sNSLoginView.getCountryCode();
            String strB = com.aliexpress.sky.user.util.b.b();
            String language = bVarA.m().getLanguage();
            if (!TextUtils.isEmpty(countryCode) && !TextUtils.isEmpty(strB)) {
                kotlin.jvm.internal.i.e(strB, "orangeCountry");
                if (kotlin.text.w.u(strB, countryCode, false)) {
                    z0.d.c().a(sNSLoginView.f);
                    String str = "https://www.aliexpress.com/p/app-register-terms-conditions/index.html?countryCode=" + countryCode + "&locale=" + com.aliexpress.sky.user.util.k.a(language);
                    q61.h hVarH = com.aliexpress.sky.user.manager.c0.g().h();
                    if (hVarH != null) {
                        hVarH.k(sNSLoginView.i, str);
                    } else {
                        Intent intent = new Intent();
                        intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
                        intent.setData(Uri.parse(str));
                        Activity activity2 = sNSLoginView.i;
                        if (((activity2 == null || (packageManager = activity2.getPackageManager()) == null) ? null : intent.resolveActivity(packageManager)) != null && (activity = sNSLoginView.i) != null) {
                            activity.startActivity(intent);
                        }
                    }
                    return true;
                }
            }
        } catch (Exception e2) {
            dm.j.a("SNSLoginView_NavToAgreement_Error", e2);
        }
        return false;
    }

    public static final void access$onH5ToNativeEvent(SNSLoginView sNSLoginView, String str) {
        sNSLoginView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716734365")) {
            iSurgeon.surgeon$dispatch("-716734365", new Object[]{sNSLoginView, str});
            return;
        }
        Activity activity = sNSLoginView.i;
        if (activity != null) {
            sNSLoginView.d(activity, sNSLoginView.e);
            x61.c.a.b(str);
        }
    }

    public static final void access$onLoginSuccess(SNSLoginView sNSLoginView, Context context, SnsLoginInfo snsLoginInfo) {
        Object obj;
        q61.d dVarC;
        sNSLoginView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560454625")) {
            iSurgeon.surgeon$dispatch("560454625", new Object[]{sNSLoginView, context, snsLoginInfo});
            return;
        }
        try {
            obj = Result.constructor-impl(pl.a.h().i());
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        LoginInfo loginInfo = (LoginInfo) obj;
        if (loginInfo == null) {
            return;
        }
        SkyShellActivity.saveUserLoginHistoryRecords(context, loginInfo);
        String countryCode = sNSLoginView.getCountryCode();
        if (!TextUtils.isEmpty(countryCode) && (dVarC = com.aliexpress.sky.user.manager.c0.g().c()) != null && !kotlin.jvm.internal.i.a(countryCode, dVarC.getCountryCode())) {
            tg0.e.q().K(countryCode, "Login");
        }
        EventCenter.b().d(EventBean.build(EventType.build(SNS_LOGIN_SUCCESS_EVENT_NAME, SNS_LOGIN_SUCCESS_EVENT_ID), snsLoginInfo));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1110520251")) {
            iSurgeon2.surgeon$dispatch("-1110520251", new Object[]{sNSLoginView});
            return;
        }
        x61.c cVar = x61.c.a;
        String strA = cVar.a();
        if (com.aliexpress.service.utils.x.f(strA)) {
            cVar.b("");
            d61.e.b().b(new a(strA));
        }
    }

    public static Object b(String str, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493318619")) {
            return iSurgeon.surgeon$dispatch("1493318619", new Object[]{str, eVar});
        }
        bm.s0 s0Var = new bm.s0();
        JSONObject object = JSON.parseObject(str);
        String string = object.getJSONObject(RemoteMessageConst.MessageBody.PARAM) == null ? "" : object.getJSONObject(RemoteMessageConst.MessageBody.PARAM).getString("requests");
        HashMap map = new HashMap();
        if (com.aliexpress.service.utils.x.f(string)) {
            kotlin.jvm.internal.i.e(string, "requestsStr");
            map.put("requests", string);
        } else {
            map.put("requests", "");
        }
        try {
            s0Var.b(string);
            if (s0Var.request() == null) {
                return null;
            }
            com.aliexpress.sky.user.util.c0.o("NSUserAdsPermissionRequest", "SkyUserAdsPermissionSuccess", map);
            return null;
        } catch (Exception unused) {
            com.aliexpress.sky.user.util.c0.o("NSUserAdsPermissionRequest", "SkyUserAdsPermissionFailure", map);
            return null;
        }
    }

    private final String getCountryCode() {
        String selectedCountryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1754297144")) {
            return (String) iSurgeon.surgeon$dispatch("1754297144", new Object[]{this});
        }
        b bVar = this.k;
        if (bVar != null && (selectedCountryCode = bVar.getSelectedCountryCode()) != null) {
            return selectedCountryCode;
        }
        String strN = SkyConfigManager.l().n(false);
        kotlin.jvm.internal.i.e(strN, "getInstance()\n          …mmendedCountryCode(false)");
        return strN;
    }

    @NotNull
    public final HashMap<String, String> buildLoginParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2032873894")) {
            return (HashMap) iSurgeon.surgeon$dispatch("2032873894", new Object[]{this});
        }
        HashMap<String, String> map = new HashMap<>();
        map.put(com.huawei.hms.support.feature.result.CommonConstant.KEY_COUNTRY_CODE, getCountryCode());
        return map;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72604233")) {
            iSurgeon.surgeon$dispatch("-72604233", new Object[]{this});
            return;
        }
        List<String> listS = SkyConfigManager.l().s(SkyConfigManager.l().o());
        kotlin.jvm.internal.i.e(listS, "getInstance()\n          …getInstance().snsConfigs)");
        boolean zIsEmpty = listS.isEmpty();
        ViewGroup viewGroup = this.b;
        if (zIsEmpty) {
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        int i = 0;
        for (Object obj : this.a) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            SkySnsGuideView skySnsGuideView = (SkySnsGuideView) obj;
            if (listS.size() <= i || i >= 3) {
                skySnsGuideView.setVisibility(8);
            } else {
                skySnsGuideView.setVisibility(0);
                if (kotlin.jvm.internal.i.a(getCountryCode(), "US")) {
                    String str = listS.get(i);
                    kotlin.jvm.internal.i.e(str, "snsList[index]");
                    skySnsGuideView.setSnsNameColorful(str);
                } else {
                    String str2 = listS.get(i);
                    kotlin.jvm.internal.i.e(str2, "snsList[index]");
                    skySnsGuideView.setSnsName(str2);
                }
                skySnsGuideView.setSnsClickListener(new e());
            }
            i = i2;
        }
    }

    public final void d(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519000573")) {
            iSurgeon.surgeon$dispatch("-1519000573", new Object[]{this, str, activity});
        } else {
            pl.a.h().z(activity, str, buildLoginParam(), new DefaultSnsContextProvider(this.h), new f(str, activity));
        }
    }

    @NotNull
    public final TextView getAgreementView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "293879984") ? (TextView) iSurgeon.surgeon$dispatch("293879984", new Object[]{this}) : this.c;
    }

    @NotNull
    public final TextView getMoreOptionView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1261113188") ? (TextView) iSurgeon.surgeon$dispatch("1261113188", new Object[]{this}) : this.d;
    }

    @NotNull
    public final Handler getSMainHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1163735803") ? (Handler) iSurgeon.surgeon$dispatch("-1163735803", new Object[]{this}) : this.sMainHandler;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022523510")) {
            iSurgeon.surgeon$dispatch("-2022523510", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            z0.d.c().f(this.f);
        }
    }

    public final void setSMainHandler(@NotNull Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481718341")) {
            iSurgeon.surgeon$dispatch("481718341", new Object[]{this, handler});
        } else {
            kotlin.jvm.internal.i.f(handler, "<set-?>");
            this.sMainHandler = handler;
        }
    }

    public final void setup(@Nullable Activity activity, @Nullable String pageName, @Nullable b countryCodeProvider, @Nullable d loginCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1971222699")) {
            iSurgeon.surgeon$dispatch("1971222699", new Object[]{this, activity, pageName, countryCodeProvider, loginCallback});
            return;
        }
        this.i = activity;
        this.h = pageName;
        this.j = loginCallback;
        this.k = countryCodeProvider;
        String countryCode = getCountryCode();
        if (kotlin.text.w.E(countryCode)) {
            return;
        }
        SkyConfigManager.l().q(true, countryCode, new g());
    }

    public /* synthetic */ SNSLoginView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SNSLoginView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Spannable spannable;
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.e = "";
        this.sMainHandler = new Handler();
        View.inflate(context, 2131560822, this);
        View viewFindViewById = findViewById(2131366508);
        kotlin.jvm.internal.i.e(viewFindViewById, "this.findViewById(R.id.ssgv_sns_view_1)");
        arrayList.add(viewFindViewById);
        View viewFindViewById2 = findViewById(2131366509);
        kotlin.jvm.internal.i.e(viewFindViewById2, "this.findViewById(R.id.ssgv_sns_view_2)");
        arrayList.add(viewFindViewById2);
        View viewFindViewById3 = findViewById(2131366510);
        kotlin.jvm.internal.i.e(viewFindViewById3, "this.findViewById(R.id.ssgv_sns_view_3)");
        arrayList.add(viewFindViewById3);
        View viewFindViewById4 = findViewById(2131366511);
        kotlin.jvm.internal.i.e(viewFindViewById4, "this.findViewById(R.id.ssgv_sns_view_4)");
        arrayList.add(viewFindViewById4);
        View viewFindViewById5 = findViewById(2131366512);
        kotlin.jvm.internal.i.e(viewFindViewById5, "this.findViewById(R.id.ssgv_sns_view_5)");
        arrayList.add(viewFindViewById5);
        View viewFindViewById6 = findViewById(2131364862);
        kotlin.jvm.internal.i.e(viewFindViewById6, "this.findViewById(R.id.ll_sns_btns_list)");
        this.b = (ViewGroup) viewFindViewById6;
        View viewFindViewById7 = findViewById(2131367036);
        kotlin.jvm.internal.i.e(viewFindViewById7, "this.findViewById(R.id.tv_agreement)");
        TextView textView = (TextView) viewFindViewById7;
        this.c = textView;
        View viewFindViewById8 = findViewById(2131367600);
        kotlin.jvm.internal.i.e(viewFindViewById8, "this.findViewById(R.id.tv_more_option)");
        TextView textView2 = (TextView) viewFindViewById8;
        this.d = textView2;
        c();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591066267")) {
            iSurgeon.surgeon$dispatch("591066267", new Object[]{this});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "309208417")) {
                spannable = (Spannable) iSurgeon2.surgeon$dispatch("309208417", new Object[]{this});
            } else {
                String string = getContext().getString(2131886914);
                kotlin.jvm.internal.i.e(string, "context.getString(R.stri…stration_legal_agreement)");
                String string2 = getContext().getString(2131886900);
                kotlin.jvm.internal.i.e(string2, "context.getString(R.stri…p_registration_agreement)");
                String string3 = getContext().getString(2131886917);
                kotlin.jvm.internal.i.e(string3, "context.getString(R.stri…gistration_privacypolicy)");
                String strC = com.aliexpress.sky.user.util.b0.c();
                kotlin.jvm.internal.i.e(strC, "buildPrivacyLink(SkyUserConstants.MEMBERSHIP)");
                String strD = com.aliexpress.sky.user.util.b0.d(getCountryCode());
                kotlin.jvm.internal.i.e(strD, "buildPrivacyLinkByCountry(getCountryCode())");
                String str = MessageFormat.format(string, string2, string3);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                kotlin.jvm.internal.i.e(str, "agreement");
                int iC = kotlin.text.w.C(str, string2, 0, false, 6);
                spannableStringBuilder.setSpan(new com.aliexpress.sky.user.ui.newloginandregister.view.b(this, strC), iC, string2.length() + iC, 34);
                int iC2 = kotlin.text.w.C(str, string3, 0, false, 6);
                spannableStringBuilder.setSpan(new com.aliexpress.sky.user.ui.newloginandregister.view.c(this, strD), iC2, string3.length() + iC2, 34);
                spannable = spannableStringBuilder;
            }
            textView.setText(spannable);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        textView2.setOnClickListener(new com.alibaba.aliexpress.android.search.core.pop.feedback.o(this, 2));
        this.f = new c();
    }
}
