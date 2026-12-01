package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.appevents.FlushReason;
import com.facebook.internal.p0;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class n implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        AccessToken accessTokenB;
        Profile profile;
        String string;
        f fVarA = f.f.a();
        SharedPreferences sharedPreferences = fVarA.b.a;
        if (!sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken") || (string = sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null)) == null) {
            accessTokenB = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(string);
                AccessToken.INSTANCE.getClass();
                accessTokenB = AccessToken.Companion.b(jSONObject);
            } catch (JSONException unused) {
                accessTokenB = null;
            }
        }
        if (accessTokenB != null) {
            fVarA.d(accessTokenB, false);
        }
        w.a aVar = w.d;
        w wVarA = aVar.a();
        String string2 = wVarA.b.a.getString("com.facebook.ProfileManager.CachedProfile", null);
        if (string2 != null) {
            try {
                profile = new Profile(new JSONObject(string2));
            } catch (JSONException unused2) {
                profile = null;
            }
        } else {
            profile = null;
        }
        if (profile != null) {
            wVarA.a(profile, false);
        }
        AccessToken.INSTANCE.getClass();
        if (AccessToken.Companion.f()) {
            Profile.INSTANCE.getClass();
            if (aVar.a().c == null) {
                Profile.Companion.a();
            }
        }
        Context contextA = p.a();
        String str = p.e;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ng1.l.c;
        if (d0.c()) {
            ng1.l lVar = new ng1.l(contextA, str);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = ng1.l.b();
            if (scheduledThreadPoolExecutorB == null) {
                throw new IllegalStateException("Required value was null.");
            }
            scheduledThreadPoolExecutorB.execute(new com.aliexpress.module.home.homev3.view.manager.b(contextA, lVar, 1));
        }
        if (!dh1.a.b(d0.class)) {
            try {
                Context contextA2 = p.a();
                ApplicationInfo applicationInfo = contextA2.getPackageManager().getApplicationInfo(contextA2.getPackageName(), 128);
                kotlin.jvm.internal.i.e(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null && bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                    ng1.l lVar2 = new ng1.l(contextA2, (String) null);
                    Bundle bundle2 = new Bundle();
                    if (!p0.w()) {
                        bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                    }
                    if (d0.c()) {
                        lVar2.d("fb_auto_applink", bundle2);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
            } catch (Throwable th) {
                dh1.a.a(d0.class, th);
            }
        }
        Context applicationContext = p.a().getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "getApplicationContext().applicationContext");
        ng1.l lVar3 = new ng1.l(applicationContext, (String) null);
        if (!dh1.a.b(lVar3)) {
            try {
                String str2 = ng1.i.a;
                ng1.i.c(FlushReason.EXPLICIT);
            } catch (Throwable th2) {
                dh1.a.a(lVar3, th2);
            }
        }
        return null;
    }
}
