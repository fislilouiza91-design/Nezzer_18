package com.facebook.appevents.internal;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class AppLinkManager {

    @NotNull
    public static final a b = new a();

    @Nullable
    public static volatile AppLinkManager c;

    @NotNull
    public final kotlin.e a = kotlin.f.b(new kv1.a<SharedPreferences>() { // from class: com.facebook.appevents.internal.AppLinkManager$preferences$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m51invoke() {
            return p.a().getSharedPreferences("com.facebook.sdk.APPLINK_INFO", 0);
        }
    });

    public static final class a {
        /* JADX WARN: Code duplicated, block: B:23:0x0032 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #1 {, blocks: (B:11:0x0016, B:15:0x0020, B:23:0x0032, B:29:0x0044, B:21:0x002d, B:26:0x0040, B:18:0x0029), top: B:40:0x0016, inners: #0, #2 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Nullable
        public final AppLinkManager a() {
            AppLinkManager appLinkManager;
            AppLinkManager appLinkManager2 = null;
            if (dh1.a.b(AppLinkManager.class)) {
                appLinkManager = null;
            } else {
                try {
                    appLinkManager = AppLinkManager.c;
                } catch (Throwable th) {
                    dh1.a.a(AppLinkManager.class, th);
                    appLinkManager = null;
                }
            }
            if (appLinkManager != null) {
                return appLinkManager;
            }
            synchronized (this) {
                if (!p.r.get()) {
                    return null;
                }
                if (dh1.a.b(AppLinkManager.class)) {
                    if (appLinkManager2 == null) {
                        appLinkManager2 = new AppLinkManager();
                        if (!dh1.a.b(AppLinkManager.class)) {
                            try {
                                AppLinkManager.c = appLinkManager2;
                            } catch (Throwable th2) {
                                dh1.a.a(AppLinkManager.class, th2);
                            }
                        }
                    }
                    return appLinkManager2;
                }
                try {
                    appLinkManager2 = AppLinkManager.c;
                } catch (Throwable th3) {
                    dh1.a.a(AppLinkManager.class, th3);
                }
                if (appLinkManager2 == null) {
                    appLinkManager2 = new AppLinkManager();
                    if (!dh1.a.b(AppLinkManager.class)) {
                        AppLinkManager.c = appLinkManager2;
                    }
                }
                return appLinkManager2;
                throw th;
            }
        }
    }

    public final SharedPreferences a() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            Object value = this.a.getValue();
            kotlin.jvm.internal.i.e(value, "<get-preferences>(...)");
            return (SharedPreferences) value;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final void b(@NotNull Activity activity) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            Uri data = activity.getIntent().getData();
            if (data == null) {
                return;
            }
            Intent intent = activity.getIntent();
            kotlin.jvm.internal.i.e(intent, "activity.intent");
            c(data, intent);
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public final void c(@NotNull Uri uri, @NotNull Intent intent) {
        String string;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            String string2 = null;
            if (dh1.a.b(this)) {
                string = null;
            } else {
                try {
                    String queryParameter = uri.getQueryParameter("al_applink_data");
                    if (queryParameter == null) {
                        string = null;
                    } else {
                        try {
                            string = new JSONObject(queryParameter).getString("campaign_ids");
                        } catch (Exception unused) {
                            string = null;
                        }
                    }
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            }
            if (string == null) {
                if (!dh1.a.b(this)) {
                    try {
                        Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
                        if (bundleExtra != null) {
                            string2 = bundleExtra.getString("campaign_ids");
                        }
                    } catch (Throwable th2) {
                        dh1.a.a(this, th2);
                    }
                }
                string = string2;
            }
            if (string != null) {
                a().edit().putString("campaign_ids", string).apply();
            }
        } catch (Throwable th3) {
            dh1.a.a(this, th3);
        }
    }
}
