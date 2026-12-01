package com.facebook.result;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import ng1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    public static final ScheduledExecutorService d = Executors.newSingleThreadScheduledExecutor();

    @NotNull
    public final String a;

    @NotNull
    public final r b;

    @Nullable
    public final String c;

    public static final class a {
        public static final Bundle a(String str) {
            ScheduledExecutorService scheduledExecutorService = j.d;
            Bundle bundle = new Bundle();
            bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
            bundle.putString("0_auth_logger_id", str);
            bundle.putString("3_method", "");
            bundle.putString("2_result", "");
            bundle.putString("5_error_message", "");
            bundle.putString("4_error_code", "");
            bundle.putString("6_extras", "");
            return bundle;
        }
    }

    public j(@NotNull Context context, @NotNull String str) {
        PackageInfo packageInfo;
        i.f(str, "applicationId");
        this.a = str;
        this.b = new r(context, str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @JvmOverloads
    public final void a(@Nullable String str, @Nullable String str2) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            Bundle bundleA = a.a("");
            bundleA.putString("2_result", LoginClient.Result.Code.ERROR.getLoggingValue());
            bundleA.putString("5_error_message", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.");
            bundleA.putString("3_method", str2);
            this.b.a(bundleA, str);
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
