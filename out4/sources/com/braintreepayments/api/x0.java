package com.braintreepayments.api;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.RestrictTo;
import com.taobao.android.tcrash.config.Constants;
import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class x0 {

    @NotNull
    public final m a;

    @NotNull
    public final e2 b;

    public x0() {
        m mVar = new m();
        e2 e2Var = new e2();
        this.a = mVar;
        this.b = e2Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    @NotNull
    public static y0 a(@Nullable Context context, @Nullable o0 o0Var, @Nullable String str, @Nullable String str2) {
        ApplicationInfo applicationInfo;
        String strValueOf;
        String str3;
        String str4;
        PackageManager packageManager;
        String packageName = context != null ? context.getPackageName() : null;
        if (context != null) {
            try {
                PackageManager packageManager2 = context.getPackageManager();
                if (packageManager2 != null) {
                    applicationInfo = packageManager2.getApplicationInfo(context.getPackageName(), 0);
                } else {
                    applicationInfo = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } else {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            strValueOf = String.valueOf((context == null || (packageManager = context.getPackageManager()) == null) ? null : packageManager.getApplicationLabel(applicationInfo));
        } else {
            strValueOf = "ApplicationNameUnknown";
        }
        String strA = androidx.appcompat.view.menu.c.a(Build.VERSION.SDK_INT, "Android API ");
        String str5 = Build.MANUFACTURER;
        String str6 = Build.MODEL;
        boolean z = true;
        try {
            Field field = Class.forName("com.braintreepayments.api.dropin.BuildConfig").getField("VERSION_NAME");
            field.setAccessible(true);
            str3 = (String) field.get(kotlin.jvm.internal.l.a.getOrCreateKotlinClass(String.class));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused2) {
            str3 = null;
        }
        String str7 = o0Var != null ? o0Var.b : null;
        String str8 = Build.PRODUCT;
        if (!"google_sdk".equalsIgnoreCase(str8) && !"sdk".equalsIgnoreCase(str8) && !"Genymotion".equalsIgnoreCase(Build.MANUFACTURER)) {
            String str9 = Build.FINGERPRINT;
            kotlin.jvm.internal.i.e(str9, Constants.FINGERPRINT);
            if (!kotlin.text.w.u(str9, "generic", false)) {
                z = false;
            }
        }
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    str4 = packageInfo.versionName;
                } else {
                    str4 = null;
                }
            } catch (PackageManager.NameNotFoundException unused3) {
            }
        } else {
            str4 = null;
        }
        if (str4 == null) {
            str4 = "VersionUnknown";
        }
        String str10 = o0Var != null ? o0Var.e : null;
        y0 y0Var = new y0();
        y0Var.a = packageName;
        y0Var.b = strValueOf;
        y0Var.c = strA;
        y0Var.d = str3;
        y0Var.e = str7;
        y0Var.f = str2;
        y0Var.g = z;
        y0Var.h = str4;
        y0Var.i = str10;
        y0Var.j = str;
        return y0Var;
    }
}
