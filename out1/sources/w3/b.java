package w3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.g;
import anet.channel.util.ALog;
import anetwork.channel.http.NetworkSdkSetting;
import com.alibaba.global.verifysdk.widget.CodeInputView;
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
    public static volatile boolean f16707a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f16708b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f16709c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList f16710d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile long f16711e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f16712f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f16713g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f16714h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ArrayList f16715i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile int f16716j = 10000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile boolean f16717k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile int f16718l = 60000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f16719m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f16720n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f16721o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile boolean f16722p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile boolean f16723q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile boolean f16724r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile boolean f16725s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile boolean f16726t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile boolean f16727u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile boolean f16728v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static volatile long f16729w = 1500;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<String> f16730x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f16731y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static volatile CopyOnWriteArrayList<Pair<String, String>> f16732z = null;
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

    public static void A(boolean z10) {
        f16722p = z10;
    }

    public static void B(int i10) {
        f16716j = i10;
    }

    public static void C(boolean z10) {
        f16717k = z10;
    }

    public static void D(boolean z10) {
        f16725s = z10;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("WIDGET_LOCAL_INSTANCE_ENABLE", f16725s);
        editorEdit.apply();
    }

    public static void E(String str) {
        ALog.f("anet.NetworkConfigCenter", "updateRequestWhiteList", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f16714h = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jSONArray.getString(i10);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f16714h = copyOnWriteArrayList;
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse bizId failed", null, e10, new Object[0]);
        }
    }

    public static void F(String str) {
        ALog.f("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f16713g = null;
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
                        concurrentHashMap.put(next, f16715i);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i10 = 0; i10 < length; i10++) {
                            Object obj2 = jSONArray.get(i10);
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
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e10, new Object[0]);
        }
        f16713g = concurrentHashMap;
    }

    public static void a() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext());
        f16711e = defaultSharedPreferences.getLong("Cache.Flag", 0L);
        boolean z10 = false;
        f16724r = defaultSharedPreferences.getBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", false);
        f16725s = defaultSharedPreferences.getBoolean("WIDGET_LOCAL_INSTANCE_ENABLE", false);
        f16726t = defaultSharedPreferences.getBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", true);
        f16728v = defaultSharedPreferences.getBoolean("ALLOW_ADD_AB_HEADER_IN_MTOP", true);
        C = defaultSharedPreferences.getBoolean("MULTI_PATH_ENABLE", true);
        I = defaultSharedPreferences.getBoolean("NETWORK_DIAGNOSIS_ENABLE", true);
        w(defaultSharedPreferences.getString("MULTI_PATH_WHITE_BIZ", CodeInputView.EMPTY_TEXT));
        x(defaultSharedPreferences.getString("MULTI_PATH_WHITE_URL", CodeInputView.EMPTY_TEXT));
        s(defaultSharedPreferences.getString("MULTI_PATH_WHITE_AB", CodeInputView.EMPTY_TEXT));
        f16729w = defaultSharedPreferences.getLong("MULTI_PATH_TRIGGER_TIME", 1500L);
        L = defaultSharedPreferences.getBoolean("NETWORK_ANALYSIS_MONITOR", true);
        K = defaultSharedPreferences.getBoolean("network_falco_id_enable", true);
        l(defaultSharedPreferences.getString("network_falco_id_white_list", CodeInputView.EMPTY_TEXT));
        if (defaultSharedPreferences.contains("network_session_wait_time")) {
            G = defaultSharedPreferences.getInt("network_session_wait_time", 3000);
        }
        m(defaultSharedPreferences.getString("network_http_cache_config", CodeInputView.EMPTY_TEXT));
        NetworkSdkSetting.getContext();
        Boolean boolH = u3.a.h("network_mpquic_user_switch");
        if (boolH != null && boolH.booleanValue()) {
            z10 = true;
        }
        H = defaultSharedPreferences.getBoolean("NETWORK_MP_QUIC_ENABLE", z10);
        anet.channel.b.I2(H);
        anet.channel.b.o2(defaultSharedPreferences.getBoolean("HTTP3_ENABLE", true));
    }

    public static void b(boolean z10) {
        f16728v = z10;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_ADD_AB_HEADER_IN_MTOP", f16728v);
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
                        for (int i10 = 0; i10 < length; i10++) {
                            Object obj2 = jSONArray.get(i10);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    } else if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f16715i);
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e10, new Object[0]);
        }
    }

    public static void d(boolean z10) {
        f16726t = z10;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", f16726t);
        editorEdit.apply();
    }

    public static void e(String str) {
        if (g.o()) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i10 = 0; i10 < length; i10++) {
                    String string = jSONArray.getString(i10);
                    if (s3.b.a(string)) {
                        arrayList.add(string);
                    }
                }
                r3.g.f().a(arrayList);
            } catch (JSONException e10) {
                ALog.d("anet.NetworkConfigCenter", "parse hosts failed", null, e10, new Object[0]);
            }
        }
    }

    public static void f(int i10) {
        f16718l = i10;
    }

    public static void g(boolean z10) {
        f16712f = z10;
    }

    public static void h(long j10) {
        if (j10 != f16711e) {
            ALog.f("anet.NetworkConfigCenter", "set cache flag", null, "old", Long.valueOf(f16711e), "new", Long.valueOf(j10));
            f16711e = j10;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            editorEdit.putLong("Cache.Flag", f16711e);
            editorEdit.apply();
            ArrayList arrayList = v3.b.f16576a;
            ALog.h("anet.CacheManager", "clearAllCache", null, new Object[0]);
            Iterator it = v3.b.f16576a.iterator();
            while (it.hasNext()) {
                try {
                    b3.a aVar = ((v3.b.a) it.next()).f16579a;
                    if (b3.a.f4463d) {
                        try {
                            IAVFSCache iAVFSCache = aVar.f4469c;
                            if (iAVFSCache != null) {
                                iAVFSCache.removeAllObject(b3.a.f4466g);
                            }
                        } catch (Exception e10) {
                            ALog.d("anet.AVFSCacheImpl", "clear cache failed", null, e10, new Object[0]);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void i(boolean z10) {
        f16724r = z10;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", f16724r);
        editorEdit.apply();
    }

    public static void j(String str) {
        ALog.f("anet.NetworkConfigCenter", "setDegradeRequestList", null, "Degrade List", str);
        if (TextUtils.isEmpty(str)) {
            f16721o = null;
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
                        concurrentHashMap.put(next, f16715i);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i10 = 0; i10 < length; i10++) {
                            Object obj2 = jSONArray.get(i10);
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
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e10, new Object[0]);
        }
        f16721o = concurrentHashMap;
    }

    public static void k(boolean z10) {
        K = z10;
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
            for (int i10 = 0; i10 < length; i10++) {
                String string = jSONArray.getString(i10);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            J = copyOnWriteArrayList;
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse host failed", null, e10, new Object[0]);
        }
    }

    public static void m(String str) {
        if (TextUtils.isEmpty(str)) {
            f16710d.clear();
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                copyOnWriteArrayList.add(v3.a.b(jSONArray.getJSONObject(i10)));
            }
        } catch (Exception e10) {
            ALog.d("anet.NetworkConfigCenter", "[setCacheConfigs]error.", null, e10, new Object[0]);
        }
        f16710d = copyOnWriteArrayList;
    }

    public static void n(boolean z10) {
        f16709c = z10;
    }

    public static void o(boolean z10) {
        f16727u = z10;
    }

    public static void p(int i10, String str) {
        O.put(str, Integer.valueOf(i10));
    }

    public static void q(String str) {
        ALog.f("anet.NetworkConfigCenter", "setMonitorRequestBizList", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f16720n = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jSONArray.getString(i10);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f16720n = copyOnWriteArrayList;
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse bizId failed", null, e10, new Object[0]);
        }
    }

    public static void r(String str) {
        if (TextUtils.isEmpty(str)) {
            f16719m = null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("host");
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jSONArray.getString(i10);
                if (s3.b.a(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f16719m = copyOnWriteArrayList;
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse hosts failed", null, e10, new Object[0]);
        }
    }

    public static void s(String str) {
        if (TextUtils.isEmpty(str)) {
            f16732z = null;
            A = null;
            B = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ConcurrentHashMap<String, List<Pair<String, String>>> concurrentHashMap = new ConcurrentHashMap<>();
            CopyOnWriteArrayList<Pair<String, String>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            CopyOnWriteArrayList<String> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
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
                                    for (int i11 = 0; i11 < length; i11++) {
                                        arrayList.add(Pair.create(jSONArray2.getString(i11), string));
                                    }
                                    if (!arrayList.isEmpty()) {
                                        concurrentHashMap.put(next, arrayList);
                                    }
                                }
                            }
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("biz");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                                String string2 = jSONArrayOptJSONArray.getString(i12);
                                if (!string2.isEmpty()) {
                                    copyOnWriteArrayList.add(Pair.create(string2, string));
                                }
                            }
                        }
                    }
                }
            }
            f16732z = copyOnWriteArrayList;
            A = concurrentHashMap;
            B = copyOnWriteArrayList2;
        } catch (Exception e10) {
            ALog.d("anet.NetworkConfigCenter", "parse failed", null, e10, new Object[0]);
        }
    }

    public static void t(boolean z10) {
        C = z10;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("MULTI_PATH_ENABLE", C);
        editorEdit.apply();
    }

    public static void u(long j10) {
        f16729w = j10;
    }

    public static void v(String str) {
        E = str;
    }

    public static void w(String str) {
        ALog.f("anet.NetworkConfigCenter", "setMultiPathWhiteBiz", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f16730x = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jSONArray.getString(i10);
                if (!string.isEmpty()) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f16730x = copyOnWriteArrayList;
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse biz failed", null, e10, new Object[0]);
        }
    }

    public static void x(String str) {
        ALog.f("anet.NetworkConfigCenter", "setMultiPathWhiteURL", null, "White List", str);
        if (TextUtils.isEmpty(str)) {
            f16731y = null;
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
                        concurrentHashMap.put(next, f16715i);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i10 = 0; i10 < length; i10++) {
                            Object obj2 = jSONArray.get(i10);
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
        } catch (JSONException e10) {
            ALog.d("anet.NetworkConfigCenter", "parse jsonObject failed", null, e10, new Object[0]);
        }
        f16731y = concurrentHashMap;
    }

    public static void y(boolean z10) {
        L = z10;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("NETWORK_ANALYSIS_MONITOR", L);
        editorEdit.apply();
    }

    public static void z(boolean z10) {
        I = z10;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("NETWORK_DIAGNOSIS_ENABLE", I);
        editorEdit.apply();
    }
}
