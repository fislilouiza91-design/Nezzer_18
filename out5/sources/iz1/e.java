package iz1;

import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.internal.auth.t3;
import com.taobao.message.ripple.network.fetchofficialtab.SubscribeLevel;
import com.taobao.mtop.wvplugin.ANetBridge;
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
    public static final ArrayList a = new ArrayList();
    public static String b = "";
    public static volatile boolean c = true;
    public static volatile boolean d = true;
    public static CopyOnWriteArrayList<String> e = null;
    public static CopyOnWriteArrayList<String> f = null;
    public static CopyOnWriteArrayList<String> g = null;
    public static CopyOnWriteArrayList<String> h = null;
    public static volatile long i = 5000;
    public static volatile long j = 6000;
    public static volatile boolean k = true;
    public static volatile boolean l = true;
    public static volatile long m = 2500;
    public static volatile long n = 3000;
    public static volatile ConcurrentHashMap<String, List<String>> o = null;
    public static volatile long p = 1500;
    public static volatile long q = 3000;
    public static volatile ConcurrentHashMap<String, List<String>> r = null;
    public static volatile ConcurrentHashMap<String, List<String>> s = null;
    public static CopyOnWriteArrayList<String> t = null;
    public static volatile long u = 604800000;
    public static volatile boolean v = false;
    public static volatile boolean w = true;
    public static volatile boolean x = true;
    public static volatile boolean y = true;
    public static volatile boolean z = true;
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
        char c2;
        JSONArray jSONArray;
        if (TextUtils.isEmpty(str)) {
            o = null;
            r = null;
            return;
        }
        try {
            JSONArray jSONArray2 = new JSONArray(str);
            int i2 = 0;
            while (i2 < jSONArray2.length()) {
                ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
                JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                String string = jSONObject.getString("type");
                if (TextUtils.isEmpty(string)) {
                    jSONArray = jSONArray2;
                } else {
                    long jOptLong = jSONObject.optLong("request_idle_time");
                    long jOptLong2 = jSONObject.optLong("body_idle_time");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ANetBridge.KEY_URL);
                    if (jSONObjectOptJSONObject == null) {
                        jSONArray = jSONArray2;
                    } else {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj = jSONObjectOptJSONObject.get(next);
                            try {
                                if ("*".equals(obj)) {
                                    concurrentHashMap.put(next, a);
                                } else {
                                    if (obj instanceof JSONArray) {
                                        JSONArray jSONArray3 = (JSONArray) obj;
                                        int length = jSONArray3.length();
                                        try {
                                            ArrayList arrayList = new ArrayList(length);
                                            int i3 = 0;
                                            while (i3 < length) {
                                                try {
                                                    Object obj2 = jSONArray3.get(i3);
                                                    jSONArray2 = jSONArray2;
                                                    try {
                                                        if (obj2 instanceof String) {
                                                            arrayList.add((String) obj2);
                                                        }
                                                        i3++;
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
                        c2 = 0;
                        try {
                            if ("fast".equalsIgnoreCase(string)) {
                                if (jOptLong > 0) {
                                    p = jOptLong;
                                }
                                if (jOptLong2 > 0) {
                                    q = jOptLong2;
                                }
                                if (!concurrentHashMap.isEmpty()) {
                                    r = concurrentHashMap;
                                }
                            } else if (SubscribeLevel.NORMAL.equalsIgnoreCase(string)) {
                                if (jOptLong > 0) {
                                    m = jOptLong;
                                }
                                if (jOptLong2 > 0) {
                                    n = jOptLong2;
                                }
                                if (!concurrentHashMap.isEmpty()) {
                                    o = concurrentHashMap;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            Object[] objArr = new Object[1];
                            objArr[c2] = e;
                            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestFastTimeoutWhiteURL] parse jsonObject failed", objArr);
                            return;
                        }
                    }
                }
                i2++;
                jSONArray2 = jSONArray;
            }
        } catch (Exception e3) {
            e = e3;
            c2 = 0;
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
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            A = copyOnWriteArrayList;
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestLimitSpeedHostWhiteList] error", e2);
        }
    }

    public static void C(String str) {
        if (TextUtils.isEmpty(str)) {
            s = null;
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
                        for (int i2 = 0; i2 < length; i2++) {
                            Object obj2 = jSONArray.get(i2);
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
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestTimeoutURLBlockList] fail", e2);
        }
        s = concurrentHashMap;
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
                boolean z2 = jSONObject.getBoolean("direct_enable");
                SpdyAgent.configSwitchValueByKey(35L, z2 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "direct_enable=" + z2, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                boolean z3 = jSONObject.getBoolean("recvmmsg_enable");
                SpdyAgent.configSwitchValueByKey(31L, z3 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "recvmmsg_enable=" + z3, new Object[0]);
            } catch (Exception unused2) {
            }
            try {
                boolean z4 = jSONObject.getBoolean("sendmmsg_enable");
                boolean zF = t3.f(SpdyAgent.getContext());
                SpdyAgent.configSwitchValueByKey(37L, (z4 && zF) ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sendmmsgEnable=" + z4, "isValidEnv", Boolean.valueOf(zF));
            } catch (Exception unused3) {
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resize_host");
                if (jSONArrayOptJSONArray != null) {
                    try {
                        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            String string = jSONArrayOptJSONArray.getString(i2);
                            if (!TextUtils.isEmpty(string)) {
                                copyOnWriteArrayList.add(string);
                            }
                        }
                        D = copyOnWriteArrayList;
                    } catch (Exception e2) {
                        spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRecvBufferResizeHostWhiteList] error", e2);
                    }
                }
            } catch (Exception unused4) {
            }
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "RecvBody", "rawSize", lValueOf, "deflatedSize", lValueOf2);
        } catch (Exception e3) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setSendAndRecvBodyOptimizeConfig] error", e3);
        }
    }

    public static void E(boolean z2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.work.impl.utils.d.a("EPERM_ SocketErrorTlogEnable=", z2), new Object[0]);
        SpdyAgent.configSwitchValueByKey(48L, z2 ? 1 : 0, 0.0d, null);
    }

    public static void F(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            e = copyOnWriteArrayList;
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectFastTimeoutHostWhiteList] error", e2);
        }
    }

    public static boolean a() {
        return K && X;
    }

    public static boolean b() {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = g;
            if (copyOnWriteArrayList == null) {
                return false;
            }
            if (copyOnWriteArrayList.contains("*")) {
                return true;
            }
            return g.contains(Build.BRAND.toLowerCase());
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean c(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = f;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        return f.contains(str) || f.contains("*");
    }

    public static boolean d(URL url, String str) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (url == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if ("fast".equalsIgnoreCase(str)) {
                concurrentHashMap = r;
            } else {
                concurrentHashMap = SubscribeLevel.NORMAL.equalsIgnoreCase(str) ? o : null;
            }
            if (concurrentHashMap != null && (list = concurrentHashMap.get(url.getHost())) != null) {
                if (list == a) {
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
                boolean z2 = jSONObject.getBoolean("cid_update_enable");
                SpdyAgent.configSwitchValueByKey(25L, z2 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "cidUpdateEnable=" + z2, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                boolean z3 = jSONObject.getBoolean("zstd_rso");
                y = z3;
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "zstdRso=" + z3, new Object[0]);
            } catch (Exception unused2) {
            }
            try {
                boolean z4 = jSONObject.getBoolean("mp_net_enable");
                d = z4;
                spduLog.Logi("tnetsdk.SwitchConfig", "setMultiNetworkEnable: " + d);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "mpNetEnable=" + z4, new Object[0]);
            } catch (Exception unused3) {
            }
            try {
                w = jSONObject.getBoolean("mp_net_upper_enable");
            } catch (Exception unused4) {
            }
            try {
                boolean z5 = jSONObject.getBoolean("encode_decode_opt");
                SpdyAgent.configSwitchValueByKey(36L, z5 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "encodeDecodeOpt=" + z5, new Object[0]);
            } catch (Exception unused5) {
            }
            try {
                boolean z6 = jSONObject.getBoolean("storage_remove");
                SpdyAgent.configSwitchValueByKey(39L, z6 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "storageRemove=" + z6, new Object[0]);
            } catch (Exception unused6) {
            }
            try {
                boolean z7 = jSONObject.getBoolean("storage_env_fix");
                SpdyAgent.configSwitchValueByKey(40L, z7 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "storageEnvFix=" + z7, new Object[0]);
            } catch (Exception unused7) {
            }
            try {
                boolean z8 = jSONObject.getBoolean("quic_opt");
                SpdyAgent.configSwitchValueByKey(41L, z8 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "quicOpt=" + z8, new Object[0]);
            } catch (Exception unused8) {
            }
            try {
                boolean z9 = jSONObject.getBoolean("atoi_enable");
                SpdyAgent.configSwitchValueByKey(32L, z9 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "atoiEnable=" + z9, new Object[0]);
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
            } catch (Exception e2) {
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "fec_host fail", e2);
            }
            try {
                L = jSONObject.optLong("launch_pass_Time", 15000L);
                jSONObject.getBoolean("quic_proof");
                boolean z10 = jSONObject.getBoolean("launch_pass_enable");
                K = z10;
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "setAllowLaunchTimePassEnable=" + z10, new Object[0]);
            } catch (Exception unused11) {
            }
            try {
                boolean z11 = jSONObject.getBoolean("sssl_pubkey_retry");
                SpdyAgent.configSwitchValueByKey(42L, z11 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sssl_pubkey_retry=" + z11, new Object[0]);
            } catch (Exception unused12) {
            }
            try {
                boolean z12 = jSONObject.getBoolean("sssl_pubkey_plain");
                O = z12;
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sssl_pubkey_plain=" + z12, new Object[0]);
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
        } catch (Exception e3) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[parseCommonSwitchConfigAndSet] error", e3);
        }
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            StringBuilder sb = new StringBuilder(128);
            sb.append("[mp config] ");
            jSONObject.optBoolean("mpquic_enable", true);
            int iOptInt = jSONObject.optInt("mp_version");
            if (iOptInt > 0) {
                SpdyAgent.configSwitchValueByKey(3L, iOptInt, 0.0d, null);
                sb.append("version=");
                sb.append(iOptInt);
            }
            int iOptInt2 = jSONObject.optInt("reinj_hard_deadline");
            if (iOptInt2 > 0) {
                SpdyAgent.configSwitchValueByKey(7L, iOptInt2, 0.0d, null);
                sb.append(",hardDeadline=");
                sb.append(iOptInt2);
            }
            int iOptInt3 = jSONObject.optInt("reinj_deadline_lower_bound");
            if (iOptInt3 > 0) {
                SpdyAgent.configSwitchValueByKey(8L, iOptInt3, 0.0d, null);
                sb.append(",deadlineLowerBound=");
                sb.append(iOptInt3);
            }
            int iOptInt4 = jSONObject.optInt("scheduler_bw_Bps_thr");
            if (iOptInt4 > 0) {
                SpdyAgent.configSwitchValueByKey(10L, iOptInt4, 0.0d, null);
                sb.append(",bwBpsThr=");
                sb.append(iOptInt4);
            }
            double dOptDouble = jSONObject.optDouble("scheduler_loss_percent_thr_high");
            if (dOptDouble > 0.1d) {
                SpdyAgent.configSwitchValueByKey(11L, 0, dOptDouble, null);
                sb.append(",lossPercentThrHigh=");
                sb.append(dOptDouble);
            }
            double dOptDouble2 = jSONObject.optDouble("scheduler_loss_percent_thr_low");
            if (dOptDouble2 > 0.1d) {
                SpdyAgent.configSwitchValueByKey(12L, 0, dOptDouble2, null);
                sb.append(",lossPercentThrLow=");
                sb.append(dOptDouble2);
            }
            int iOptInt5 = jSONObject.optInt("scheduler_pto_cnt_thr");
            if (iOptInt5 > 0) {
                SpdyAgent.configSwitchValueByKey(13L, iOptInt5, 0.0d, null);
                sb.append(",ptoCntThr=");
                sb.append(iOptInt5);
            }
            int iOptInt6 = jSONObject.optInt("scheduler_rtt_us_thr_high");
            if (iOptInt6 > 0) {
                SpdyAgent.configSwitchValueByKey(14L, iOptInt6, 0.0d, null);
                sb.append(",rttUsThrHigh=");
                sb.append(iOptInt6);
            }
            int iOptInt7 = jSONObject.optInt("scheduler_rtt_us_thr_low");
            if (iOptInt7 > 0) {
                SpdyAgent.configSwitchValueByKey(15L, iOptInt7, 0.0d, null);
                sb.append(",rttUsThrLow=");
                sb.append(iOptInt7);
            }
            int iOptInt8 = jSONObject.optInt("path_keep_alive_time");
            if (iOptInt8 > 0) {
                SpdyAgent.configSwitchValueByKey(4L, iOptInt8, 0.0d, null);
                sb.append(",pathKeepAliveTime=");
                sb.append(iOptInt8);
            }
            int iOptInt9 = jSONObject.optInt("scheduler_type");
            if (iOptInt9 > 0) {
                SpdyAgent.configSwitchValueByKey(9L, iOptInt9, 0.0d, null);
                sb.append(",schedulerType=");
                sb.append(iOptInt9);
            }
            int iOptInt10 = jSONObject.optInt("reinj_type");
            if (iOptInt10 > 0) {
                SpdyAgent.configSwitchValueByKey(5L, iOptInt10, 0.0d, null);
                sb.append(",reinjType=");
                sb.append(iOptInt10);
            }
            double dOptDouble3 = jSONObject.optDouble("reinj_deadline_srtt_factor");
            if (dOptDouble3 > 0.1d) {
                SpdyAgent.configSwitchValueByKey(6L, 0, dOptDouble3, null);
                sb.append(",reinjSRTTFactor=");
                sb.append(dOptDouble3);
            }
            int iOptInt11 = jSONObject.optInt("enable_pathInfo");
            if (iOptInt11 > 0) {
                SpdyAgent.configSwitchValueByKey(27L, iOptInt11, 0.0d, null);
                sb.append(",enablePathInfo=");
                sb.append(iOptInt11);
            }
            z = jSONObject.optBoolean("enable_amdc_mp", true);
            if (jSONObject.optBoolean("enable_ipv6", false)) {
                M = true;
                sb.append(",enableIpv6=true");
            }
            int iOptInt12 = jSONObject.optInt("bind_net_opt");
            if (iOptInt12 > 0) {
                SpdyAgent.configSwitchValueByKey(43L, iOptInt12, 0.0d, null);
                sb.append(",bindNetOpt=");
                sb.append(iOptInt12);
            }
            spduLog.Tloge("tnetsdk.SwitchConfig", null, sb.toString(), new Object[0]);
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[parseMpquicParameterConfigAndSet] error", e2);
        }
    }

    public static void g(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            g = copyOnWriteArrayList;
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setBackgroundMultiNetworkBrandBlockList] error", e2);
        }
    }

    public static void h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            h = copyOnWriteArrayList;
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectFastTimeoutHostWhiteList] error", e2);
        }
    }

    public static void i(String str) {
        if (TextUtils.isEmpty(str)) {
            B = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String string = jSONObject.getString("type");
                String strOptString = jSONObject.optString("connect_option");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("host");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(strOptString) && jSONArrayOptJSONArray != null) {
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        String string2 = jSONArrayOptJSONArray.getString(i3);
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
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectOptionConfig] parse failed", e2);
        }
    }

    public static void j(JSONArray jSONArray) {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            I = copyOnWriteArrayList;
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setFecHostWhiteList] ", OConstant.SYSKEY_PROBE_HOSTS, copyOnWriteArrayList);
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setFecHostWhiteList] error", e2);
        }
    }

    public static void k(int i2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i2, "GabSwitch="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(49L, i2 > 0 ? 1 : 0, 0.0d, null);
    }

    public static void l(boolean z2) {
        SpdyAgent.configSwitchValueByKey(17L, z2 ? 1 : 0, 0.0d, null);
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.work.impl.utils.d.a("http3_opt_enable=", z2), new Object[0]);
    }

    public static void m(String str) {
        if (TextUtils.isEmpty(str)) {
            t = null;
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            t = copyOnWriteArrayList;
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setMpquicConnectCompensateHostWhiteList] error", e2);
        }
    }

    public static void n(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            f = copyOnWriteArrayList;
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setMultiNetworkHarmonyWhiteList] error", e2);
        }
    }

    public static void o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            E = copyOnWriteArrayList;
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[multiSessionHostWhiteList] error", e2);
        }
    }

    public static void p(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            G = copyOnWriteArrayList;
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setQuic0RTTFastTimeoutHostWhiteList] error", e2);
        }
    }

    public static void q(int i2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i2, "QuicCCFullbwCnt="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(56L, i2, 0.0d, null);
    }

    public static void r(float f2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "QuicCCFullbwThresh=" + f2, new Object[0]);
        SpdyAgent.configSwitchValueByKey(55L, 0, (double) f2, null);
    }

    public static void s(float f2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "QuicCCIncreaseFactor=" + f2, new Object[0]);
        SpdyAgent.configSwitchValueByKey(54L, 0, (double) f2, null);
    }

    public static void t(int i2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i2, "QuicCCInitWindow="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(52L, i2, 0.0d, null);
    }

    public static void u(float f2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "QuicCCLossFactor=" + f2, new Object[0]);
        SpdyAgent.configSwitchValueByKey(53L, 0, (double) f2, null);
    }

    public static void v(int i2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i2, "QuicCCMinWindow="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(51L, i2, 0.0d, null);
    }

    public static void w(int i2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.appcompat.view.menu.c.a(i2, "QuicCCType="), new Object[0]);
        SpdyAgent.configSwitchValueByKey(50L, i2, 0.0d, null);
    }

    public static void x(boolean z2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.work.impl.utils.d.a("QuicHighLevelTlogEnable=", z2), new Object[0]);
        SpdyAgent.configSwitchValueByKey(47L, z2 ? 1 : 0, 0.0d, null);
    }

    public static void y(JSONArray jSONArray) {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            J = copyOnWriteArrayList;
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setQuicPtoHostWhiteList] ", OConstant.SYSKEY_PROBE_HOSTS, copyOnWriteArrayList);
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setQuicPtoHostWhiteList] error", e2);
        }
    }

    public static void z(boolean z2) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, androidx.work.impl.utils.d.a("QuicZeroRttOptEnable=", z2), new Object[0]);
        SpdyAgent.configSwitchValueByKey(46L, z2 ? 1 : 0, 0.0d, null);
    }
}
