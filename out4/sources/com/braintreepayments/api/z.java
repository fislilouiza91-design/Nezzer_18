package com.braintreepayments.api;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z {

    @NotNull
    public final Context a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final p d;

    @NotNull
    public final a e;

    @NotNull
    public final c0 f;

    @NotNull
    public final a0 g;

    @NotNull
    public final f0 h;

    @NotNull
    public final r0 i;

    @NotNull
    public final String j;

    @NotNull
    public final x0 k;

    public z(int i, FragmentActivity fragmentActivity, String str) {
        String strConcat = (i & 4) != 0 ? null : "com.alibaba.aliexpresshd.venmohelp";
        p pVar = new p();
        pVar.a = n.a.a(str);
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.i.e(string, "randomUUID().toString()");
        String strP = kotlin.text.t.p(string, "-", "");
        if (strConcat == null) {
            String packageName = fragmentActivity.getApplicationContext().getPackageName();
            kotlin.jvm.internal.i.e(packageName, "context.applicationContext.packageName");
            strConcat = kotlin.text.t.p(packageName, "_", "").concat(".braintree");
        }
        c0 c0Var = new c0();
        a0 a0Var = new a0();
        a aVar = new a(fragmentActivity);
        f0 f0Var = new f0();
        r0 r0Var = new r0(fragmentActivity, c0Var);
        kotlin.jvm.internal.i.f(strConcat, "returnUrlScheme");
        Context applicationContext = fragmentActivity.getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "context.applicationContext");
        String packageName2 = fragmentActivity.getApplicationContext().getPackageName();
        kotlin.jvm.internal.i.e(packageName2, "context.applicationContext.packageName");
        kotlin.jvm.internal.i.f(kotlin.text.t.p(packageName2, "_", "").concat(".braintree.deeplinkhandler"), "braintreeDeepLinkReturnUrlScheme");
        this.a = applicationContext;
        this.b = "custom";
        this.c = strP;
        this.d = pVar;
        this.e = aVar;
        this.f = c0Var;
        this.g = a0Var;
        this.h = f0Var;
        this.i = r0Var;
        this.j = strConcat;
        CrashReporter crashReporter = new CrashReporter(this);
        crashReporter.b = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(crashReporter);
        this.k = new x0();
    }

    public static void d(z zVar, String str) {
        com.aliexpress.framework.base.a.b(zVar, str, (String) null, (String) null, false);
    }

    public static void e(final z zVar, final String str, final String str2, final f1 f1Var) {
        final Map mapE = kotlin.collections.i0.e();
        zVar.getClass();
        kotlin.jvm.internal.i.f(str, "url");
        zVar.b(new o() { // from class: com.braintreepayments.api.v
            @Override // com.braintreepayments.api.o
            public final void a(final n nVar, BraintreeException braintreeException) {
                final z zVar2 = this.a;
                kotlin.jvm.internal.i.f(zVar2, "this$0");
                final f1 f1Var2 = f1Var;
                final String str3 = str;
                kotlin.jvm.internal.i.f(str3, "$url");
                final String str4 = str2;
                final Map map = mapE;
                if (nVar != null) {
                    zVar2.b(new u(zVar2, new q0() { // from class: com.braintreepayments.api.y
                        @Override // com.braintreepayments.api.q0
                        public final void a(o0 o0Var, Exception exc) {
                            z zVar3 = zVar2;
                            kotlin.jvm.internal.i.f(zVar3, "this$0");
                            String str5 = str3;
                            kotlin.jvm.internal.i.f(str5, "$url");
                            String str6 = str4;
                            kotlin.jvm.internal.i.f(str6, "$data");
                            Map<String, String> map2 = map;
                            kotlin.jvm.internal.i.f(map2, "$additionalHeaders");
                            f1 f1Var3 = f1Var2;
                            kotlin.jvm.internal.i.f(f1Var3, "$responseCallback");
                            if (o0Var != null) {
                                zVar3.f.b(str5, str6, o0Var, nVar, map2, f1Var3);
                            } else {
                                f1Var3.b(null, exc);
                            }
                        }
                    }));
                } else {
                    f1Var2.b(null, braintreeException);
                }
            }
        });
    }

    @Nullable
    public final k0 a(@NotNull FragmentActivity fragmentActivity) {
        f0 f0Var = this.h;
        f0Var.getClass();
        Context applicationContext = fragmentActivity.getApplicationContext();
        f0Var.b.getClass();
        j0 j0VarA = i0.a(applicationContext);
        if (j0VarA == null) {
            return null;
        }
        k0 k0VarB = f0Var.b(fragmentActivity);
        if (k0VarB != null) {
            int i = k0VarB.a;
            if (i == 1) {
                c2.a(applicationContext, "browserSwitch.request");
            } else if (i == 2) {
                j0VarA.f = false;
                try {
                    fragmentActivity.getApplicationContext().getSharedPreferences("com.braintreepayment.browserswitch.persistentstore", 0).edit().putString("browserSwitch.request", j0VarA.b()).apply();
                    return k0VarB;
                } catch (JSONException e) {
                    e.getMessage();
                    Arrays.toString(e.getStackTrace());
                    return k0VarB;
                }
            }
        }
        return k0VarB;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void b(@NotNull o oVar) {
        p pVar = this.d;
        pVar.getClass();
        n nVar = pVar.a;
        if (nVar != null) {
            oVar.a(nVar, null);
        } else {
            oVar.a(null, new BraintreeException("Authorization required. See https://developer.paypal.com/braintree/docs/guides/client-sdk/setup/android/v4#initialization for more info.", null, 2, null));
        }
    }

    @JvmOverloads
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void c(@NotNull String str, @Nullable String str2, @Nullable String str3, boolean z) {
        com.aliexpress.framework.base.a.b(this, str, str2, str3, z);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void f(@Nullable FragmentActivity fragmentActivity, @Nullable h0 h0Var) throws BrowserSwitchException {
        f0 f0Var = this.h;
        f0Var.a(fragmentActivity, h0Var);
        Context applicationContext = fragmentActivity.getApplicationContext();
        Uri uri = h0Var.c;
        int i = h0Var.b;
        String str = h0Var.d;
        JSONObject jSONObject = h0Var.a;
        f0Var.b.getClass();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requestCode", i);
            jSONObject2.put("url", uri.toString());
            jSONObject2.put("returnUrlScheme", str);
            jSONObject2.put("shouldNotify", true);
            if (jSONObject != null) {
                jSONObject2.put("metadata", jSONObject);
            }
            applicationContext.getApplicationContext().getSharedPreferences("com.braintreepayment.browserswitch.persistentstore", 0).edit().putString("browserSwitch.request", jSONObject2.toString()).apply();
        } catch (JSONException e) {
            e.getMessage();
            Arrays.toString(e.getStackTrace());
        }
        if (fragmentActivity.isFinishing()) {
            throw new BrowserSwitchException("Unable to start browser switch while host Activity is finishing.");
        }
        f0Var.a.getClass();
        PackageManager packageManager = applicationContext.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(new Intent().setAction(CommonConstant.ACTION.HWID_SCHEME_URL).addCategory("android.intent.category.BROWSABLE").setData(Uri.parse("https://")), 0);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            Intent intentB = android.taobao.windvane.jsbridge.api.c.b("android.support.customtabs.action.CustomTabsService");
            intentB.setPackage(resolveInfo.activityInfo.packageName);
            if (packageManager.resolveService(intentB, 0) != null) {
                arrayList.add(resolveInfo);
            }
        }
        if (arrayList.isEmpty()) {
            try {
                fragmentActivity.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, uri));
                return;
            } catch (ActivityNotFoundException unused) {
                throw new BrowserSwitchException("Unable to start browser switch without a web browser.");
            }
        }
        CustomTabsIntent.a aVar = f0Var.c.a;
        Intent intent = aVar.a;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            androidx.core.app.j.b(bundle, "android.support.customtabs.extra.SESSION", (IBinder) null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", aVar.d);
        aVar.b.getClass();
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", aVar.c);
        new CustomTabsIntent(intent).a(fragmentActivity, uri);
    }
}
