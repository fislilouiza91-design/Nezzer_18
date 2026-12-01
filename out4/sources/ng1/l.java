package ng1;

import android.content.Context;
import android.os.Bundle;
import com.android.installreferrer.api.InstallReferrerClientImpl;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.a0;
import com.facebook.internal.d0;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.huawei.hms.ads.installreferrer.api.ReferrerDetails;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {

    @Nullable
    public static ScheduledThreadPoolExecutor c;

    @NotNull
    public static final AppEventsLogger$FlushBehavior d = AppEventsLogger$FlushBehavior.AUTO;

    @NotNull
    public static final Object e = new Object();

    @Nullable
    public static String f;
    public static boolean g;

    @NotNull
    public final String a;

    @NotNull
    public final AccessTokenAppIdPair b;

    public static final class a {

        /* JADX INFO: renamed from: ng1.l$a$a, reason: collision with other inner class name */
        public static final class C0103a {
        }

        public static final void a(AppEvent appEvent, AccessTokenAppIdPair accessTokenAppIdPair) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = l.c;
            String str = i.a;
            if (!dh1.a.b(i.class)) {
                try {
                    kotlin.jvm.internal.i.f(accessTokenAppIdPair, "accessTokenAppId");
                    i.d.execute(new com.aliexpress.module.onboard.b(accessTokenAppIdPair, appEvent, 2));
                } catch (Throwable th) {
                    dh1.a.a(i.class, th);
                }
            }
            FeatureManager featureManager = FeatureManager.a;
            boolean z = false;
            if (FeatureManager.b(FeatureManager.Feature.OnDevicePostInstallEventProcessing) && ug1.a.a()) {
                String applicationId = accessTokenAppIdPair.getApplicationId();
                if (!dh1.a.b(ug1.a.class)) {
                    try {
                        kotlin.jvm.internal.i.f(applicationId, "applicationId");
                        ug1.a aVar = ug1.a.a;
                        aVar.getClass();
                        if (!dh1.a.b(aVar)) {
                            try {
                                boolean z2 = appEvent.isImplicit() && ug1.a.b.contains(appEvent.getName());
                                if (!appEvent.isImplicit() || z2) {
                                    com.facebook.p.d().execute(new com.alibaba.global.payment.ui.viewmodel.d(applicationId, appEvent, 2));
                                }
                            } catch (Throwable th2) {
                                dh1.a.a(aVar, th2);
                            }
                        }
                    } catch (Throwable th3) {
                        dh1.a.a(ug1.a.class, th3);
                    }
                }
            }
            if (appEvent.getIsImplicit()) {
                return;
            }
            if (!dh1.a.b(l.class)) {
                try {
                    z = l.g;
                } catch (Throwable th4) {
                    dh1.a.a(l.class, th4);
                }
            }
            if (z) {
                return;
            }
            if (!kotlin.jvm.internal.i.a(appEvent.getName(), "fb_mobile_activate_app")) {
                d0.a aVar2 = d0.d;
                d0.a.a(LoggingBehavior.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
            } else {
                if (dh1.a.b(l.class)) {
                    return;
                }
                try {
                    l.g = true;
                } catch (Throwable th5) {
                    dh1.a.a(l.class, th5);
                }
            }
        }

        @JvmStatic
        @NotNull
        public static AppEventsLogger$FlushBehavior b() {
            AppEventsLogger$FlushBehavior appEventsLogger$FlushBehavior;
            synchronized (l.c()) {
                appEventsLogger$FlushBehavior = null;
                if (!dh1.a.b(l.class)) {
                    try {
                        appEventsLogger$FlushBehavior = l.d;
                    } catch (Throwable th) {
                        dh1.a.a(l.class, th);
                    }
                }
            }
            return appEventsLogger$FlushBehavior;
        }

        @JvmStatic
        @Nullable
        public static String c() {
            C0103a c0103a = new C0103a();
            if (!com.facebook.p.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
                InstallReferrerClientImpl installReferrerClientImpl = new InstallReferrerClientImpl(com.facebook.p.a());
                try {
                    installReferrerClientImpl.b(new a0(installReferrerClientImpl, c0103a));
                } catch (Exception unused) {
                }
            }
            return com.facebook.p.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString(ReferrerDetails.KEY_INSTALL_REFERRER, null);
        }

        public static void d() {
            synchronized (l.c()) {
                if (l.b() != null) {
                    return;
                }
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
                if (!dh1.a.b(l.class)) {
                    try {
                        l.c = scheduledThreadPoolExecutor;
                    } catch (Throwable th) {
                        dh1.a.a(l.class, th);
                    }
                }
                kotlin.l lVar = kotlin.l.a;
                Runnable hVar = new com.aliexpress.module.launcher.biz.task.h(1);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = l.b();
                if (scheduledThreadPoolExecutorB == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorB.scheduleAtFixedRate(hVar, 0L, 86400L, TimeUnit.SECONDS);
            }
        }
    }

    public l(@NotNull String str, @Nullable String str2) {
        q0.g();
        this.a = str;
        AccessToken.INSTANCE.getClass();
        AccessToken accessTokenD = AccessToken.Companion.d();
        if (accessTokenD == null || accessTokenD.isExpired() || !(str2 == null || str2.equals(accessTokenD.getApplicationId()))) {
            if (str2 == null) {
                p0 p0Var = p0.a;
                q0.e(com.facebook.p.a(), "context");
                str2 = com.facebook.p.b();
            }
            this.b = new AccessTokenAppIdPair(null, str2);
        } else {
            this.b = new AccessTokenAppIdPair(accessTokenD);
        }
        a.d();
    }

    public static final /* synthetic */ String a() {
        if (dh1.a.b(l.class)) {
            return null;
        }
        try {
            return f;
        } catch (Throwable th) {
            dh1.a.a(l.class, th);
            return null;
        }
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor b() {
        if (dh1.a.b(l.class)) {
            return null;
        }
        try {
            return c;
        } catch (Throwable th) {
            dh1.a.a(l.class, th);
            return null;
        }
    }

    public static final /* synthetic */ Object c() {
        if (dh1.a.b(l.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            dh1.a.a(l.class, th);
            return null;
        }
    }

    public final void d(@Nullable String str, @Nullable Bundle bundle) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            try {
                e(str, null, bundle, false, com.facebook.appevents.internal.e.b());
            } catch (Throwable th) {
                th = th;
                dh1.a.a(this, th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void e(@Nullable String str, @Nullable Double d2, @Nullable Bundle bundle, boolean z, @Nullable UUID uuid) {
        boolean zContains;
        if (dh1.a.b(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            com.facebook.internal.n nVar = com.facebook.internal.n.a;
            if (com.facebook.internal.n.b("app_events_killswitch", com.facebook.p.b(), false)) {
                d0.a aVar = d0.d;
                d0.a.b(LoggingBehavior.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            com.facebook.appevents.integrity.a aVar2 = com.facebook.appevents.integrity.a.a;
            if (dh1.a.b(com.facebook.appevents.integrity.a.class)) {
                zContains = false;
            } else {
                try {
                    if (com.facebook.appevents.integrity.a.b) {
                        zContains = com.facebook.appevents.integrity.a.c.contains(str);
                    }
                } catch (Throwable th) {
                    dh1.a.a(com.facebook.appevents.integrity.a.class, th);
                }
                zContains = false;
            }
            if (zContains) {
                return;
            }
            try {
                try {
                    com.facebook.appevents.integrity.c.e(bundle, str);
                    ProtectedModeManager.b(bundle);
                    a.a(new AppEvent(this.a, str, d2, bundle, z, com.facebook.appevents.internal.e.k == 0, uuid), this.b);
                } catch (JSONException e2) {
                    d0.a aVar3 = d0.d;
                    d0.a.b(LoggingBehavior.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e2.toString());
                }
            } catch (FacebookException e3) {
                d0.a aVar4 = d0.d;
                d0.a.b(LoggingBehavior.APP_EVENTS, "AppEvents", "Invalid app event: %s", e3.toString());
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    public final void f(@Nullable Bundle bundle, @Nullable String str) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            try {
                e(str, null, bundle, true, com.facebook.appevents.internal.e.b());
            } catch (Throwable th) {
                th = th;
                dh1.a.a(this, th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void g(@Nullable BigDecimal bigDecimal, @Nullable Currency currency, @Nullable Bundle bundle) {
        Throwable th;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                d0.a aVar = d0.d;
                d0.a.a(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", "purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                d0.a aVar2 = d0.d;
                d0.a.a(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", "currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                try {
                    e("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, true, com.facebook.appevents.internal.e.b());
                    if (a.b() != AppEventsLogger$FlushBehavior.EXPLICIT_ONLY) {
                        String str = i.a;
                        i.c(FlushReason.EAGER_FLUSHING_EVENT);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    dh1.a.a(this, th);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public l(@Nullable Context context, @Nullable String str) {
        this(p0.l(context), str);
    }
}
