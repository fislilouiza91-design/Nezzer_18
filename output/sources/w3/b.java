package w3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.g;
import anet.channel.util.ALog;
import anetwork.channel.http.NetworkSdkSetting;
import com.taobao.alivfssdk.cache.IAVFSCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    public static volatile c3.b N = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f71839a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f71840b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f71841c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList f71842d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile long f71843e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f71844f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f71845g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f71846h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ArrayList f71847i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile int f71848j = 10000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile boolean f71849k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile int f71850l = 60000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f71851m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f71852n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f71853o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile boolean f71854p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile boolean f71855q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile boolean f71856r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile boolean f71857s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile boolean f71858t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile boolean f71859u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile boolean f71860v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static volatile long f71861w = 1500;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f71862x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f71863y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<Pair<String, String>> f71864z = null;
    public static volatile ConcurrentHashMap<String, List<Pair<String, String>>> A = null;
    public static volatile CopyOnWriteArrayList<String> B = null;
    public static volatile boolean C = true;
    public static volatile boolean D = false;
    public static volatile String E = null;
    public static volatile int F = 168;
    public static volatile int G = 3000;
    public static volatile boolean H = false;
    public static volatile boolean I = true;
    public static volatile CopyOnWriteArrayList<String> J = null;
    public static volatile boolean K = true;
    public static volatile boolean L = true;
    public static volatile boolean M = false;
    public static final ConcurrentHashMap<String, Integer> O = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList P = new CopyOnWriteArrayList();

    public static void A(boolean z12) {
        f71854p = z12;
    }

    public static void B(int i12) {
        f71848j = i12;
    }

    public static void C(boolean z12) {
        f71849k = z12;
    }

    public static void D(boolean z12) {
        f71857s = z12;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("WIDGET_LOCAL_INSTANCE_ENABLE", f71857s);
        editorEdit.apply();
    }

    public static void E(String str) {
        ALog.f("anet.NetworkConfigCenter", "updateRequestWhiteList", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f71846h = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i12 = 0; i12 < length; i12++) {
                String string = jSONArray.getString(i12);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f71846h = copyOnWriteArrayList;
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse bizId failed", null, e12, new Object[0]);
        }
    }

    public static void F(String str) {
        ALog.f("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f71845g = null;
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f71847i);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i12 = 0; i12 < length; i12++) {
                            Object obj2 = jSONArray.get(i12);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e12, new Object[0]);
        }
        f71845g = concurrentHashMap;
    }

    public static void a() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext());
        f71843e = defaultSharedPreferences.getLong("Cache.Flag", 0L);
        boolean z12 = false;
        f71856r = defaultSharedPreferences.getBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", false);
        f71857s = defaultSharedPreferences.getBoolean("WIDGET_LOCAL_INSTANCE_ENABLE", false);
        f71858t = defaultSharedPreferences.getBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", true);
        f71860v = defaultSharedPreferences.getBoolean("ALLOW_ADD_AB_HEADER_IN_MTOP", true);
        C = defaultSharedPreferences.getBoolean("MULTI_PATH_ENABLE", true);
        I = defaultSharedPreferences.getBoolean("NETWORK_DIAGNOSIS_ENABLE", true);
        w(defaultSharedPreferences.getString("MULTI_PATH_WHITE_BIZ", ""));
        x(defaultSharedPreferences.getString("MULTI_PATH_WHITE_URL", ""));
        s(defaultSharedPreferences.getString("MULTI_PATH_WHITE_AB", ""));
        f71861w = defaultSharedPreferences.getLong("MULTI_PATH_TRIGGER_TIME", 1500L);
        L = defaultSharedPreferences.getBoolean("NETWORK_ANALYSIS_MONITOR", true);
        K = defaultSharedPreferences.getBoolean("network_falco_id_enable", true);
        l(defaultSharedPreferences.getString("network_falco_id_white_list", ""));
        if (defaultSharedPreferences.contains("network_session_wait_time")) {
            G = defaultSharedPreferences.getInt("network_session_wait_time", 3000);
        }
        m(defaultSharedPreferences.getString("network_http_cache_config", ""));
        NetworkSdkSetting.getContext();
        Boolean boolH = u3.a.h("network_mpquic_user_switch");
        if (boolH != null && boolH.booleanValue()) {
            z12 = true;
        }
        H = defaultSharedPreferences.getBoolean("NETWORK_MP_QUIC_ENABLE", z12);
        anet.channel.b.I2(H);
        anet.channel.b.o2(defaultSharedPreferences.getBoolean("HTTP3_ENABLE", true));
    }

    public static void b(boolean z12) {
        f71860v = z12;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_ADD_AB_HEADER_IN_MTOP", f71860v);
        editorEdit.apply();
    }

    public static void c(String str) {
        ALog.f("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i12 = 0; i12 < length; i12++) {
                            Object obj2 = jSONArray.get(i12);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    } else if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f71847i);
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e12, new Object[0]);
        }
    }

    public static void d(boolean z12) {
        f71858t = z12;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", f71858t);
        editorEdit.apply();
    }

    public static void e(String str) {
        if (g.o()) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i12 = 0; i12 < length; i12++) {
                    String string = jSONArray.getString(i12);
                    if (s3.b.a(string)) {
                        arrayList.add(string);
                    }
                }
                r3.g.f().a(arrayList);
            } catch (JSONException e12) {
                ALog.d("anet.NetworkConfigCenter", "parse hosts failed", null, e12, new Object[0]);
            }
        }
    }

    public static void f(int i12) {
        f71850l = i12;
    }

    public static void g(boolean z12) {
        f71844f = z12;
    }

    public static void h(long j12) {
        if (j12 != f71843e) {
            ALog.f("anet.NetworkConfigCenter", "set cache flag", null, "old", Long.valueOf(f71843e), "new", Long.valueOf(j12));
            f71843e = j12;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            editorEdit.putLong("Cache.Flag", f71843e);
            editorEdit.apply();
            ArrayList arrayList = v3.b.f71217a;
            ALog.h("anet.CacheManager", "clearAllCache", null, new Object[0]);
            Iterator it = v3.b.f71217a.iterator();
            while (it.hasNext()) {
                try {
                    b3.a aVar = ((v3.b.a) it.next()).f71220a;
                    if (b3.a.f5577d) {
                        try {
                            IAVFSCache iAVFSCache = aVar.f5583c;
                            if (iAVFSCache != null) {
                                iAVFSCache.removeAllObject(b3.a.f5580g);
                            }
                        } catch (Exception e12) {
                            ALog.d("anet.AVFSCacheImpl", "clear cache failed", null, e12, new Object[0]);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void i(boolean z12) {
        f71856r = z12;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", f71856r);
        editorEdit.apply();
    }

    public static void j(String str) {
        ALog.f("anet.NetworkConfigCenter", "setDegradeRequestList", null, "Degrade List", str);
        if (TextUtils.isEmpty(str)) {
            f71853o = null;
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f71847i);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i12 = 0; i12 < length; i12++) {
                            Object obj2 = jSONArray.get(i12);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e12, new Object[0]);
        }
        f71853o = concurrentHashMap;
    }

    public static void k(boolean z12) {
        K = z12;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("network_falco_id_enable", K);
        editorEdit.apply();
    }

    public static void l(String str) {
        if (TextUtils.isEmpty(str)) {
            J = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i12 = 0; i12 < length; i12++) {
                String string = jSONArray.getString(i12);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            J = copyOnWriteArrayList;
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse host failed", null, e12, new Object[0]);
        }
    }

    public static void m(String str) {
        if (TextUtils.isEmpty(str)) {
            f71842d.clear();
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                copyOnWriteArrayList.add(v3.a.b(jSONArray.getJSONObject(i12)));
            }
        } catch (Exception e12) {
            ALog.d("anet.NetworkConfigCenter", "[setCacheConfigs]error.", null, e12, new Object[0]);
        }
        f71842d = copyOnWriteArrayList;
    }

    public static void n(boolean z12) {
        f71841c = z12;
    }

    public static void o(boolean z12) {
        f71859u = z12;
    }

    public static void p(int i12, String str) {
        O.put(str, Integer.valueOf(i12));
    }

    public static void q(String str) {
        ALog.f("anet.NetworkConfigCenter", "setMonitorRequestBizList", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f71852n = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i12 = 0; i12 < length; i12++) {
                String string = jSONArray.getString(i12);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f71852n = copyOnWriteArrayList;
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse bizId failed", null, e12, new Object[0]);
        }
    }

    public static void r(String str) {
        if (TextUtils.isEmpty(str)) {
            f71851m = null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("host");
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i12 = 0; i12 < length; i12++) {
                String string = jSONArray.getString(i12);
                if (s3.b.a(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f71851m = copyOnWriteArrayList;
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse hosts failed", null, e12, new Object[0]);
        }
    }

    public static void s(String str) {
        if (TextUtils.isEmpty(str)) {
            f71864z = null;
            A = null;
            B = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ConcurrentHashMap<String, List<Pair<String, String>>> concurrentHashMap = new ConcurrentHashMap<>();
            CopyOnWriteArrayList<Pair<String, String>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            CopyOnWriteArrayList<String> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i12);
                String string = jSONObject.getString("ab");
                if (!TextUtils.isEmpty(string)) {
                    g.d();
                    Boolean boolH = u3.a.h("network_multi_path_" + string);
                    if (boolH != null && boolH.booleanValue()) {
                        copyOnWriteArrayList2.add(string);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("url");
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Object obj = jSONObjectOptJSONObject.get(next);
                                if (obj instanceof JSONArray) {
                                    JSONArray jSONArray2 = (JSONArray) obj;
                                    int length = jSONArray2.length();
                                    List<Pair<String, String>> arrayList = concurrentHashMap.get(next);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList<>(length);
                                    }
                                    for (int i13 = 0; i13 < length; i13++) {
                                        arrayList.add(Pair.create(jSONArray2.getString(i13), string));
                                    }
                                    if (!arrayList.isEmpty()) {
                                        concurrentHashMap.put(next, arrayList);
                                    }
                                }
                            }
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("biz");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                                String string2 = jSONArrayOptJSONArray.getString(i14);
                                if (!string2.isEmpty()) {
                                    copyOnWriteArrayList.add(Pair.create(string2, string));
                                }
                            }
                        }
                    }
                }
            }
            f71864z = copyOnWriteArrayList;
            A = concurrentHashMap;
            B = copyOnWriteArrayList2;
        } catch (Exception e12) {
            ALog.d("anet.NetworkConfigCenter", "parse failed", null, e12, new Object[0]);
        }
    }

    public static void t(boolean z12) {
        C = z12;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("MULTI_PATH_ENABLE", C);
        editorEdit.apply();
    }

    public static void u(long j12) {
        f71861w = j12;
    }

    public static void v(String str) {
        E = str;
    }

    public static void w(String str) {
        ALog.f("anet.NetworkConfigCenter", "setMultiPathWhiteBiz", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f71862x = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i12 = 0; i12 < length; i12++) {
                String string = jSONArray.getString(i12);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f71862x = copyOnWriteArrayList;
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse biz failed", null, e12, new Object[0]);
        }
    }

    public static void x(String str) {
        ALog.f("anet.NetworkConfigCenter", "setMultiPathWhiteURL", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f71863y = null;
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f71847i);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i12 = 0; i12 < length; i12++) {
                            Object obj2 = jSONArray.get(i12);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e12) {
            ALog.d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e12, new Object[0]);
        }
        f71863y = concurrentHashMap;
    }

    public static void y(boolean z12) {
        L = z12;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("NETWORK_ANALYSIS_MONITOR", L);
        editorEdit.apply();
    }

    public static void z(boolean z12) {
        I = z12;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("NETWORK_DIAGNOSIS_ENABLE", I);
        editorEdit.apply();
    }
}
