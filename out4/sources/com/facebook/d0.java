package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.p0;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 {

    @NotNull
    public static final d0 a = new d0();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public static final a d;

    @NotNull
    public static final a e;

    @NotNull
    public static final a f;

    @NotNull
    public static final a g;

    @NotNull
    public static final a h;
    public static SharedPreferences i;

    public static final class a {
        public boolean a;

        @NotNull
        public String b;

        @Nullable
        public Boolean c;
        public long d;

        public final boolean a() {
            Boolean bool = this.c;
            return bool == null ? this.a : bool.booleanValue();
        }
    }

    static {
        a aVar = new a();
        aVar.a = true;
        aVar.b = "com.facebook.sdk.AutoInitEnabled";
        d = aVar;
        a aVar2 = new a();
        aVar2.a = true;
        aVar2.b = "com.facebook.sdk.AutoLogAppEventsEnabled";
        e = aVar2;
        a aVar3 = new a();
        aVar3.a = true;
        aVar3.b = "com.facebook.sdk.AdvertiserIDCollectionEnabled";
        f = aVar3;
        a aVar4 = new a();
        aVar4.a = false;
        aVar4.b = "auto_event_setup_enabled";
        g = aVar4;
        a aVar5 = new a();
        aVar5.a = true;
        aVar5.b = "com.facebook.sdk.MonitorEnabled";
        h = aVar5;
    }

    @JvmStatic
    public static final boolean b() {
        if (dh1.a.b(d0.class)) {
            return false;
        }
        try {
            a.e();
            return f.a();
        } catch (Throwable th) {
            dh1.a.a(d0.class, th);
            return false;
        }
    }

    @JvmStatic
    public static final boolean c() {
        if (dh1.a.b(d0.class)) {
            return false;
        }
        try {
            d0 d0Var = a;
            d0Var.e();
            return d0Var.a();
        } catch (Throwable th) {
            dh1.a.a(d0.class, th);
            return false;
        }
    }

    @JvmStatic
    public static final Boolean i() {
        String str = "";
        if (dh1.a.b(d0.class)) {
            return null;
        }
        try {
            a.k();
            try {
                SharedPreferences sharedPreferences = i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.i.o("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(e.b, "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    return Boolean.valueOf(new JSONObject(str).getBoolean("value"));
                }
                return null;
            } catch (JSONException unused) {
                p0 p0Var = p0.a;
                p pVar = p.a;
            }
        } catch (Throwable th) {
            dh1.a.a(d0.class, th);
            return null;
        }
    }

    public final boolean a() {
        if (dh1.a.b(this)) {
            return false;
        }
        try {
            HashMap mapC = FetchedAppSettingsManager.c();
            if (mapC != null && !mapC.isEmpty()) {
                Boolean bool = (Boolean) mapC.get("auto_log_app_events_enabled");
                Boolean bool2 = (Boolean) mapC.get("auto_log_app_events_default");
                if (bool != null) {
                    return bool.booleanValue();
                }
                Boolean bool3 = null;
                if (!dh1.a.b(this)) {
                    try {
                        Boolean boolI = i();
                        if (boolI != null || (boolI = f()) != null) {
                            bool3 = boolI;
                        }
                    } catch (Throwable th) {
                        dh1.a.a(this, th);
                    }
                }
                if (bool3 != null) {
                    return bool3.booleanValue();
                }
                if (bool2 == null) {
                    return true;
                }
                return bool2.booleanValue();
            }
            return e.a();
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
            return false;
        }
    }

    public final void d() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            a aVar = g;
            j(aVar);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.c == null || jCurrentTimeMillis - aVar.d >= 604800000) {
                aVar.c = null;
                aVar.d = 0L;
                if (c.compareAndSet(false, true)) {
                    p.d().execute(new Runnable() { // from class: com.facebook.c0
                        @Override // java.lang.Runnable
                        public final void run() {
                            long j = jCurrentTimeMillis;
                            if (dh1.a.b(d0.class)) {
                                return;
                            }
                            try {
                                if (d0.f.a()) {
                                    FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
                                    com.facebook.internal.o oVarH = FetchedAppSettingsManager.h(p.b(), false);
                                    if (oVarH != null && oVarH.j) {
                                        AttributionIdentifiers attributionIdentifiersA = AttributionIdentifiers.a.a(p.a());
                                        String strA = (attributionIdentifiersA == null || attributionIdentifiersA.a() == null) ? null : attributionIdentifiersA.a();
                                        if (strA != null) {
                                            Bundle bundle = new Bundle();
                                            bundle.putString("advertiser_id", strA);
                                            bundle.putString(ProtocolConst.KEY_FIELDS, "auto_event_setup_enabled");
                                            String str = GraphRequest.j;
                                            GraphRequest graphRequestG = GraphRequest.c.g(null, "app", null);
                                            graphRequestG.d = bundle;
                                            JSONObject jSONObject = graphRequestG.c().b;
                                            if (jSONObject != null) {
                                                d0.a aVar2 = d0.g;
                                                aVar2.c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                                aVar2.d = j;
                                                d0.a.l(aVar2);
                                            }
                                        }
                                    }
                                }
                                d0.c.set(false);
                            } catch (Throwable th) {
                                dh1.a.a(d0.class, th);
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090 A[Catch: all -> 0x0099, NameNotFoundException -> 0x009d, TRY_LEAVE, TryCatch #4 {NameNotFoundException -> 0x009d, all -> 0x0099, blocks: (B:31:0x0075, B:33:0x0090), top: B:47:0x0075, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void e() {
        Bundle bundle;
        int i2 = 0;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (p.r.get() && b.compareAndSet(false, true)) {
                SharedPreferences sharedPreferences = p.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                kotlin.jvm.internal.i.e(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(USER_SETTINGS, Context.MODE_PRIVATE)");
                i = sharedPreferences;
                a[] aVarArr = {e, f, d};
                if (!dh1.a.b(this)) {
                    while (i2 < 3) {
                        try {
                            a aVar = aVarArr[i2];
                            i2++;
                            if (aVar == g) {
                                d();
                            } else if (aVar.c == null) {
                                j(aVar);
                                if (aVar.c == null) {
                                    g(aVar);
                                }
                            } else {
                                l(aVar);
                            }
                        } catch (Throwable th) {
                            dh1.a.a(this, th);
                            d();
                            if (!dh1.a.b(this)) {
                                try {
                                    Context contextA = p.a();
                                    ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                                    kotlin.jvm.internal.i.e(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                                    bundle = applicationInfo.metaData;
                                    if (bundle != null) {
                                        bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled");
                                        b();
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                } catch (Throwable th2) {
                                    dh1.a.a(this, th2);
                                }
                            }
                            h();
                        }
                    }
                }
                d();
                if (!dh1.a.b(this)) {
                    Context contextA2 = p.a();
                    ApplicationInfo applicationInfo2 = contextA2.getPackageManager().getApplicationInfo(contextA2.getPackageName(), 128);
                    kotlin.jvm.internal.i.e(applicationInfo2, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                    bundle = applicationInfo2.metaData;
                    if (bundle != null) {
                        bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled");
                        b();
                    }
                }
                h();
            }
        } catch (Throwable th3) {
            dh1.a.a(this, th3);
        }
    }

    public final Boolean f() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            k();
            try {
                Context contextA = p.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                kotlin.jvm.internal.i.e(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    a aVar = e;
                    if (bundle.containsKey(aVar.b)) {
                        return Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.b));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                p0 p0Var = p0.a;
                p pVar = p.a;
            }
            return null;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final void g(a aVar) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            k();
            try {
                Context contextA = p.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                kotlin.jvm.internal.i.e(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(aVar.b)) {
                    return;
                }
                aVar.c = Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.b, aVar.a));
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                p0 p0Var = p0.a;
                p pVar = p.a;
                return;
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
        dh1.a.a(this, th);
    }

    public final void h() {
        int i2;
        int i3;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (b.get() && p.r.get()) {
                Context contextA = p.a();
                boolean zA = d.a();
                int i4 = (zA ? 1 : 0) | ((e.a() ? 1 : 0) << 1) | ((f.a() ? 1 : 0) << 2) | ((h.a() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.i.o("userSettingPref");
                    throw null;
                }
                int i5 = 0;
                int i6 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i6 != i4) {
                    SharedPreferences sharedPreferences2 = i;
                    if (sharedPreferences2 == null) {
                        kotlin.jvm.internal.i.o("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i4).apply();
                    try {
                        ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                        kotlin.jvm.internal.i.e(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                        if (applicationInfo.metaData != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            i2 = 0;
                            i3 = 0;
                            while (true) {
                                int i7 = i5 + 1;
                                try {
                                    i2 |= (applicationInfo.metaData.containsKey(strArr[i5]) ? 1 : 0) << i5;
                                    i3 |= (applicationInfo.metaData.getBoolean(strArr[i5], zArr[i5]) ? 1 : 0) << i5;
                                    if (i7 > 3) {
                                        break;
                                    } else {
                                        i5 = i7;
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                    i5 = i3;
                                    i3 = i5;
                                }
                            }
                            i5 = i2;
                        } else {
                            i3 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i2 = 0;
                    }
                    ng1.l lVar = new ng1.l(contextA, (String) null);
                    Bundle bundle = new Bundle();
                    bundle.putInt("usage", i5);
                    bundle.putInt("initial", i3);
                    bundle.putInt("previous", i6);
                    bundle.putInt("current", i4);
                    if ((bundle.getInt("previous") & 2) == 0) {
                        p pVar = p.a;
                        if (!c()) {
                            return;
                        }
                    }
                    lVar.f(bundle, "fb_sdk_settings_changed");
                }
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void j(a aVar) {
        String str = "";
        if (dh1.a.b(this)) {
            return;
        }
        try {
            k();
            try {
                SharedPreferences sharedPreferences = i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.i.o("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(aVar.b, "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    aVar.c = Boolean.valueOf(jSONObject.getBoolean("value"));
                    aVar.d = jSONObject.getLong("last_timestamp");
                }
            } catch (JSONException unused) {
                p0 p0Var = p0.a;
                p pVar = p.a;
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void k() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (b.get()) {
            } else {
                throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void l(a aVar) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            k();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", aVar.c);
                jSONObject.put("last_timestamp", aVar.d);
                SharedPreferences sharedPreferences = i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.i.o("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(aVar.b, jSONObject.toString()).apply();
                h();
            } catch (Exception unused) {
                p0 p0Var = p0.a;
                p pVar = p.a;
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
