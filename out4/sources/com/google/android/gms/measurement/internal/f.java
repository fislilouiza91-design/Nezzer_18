package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.taobao.android.abilitykit.ability.storage.LocalStorageAbility;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends p5 {
    public Boolean b;
    public e c;
    public Boolean d;

    public final String h(String str) {
        x4 x4Var = this.a;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod(LocalStorageAbility.API_GET, String.class, String.class).invoke(null, str, "");
            com.google.android.gms.common.internal.g.i(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.f.b(e, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e2) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.b(e2, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e3) {
            p3 p3Var3 = x4Var.i;
            x4.k(p3Var3);
            p3Var3.f.b(e3, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e4) {
            p3 p3Var4 = x4Var.i;
            x4.k(p3Var4);
            p3Var4.f.b(e4, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    @WorkerThread
    public final double i(String str, f3 f3Var) {
        if (str == null) {
            return ((Double) f3Var.a(null)).doubleValue();
        }
        String strE = this.c.e(str, f3Var.a);
        if (TextUtils.isEmpty(strE)) {
            return ((Double) f3Var.a(null)).doubleValue();
        }
        try {
            return ((Double) f3Var.a(Double.valueOf(Double.parseDouble(strE)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) f3Var.a(null)).doubleValue();
        }
    }

    @WorkerThread
    public final int j(String str, f3 f3Var) {
        if (str == null) {
            return ((Integer) f3Var.a(null)).intValue();
        }
        String strE = this.c.e(str, f3Var.a);
        if (TextUtils.isEmpty(strE)) {
            return ((Integer) f3Var.a(null)).intValue();
        }
        try {
            return ((Integer) f3Var.a(Integer.valueOf(Integer.parseInt(strE)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) f3Var.a(null)).intValue();
        }
    }

    public final void k() {
        this.a.getClass();
    }

    @WorkerThread
    public final long l(String str, f3 f3Var) {
        if (str == null) {
            return ((Long) f3Var.a(null)).longValue();
        }
        String strE = this.c.e(str, f3Var.a);
        if (TextUtils.isEmpty(strE)) {
            return ((Long) f3Var.a(null)).longValue();
        }
        try {
            return ((Long) f3Var.a(Long.valueOf(Long.parseLong(strE)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) f3Var.a(null)).longValue();
        }
    }

    @VisibleForTesting
    public final Bundle m() {
        x4 x4Var = this.a;
        try {
            if (x4Var.a.getPackageManager() == null) {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.f.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoA = gi1.c.a(x4Var.a).a(128, x4Var.a.getPackageName());
            if (applicationInfoA != null) {
                return applicationInfoA.metaData;
            }
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.f.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            p3 p3Var3 = x4Var.i;
            x4.k(p3Var3);
            p3Var3.f.b(e, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    @VisibleForTesting
    public final Boolean n(@Size(min = 1) String str) {
        com.google.android.gms.common.internal.g.e(str);
        Bundle bundleM = m();
        if (bundleM != null) {
            if (bundleM.containsKey(str)) {
                return Boolean.valueOf(bundleM.getBoolean(str));
            }
            return null;
        }
        p3 p3Var = this.a.i;
        x4.k(p3Var);
        p3Var.f.a("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    @WorkerThread
    public final boolean o(String str, f3 f3Var) {
        if (str == null) {
            return ((Boolean) f3Var.a(null)).booleanValue();
        }
        String strE = this.c.e(str, f3Var.a);
        return TextUtils.isEmpty(strE) ? ((Boolean) f3Var.a(null)).booleanValue() : ((Boolean) f3Var.a(Boolean.valueOf("1".equals(strE)))).booleanValue();
    }

    public final boolean p() {
        Boolean boolN = n("google_analytics_automatic_screen_reporting_enabled");
        return boolN == null || boolN.booleanValue();
    }

    public final boolean q() {
        this.a.getClass();
        Boolean boolN = n("firebase_analytics_collection_deactivated");
        return boolN != null && boolN.booleanValue();
    }

    public final boolean r(String str) {
        return "1".equals(this.c.e(str, "measurement.event_sampling_enabled"));
    }

    @WorkerThread
    public final boolean s() {
        if (this.b == null) {
            Boolean boolN = n("app_measurement_lite");
            this.b = boolN;
            if (boolN == null) {
                this.b = Boolean.FALSE;
            }
        }
        return this.b.booleanValue() || !this.a.e;
    }
}
