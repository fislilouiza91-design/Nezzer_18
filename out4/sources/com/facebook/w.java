package com.facebook;

import android.content.Intent;
import android.content.SharedPreferences;
import com.facebook.internal.p0;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {

    @NotNull
    public static final a d = new a();
    public static volatile w e;

    @NotNull
    public final l2.a a;

    @NotNull
    public final v b;

    @Nullable
    public Profile c;

    public static final class a {
        @JvmStatic
        @NotNull
        public final synchronized w a() {
            w wVar;
            try {
                if (w.e == null) {
                    l2.a aVarB = l2.a.b(p.a());
                    kotlin.jvm.internal.i.e(aVarB, "getInstance(applicationContext)");
                    w.e = new w(aVarB, new v());
                }
                wVar = w.e;
                if (wVar == null) {
                    kotlin.jvm.internal.i.o("instance");
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
            return wVar;
        }
    }

    public w(@NotNull l2.a aVar, @NotNull v vVar) {
        this.a = aVar;
        this.b = vVar;
    }

    public final void a(Profile profile, boolean z) {
        boolean zEquals;
        Profile profile2 = this.c;
        this.c = profile;
        if (z) {
            SharedPreferences sharedPreferences = this.b.a;
            if (profile != null) {
                JSONObject jSONObject = profile.toJSONObject();
                if (jSONObject != null) {
                    sharedPreferences.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObject.toString()).apply();
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
            }
        }
        p0 p0Var = p0.a;
        if (profile2 == null) {
            zEquals = profile == null;
        } else {
            zEquals = profile2.equals(profile);
        }
        if (zEquals) {
            return;
        }
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile);
        this.a.d(intent);
    }
}
