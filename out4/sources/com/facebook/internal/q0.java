package com.facebook.internal;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.facebook.FacebookSdkNotInitializedException;
import com.facebook.GraphRequest;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q0 {
    public static final /* synthetic */ int a = 0;

    @JvmStatic
    public static final boolean a(@NotNull Context context, @NotNull String str) {
        List<ResolveInfo> listQueryIntentActivities;
        kotlin.jvm.internal.i.f(str, "redirectURI");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent();
            intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(str));
            listQueryIntentActivities = packageManager.queryIntentActivities(intent, 64);
        } else {
            listQueryIntentActivities = null;
        }
        if (listQueryIntentActivities != null) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            boolean z = false;
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (kotlin.jvm.internal.i.a(activityInfo.name, "com.facebook.CustomTabActivity") && kotlin.jvm.internal.i.a(activityInfo.packageName, context.getPackageName())) {
                    z = true;
                }
            }
            return z;
        }
        return false;
    }

    @JvmStatic
    @SuppressLint({"WrongConstant"})
    public static final void b(@NotNull Context context, boolean z) {
        ActivityInfo activityInfo;
        kotlin.jvm.internal.i.f(context, "context");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                activityInfo = packageManager.getActivityInfo(new ComponentName(context, "com.facebook.FacebookActivity"), 1);
            } catch (PackageManager.NameNotFoundException unused) {
                activityInfo = null;
            }
        } else {
            activityInfo = null;
        }
        if (activityInfo == null && z) {
            throw new IllegalStateException("FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.");
        }
    }

    @JvmStatic
    public static final void c(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.i.f(str, AppMonitorUtils.P_KEY_ARG);
        if (str.length() <= 0) {
            throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("Argument '", str2, "' cannot be empty").toString());
        }
    }

    @JvmStatic
    public static final void d(@NotNull com.facebook.t tVar) {
        kotlin.jvm.internal.i.f(tVar, ProtocolConst.KEY_CONTAINER);
        Iterator<GraphRequest> it = tVar.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("Container 'requests' cannot contain null values");
            }
        }
        if (tVar.isEmpty()) {
            throw new IllegalArgumentException("Container 'requests' cannot be empty".toString());
        }
    }

    @JvmStatic
    public static final void e(@Nullable Object obj, @NotNull String str) {
        if (obj == null) {
            throw new NullPointerException(android.taobao.windvane.extra.uc.i.b("Argument '", str, "' cannot be null"));
        }
    }

    @JvmStatic
    @NotNull
    public static final void f(@Nullable String str, @NotNull String str2) {
        if (str == null || str.length() <= 0) {
            throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("Argument '", str2, "' cannot be null or empty").toString());
        }
    }

    @JvmStatic
    public static final void g() {
        if (!com.facebook.p.r.get()) {
            throw new FacebookSdkNotInitializedException("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }
}
