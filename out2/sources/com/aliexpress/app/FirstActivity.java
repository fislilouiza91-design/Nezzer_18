package com.aliexpress.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.aliexpress.featuremanager.t;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.util.PackageSizeUtil;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.navigation.DispatcherActivity;
import com.aliexpress.module.navigation.HttpDispatcherActivity;
import com.aliexpress.module.onboard.FirstInstallOnboardManager;
import com.aliexpress.module.onboard.service.IOnboardService;
import com.aliexpress.module.onboard.ui.OnboardDialogFragment;
import com.aliexpress.module.traffic.r0;
import com.aliexpress.module.traffic.service.ITrafficService;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import d61.f;
import gd0.e;
import java.util.HashMap;
import ke.i;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/FirstActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FirstActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String FROM_COMPONENT = "__from_component";

    @NotNull
    public static final String REDIRECT_URL = "__redirect_url";

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addAbnormalFlowStat$default(FirstActivity firstActivity, String str, HashMap map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        firstActivity.o(str, map);
    }

    public static String n(f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "496038480") ? (String) iSurgeon.surgeon$dispatch("496038480", new Object[]{eVar}) : r0.c();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395946386")) {
            iSurgeon.surgeon$dispatch("-1395946386", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
            overridePendingTransition(0, 0);
        }
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o(String str, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859473013")) {
            iSurgeon.surgeon$dispatch("-1859473013", new Object[]{this, str, map});
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("redirectUrl", getIntent().getStringExtra(REDIRECT_URL));
            map2.put("from", str);
            if (map != null) {
                map2.putAll(map);
            }
            i.u("FirstActivity_Abnormal_Start_Flow", map2);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-355213874")) {
            iSurgeon.surgeon$dispatch("-355213874", new Object[]{this, savedInstanceState});
            return;
        }
        setTheme(2131951710);
        boolean zA = ib0.a.c().a("global_first_open_after_install", true);
        com.alibaba.aliexpresshd.push.permission.b.a.c(zA);
        e.a.a();
        if (zA) {
            PackageSizeUtil.a(getApplicationContext());
        }
        tg0.e.q().B(getApplicationContext());
        FirstInstallOnboardManager firstInstallOnboardManager = new FirstInstallOnboardManager();
        IAppConfig iAppConfigA = y51.c.b().a();
        if (iAppConfigA != null && iAppConfigA.isDebug()) {
            firstInstallOnboardManager.b = Log.isLoggable("enableSkipOnboard", 2);
        }
        yu0.c.f();
        yu0.c.d();
        l2.a.b(com.aidc.immortal.a.a).c(new FirstInstallOnboardManager.countryChangedEventReceiver.1(firstInstallOnboardManager), new IntentFilter("country_changed_broadcast_event"));
        vg0.d.i().t(new FirstInstallOnboardManager.1(firstInstallOnboardManager));
        firstInstallOnboardManager.b();
        d61.e.b().c(new c(0), (d61.b) null, d61.d.a.c);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-312097803")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-312097803", new Object[]{this})).booleanValue();
        } else {
            String stringExtra = getIntent().getStringExtra(REDIRECT_URL);
            String stringExtra2 = getIntent().getStringExtra(FROM_COMPONENT);
            boolean z = TextUtils.isEmpty(stringExtra) || MainActivity.class.getName().equals(stringExtra2);
            if (!z) {
                i.t("FirstActivity", "DDL_Not_Request_InstallReferrer", android.taobao.windvane.jsbridge.c.a("redirectUrl", stringExtra, "fromComponent", stringExtra2));
            }
            zBooleanValue = z;
        }
        if (zBooleanValue) {
            ITrafficService iTrafficService = (ITrafficService) com.alibaba.droid.ripper.c.getServiceInstance(ITrafficService.class);
            if (iTrafficService != null) {
                iTrafficService.initDDL(this, zA);
            }
        } else {
            IOnboardService iOnboardService = (IOnboardService) com.alibaba.droid.ripper.c.getServiceInstance(IOnboardService.class);
            if (iOnboardService != null) {
                iOnboardService.DDLOnboardNodeFinished(false);
            }
        }
        boolean zA2 = yu0.c.a();
        super.onCreate((Bundle) null);
        if (zA2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "665285730")) {
                iSurgeon3.surgeon$dispatch("665285730", new Object[]{this});
            } else {
                boolean zH = yu0.c.h();
                boolean zD = com.aliexpress.module.onboard.d.a().d();
                if (zH && zD) {
                    OnboardDialogFragment onboardDialogFragment = new OnboardDialogFragment();
                    onboardDialogFragment.setCancelable(false);
                    if (isAlive() && !isDestroyed()) {
                        onboardDialogFragment.show(getSupportFragmentManager(), "OnboardDialogFragment");
                    }
                } else {
                    com.aliexpress.module.onboard.d.a().c();
                    r();
                    HashMap map = new HashMap();
                    map.put("isNeedEnterLanding", String.valueOf(zH));
                    map.put("isNeedShowPopUp", String.valueOf(zD));
                    o("enterLanding", map);
                    q();
                }
            }
        } else {
            addAbnormalFlowStat$default(this, "onCreate", null, 2, null);
            q();
        }
        EventCenter.b().e(this, new EventType[]{EventType.build("Popup_Ship_To_Country_Finished", SecExceptionCode.SEC_ERROR_ATLAS_ENC)});
        EventCenter.b().e(this, new EventType[]{EventType.build("ONBOARD_POPUP_ALL_FINISHED", SecExceptionCode.SEC_ERROR_ATLAS_ENC)});
    }

    public void onEventHandler(@Nullable EventBean event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143078816")) {
            iSurgeon.surgeon$dispatch("143078816", new Object[]{this, event});
            return;
        }
        String eventName = event != null ? event.getEventName() : null;
        if (!kotlin.jvm.internal.i.a(eventName, "Popup_Ship_To_Country_Finished")) {
            if (kotlin.jvm.internal.i.a(eventName, "ONBOARD_POPUP_ALL_FINISHED")) {
                r();
                g20.a aVarB = com.aliexpress.android.countryregion.sdk.a.a().b();
                kotlin.jvm.internal.i.e(aVarB, "getRegionConfig(...)");
                com.aliexpress.module.launcher.monitor.util.a.c("FirstActivity", "region config: " + aVarB, new Object[0]);
                if (((Boolean) com.aliexpress.android.countryregion.sdk.a.a().d(aVarB).first).booleanValue()) {
                    q();
                    return;
                }
                return;
            }
            return;
        }
        g20.a aVarB2 = com.aliexpress.android.countryregion.sdk.a.a().b();
        kotlin.jvm.internal.i.e(aVarB2, "getRegionConfig(...)");
        com.aliexpress.module.launcher.monitor.util.a.c("FirstActivity", "region config: " + aVarB2, new Object[0]);
        com.aliexpress.module.launcher.monitor.util.a.c("FirstActivity", "isInstalled: " + com.aliexpress.android.countryregion.sdk.a.a().d(aVarB2) + ", regionEntryApp: " + com.aliexpress.android.countryregion.sdk.a.a().c(aVarB2), new Object[0]);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Uri p() {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818894980")) {
            return (Uri) iSurgeon.surgeon$dispatch("-1818894980", new Object[]{this});
        }
        try {
            ITrafficService iTrafficService = (ITrafficService) com.alibaba.droid.ripper.c.getServiceInstance(ITrafficService.class);
            if (iTrafficService != null) {
                String activityReferrer = iTrafficService.getActivityReferrer(this);
                if (activityReferrer != null) {
                    return Uri.parse(activityReferrer);
                }
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
            return null;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0118  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:59:0x0154  */
    /* JADX WARN: Code duplicated, block: B:72:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void q() {
        ISurgeon iSurgeon;
        String str;
        String str2;
        boolean zBooleanValue;
        Object obj;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1055195394")) {
            iSurgeon2.surgeon$dispatch("-1055195394", new Object[]{this});
            return;
        }
        String stringExtra = getIntent().getStringExtra(FROM_COMPONENT);
        String stringExtra2 = getIntent().getStringExtra(REDIRECT_URL);
        if (!TextUtils.isEmpty(stringExtra2)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "409830095")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("409830095", new Object[]{this, stringExtra})).booleanValue();
            } else {
                zBooleanValue = HttpDispatcherActivity.class.getName().equals(stringExtra) || DispatcherActivity.class.getName().equals(stringExtra);
            }
            if (zBooleanValue) {
                try {
                    Intent intent = new Intent((Context) this, Class.forName(stringExtra));
                    intent.setData(Uri.parse(stringExtra2));
                    Uri uriP = p();
                    if (uriP != null) {
                        intent.putExtra("android.intent.extra.REFERRER", uriP);
                    }
                    intent.setFlags(268468224);
                    startActivity(intent);
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1801272676")) {
                        iSurgeon4.surgeon$dispatch("-1801272676", new Object[]{this, th2, stringExtra2});
                    } else {
                        try {
                            HashMap map = new HashMap();
                            map.put("exception", th2.getMessage());
                            map.put("redirectUrl", stringExtra2);
                            i.u("FirstActivity_Nav_Abnormal", map);
                            Result.constructor-impl(l.a);
                        } catch (Throwable th3) {
                            Result.constructor-impl(g.a(th3));
                        }
                    }
                    if (TextUtils.isEmpty(stringExtra2)) {
                        Nav.d(this).z("https://m.aliexpress.com/home.htm");
                    } else {
                        Nav.d(this).z(stringExtra2);
                    }
                }
                Result.box-impl(obj);
            } else if (TextUtils.isEmpty(stringExtra2)) {
                Nav.d(this).z("https://m.aliexpress.com/home.htm");
            } else {
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1472120004")) {
                    iSurgeon.surgeon$dispatch("-1472120004", new Object[]{this, stringExtra, stringExtra2});
                } else {
                    try {
                        HashMap map2 = new HashMap();
                        if (stringExtra == null) {
                            str = "NULL";
                        } else {
                            str = stringExtra;
                        }
                        map2.put("fromComponent", str);
                        if (stringExtra2 == null) {
                            str2 = "NULL";
                        } else {
                            str2 = stringExtra2;
                        }
                        map2.put("redirectUrl", str2);
                        i.u("AE_FirstActivity_Nav_RedirectUrl", map2);
                        Result.constructor-impl(l.a);
                    } catch (Throwable th4) {
                        Result.constructor-impl(g.a(th4));
                    }
                }
                Nav.d(this).z(stringExtra2);
            }
        } else if (TextUtils.isEmpty(stringExtra2)) {
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1472120004")) {
                iSurgeon.surgeon$dispatch("-1472120004", new Object[]{this, stringExtra, stringExtra2});
            } else {
                HashMap map3 = new HashMap();
                if (stringExtra == null) {
                    str = "NULL";
                } else {
                    str = stringExtra;
                }
                map3.put("fromComponent", str);
                if (stringExtra2 == null) {
                    str2 = "NULL";
                } else {
                    str2 = stringExtra2;
                }
                map3.put("redirectUrl", str2);
                i.u("AE_FirstActivity_Nav_RedirectUrl", map3);
                Result.constructor-impl(l.a);
            }
            Nav.d(this).z(stringExtra2);
        } else {
            Nav.d(this).z("https://m.aliexpress.com/home.htm");
        }
        try {
            HashMap map4 = new HashMap();
            if (stringExtra == null) {
                stringExtra = "NULL";
            }
            map4.put("fromComponent", stringExtra);
            if (stringExtra2 == null) {
                stringExtra2 = "https://m.aliexpress.com/home.htm";
            }
            map4.put("redirectUrl", stringExtra2);
            i.u("FirstActivity_Nav_RedirectUrl", map4);
            Result.constructor-impl(l.a);
        } catch (Throwable th5) {
            Result.constructor-impl(g.a(th5));
        }
        finish();
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995758741")) {
            iSurgeon.surgeon$dispatch("-995758741", new Object[]{this});
            return;
        }
        try {
            t.a();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        try {
            AEGlobalExperimentSDK.a.k();
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
