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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f42384b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static volatile AppLinkManager f42385c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kotlin.e f42386a = kotlin.f.b(new kv1.a<SharedPreferences>() { // from class: com.facebook.appevents.internal.AppLinkManager$preferences$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        public final SharedPreferences invoke() {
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
                    appLinkManager = AppLinkManager.f42385c;
                } catch (Throwable th2) {
                    dh1.a.a(AppLinkManager.class, th2);
                    appLinkManager = null;
                }
            }
            if (appLinkManager != null) {
                return appLinkManager;
            }
            synchronized (this) {
                if (!p.f42899r.get()) {
                    return null;
                }
                if (dh1.a.b(AppLinkManager.class)) {
                    if (appLinkManager2 == null) {
                        appLinkManager2 = new AppLinkManager();
                        if (!dh1.a.b(AppLinkManager.class)) {
                            try {
                                AppLinkManager.f42385c = appLinkManager2;
                            } catch (Throwable th3) {
                                dh1.a.a(AppLinkManager.class, th3);
                            }
                        }
                    }
                    return appLinkManager2;
                }
                try {
                    appLinkManager2 = AppLinkManager.f42385c;
                } catch (Throwable th4) {
                    dh1.a.a(AppLinkManager.class, th4);
                }
                if (appLinkManager2 == null) {
                    appLinkManager2 = new AppLinkManager();
                    if (!dh1.a.b(AppLinkManager.class)) {
                        AppLinkManager.f42385c = appLinkManager2;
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
            Object value = this.f42386a.getValue();
            kotlin.jvm.internal.i.e(value, "<get-preferences>(...)");
            return (SharedPreferences) value;
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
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
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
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
                } catch (Throwable th2) {
                    dh1.a.a(this, th2);
                }
            }
            if (string == null) {
                if (!dh1.a.b(this)) {
                    try {
                        Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
                        if (bundleExtra != null) {
                            string2 = bundleExtra.getString("campaign_ids");
                        }
                    } catch (Throwable th3) {
                        dh1.a.a(this, th3);
                    }
                }
                string = string2;
            }
            if (string != null) {
                a().edit().putString("campaign_ids", string).apply();
            }
        } catch (Throwable th4) {
            dh1.a.a(this, th4);
        }
    }
}
