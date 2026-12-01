package iz1;

import android.os.Build;
import android.text.TextUtils;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.google.android.gms.internal.auth.t3;
import com.taobao.orange.OConstant;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.android.spdy.SpdyAgent;
import org.android.spdy.spduLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f56735a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f56736b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f56737c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f56738d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f56739e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f56740f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f56741g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f56742h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile long f56743i = 5000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile long f56744j = 6000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile boolean f56745k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile boolean f56746l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile long f56747m = 2500;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile long f56748n = OrderTotalData.PriceReminder.DEFAULT_DURATION_MS;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f56749o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile long f56750p = 1500;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile long f56751q = OrderTotalData.PriceReminder.DEFAULT_DURATION_MS;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f56752r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f56753s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f56754t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile long f56755u = 604800000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile boolean f56756v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static volatile boolean f56757w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile boolean f56758x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile boolean f56759y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static volatile boolean f56760z = true;
    public static CopyOnWriteArrayList<String> A = null;
    public static CopyOnWriteArrayList<String> B = null;
    public static volatile String C = null;
    public static CopyOnWriteArrayList<String> D = null;
    public static CopyOnWriteArrayList<String> E = null;
    public static volatile boolean F = true;
    public static CopyOnWriteArrayList<String> G = null;
    public static volatile boolean H = false;
    public static CopyOnWriteArrayList<String> I = null;
    public static CopyOnWriteArrayList<String> J = null;
    public static volatile boolean K = true;
    public static volatile long L = 15000;
    public static volatile boolean M = false;
    public static volatile boolean N = true;
    public static volatile boolean O = false;
    public static volatile boolean P = false;
    public static volatile boolean Q = false;
    public static volatile boolean R = false;
    public static volatile boolean S = false;
    public static volatile boolean T = false;
    public static volatile boolean U = false;
    public static volatile boolean V = false;
    public static volatile boolean W = false;
    public static volatile boolean X = false;
    public static volatile boolean Y = false;
    public static volatile long Z = 0;

    public static void A(String str) {
        char c12;
        JSONArray jSONArray;
        if (TextUtils.isEmpty(str)) {
            f56749o = null;
            f56752r = null;
            return;
        }
        try {
            JSONArray jSONArray2 = new JSONArray(str);
            int i12 = 0;
            while (i12 < jSONArray2.length()) {
                ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
                JSONObject jSONObject = jSONArray2.getJSONObject(i12);
                String string = jSONObject.getString("type");
                if (TextUtils.isEmpty(string)) {
                    jSONArray = jSONArray2;
                } else {
                    long jOptLong = jSONObject.optLong("request_idle_time");
                    long jOptLong2 = jSONObject.optLong("body_idle_time");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("url");
                    if (jSONObjectOptJSONObject == null) {
                        jSONArray = jSONArray2;
                    } else {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj = jSONObjectOptJSONObject.get(next);
                            try {
                                if ("*".equals(obj)) {
                                    concurrentHashMap.put(next, f56735a);
                                } else {
                                    if (obj instanceof JSONArray) {
                                        JSONArray jSONArray3 = (JSONArray) obj;
                                        int length = jSONArray3.length();
                                        try {
                                            ArrayList arrayList = new ArrayList(length);
                                            int i13 = 0;
                                            while (i13 < length) {
                                                try {
                                                    Object obj2 = jSONArray3.get(i13);
                                                    jSONArray2 = jSONArray2;
                                                    try {
                                                        if (obj2 instanceof String) {
                                                            arrayList.add((String) obj2);
                                                        }
                                                        i13++;
                                                        jSONArray2 = jSONArray2;
                                                    } catch (Exception unused) {
                                                    }
                                                } catch (Exception unused2) {
                                                    jSONArray2 = jSONArray2;
                                                }
                                            }
                                            jSONArray2 = jSONArray2;
                                            if (!arrayList.isEmpty()) {
                                                concurrentHashMap.put(next, arrayList);
                                            }
                                        } catch (Exception unused3) {
                                        }
                                        jSONArray2 = jSONArray2;
                                    }
                                    jSONArray2 = jSONArray2;
                                }
                            } catch (Exception unused4) {
                            }
                            jSONArray2 = jSONArray2;
                        }
                        jSONArray = jSONArray2;
                        c12 = 0;
                        try {
                            if ("fast".equalsIgnoreCase(string)) {
                                if (jOptLong > 0) {
                                    f56750p = jOptLong;
                                }
                                if (jOptLong2 > 0) {
                                    f56751q = jOptLong2;
                                }
                                if (!concurrentHashMap.isEmpty()) {
                                    f56752r = concurrentHashMap;
                                }
                            } else if ("normal".equalsIgnoreCase(string)) {
                                if (jOptLong > 0) {
                                    f56747m = jOptLong;
                                }
                                if (jOptLong2 > 0) {
                                    f56748n = jOptLong2;
                                }
                                if (!concurrentHashMap.isEmpty()) {
                                    f56749o = concurrentHashMap;
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                            Object[] objArr = new Object[1];
                            objArr[c12] = e;
                            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestFastTimeoutWhiteURL] parse jsonObject failed", objArr);
                            return;
                        }
                    }
                }
                i12++;
                jSONArray2 = jSONArray;
            }
        } catch (Exception e13) {
            e = e13;
            c12 = 0;
        }
    }

    public static void B(String str) {
        if (TextUtils.isEmpty(str)) {
            A = null;
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            A = copyOnWriteArrayList;
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestLimitSpeedHostWhiteList] error", e12);
        }
    }

    public static void C(String str) {
        if (TextUtils.isEmpty(str)) {
            f56753s = null;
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
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestTimeoutURLBlockList] fail", e12);
        }
        f56753s = concurrentHashMap;
    }

    public static void D(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Long lValueOf = Long.valueOf(jSONObject.optLong("raw_size"));
            if (lValueOf.intValue() > 0 && lValueOf.intValue() < 262144) {
                SpdyAgent.configSwitchValueByKey(33L, lValueOf.intValue(), 0.0d, null);
            }
            Long lValueOf2 = Long.valueOf(jSONObject.optLong("deflated_size"));
            if (lValueOf2.intValue() > 0 && lValueOf2.intValue() < 262144) {
                SpdyAgent.configSwitchValueByKey(34L, lValueOf2.intValue(), 0.0d, null);
            }
            try {
                boolean z12 = jSONObject.getBoolean("direct_enable");
                SpdyAgent.configSwitchValueByKey(35L, z12 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "direct_enable=" + z12, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                boolean z13 = jSONObject.getBoolean("recvmmsg_enable");
                SpdyAgent.configSwitchValueByKey(31L, z13 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "recvmmsg_enable=" + z13, new Object[0]);
            } catch (Exception unused2) {
            }
            try {
                boolean z14 = jSONObject.getBoolean("sendmmsg_enable");
                boolean zF = t3.f(SpdyAgent.getContext());
                SpdyAgent.configSwitchValueByKey(37L, (z14 && zF) ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sendmmsgEnable=" + z14, "isValidEnv", Boolean.valueOf(zF));
            } catch (Exception unused3) {
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resize_host");
                if (jSONArrayOptJSONArray != null) {
                    try {
                        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                        for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                            String string = jSONArrayOptJSONArray.getString(i12);
                            if (!TextUtils.isEmpty(string)) {
                                copyOnWriteArrayList.add(string);
                            }
                        }
                        D = copyOnWriteArrayList;
                    } catch (Exception e12) {
                        spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRecvBufferResizeHostWhiteList] error", e12);
                    }
                }
            } catch (Exception unused4) {
            }
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "RecvBody", "rawSize", lValueOf, "deflatedSize", lValueOf2);
        } catch (Exception e13) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setSendAndRecvBodyOptimizeConfig] error", e13);
        }
    }

    public static void E(boolean z12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.work.impl.utils.d.a("EPERM_ SocketErrorTlogEnable=", z12), new Object[0]);
        SpdyAgent.configSwitchValueByKey(48L, z12 ? 1 : 0, 0.0d, null);
    }

    public static void F(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f56739e = copyOnWriteArrayList;
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectFastTimeoutHostWhiteList] error", e12);
        }
    }

    public static boolean a() {
        return K && X;
    }

    public static boolean b() {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = f56741g;
            if (copyOnWriteArrayList == null) {
                return false;
            }
            if (copyOnWriteArrayList.contains("*")) {
                return true;
            }
            return f56741g.contains(Build.BRAND.toLowerCase());
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean c(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = f56740f;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        return f56740f.contains(str) || f56740f.contains("*");
    }

    public static boolean d(URL url, String str) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (url == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if ("fast".equalsIgnoreCase(str)) {
                concurrentHashMap = f56752r;
            } else {
                concurrentHashMap = "normal".equalsIgnoreCase(str) ? f56749o : null;
            }
            if (concurrentHashMap != null && (list = concurrentHashMap.get(url.getHost())) != null) {
                if (list == f56735a) {
                    return true;
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (url.getPath().startsWith(it.next())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                boolean z12 = jSONObject.getBoolean("cid_update_enable");
                SpdyAgent.configSwitchValueByKey(25L, z12 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "cidUpdateEnable=" + z12, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                boolean z13 = jSONObject.getBoolean("zstd_rso");
                f56759y = z13;
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "zstdRso=" + z13, new Object[0]);
            } catch (Exception unused2) {
            }
            try {
                boolean z14 = jSONObject.getBoolean("mp_net_enable");
                f56738d = z14;
                spduLog.Logi("tnetsdk.SwitchConfig", "setMultiNetworkEnable: " + f56738d);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "mpNetEnable=" + z14, new Object[0]);
            } catch (Exception unused3) {
            }
            try {
                f56757w = jSONObject.getBoolean("mp_net_upper_enable");
            } catch (Exception unused4) {
            }
            try {
                boolean z15 = jSONObject.getBoolean("encode_decode_opt");
                SpdyAgent.configSwitchValueByKey(36L, z15 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "encodeDecodeOpt=" + z15, new Object[0]);
            } catch (Exception unused5) {
            }
            try {
                boolean z16 = jSONObject.getBoolean("storage_remove");
                SpdyAgent.configSwitchValueByKey(39L, z16 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "storageRemove=" + z16, new Object[0]);
            } catch (Exception unused6) {
            }
            try {
                boolean z17 = jSONObject.getBoolean("storage_env_fix");
                SpdyAgent.configSwitchValueByKey(40L, z17 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "storageEnvFix=" + z17, new Object[0]);
            } catch (Exception unused7) {
            }
            try {
                boolean z18 = jSONObject.getBoolean("quic_opt");
                SpdyAgent.configSwitchValueByKey(41L, z18 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "quicOpt=" + z18, new Object[0]);
            } catch (Exception unused8) {
            }
            try {
                boolean z19 = jSONObject.getBoolean("atoi_enable");
                SpdyAgent.configSwitchValueByKey(32L, z19 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "atoiEnable=" + z19, new Object[0]);
            } catch (Exception unused9) {
            }
            try {
                H = jSONObject.getBoolean("root_ca_enable");
            } catch (Exception unused10) {
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fec_host");
                if (jSONArrayOptJSONArray != null) {
                    j(jSONArrayOptJSONArray);
                }
            } catch (Exception e12) {
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "fec_host fail", e12);
            }
            try {
                L = jSONObject.optLong("launch_pass_Time", 15000L);
                jSONObject.getBoolean("quic_proof");
                boolean z22 = jSONObject.getBoolean("launch_pass_enable");
                K = z22;
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "setAllowLaunchTimePassEnable=" + z22, new Object[0]);
            } catch (Exception unused11) {
            }
            try {
                boolean z23 = jSONObject.getBoolean("sssl_pubkey_retry");
                SpdyAgent.configSwitchValueByKey(42L, z23 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sssl_pubkey_retry=" + z23, new Object[0]);
            } catch (Exception unused12) {
            }
            try {
                boolean z24 = jSONObject.getBoolean("sssl_pubkey_plain");
                O = z24;
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sssl_pubkey_plain=" + z24, new Object[0]);
            } catch (Exception unused13) {
            }
            int iOptInt = jSONObject.optInt("tunnel_cc_type");
            if (iOptInt > 0) {
                SpdyAgent.configSwitchValueByKey(18L, iOptInt, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "tunnel_cc_type=" + iOptInt, new Object[0]);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pto_host");
            if (jSONArrayOptJSONArray2 != null) {
                y(jSONArrayOptJSONArray2);
            }
            if (jSONObject.optBoolean("jni_env_opt", false)) {
                SpdyAgent.configSwitchValueByKey(45L, 1, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "jniEnvOpt=true", new Object[0]);
            }
        } catch (Exception e13) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[parseCommonSwitchConfigAndSet] error", e13);
        }
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("[mp config] ");
            jSONObject.optBoolean("mpquic_enable", true);
            int iOptInt = jSONObject.optInt("mp_version");
            if (iOptInt > 0) {
                SpdyAgent.configSwitchValueByKey(3L, iOptInt, 0.0d, null);
                sb2.append("version=");
                sb2.append(iOptInt);
            }
            int iOptInt2 = jSONObject.optInt("reinj_hard_deadline");
            if (iOptInt2 > 0) {
                SpdyAgent.configSwitchValueByKey(7L, iOptInt2, 0.0d, null);
                sb2.append(",hardDeadline=");
                sb2.append(iOptInt2);
            }
            int iOptInt3 = jSONObject.optInt("reinj_deadline_lower_bound");
            if (iOptInt3 > 0) {
                SpdyAgent.configSwitchValueByKey(8L, iOptInt3, 0.0d, null);
                sb2.append(",deadlineLowerBound=");
                sb2.append(iOptInt3);
            }
            int iOptInt4 = jSONObject.optInt("scheduler_bw_Bps_thr");
            if (iOptInt4 > 0) {
                SpdyAgent.configSwitchValueByKey(10L, iOptInt4, 0.0d, null);
                sb2.append(",bwBpsThr=");
                sb2.append(iOptInt4);
            }
            double dOptDouble = jSONObject.optDouble("scheduler_loss_percent_thr_high");
            if (dOptDouble > 0.1d) {
                SpdyAgent.configSwitchValueByKey(11L, 0, dOptDouble, null);
                sb2.append(",lossPercentThrHigh=");
                sb2.append(dOptDouble);
            }
            double dOptDouble2 = jSONObject.optDouble("scheduler_loss_percent_thr_low");
            if (dOptDouble2 > 0.1d) {
                SpdyAgent.configSwitchValueByKey(12L, 0, dOptDouble2, null);
                sb2.append(",lossPercentThrLow=");
                sb2.append(dOptDouble2);
            }
            int iOptInt5 = jSONObject.optInt("scheduler_pto_cnt_thr");
            if (iOptInt5 > 0) {
                SpdyAgent.configSwitchValueByKey(13L, iOptInt5, 0.0d, null);
                sb2.append(",ptoCntThr=");
                sb2.append(iOptInt5);
            }
            int iOptInt6 = jSONObject.optInt("scheduler_rtt_us_thr_high");
            if (iOptInt6 > 0) {
                SpdyAgent.configSwitchValueByKey(14L, iOptInt6, 0.0d, null);
                sb2.append(",rttUsThrHigh=");
                sb2.append(iOptInt6);
            }
            int iOptInt7 = jSONObject.optInt("scheduler_rtt_us_thr_low");
            if (iOptInt7 > 0) {
                SpdyAgent.configSwitchValueByKey(15L, iOptInt7, 0.0d, null);
                sb2.append(",rttUsThrLow=");
                sb2.append(iOptInt7);
            }
            int iOptInt8 = jSONObject.optInt("path_keep_alive_time");
            if (iOptInt8 > 0) {
                SpdyAgent.configSwitchValueByKey(4L, iOptInt8, 0.0d, null);
                sb2.append(",pathKeepAliveTime=");
                sb2.append(iOptInt8);
            }
            int iOptInt9 = jSONObject.optInt("scheduler_type");
            if (iOptInt9 > 0) {
                SpdyAgent.configSwitchValueByKey(9L, iOptInt9, 0.0d, null);
                sb2.append(",schedulerType=");
                sb2.append(iOptInt9);
            }
            int iOptInt10 = jSONObject.optInt("reinj_type");
            if (iOptInt10 > 0) {
                SpdyAgent.configSwitchValueByKey(5L, iOptInt10, 0.0d, null);
                sb2.append(",reinjType=");
                sb2.append(iOptInt10);
            }
            double dOptDouble3 = jSONObject.optDouble("reinj_deadline_srtt_factor");
            if (dOptDouble3 > 0.1d) {
                SpdyAgent.configSwitchValueByKey(6L, 0, dOptDouble3, null);
                sb2.append(",reinjSRTTFactor=");
                sb2.append(dOptDouble3);
            }
            int iOptInt11 = jSONObject.optInt("enable_pathInfo");
            if (iOptInt11 > 0) {
                SpdyAgent.configSwitchValueByKey(27L, iOptInt11, 0.0d, null);
                sb2.append(",enablePathInfo=");
                sb2.append(iOptInt11);
            }
            f56760z = jSONObject.optBoolean("enable_amdc_mp", true);
            if (jSONObject.optBoolean("enable_ipv6", false)) {
                M = true;
                sb2.append(",enableIpv6=true");
            }
            int iOptInt12 = jSONObject.optInt("bind_net_opt");
            if (iOptInt12 > 0) {
                SpdyAgent.configSwitchValueByKey(43L, iOptInt12, 0.0d, null);
                sb2.append(",bindNetOpt=");
                sb2.append(iOptInt12);
            }
            spduLog.Tloge("tnetsdk.SwitchConfig", null, sb2.toString(), new Object[0]);
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[parseMpquicParameterConfigAndSet] error", e12);
        }
    }

    public static void g(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f56741g = copyOnWriteArrayList;
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setBackgroundMultiNetworkBrandBlockList] error", e12);
        }
    }

    public static void h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f56742h = copyOnWriteArrayList;
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectFastTimeoutHostWhiteList] error", e12);
        }
    }

    public static void i(String str) {
        if (TextUtils.isEmpty(str)) {
            B = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i12);
                String string = jSONObject.getString("type");
                String strOptString = jSONObject.optString("connect_option");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("host");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(strOptString) && jSONArrayOptJSONArray != null) {
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    for (int i13 = 0; i13 < jSONArrayOptJSONArray.length(); i13++) {
                        String string2 = jSONArrayOptJSONArray.getString(i13);
                        if (!TextUtils.isEmpty(string2)) {
                            copyOnWriteArrayList.add(string2);
                        }
                    }
                    if (!copyOnWriteArrayList.isEmpty()) {
                        spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectOptionConfig] ", "type", string, "option", strOptString, "hostsList", copyOnWriteArrayList);
                        if ("picture".equalsIgnoreCase(string)) {
                            C = strOptString;
                            B = copyOnWriteArrayList;
                        }
                    }
                }
            }
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectOptionConfig] parse failed", e12);
        }
    }

    public static void j(JSONArray jSONArray) {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            I = copyOnWriteArrayList;
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setFecHostWhiteList] ", OConstant.SYSKEY_PROBE_HOSTS, copyOnWriteArrayList);
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setFecHostWhiteList] error", e12);
        }
    }

    public static void k(int i12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i12, "GabSwitch="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(49L, i12 > 0 ? 1 : 0, 0.0d, null);
    }

    public static void l(boolean z12) {
        SpdyAgent.configSwitchValueByKey(17L, z12 ? 1 : 0, 0.0d, null);
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.work.impl.utils.d.a("http3_opt_enable=", z12), new Object[0]);
    }

    public static void m(String str) {
        if (TextUtils.isEmpty(str)) {
            f56754t = null;
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f56754t = copyOnWriteArrayList;
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setMpquicConnectCompensateHostWhiteList] error", e12);
        }
    }

    public static void n(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f56740f = copyOnWriteArrayList;
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setMultiNetworkHarmonyWhiteList] error", e12);
        }
    }

    public static void o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            E = copyOnWriteArrayList;
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[multiSessionHostWhiteList] error", e12);
        }
    }

    public static void p(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            G = copyOnWriteArrayList;
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setQuic0RTTFastTimeoutHostWhiteList] error", e12);
        }
    }

    public static void q(int i12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i12, "QuicCCFullbwCnt="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(56L, i12, 0.0d, null);
    }

    public static void r(float f12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "QuicCCFullbwThresh=" + f12, new Object[0]);
        SpdyAgent.configSwitchValueByKey(55L, 0, (double) f12, null);
    }

    public static void s(float f12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "QuicCCIncreaseFactor=" + f12, new Object[0]);
        SpdyAgent.configSwitchValueByKey(54L, 0, (double) f12, null);
    }

    public static void t(int i12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i12, "QuicCCInitWindow="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(52L, i12, 0.0d, null);
    }

    public static void u(float f12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "QuicCCLossFactor=" + f12, new Object[0]);
        SpdyAgent.configSwitchValueByKey(53L, 0, (double) f12, null);
    }

    public static void v(int i12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i12, "QuicCCMinWindow="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(51L, i12, 0.0d, null);
    }

    public static void w(int i12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i12, "QuicCCType="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(50L, i12, 0.0d, null);
    }

    public static void x(boolean z12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.work.impl.utils.d.a("QuicHighLevelTlogEnable=", z12), new Object[0]);
        SpdyAgent.configSwitchValueByKey(47L, z12 ? 1 : 0, 0.0d, null);
    }

    public static void y(JSONArray jSONArray) {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string = jSONArray.getString(i12);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            J = copyOnWriteArrayList;
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setQuicPtoHostWhiteList] ", OConstant.SYSKEY_PROBE_HOSTS, copyOnWriteArrayList);
        } catch (Exception e12) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setQuicPtoHostWhiteList] error", e12);
        }
    }

    public static void z(boolean z12) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.work.impl.utils.d.a("QuicZeroRttOptEnable=", z12), new Object[0]);
        SpdyAgent.configSwitchValueByKey(46L, z12 ? 1 : 0, 0.0d, null);
    }
}
