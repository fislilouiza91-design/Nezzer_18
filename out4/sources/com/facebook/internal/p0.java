package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.appevents.internal.AppLinkManager;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.data.Message;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p0 {
    public static int b;

    @Nullable
    public static Locale j;

    @NotNull
    public static final p0 a = new p0();
    public static long c = -1;
    public static long d = -1;
    public static long e = -1;

    @NotNull
    public static String f = "";

    @NotNull
    public static String g = "";

    @NotNull
    public static String h = "NoCarrier";

    @Nullable
    public static String i = "";

    public interface a {
        void a(@Nullable JSONObject jSONObject);

        void b(@Nullable FacebookException facebookException);
    }

    @JvmStatic
    public static final boolean A(@Nullable String str) {
        return str == null || str.length() == 0;
    }

    @JvmStatic
    public static final boolean B(@Nullable Uri uri) {
        if (uri != null) {
            return "http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()) || "fbstaging".equalsIgnoreCase(uri.getScheme());
        }
        return false;
    }

    @JvmStatic
    @NotNull
    public static final ArrayList C(@NotNull JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        if (length > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                arrayList.add(jSONArray.getString(i2));
                if (i3 >= length) {
                    break;
                }
                i2 = i3;
            }
        }
        return arrayList;
    }

    @JvmStatic
    @NotNull
    public static final HashMap D(@NotNull String str) {
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                kotlin.jvm.internal.i.e(next, "key");
                String string = jSONObject.getString(next);
                kotlin.jvm.internal.i.e(string, "jsonObject.getString(key)");
                map.put(next, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    @JvmStatic
    @NotNull
    public static final String E(@NotNull Map<String, String> map) {
        kotlin.jvm.internal.i.f(map, "map");
        String string = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            string = jSONObject.toString();
        } catch (JSONException unused) {
        }
        kotlin.jvm.internal.i.e(string, "{\n      try {\n        val jsonObject = JSONObject()\n        for ((key, value) in map) {\n          jsonObject.put(key, value)\n        }\n        jsonObject.toString()\n      } catch (_e: JSONException) {\n        \"\"\n      }\n    }");
        return string;
    }

    @JvmStatic
    @NotNull
    public static final Bundle F(@Nullable String str) {
        Bundle bundle = new Bundle();
        if (!A(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Object[] array = kotlin.text.w.M(str, new String[]{ContainerUtils.FIELD_DELIMITER}, 0, 6).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            int length = strArr.length;
            int i2 = 0;
            while (i2 < length) {
                String str2 = strArr[i2];
                i2++;
                Object[] array2 = kotlin.text.w.M(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr2 = (String[]) array2;
                try {
                    if (strArr2.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr2[0], "UTF-8"), URLDecoder.decode(strArr2[1], "UTF-8"));
                    } else if (strArr2.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr2[0], "UTF-8"), "");
                    }
                } catch (UnsupportedEncodingException unused) {
                    com.facebook.p pVar = com.facebook.p.a;
                }
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void G(@NotNull Bundle bundle, @Nullable JSONArray jSONArray) {
        kotlin.jvm.internal.i.f(bundle, "bundle");
        if (jSONArray instanceof boolean[]) {
            bundle.putBooleanArray("media", (boolean[]) jSONArray);
            return;
        }
        if (jSONArray instanceof double[]) {
            bundle.putDoubleArray("media", (double[]) jSONArray);
            return;
        }
        if (jSONArray instanceof int[]) {
            bundle.putIntArray("media", (int[]) jSONArray);
        } else if (jSONArray instanceof long[]) {
            bundle.putLongArray("media", (long[]) jSONArray);
        } else {
            bundle.putString("media", jSONArray.toString());
        }
    }

    @JvmStatic
    public static final void H(@NotNull Bundle bundle, @Nullable String str, @Nullable String str2) {
        if (A(str2)) {
            return;
        }
        bundle.putString(str, str2);
    }

    @JvmStatic
    @Nullable
    public static final HashMap I(@NotNull Parcel parcel) {
        int i2 = parcel.readInt();
        if (i2 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        if (i2 > 0) {
            int i3 = 0;
            do {
                i3++;
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (string != null && string2 != null) {
                    map.put(string, string2);
                }
            } while (i3 < i2);
        }
        return map;
    }

    @JvmStatic
    @NotNull
    public static final String J(@Nullable InputStream inputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[Message.FLAG_RET];
                    while (true) {
                        int i2 = inputStreamReader.read(cArr);
                        if (i2 == -1) {
                            String string = sb.toString();
                            kotlin.jvm.internal.i.e(string, "{\n      bufferedInputStream = BufferedInputStream(inputStream)\n      reader = InputStreamReader(bufferedInputStream)\n      val stringBuilder = StringBuilder()\n      val bufferSize = 1024 * 2\n      val buffer = CharArray(bufferSize)\n      var n = 0\n      while (reader.read(buffer).also { n = it } != -1) {\n        stringBuilder.append(buffer, 0, n)\n      }\n      stringBuilder.toString()\n    }");
                            d(bufferedInputStream);
                            d(inputStreamReader);
                            return string;
                        }
                        sb.append(cArr, 0, i2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    d(bufferedInputStream);
                    d(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            inputStreamReader = null;
        }
    }

    @JvmStatic
    public static final void K(@Nullable Runnable runnable) {
        try {
            com.facebook.p.d().execute(runnable);
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final void L(@NotNull JSONObject jSONObject, @Nullable AttributionIdentifiers attributionIdentifiers, @Nullable String str, boolean z, @NotNull Context context) throws JSONException {
        String strE;
        kotlin.jvm.internal.i.f(context, "context");
        FeatureManager featureManager = FeatureManager.a;
        FeatureManager.Feature feature = FeatureManager.Feature.ServiceUpdateCompliance;
        if (!FeatureManager.b(feature)) {
            jSONObject.put("anon_id", str);
        }
        jSONObject.put("application_tracking_enabled", !z);
        com.facebook.p pVar = com.facebook.p.a;
        jSONObject.put("advertiser_id_collection_enabled", com.facebook.d0.b());
        Object string = null;
        if (attributionIdentifiers != null) {
            boolean zB = FeatureManager.b(feature);
            p0 p0Var = a;
            if (zB) {
                if (Build.VERSION.SDK_INT >= 31) {
                    p0Var.getClass();
                    if (!z(context) || !attributionIdentifiers.e) {
                        jSONObject.put("anon_id", str);
                    }
                } else {
                    p0Var.getClass();
                }
                jSONObject.put("anon_id", str);
            }
            if (attributionIdentifiers.c != null) {
                if (FeatureManager.b(feature)) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        p0Var.getClass();
                        if (!z(context) || !attributionIdentifiers.e) {
                            jSONObject.put("attribution", attributionIdentifiers.c);
                        }
                    } else {
                        p0Var.getClass();
                    }
                    jSONObject.put("attribution", attributionIdentifiers.c);
                } else {
                    jSONObject.put("attribution", attributionIdentifiers.c);
                }
            }
            if (attributionIdentifiers.a() != null) {
                jSONObject.put("advertiser_id", attributionIdentifiers.a());
                jSONObject.put("advertiser_tracking_enabled", !attributionIdentifiers.e);
            }
            if (!attributionIdentifiers.e) {
                ng1.t tVar = ng1.t.a;
                if (dh1.a.b(ng1.t.class)) {
                    strE = null;
                } else {
                    try {
                        boolean z2 = ng1.t.c.get();
                        ng1.t tVar2 = ng1.t.a;
                        if (!z2) {
                            tVar2.b();
                        }
                        HashMap map = new HashMap();
                        map.putAll(ng1.t.d);
                        map.putAll(tVar2.a());
                        strE = E(map);
                    } catch (Throwable th) {
                        dh1.a.a(ng1.t.class, th);
                        strE = null;
                    }
                }
                if (strE.length() != 0) {
                    jSONObject.put("ud", strE);
                }
            }
            Object obj = attributionIdentifiers.d;
            if (obj != null) {
                jSONObject.put("installer_package", obj);
            }
        }
        AppLinkManager appLinkManagerA = AppLinkManager.b.a();
        if (appLinkManagerA != null && !dh1.a.b(appLinkManagerA)) {
            try {
                string = appLinkManagerA.a().getString("campaign_ids", null);
            } catch (Throwable th2) {
                dh1.a.a(appLinkManagerA, th2);
            }
        }
        if (string != null) {
            jSONObject.put("campaign_ids", string);
        }
    }

    @JvmStatic
    public static final void M(@NotNull Context context, @NotNull JSONObject jSONObject) throws JSONException {
        Locale locale;
        String language;
        int i2;
        String country;
        kotlin.jvm.internal.i.f(context, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        a.getClass();
        int i3 = 0;
        if (c == -1 || System.currentTimeMillis() - c >= 1800000) {
            c = System.currentTimeMillis();
            try {
                TimeZone timeZone = TimeZone.getDefault();
                String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
                kotlin.jvm.internal.i.e(displayName, "tz.getDisplayName(tz.inDaylightTime(Date()), TimeZone.SHORT)");
                f = displayName;
                String id = timeZone.getID();
                kotlin.jvm.internal.i.e(id, "tz.id");
                g = id;
            } catch (AssertionError | Exception unused) {
            }
            if (kotlin.jvm.internal.i.a(h, "NoCarrier")) {
                try {
                    Object systemService = context.getSystemService("phone");
                    if (systemService == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
                    }
                    String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                    kotlin.jvm.internal.i.e(networkOperatorName, "telephonyManager.networkOperatorName");
                    h = networkOperatorName;
                } catch (Exception unused2) {
                }
            }
            try {
                if ("mounted".equals(Environment.getExternalStorageState())) {
                    StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    d = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
                }
                d = Math.round(d / 1.073741824E9d);
            } catch (Exception unused3) {
            }
            try {
                if ("mounted".equals(Environment.getExternalStorageState())) {
                    StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    e = ((long) statFs2.getAvailableBlocks()) * ((long) statFs2.getBlockSize());
                }
                e = Math.round(e / 1.073741824E9d);
            } catch (Exception unused4) {
            }
        }
        String packageName = context.getPackageName();
        int i4 = -1;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo == null) {
                return;
            }
            i4 = packageInfo.versionCode;
            i = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused5) {
        }
        jSONArray.put(packageName);
        jSONArray.put(i4);
        jSONArray.put(i);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = context.getResources().getConfiguration().locale;
        } catch (Exception unused6) {
            locale = Locale.getDefault();
        }
        j = locale;
        StringBuilder sb = new StringBuilder();
        Locale locale2 = j;
        String str = "";
        if (locale2 == null || (language = locale2.getLanguage()) == null) {
            language = "";
        }
        sb.append(language);
        sb.append('_');
        Locale locale3 = j;
        if (locale3 != null && (country = locale3.getCountry()) != null) {
            str = country;
        }
        sb.append(str);
        jSONArray.put(sb.toString());
        jSONArray.put(f);
        jSONArray.put(h);
        double d2 = 0.0d;
        try {
            Object systemService2 = context.getSystemService("display");
            Display display = null;
            DisplayManager displayManager = systemService2 instanceof DisplayManager ? (DisplayManager) systemService2 : null;
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            }
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getMetrics(displayMetrics);
                int i5 = displayMetrics.widthPixels;
                try {
                    int i6 = displayMetrics.heightPixels;
                    try {
                        d2 = displayMetrics.density;
                    } catch (Exception unused7) {
                    }
                    i2 = i6;
                    i3 = i5;
                } catch (Exception unused8) {
                    i3 = i5;
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
        } catch (Exception unused9) {
        }
        jSONArray.put(i3);
        jSONArray.put(i2);
        jSONArray.put(new DecimalFormat("#.##").format(d2));
        int i7 = b;
        if (i7 <= 0) {
            try {
                File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new o0());
                if (fileArrListFiles != null) {
                    b = fileArrListFiles.length;
                }
            } catch (Exception unused10) {
            }
            if (b <= 0) {
                b = Math.max(Runtime.getRuntime().availableProcessors(), 1);
            }
            i7 = b;
        }
        jSONArray.put(i7);
        jSONArray.put(d);
        jSONArray.put(e);
        jSONArray.put(g);
        jSONObject.put("extinfo", jSONArray.toString());
    }

    @JvmStatic
    @Nullable
    public static final String N(@Nullable String str) {
        if (str == null) {
            return null;
        }
        a.getClass();
        byte[] bytes = str.getBytes(kotlin.text.d.b);
        kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return u("SHA-256", bytes);
    }

    @JvmStatic
    public static final void O(@NotNull Parcel parcel, @Nullable Map<String, String> map) {
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            parcel.writeString(key);
            parcel.writeString(value);
        }
    }

    @JvmStatic
    @NotNull
    public static final Uri a(@Nullable Bundle bundle, @Nullable String str, @Nullable String str2) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri uriBuild = builder.build();
        kotlin.jvm.internal.i.e(uriBuild, "builder.build()");
        return uriBuild;
    }

    public static void b(Context context, String str) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        Object[] array = kotlin.text.w.M(cookie, new String[]{";"}, 0, 6).toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        int length = strArr.length;
        int i2 = 0;
        while (i2 < length) {
            String str2 = strArr[i2];
            i2++;
            Object[] array2 = kotlin.text.w.M(str2, new String[]{"="}, 0, 6).toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr2 = (String[]) array2;
            if (strArr2.length > 0) {
                String str3 = strArr2[0];
                int length2 = str3.length() - 1;
                int i3 = 0;
                boolean z = false;
                while (i3 <= length2) {
                    boolean z2 = kotlin.jvm.internal.i.h(str3.charAt(!z ? i3 : length2), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z2) {
                        i3++;
                    } else {
                        z = true;
                    }
                }
                cookieManager.setCookie(str, kotlin.jvm.internal.i.l("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;", str3.subSequence(i3, length2 + 1).toString()));
            }
        }
        cookieManager.removeExpiredCookie();
    }

    @JvmStatic
    public static final void c(@NotNull Context context) {
        try {
            a.getClass();
            b(context, "facebook.com");
            b(context, ".facebook.com");
            b(context, "https://facebook.com");
            b(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final void d(@Nullable Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    @JvmStatic
    @Nullable
    public static final String e(@Nullable String str) {
        return A(str) ? "" : str;
    }

    @JvmStatic
    @Nullable
    public static final HashSet<String> f(@Nullable JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet<String> hashSet = new HashSet<>();
        int length = jSONArray.length();
        if (length > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                String string = jSONArray.getString(i2);
                kotlin.jvm.internal.i.e(string, "jsonArray.getString(i)");
                hashSet.add(string);
                if (i3 >= length) {
                    break;
                }
                i2 = i3;
            }
        }
        return hashSet;
    }

    @JvmStatic
    @NotNull
    public static final ArrayList g(@NotNull JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            if (length > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    String string = jSONArray.getString(i2);
                    kotlin.jvm.internal.i.e(string, "jsonArray.getString(i)");
                    arrayList.add(string);
                    if (i3 >= length) {
                        break;
                    }
                    i2 = i3;
                }
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    @JvmStatic
    @NotNull
    public static final HashMap h(@NotNull JSONObject jSONObject) {
        int length;
        kotlin.jvm.internal.i.f(jSONObject, "jsonObject");
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null && (length = jSONArrayNames.length()) > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                try {
                    String string = jSONArrayNames.getString(i2);
                    kotlin.jvm.internal.i.e(string, "keys.getString(i)");
                    Object objH = jSONObject.get(string);
                    if (objH instanceof JSONObject) {
                        objH = h((JSONObject) objH);
                    }
                    kotlin.jvm.internal.i.e(objH, "value");
                    map.put(string, objH);
                } catch (JSONException unused) {
                }
                if (i3 >= length) {
                    break;
                }
                i2 = i3;
            }
        }
        return map;
    }

    @JvmStatic
    @NotNull
    public static final HashMap i(@NotNull JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null) {
                kotlin.jvm.internal.i.e(next, "key");
                map.put(next, strOptString);
            }
        }
        return map;
    }

    @JvmStatic
    public static final int j(@Nullable InputStream inputStream, @NotNull OutputStream outputStream) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[Message.FLAG_REQ_BIT2];
                int i2 = 0;
                while (true) {
                    int i3 = bufferedInputStream2.read(bArr);
                    if (i3 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, i3);
                    i2 += i3;
                }
                bufferedInputStream2.close();
                if (inputStream == null) {
                    return i2;
                }
                inputStream.close();
                return i2;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @JvmStatic
    public static final void k(@Nullable URLConnection uRLConnection) {
        if (uRLConnection == null || !(uRLConnection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) uRLConnection).disconnect();
    }

    @JvmStatic
    @NotNull
    public static final String l(@Nullable Context context) {
        if (context == null) {
            return "null";
        }
        return context == context.getApplicationContext() ? "unknown" : context.getClass().getSimpleName();
    }

    @JvmStatic
    @NotNull
    public static final String m(@NotNull Context context) {
        try {
            com.facebook.p pVar = com.facebook.p.a;
            q0.g();
            String str = com.facebook.p.f;
            if (str != null) {
                return str;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i2 = applicationInfo.labelRes;
            if (i2 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i2);
            kotlin.jvm.internal.i.e(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    @JvmStatic
    @Nullable
    public static final Date n(@Nullable Bundle bundle, @Nullable String str, @NotNull Date date) {
        long jLongValue;
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            jLongValue = ((Number) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                jLongValue = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        if (jLongValue == 0) {
            return new Date(Long.MAX_VALUE);
        }
        return new Date((jLongValue * 1000) + date.getTime());
    }

    @JvmStatic
    @Nullable
    public static final JSONObject o() {
        if (dh1.a.b(p0.class)) {
            return null;
        }
        try {
            String string = com.facebook.p.a().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            dh1.a.a(p0.class, th);
            return null;
        }
    }

    public static GraphRequest p(String str) {
        Bundle bundle = new Bundle();
        AccessToken.INSTANCE.getClass();
        AccessToken accessTokenD = AccessToken.Companion.d();
        bundle.putString(ProtocolConst.KEY_FIELDS, kotlin.jvm.internal.i.a((accessTokenD == null || accessTokenD.getGraphDomain() == null) ? AccessToken.DEFAULT_GRAPH_DOMAIN : accessTokenD.getGraphDomain(), "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name");
        bundle.putString(AccessToken.ACCESS_TOKEN_KEY, str);
        GraphRequest graphRequest = new GraphRequest(null, "me", null, null, new com.facebook.q(), 32);
        graphRequest.d = bundle;
        graphRequest.k(HttpMethod.GET);
        return graphRequest;
    }

    @JvmStatic
    public static final void q(@NotNull final a aVar, @NotNull final String str) {
        kotlin.jvm.internal.i.f(str, CommonConstant.KEY_ACCESS_TOKEN);
        ConcurrentHashMap<String, JSONObject> concurrentHashMap = i0.a;
        JSONObject jSONObject = i0.a.get(str);
        if (jSONObject != null) {
            aVar.a(jSONObject);
            return;
        }
        GraphRequest.b bVar = new GraphRequest.b() { // from class: com.facebook.internal.n0
            @Override // com.facebook.GraphRequest.b
            public final void a(GraphResponse graphResponse) {
                p0.a aVar2 = aVar;
                String str2 = str;
                kotlin.jvm.internal.i.f(str2, "$accessToken");
                FacebookRequestError facebookRequestError = graphResponse.c;
                if (facebookRequestError != null) {
                    aVar2.b(facebookRequestError.getException());
                    return;
                }
                ConcurrentHashMap<String, JSONObject> concurrentHashMap2 = i0.a;
                JSONObject jSONObject2 = graphResponse.d;
                if (jSONObject2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                i0.a.put(str2, jSONObject2);
                aVar2.a(jSONObject2);
            }
        };
        a.getClass();
        GraphRequest graphRequestP = p(str);
        graphRequestP.j(bVar);
        graphRequestP.d();
    }

    @JvmStatic
    @Nullable
    public static final Method r(@NotNull Class<?> cls, @NotNull String str, @NotNull Class<?>... clsArr) {
        kotlin.jvm.internal.i.f(clsArr, "parameterTypes");
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final Method s(@NotNull String str, @NotNull String str2, @NotNull Class<?>... clsArr) {
        try {
            return r(Class.forName(str), str2, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final Object t(@Nullable String str, @Nullable String str2, @NotNull JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.i.f(jSONObject, "jsonObject");
        Object objOpt = jSONObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new FacebookException("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt(str2, objOpt);
        return jSONObject2;
    }

    public static String u(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            kotlin.jvm.internal.i.e(messageDigest, "hash");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            kotlin.jvm.internal.i.e(bArrDigest, "digest");
            int length = bArrDigest.length;
            int i2 = 0;
            while (i2 < length) {
                byte b2 = bArrDigest[i2];
                i2++;
                sb.append(Integer.toHexString((b2 >> 4) & 15));
                sb.append(Integer.toHexString(b2 & 15));
            }
            String string = sb.toString();
            kotlin.jvm.internal.i.e(string, "builder.toString()");
            return string;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final Object v(@Nullable Object obj, @NotNull Method method, @NotNull Object... objArr) {
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean w() {
        try {
            Intent intent = new Intent(com.huawei.hms.support.api.entity.common.CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(Uri.parse(String.format("fb%s://applinks", Arrays.copyOf(new Object[]{com.facebook.p.b()}, 1))));
            Context contextA = com.facebook.p.a();
            PackageManager packageManager = contextA.getPackageManager();
            String packageName = contextA.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            kotlin.jvm.internal.i.e(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.i.a(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @JvmStatic
    public static final boolean x(@NotNull FragmentActivity fragmentActivity) {
        kotlin.jvm.internal.i.f(fragmentActivity, "context");
        if (Build.VERSION.SDK_INT >= 27) {
            return fragmentActivity.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String str = Build.DEVICE;
        return str != null && new Regex(".+_cheets|cheets_.+").matches(str);
    }

    @JvmStatic
    public static final boolean y() {
        if (dh1.a.b(p0.class)) {
            return false;
        }
        try {
            JSONObject jSONObjectO = o();
            if (jSONObjectO == null) {
                return false;
            }
            try {
                JSONArray jSONArray = jSONObjectO.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                if (length > 0) {
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        String string = jSONArray.getString(i2);
                        kotlin.jvm.internal.i.e(string, "options.getString(i)");
                        String lowerCase = string.toLowerCase();
                        kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (lowerCase.equals("ldu")) {
                            return true;
                        }
                        if (i3 < length) {
                            i2 = i3;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        } catch (Throwable th) {
            dh1.a.a(p0.class, th);
            return false;
        }
    }

    public static boolean z(Context context) {
        Method methodS = s("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodS != null) {
            Object objV = v(null, methodS, context);
            if ((objV instanceof Integer) && kotlin.jvm.internal.i.a(objV, 0)) {
                return true;
            }
        }
        return false;
    }
}
