package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {

    @NotNull
    public static final a f = new a();

    @Nullable
    public static f g;

    @NotNull
    public final l2.a a;

    @NotNull
    public final com.facebook.b b;

    @Nullable
    public AccessToken c;

    @NotNull
    public final AtomicBoolean d = new AtomicBoolean(false);

    @NotNull
    public Date e = new Date(0);

    public static final class a {
        @JvmStatic
        @NotNull
        public final f a() {
            f fVar;
            f fVar2 = f.g;
            if (fVar2 != null) {
                return fVar2;
            }
            synchronized (this) {
                fVar = f.g;
                if (fVar == null) {
                    l2.a aVarB = l2.a.b(p.a());
                    kotlin.jvm.internal.i.e(aVarB, "getInstance(applicationContext)");
                    f fVar3 = new f(aVarB, new com.facebook.b());
                    f.g = fVar3;
                    fVar = fVar3;
                }
            }
            return fVar;
        }
    }

    public static final class b implements e {
        @Override // com.facebook.f.e
        @NotNull
        public final String a() {
            return "fb_extend_sso_token";
        }

        @Override // com.facebook.f.e
        @NotNull
        public final String b() {
            return "oauth/access_token";
        }
    }

    public static final class c implements e {
        @Override // com.facebook.f.e
        @NotNull
        public final String a() {
            return "ig_refresh_token";
        }

        @Override // com.facebook.f.e
        @NotNull
        public final String b() {
            return "refresh_access_token";
        }
    }

    public static final class d {

        @Nullable
        public String a;
        public int b;
        public int c;

        @Nullable
        public Long d;

        @Nullable
        public String e;
    }

    public interface e {
        @NotNull
        String a();

        @NotNull
        String b();
    }

    public f(@NotNull l2.a aVar, @NotNull com.facebook.b bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    public final void a() {
        if (kotlin.jvm.internal.i.a(Looper.getMainLooper(), Looper.myLooper())) {
            b();
        } else {
            new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.c(this, 3));
        }
    }

    public final void b() {
        final AccessToken accessToken = this.c;
        if (accessToken != null && this.d.compareAndSet(false, true)) {
            this.e = new Date();
            final HashSet hashSet = new HashSet();
            final HashSet hashSet2 = new HashSet();
            final HashSet hashSet3 = new HashSet();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final d dVar = new d();
            GraphRequest.b bVar = new GraphRequest.b() { // from class: com.facebook.c
                /* JADX WARN: Code duplicated, block: B:35:0x008f  */
                @Override // com.facebook.GraphRequest.b
                public final void a(GraphResponse graphResponse) {
                    JSONArray jSONArrayOptJSONArray;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    HashSet hashSet4 = hashSet;
                    HashSet hashSet5 = hashSet2;
                    HashSet hashSet6 = hashSet3;
                    JSONObject jSONObject = graphResponse.d;
                    if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) == null) {
                        return;
                    }
                    atomicBoolean2.set(true);
                    int length = jSONArrayOptJSONArray.length();
                    if (length <= 0) {
                        return;
                    }
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString(AttributionReporter.SYSTEM_PERMISSION);
                            String strOptString2 = jSONObjectOptJSONObject.optString(CommonConstant.KEY_STATUS);
                            if (!p0.A(strOptString) && !p0.A(strOptString2)) {
                                kotlin.jvm.internal.i.e(strOptString2, CommonConstant.KEY_STATUS);
                                Locale locale = Locale.US;
                                kotlin.jvm.internal.i.e(locale, "US");
                                String lowerCase = strOptString2.toLowerCase(locale);
                                kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                int iHashCode = lowerCase.hashCode();
                                if (iHashCode != -1309235419) {
                                    if (iHashCode != 280295099) {
                                        if (iHashCode == 568196142 && lowerCase.equals("declined")) {
                                            hashSet5.add(strOptString);
                                        } else {
                                            kotlin.jvm.internal.i.l(lowerCase, "Unexpected status: ");
                                        }
                                    } else if (lowerCase.equals("granted")) {
                                        hashSet4.add(strOptString);
                                    } else {
                                        kotlin.jvm.internal.i.l(lowerCase, "Unexpected status: ");
                                    }
                                } else if (lowerCase.equals("expired")) {
                                    hashSet6.add(strOptString);
                                } else {
                                    kotlin.jvm.internal.i.l(lowerCase, "Unexpected status: ");
                                }
                            }
                        }
                        if (i2 >= length) {
                            return;
                        } else {
                            i = i2;
                        }
                    }
                }
            };
            Bundle bundleA = androidx.recyclerview.widget.c.a(ProtocolConst.KEY_FIELDS, "permission,status");
            String str = GraphRequest.j;
            GraphRequest graphRequestG = GraphRequest.c.g(accessToken, "me/permissions", bVar);
            graphRequestG.d = bundleA;
            HttpMethod httpMethod = HttpMethod.GET;
            graphRequestG.k(httpMethod);
            GraphRequest.b bVar2 = new GraphRequest.b() { // from class: com.facebook.d
                @Override // com.facebook.GraphRequest.b
                public final void a(GraphResponse graphResponse) {
                    f.d dVar2 = dVar;
                    JSONObject jSONObject = graphResponse.d;
                    if (jSONObject == null) {
                        return;
                    }
                    dVar2.a = jSONObject.optString(AccessToken.ACCESS_TOKEN_KEY);
                    dVar2.b = jSONObject.optInt("expires_at");
                    dVar2.c = jSONObject.optInt(AccessToken.EXPIRES_IN_KEY);
                    dVar2.d = Long.valueOf(jSONObject.optLong(AccessToken.DATA_ACCESS_EXPIRATION_TIME));
                    dVar2.e = jSONObject.optString(AccessToken.GRAPH_DOMAIN, null);
                }
            };
            String graphDomain = accessToken.getGraphDomain();
            if (graphDomain == null) {
                graphDomain = AccessToken.DEFAULT_GRAPH_DOMAIN;
            }
            e cVar = graphDomain.equals("instagram") ? new c() : new b();
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", cVar.a());
            bundle.putString(com.huawei.hms.support.api.entity.common.CommonConstant.ReqAccessTokenParam.CLIENT_ID, accessToken.getApplicationId());
            bundle.putString(ProtocolConst.KEY_FIELDS, "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            GraphRequest graphRequestG2 = GraphRequest.c.g(accessToken, cVar.b(), bVar2);
            graphRequestG2.d = bundle;
            graphRequestG2.k(httpMethod);
            t tVar = new t(graphRequestG, graphRequestG2);
            t.a aVar = new t.a() { // from class: com.facebook.e
                /* JADX WARN: Code duplicated, block: B:30:0x0096 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0028, B:5:0x0032, B:9:0x0040, B:12:0x0049, B:18:0x0057, B:20:0x0061, B:28:0x0092, B:30:0x0096, B:31:0x009a, B:35:0x00b4, B:39:0x00c2, B:43:0x00d0, B:45:0x00db, B:49:0x00f0, B:50:0x00f4, B:47:0x00e9, B:42:0x00cb, B:38:0x00bd, B:34:0x00af, B:25:0x0076, B:27:0x007b, B:8:0x003c), top: B:57:0x0028 }] */
                /* JADX WARN: Code duplicated, block: B:34:0x00af A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0028, B:5:0x0032, B:9:0x0040, B:12:0x0049, B:18:0x0057, B:20:0x0061, B:28:0x0092, B:30:0x0096, B:31:0x009a, B:35:0x00b4, B:39:0x00c2, B:43:0x00d0, B:45:0x00db, B:49:0x00f0, B:50:0x00f4, B:47:0x00e9, B:42:0x00cb, B:38:0x00bd, B:34:0x00af, B:25:0x0076, B:27:0x007b, B:8:0x003c), top: B:57:0x0028 }] */
                /* JADX WARN: Code duplicated, block: B:38:0x00bd A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0028, B:5:0x0032, B:9:0x0040, B:12:0x0049, B:18:0x0057, B:20:0x0061, B:28:0x0092, B:30:0x0096, B:31:0x009a, B:35:0x00b4, B:39:0x00c2, B:43:0x00d0, B:45:0x00db, B:49:0x00f0, B:50:0x00f4, B:47:0x00e9, B:42:0x00cb, B:38:0x00bd, B:34:0x00af, B:25:0x0076, B:27:0x007b, B:8:0x003c), top: B:57:0x0028 }] */
                /* JADX WARN: Code duplicated, block: B:42:0x00cb A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0028, B:5:0x0032, B:9:0x0040, B:12:0x0049, B:18:0x0057, B:20:0x0061, B:28:0x0092, B:30:0x0096, B:31:0x009a, B:35:0x00b4, B:39:0x00c2, B:43:0x00d0, B:45:0x00db, B:49:0x00f0, B:50:0x00f4, B:47:0x00e9, B:42:0x00cb, B:38:0x00bd, B:34:0x00af, B:25:0x0076, B:27:0x007b, B:8:0x003c), top: B:57:0x0028 }] */
                /* JADX WARN: Code duplicated, block: B:45:0x00db A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0028, B:5:0x0032, B:9:0x0040, B:12:0x0049, B:18:0x0057, B:20:0x0061, B:28:0x0092, B:30:0x0096, B:31:0x009a, B:35:0x00b4, B:39:0x00c2, B:43:0x00d0, B:45:0x00db, B:49:0x00f0, B:50:0x00f4, B:47:0x00e9, B:42:0x00cb, B:38:0x00bd, B:34:0x00af, B:25:0x0076, B:27:0x007b, B:8:0x003c), top: B:57:0x0028 }] */
                /* JADX WARN: Code duplicated, block: B:47:0x00e9 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0028, B:5:0x0032, B:9:0x0040, B:12:0x0049, B:18:0x0057, B:20:0x0061, B:28:0x0092, B:30:0x0096, B:31:0x009a, B:35:0x00b4, B:39:0x00c2, B:43:0x00d0, B:45:0x00db, B:49:0x00f0, B:50:0x00f4, B:47:0x00e9, B:42:0x00cb, B:38:0x00bd, B:34:0x00af, B:25:0x0076, B:27:0x007b, B:8:0x003c), top: B:57:0x0028 }] */
                /* JADX WARN: Code duplicated, block: B:49:0x00f0 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0028, B:5:0x0032, B:9:0x0040, B:12:0x0049, B:18:0x0057, B:20:0x0061, B:28:0x0092, B:30:0x0096, B:31:0x009a, B:35:0x00b4, B:39:0x00c2, B:43:0x00d0, B:45:0x00db, B:49:0x00f0, B:50:0x00f4, B:47:0x00e9, B:42:0x00cb, B:38:0x00bd, B:34:0x00af, B:25:0x0076, B:27:0x007b, B:8:0x003c), top: B:57:0x0028 }] */
                @Override // com.facebook.t.a
                public final void a(t tVar2) {
                    f.a aVar2;
                    Date dataAccessExpirationTime;
                    AccessToken accessToken2 = accessToken;
                    f.d dVar2 = dVar;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    Set<String> permissions = hashSet;
                    Set<String> declinedPermissions = hashSet2;
                    Set<String> expiredPermissions = hashSet3;
                    f fVar = this;
                    kotlin.jvm.internal.i.f(fVar, "this$0");
                    AtomicBoolean atomicBoolean3 = fVar.d;
                    kotlin.jvm.internal.i.f(tVar2, "it");
                    String token = dVar2.a;
                    int i = dVar2.b;
                    Long l = dVar2.d;
                    String graphDomain2 = dVar2.e;
                    try {
                        f.a aVar3 = f.f;
                        if (aVar3.a().c != null) {
                            AccessToken accessToken3 = aVar3.a().c;
                            if ((accessToken3 == null ? null : accessToken3.getUserId()) == accessToken2.getUserId()) {
                                if (!atomicBoolean2.get() && token == null && i == 0) {
                                    atomicBoolean3.set(false);
                                    return;
                                }
                                Date expires = accessToken2.getExpires();
                                if (dVar2.b == 0) {
                                    aVar2 = aVar3;
                                    if (dVar2.c != 0) {
                                        expires = new Date((((long) dVar2.c) * 1000) + new Date().getTime());
                                    }
                                    Date date = expires;
                                    if (token == null) {
                                        token = accessToken2.getToken();
                                    }
                                    String str2 = token;
                                    String applicationId = accessToken2.getApplicationId();
                                    String userId = accessToken2.getUserId();
                                    if (!atomicBoolean2.get()) {
                                        permissions = accessToken2.getPermissions();
                                    }
                                    Set<String> set = permissions;
                                    if (!atomicBoolean2.get()) {
                                        declinedPermissions = accessToken2.getDeclinedPermissions();
                                    }
                                    Set<String> set2 = declinedPermissions;
                                    if (!atomicBoolean2.get()) {
                                        expiredPermissions = accessToken2.getExpiredPermissions();
                                    }
                                    Set<String> set3 = expiredPermissions;
                                    AccessTokenSource source = accessToken2.getSource();
                                    Date date2 = new Date();
                                    if (l != null) {
                                        dataAccessExpirationTime = new Date(l.longValue() * 1000);
                                    } else {
                                        dataAccessExpirationTime = accessToken2.getDataAccessExpirationTime();
                                    }
                                    Date date3 = dataAccessExpirationTime;
                                    if (graphDomain2 == null) {
                                        graphDomain2 = accessToken2.getGraphDomain();
                                    }
                                    aVar2.a().d(new AccessToken(str2, applicationId, userId, set, set2, set3, source, date, date2, date3, graphDomain2), true);
                                    atomicBoolean3.set(false);
                                    return;
                                }
                                aVar2 = aVar3;
                                expires = new Date(((long) dVar2.b) * 1000);
                                Date date4 = expires;
                                if (token == null) {
                                    token = accessToken2.getToken();
                                }
                                String str3 = token;
                                String applicationId2 = accessToken2.getApplicationId();
                                String userId2 = accessToken2.getUserId();
                                if (!atomicBoolean2.get()) {
                                    permissions = accessToken2.getPermissions();
                                }
                                Set<String> set4 = permissions;
                                if (!atomicBoolean2.get()) {
                                    declinedPermissions = accessToken2.getDeclinedPermissions();
                                }
                                Set<String> set5 = declinedPermissions;
                                if (!atomicBoolean2.get()) {
                                    expiredPermissions = accessToken2.getExpiredPermissions();
                                }
                                Set<String> set6 = expiredPermissions;
                                AccessTokenSource source2 = accessToken2.getSource();
                                Date date5 = new Date();
                                if (l != null) {
                                    dataAccessExpirationTime = new Date(l.longValue() * 1000);
                                } else {
                                    dataAccessExpirationTime = accessToken2.getDataAccessExpirationTime();
                                }
                                Date date6 = dataAccessExpirationTime;
                                if (graphDomain2 == null) {
                                    graphDomain2 = accessToken2.getGraphDomain();
                                }
                                aVar2.a().d(new AccessToken(str3, applicationId2, userId2, set4, set5, set6, source2, date4, date5, date6, graphDomain2), true);
                                atomicBoolean3.set(false);
                                return;
                            }
                        }
                        atomicBoolean3.set(false);
                    } catch (Throwable th) {
                        atomicBoolean3.set(false);
                        throw th;
                    }
                }
            };
            ArrayList arrayList = tVar.d;
            if (!arrayList.contains(aVar)) {
                arrayList.add(aVar);
            }
            q0.d(tVar);
            new s(tVar).executeOnExecutor(p.d(), new Void[0]);
        }
    }

    public final void c(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(p.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.a.d(intent);
    }

    public final void d(AccessToken accessToken, boolean z) {
        boolean zEquals;
        AccessToken accessToken2 = this.c;
        this.c = accessToken;
        this.d.set(false);
        this.e = new Date(0L);
        if (z) {
            SharedPreferences sharedPreferences = this.b.a;
            if (accessToken != null) {
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.toJSONObject$facebook_core_release().toString()).apply();
                } catch (JSONException unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                p pVar = p.a;
                p0 p0Var = p0.a;
                p0.c(p.a());
            }
        }
        p0 p0Var2 = p0.a;
        if (accessToken2 == null) {
            zEquals = accessToken == null;
        } else {
            zEquals = accessToken2.equals(accessToken);
        }
        if (zEquals) {
            return;
        }
        c(accessToken2, accessToken);
        Context contextA = p.a();
        AccessToken.INSTANCE.getClass();
        AccessToken accessTokenD = AccessToken.Companion.d();
        AlarmManager alarmManager = (AlarmManager) contextA.getSystemService("alarm");
        if (AccessToken.Companion.f()) {
            if ((accessTokenD == null ? null : accessTokenD.getExpires()) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextA, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, accessTokenD.getExpires().getTime(), Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(contextA, 0, intent, 67108864) : PendingIntent.getBroadcast(contextA, 0, intent, 0));
            } catch (Exception unused2) {
            }
        }
    }
}
