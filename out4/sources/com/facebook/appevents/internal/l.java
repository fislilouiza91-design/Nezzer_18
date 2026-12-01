package com.facebook.appevents.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import com.facebook.d0;
import com.facebook.p;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {

    @NotNull
    public static final l a = new l();
    public static final String b = l.class.getCanonicalName();

    @NotNull
    public static final long[] c = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    @JvmStatic
    public static final void b(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        if (dh1.a.b(l.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(context, "context");
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", "Unclassified");
            bundle.putString("fb_mobile_pckg_fp", a.a(context));
            bundle.putString("fb_mobile_app_cert_hash", gh1.a.a(context));
            ng1.l lVar = new ng1.l(str, str2);
            p pVar = p.a;
            if (d0.c()) {
                lVar.d("fb_mobile_activate_app", bundle);
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ng1.l.c;
            if (ng1.l.a.b() == AppEventsLogger$FlushBehavior.EXPLICIT_ONLY || dh1.a.b(lVar)) {
                return;
            }
            try {
                String str3 = ng1.i.a;
                ng1.i.c(FlushReason.EXPLICIT);
            } catch (Throwable th) {
                dh1.a.a(lVar, th);
            }
        } catch (Throwable th2) {
            dh1.a.a(l.class, th2);
        }
    }

    @JvmStatic
    public static final void d(@NotNull String str, @Nullable k kVar, @Nullable String str2) {
        int i;
        char c2;
        String string;
        Long l;
        if (dh1.a.b(l.class) || kVar == null) {
            return;
        }
        try {
            Long l2 = kVar.e;
            long jLongValue = 0;
            if (l2 == null) {
                l2 = 0L;
            }
            long jLongValue2 = l2.longValue();
            l lVar = a;
            if (jLongValue2 < 0) {
                lVar.c();
                jLongValue2 = 0;
            }
            Long l3 = kVar.a;
            long jLongValue3 = (l3 == null || (l = kVar.b) == null) ? 0L : l.longValue() - l3.longValue();
            if (jLongValue3 < 0) {
                lVar.c();
                jLongValue3 = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", kVar.d);
            Locale locale = Locale.ROOT;
            if (dh1.a.b(l.class)) {
                i = 0;
                c2 = 0;
            } else {
                i = 0;
                while (true) {
                    try {
                        long[] jArr = c;
                        c2 = 0;
                        try {
                            if (i >= jArr.length || jArr[i] >= jLongValue2) {
                                break;
                            } else {
                                i++;
                            }
                        } catch (Throwable th) {
                            th = th;
                            dh1.a.a(l.class, th);
                            i = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c2 = 0;
                    }
                }
            }
            Object[] objArr = new Object[1];
            objArr[c2] = Integer.valueOf(i);
            bundle.putString("fb_mobile_time_between_sessions", String.format(locale, "session_quanta_%d", Arrays.copyOf(objArr, 1)));
            m mVar = kVar.f;
            String str3 = "Unclassified";
            if (mVar != null && (string = mVar.toString()) != null) {
                str3 = string;
            }
            bundle.putString("fb_mobile_launch_source", str3);
            Long l4 = kVar.b;
            if (l4 != null) {
                jLongValue = l4.longValue();
            }
            bundle.putLong("_logTime", jLongValue / ((long) 1000));
            ng1.l lVar2 = new ng1.l(str, str2);
            double d = jLongValue3 / 1000;
            p pVar = p.a;
            if (!d0.c() || dh1.a.b(lVar2)) {
                return;
            }
            try {
                lVar2.e("fb_mobile_deactivate_app", Double.valueOf(d), bundle, false, e.b());
            } catch (Throwable th3) {
                dh1.a.a(lVar2, th3);
            }
        } catch (Throwable th4) {
            dh1.a.a(l.class, th4);
        }
    }

    public final String a(Context context) {
        if (!dh1.a.b(this)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                String strL = kotlin.jvm.internal.i.l(packageManager.getPackageInfo(context.getPackageName(), 0).versionName, "PCKGCHKSUM;");
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                String string = sharedPreferences.getString(strL, null);
                if (string != null && string.length() == 32) {
                    return string;
                }
                String strB = j.b(context);
                if (strB == null) {
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
                    kotlin.jvm.internal.i.e(applicationInfo, "pm.getApplicationInfo(context.packageName, 0)");
                    strB = j.a(applicationInfo.sourceDir);
                }
                sharedPreferences.edit().putString(strL, strB).apply();
                return strB;
            } catch (Exception unused) {
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
        return null;
    }

    public final void c() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            com.facebook.internal.d0.a aVar = com.facebook.internal.d0.d;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = b;
            kotlin.jvm.internal.i.c(str);
            com.facebook.internal.d0.a.a(loggingBehavior, str, "Clock skew detected");
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
