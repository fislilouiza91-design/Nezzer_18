package com.facebook.internal;

import com.facebook.FacebookRequestError;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f42607g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public static k f42608h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final HashMap f42609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final HashMap f42610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final HashMap f42611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f42612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f42613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f42614f;

    public static final class a {
        public static k b() {
            return new k(null, kotlin.collections.i0.g(new Pair(2, null), new Pair(4, null), new Pair(9, null), new Pair(17, null), new Pair(341, null)), kotlin.collections.i0.g(new Pair(102, null), new Pair(190, null), new Pair(412, null)), null, null, null);
        }

        public static HashMap c(JSONObject jSONObject) {
            int iOptInt;
            HashSet hashSet;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FirebaseAnalytics.Param.ITEMS);
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return null;
            }
            HashMap map = new HashMap();
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                    if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                            hashSet = null;
                        } else {
                            hashSet = new HashSet();
                            int length2 = jSONArrayOptJSONArray2.length();
                            if (length2 > 0) {
                                int i14 = 0;
                                while (true) {
                                    int i15 = i14 + 1;
                                    int iOptInt2 = jSONArrayOptJSONArray2.optInt(i14);
                                    if (iOptInt2 != 0) {
                                        hashSet.add(Integer.valueOf(iOptInt2));
                                    }
                                    if (i15 >= length2) {
                                        break;
                                    }
                                    i14 = i15;
                                }
                            }
                        }
                        map.put(Integer.valueOf(iOptInt), hashSet);
                    }
                    if (i13 >= length) {
                        break;
                    }
                    i12 = i13;
                }
            }
            return map;
        }

        @NotNull
        public final synchronized k a() {
            k kVar;
            try {
                if (k.f42608h == null) {
                    k.f42608h = b();
                }
                kVar = k.f42608h;
                if (kVar == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return kVar;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42615a;

        static {
            int[] iArr = new int[FacebookRequestError.Category.valuesCustom().length];
            iArr[FacebookRequestError.Category.OTHER.ordinal()] = 1;
            iArr[FacebookRequestError.Category.LOGIN_RECOVERABLE.ordinal()] = 2;
            iArr[FacebookRequestError.Category.TRANSIENT.ordinal()] = 3;
            f42615a = iArr;
        }
    }

    public k(@Nullable HashMap map, @Nullable HashMap map2, @Nullable HashMap map3, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f42609a = map;
        this.f42610b = map2;
        this.f42611c = map3;
        this.f42612d = str;
        this.f42613e = str2;
        this.f42614f = str3;
    }
}
