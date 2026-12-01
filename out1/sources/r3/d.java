package r3;

import android.text.TextUtils;
import android.util.Base64InputStream;
import anet.channel.entity.ENV;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.n;
import anet.channel.util.ALog;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d3.l;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import u3.j;
import u3.r;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static c f15595d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f15592a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f15593b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f15594c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Random f15596e = new Random();

    public static final class a implements HostnameVerifier {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-535087468") ? ((Boolean) iSurgeon.surgeon$dispatch("-535087468", new Object[]{this, str, sSLSession})).booleanValue() : HttpsURLConnection.getDefaultHostnameVerifier().verify(r3.c.a(), sSLSession);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f15598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f15599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Map<String, List<String>> f15600d;
    }

    public interface c {
        b onRequest(String str, Map<String, String> map, AmdcStatistic amdcStatistic, String str2);
    }

    public static String a(int i10, int i11, String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466432358")) {
            return (String) iSurgeon.surgeon$dispatch("-1466432358", new Object[]{str, str2, Integer.valueOf(i10), map, Integer.valueOf(i11)});
        }
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(str);
        sb2.append("://");
        if (str2 == null || anet.channel.g.g() != ENV.ONLINE) {
            sb2.append(r3.c.a());
        } else {
            if (anet.channel.b.z() && j.h() && s3.b.c(str2)) {
                try {
                    str2 = j.b(str2);
                } catch (Exception unused) {
                }
            }
            if (s3.b.d(str2)) {
                sb2.append('[');
                sb2.append(str2);
                sb2.append(']');
            } else {
                sb2.append(str2);
            }
            if (i10 == 0) {
                i10 = "https".equalsIgnoreCase(str) ? 443 : 80;
            }
            sb2.append(":");
            sb2.append(i10);
        }
        sb2.append("/amdc/mobileDispatch?");
        TreeMap treeMap = new TreeMap();
        if (anet.channel.b.v()) {
            treeMap.put("appkey", map.remove("appkey"));
            treeMap.put("v", map.remove("v"));
            treeMap.put("deviceId", map.remove("deviceId"));
            treeMap.put("platform", map.remove("platform"));
        } else {
            treeMap.put("appkey", map.remove("appkey"));
            treeMap.put("v", map.remove("v"));
            treeMap.put("appVersion", map.remove("appVersion"));
            treeMap.put("cv", map.remove("cv"));
        }
        sb2.append(s3.b.b(treeMap, "utf-8"));
        return sb2.toString();
    }

    public static void b(String str, String str2, URL url, int i10, int i11, AmdcStatistic amdcStatistic) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557489585")) {
            iSurgeon.surgeon$dispatch("1557489585", new Object[]{str, str2, url, Integer.valueOf(i10), Integer.valueOf(i11), amdcStatistic});
            return;
        }
        if ((i11 != 1 || i10 == 2) && anet.channel.g.o()) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                amdcStatistic.totalTime = jCurrentTimeMillis - amdcStatistic.startTime;
                amdcStatistic.requestTime = jCurrentTimeMillis - amdcStatistic.oneStartTime;
                amdcStatistic.errorCode = str;
                amdcStatistic.errorMsg = str2;
                if (url != null) {
                    amdcStatistic.host = url.getHost();
                    amdcStatistic.url = url.toString();
                }
                amdcStatistic.retryTimes = i10;
                amdcStatistic.abTestBucket = String.valueOf(u3.a.d());
                amdcStatistic.abTestExperimentId = String.valueOf(u3.a.e());
                y2.a.f17057a.commitStat(amdcStatistic);
            } catch (Exception unused) {
            }
        }
    }

    public static String c(InputStream inputStream, boolean z10) throws Throwable {
        IOException e10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223086046")) {
            return (String) iSurgeon.surgeon$dispatch("1223086046", new Object[]{inputStream, Boolean.valueOf(z10)});
        }
        InputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        try {
            if (z10) {
                try {
                    bufferedInputStream = new GZIPInputStream(bufferedInputStream);
                } catch (IOException e11) {
                    e10 = e11;
                    ALog.d("awcn.DispatchCore", CodeInputView.EMPTY_TEXT, null, e10, new Object[0]);
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            Base64InputStream base64InputStream = new Base64InputStream(bufferedInputStream, 0);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = base64InputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
                String str = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                try {
                    base64InputStream.close();
                } catch (IOException unused2) {
                }
                return str;
            } catch (IOException e12) {
                e10 = e12;
                bufferedInputStream = base64InputStream;
                ALog.d("awcn.DispatchCore", CodeInputView.EMPTY_TEXT, null, e10, new Object[0]);
                bufferedInputStream.close();
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = base64InputStream;
                try {
                    bufferedInputStream.close();
                } catch (IOException unused3) {
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0105  */
    /* JADX WARN: Code duplicated, block: B:36:0x012a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0135  */
    /* JADX WARN: Code duplicated, block: B:47:0x0147 A[Catch: all -> 0x0143, TryCatch #1 {all -> 0x0143, blocks: (B:34:0x0123, B:43:0x0136, B:47:0x0147, B:49:0x014d, B:51:0x0159), top: B:117:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x016b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0175 A[Catch: all -> 0x0168, TryCatch #2 {all -> 0x0168, blocks: (B:53:0x0165, B:57:0x016d, B:59:0x0175, B:61:0x017d, B:66:0x0189, B:68:0x01a0, B:70:0x01a6, B:72:0x01b2, B:74:0x01c1, B:76:0x01c7, B:78:0x01d5, B:80:0x01ea, B:82:0x01f8, B:84:0x01fe, B:86:0x0204, B:88:0x020a, B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261, B:100:0x026f, B:102:0x027c), top: B:118:0x0165, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a0 A[Catch: all -> 0x0168, TryCatch #2 {all -> 0x0168, blocks: (B:53:0x0165, B:57:0x016d, B:59:0x0175, B:61:0x017d, B:66:0x0189, B:68:0x01a0, B:70:0x01a6, B:72:0x01b2, B:74:0x01c1, B:76:0x01c7, B:78:0x01d5, B:80:0x01ea, B:82:0x01f8, B:84:0x01fe, B:86:0x0204, B:88:0x020a, B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261, B:100:0x026f, B:102:0x027c), top: B:118:0x0165, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c7 A[Catch: all -> 0x0168, TryCatch #2 {all -> 0x0168, blocks: (B:53:0x0165, B:57:0x016d, B:59:0x0175, B:61:0x017d, B:66:0x0189, B:68:0x01a0, B:70:0x01a6, B:72:0x01b2, B:74:0x01c1, B:76:0x01c7, B:78:0x01d5, B:80:0x01ea, B:82:0x01f8, B:84:0x01fe, B:86:0x0204, B:88:0x020a, B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261, B:100:0x026f, B:102:0x027c), top: B:118:0x0165, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01d5 A[Catch: all -> 0x0168, TryCatch #2 {all -> 0x0168, blocks: (B:53:0x0165, B:57:0x016d, B:59:0x0175, B:61:0x017d, B:66:0x0189, B:68:0x01a0, B:70:0x01a6, B:72:0x01b2, B:74:0x01c1, B:76:0x01c7, B:78:0x01d5, B:80:0x01ea, B:82:0x01f8, B:84:0x01fe, B:86:0x0204, B:88:0x020a, B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261, B:100:0x026f, B:102:0x027c), top: B:118:0x0165, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ea A[Catch: all -> 0x0168, TryCatch #2 {all -> 0x0168, blocks: (B:53:0x0165, B:57:0x016d, B:59:0x0175, B:61:0x017d, B:66:0x0189, B:68:0x01a0, B:70:0x01a6, B:72:0x01b2, B:74:0x01c1, B:76:0x01c7, B:78:0x01d5, B:80:0x01ea, B:82:0x01f8, B:84:0x01fe, B:86:0x0204, B:88:0x020a, B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261, B:100:0x026f, B:102:0x027c), top: B:118:0x0165, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01f8 A[Catch: all -> 0x0168, TryCatch #2 {all -> 0x0168, blocks: (B:53:0x0165, B:57:0x016d, B:59:0x0175, B:61:0x017d, B:66:0x0189, B:68:0x01a0, B:70:0x01a6, B:72:0x01b2, B:74:0x01c1, B:76:0x01c7, B:78:0x01d5, B:80:0x01ea, B:82:0x01f8, B:84:0x01fe, B:86:0x0204, B:88:0x020a, B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261, B:100:0x026f, B:102:0x027c), top: B:118:0x0165, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe A[Catch: all -> 0x0168, TryCatch #2 {all -> 0x0168, blocks: (B:53:0x0165, B:57:0x016d, B:59:0x0175, B:61:0x017d, B:66:0x0189, B:68:0x01a0, B:70:0x01a6, B:72:0x01b2, B:74:0x01c1, B:76:0x01c7, B:78:0x01d5, B:80:0x01ea, B:82:0x01f8, B:84:0x01fe, B:86:0x0204, B:88:0x020a, B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261, B:100:0x026f, B:102:0x027c), top: B:118:0x0165, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0203  */
    /* JADX WARN: Code duplicated, block: B:88:0x020a A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #2 {all -> 0x0168, blocks: (B:53:0x0165, B:57:0x016d, B:59:0x0175, B:61:0x017d, B:66:0x0189, B:68:0x01a0, B:70:0x01a6, B:72:0x01b2, B:74:0x01c1, B:76:0x01c7, B:78:0x01d5, B:80:0x01ea, B:82:0x01f8, B:84:0x01fe, B:86:0x0204, B:88:0x020a, B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261, B:100:0x026f, B:102:0x027c), top: B:118:0x0165, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0240 A[Catch: all -> 0x0168, JSONException -> 0x027c, TryCatch #5 {JSONException -> 0x027c, blocks: (B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261), top: B:123:0x022f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0249 A[Catch: all -> 0x0168, JSONException -> 0x027c, TryCatch #5 {JSONException -> 0x027c, blocks: (B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261), top: B:123:0x022f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0257 A[Catch: all -> 0x0168, JSONException -> 0x027c, TryCatch #5 {JSONException -> 0x027c, blocks: (B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261), top: B:123:0x022f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0261 A[Catch: all -> 0x0168, JSONException -> 0x027c, TRY_LEAVE, TryCatch #5 {JSONException -> 0x027c, blocks: (B:90:0x022f, B:92:0x0240, B:94:0x0249, B:96:0x0257, B:98:0x0261), top: B:123:0x022f, outer: #2 }] */
    public static int d(String str, HashMap map, int i10, AmdcStatistic amdcStatistic) {
        URL url;
        b bVarG;
        int i11;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        h hVarC;
        String strSign;
        JSONObject jSONObject;
        int i12;
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446860691")) {
            return ((Integer) iSurgeon.surgeon$dispatch("446860691", new Object[]{str, map, Integer.valueOf(i10), amdcStatistic})).intValue();
        }
        amdcStatistic.oneStartTime = System.currentTimeMillis();
        String str7 = "AMDC" + String.valueOf(f15592a.incrementAndGet());
        ENV env = (ENV) map.remove("Env");
        ALog.e("awcn.DispatchCore", "send amdc request,env: " + env, str7, "url", str, "host", map.get("domain").toString(), "netDetectSorted", map.get("netDetectSorted"), "netDetectKey", map.get("netDetectKey"));
        String str8 = (String) map.remove("networkId");
        try {
            url = new URL(str);
            try {
                if (anet.channel.b.H()) {
                    if (f15595d == null) {
                        f();
                    }
                    bVarG = f15595d.onRequest(str, map, amdcStatistic, str7);
                } else {
                    bVarG = g(str, map, amdcStatistic, str7);
                }
                if (bVarG == null || (i11 = bVarG.f15597a) <= 0) {
                    b("-1006", bVarG.f15598b, url, i10, 1, amdcStatistic);
                    return 1;
                }
                try {
                    Map<String, List<String>> map2 = bVarG.f15600d;
                    String str9 = bVarG.f15599c;
                    if (map2 == null) {
                        str4 = str7;
                        str2 = str4;
                        ALog.e("awcn.DispatchCore", "amdc response. code: " + i11, str2, "\nheaders", map2);
                        if (i11 != 200) {
                            if (i11 != 302) {
                                i13 = 2;
                            } else {
                                i13 = 2;
                            }
                            b(String.valueOf(i11), "response code not 200", url, i10, i13, amdcStatistic);
                            return i13;
                        }
                        if (map2.containsKey("x-am-code")) {
                            str3 = "awcn.DispatchCore";
                            str5 = null;
                        } else {
                            str3 = "awcn.DispatchCore";
                            str5 = null;
                        }
                        if (!"1000".equals(str5)) {
                            if ("1007".equals(str5)) {
                                i12 = 2;
                            } else {
                                i12 = 2;
                            }
                            b(str5, "return code: " + str5, url, i10, i12, amdcStatistic);
                            return i12;
                        }
                        if (map2.containsKey("x-am-sign")) {
                            str6 = null;
                        } else {
                            str6 = null;
                        }
                        if (TextUtils.isEmpty(str6)) {
                            b("-1001", "response sign is empty", url, i10, 1, amdcStatistic);
                            return 1;
                        }
                        ALog.e(str3, "amdc response body", str2, "\nbody", str9);
                        if (TextUtils.isEmpty(str9)) {
                            b("-1002", "read answer error", url, i10, 1, amdcStatistic);
                            return 1;
                        }
                        hVarC = r3.a.c();
                        if (hVarC != null) {
                            strSign = hVarC.sign(str9);
                        } else {
                            strSign = null;
                        }
                        if (!strSign.equalsIgnoreCase(str6)) {
                            ALog.e(str3, "check ret sign failed", str2, "retSign", str6, "checkSign", strSign);
                            b("-1003", "check sign failed", url, i10, 1, amdcStatistic);
                            return 1;
                        }
                        jSONObject = (JSONObject) new JSONTokener(str9).nextValue();
                        if (anet.channel.g.g() != env) {
                            ALog.h(str3, "env change, do not notify result", str2, new Object[0]);
                            return 0;
                        }
                        boolean z10 = NetworkStatusHelper.f3968a;
                        if (!NetworkStatusHelper.c(anet.channel.status.b.f3974c).equals(str8)) {
                            ALog.e(str3, "the network has changed ! do not notify result", str2, new Object[0]);
                            return 0;
                        }
                        g.f().d(new e(1, jSONObject));
                        b(str5, "request success", url, i10, 0, amdcStatistic);
                        return 0;
                    }
                    try {
                        if (map2.containsKey("s-rt")) {
                            str4 = str7;
                            try {
                                amdcStatistic.serverRT = u3.h.g(map2);
                            } catch (Throwable th2) {
                                th = th2;
                                str3 = "awcn.DispatchCore";
                                str2 = str4;
                            }
                        } else {
                            str4 = str7;
                        }
                        str2 = str4;
                        try {
                            ALog.e("awcn.DispatchCore", "amdc response. code: " + i11, str2, "\nheaders", map2);
                            if (i11 != 200) {
                                if (i11 != 302 || i11 == 307) {
                                    i13 = 2;
                                } else {
                                    i13 = 1;
                                }
                                b(String.valueOf(i11), "response code not 200", url, i10, i13, amdcStatistic);
                                return i13;
                            }
                            if (map2.containsKey("x-am-code") || map2.get("x-am-code").size() <= 0) {
                                str3 = "awcn.DispatchCore";
                                str5 = null;
                            } else {
                                str3 = "awcn.DispatchCore";
                                try {
                                    str5 = map2.get("x-am-code").get(0);
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            if (!"1000".equals(str5)) {
                                if ("1007".equals(str5) || "1008".equals(str5)) {
                                    i12 = 2;
                                } else {
                                    i12 = 1;
                                }
                                b(str5, "return code: " + str5, url, i10, i12, amdcStatistic);
                                return i12;
                            }
                            if (map2.containsKey("x-am-sign") || map2.get("x-am-sign").size() <= 0) {
                                str6 = null;
                            } else {
                                str6 = map2.get("x-am-sign").get(0);
                            }
                            if (TextUtils.isEmpty(str6)) {
                                b("-1001", "response sign is empty", url, i10, 1, amdcStatistic);
                                return 1;
                            }
                            ALog.e(str3, "amdc response body", str2, "\nbody", str9);
                            if (TextUtils.isEmpty(str9)) {
                                b("-1002", "read answer error", url, i10, 1, amdcStatistic);
                                return 1;
                            }
                            hVarC = r3.a.c();
                            if (hVarC != null) {
                                strSign = hVarC.sign(str9);
                            } else {
                                strSign = null;
                            }
                            if (!strSign.equalsIgnoreCase(str6)) {
                                ALog.e(str3, "check ret sign failed", str2, "retSign", str6, "checkSign", strSign);
                                b("-1003", "check sign failed", url, i10, 1, amdcStatistic);
                                return 1;
                            }
                            try {
                                jSONObject = (JSONObject) new JSONTokener(str9).nextValue();
                                if (anet.channel.g.g() != env) {
                                    ALog.h(str3, "env change, do not notify result", str2, new Object[0]);
                                    return 0;
                                }
                                boolean z11 = NetworkStatusHelper.f3968a;
                                if (!NetworkStatusHelper.c(anet.channel.status.b.f3974c).equals(str8)) {
                                    ALog.e(str3, "the network has changed ! do not notify result", str2, new Object[0]);
                                    return 0;
                                }
                                g.f().d(new e(1, jSONObject));
                                b(str5, "request success", url, i10, 0, amdcStatistic);
                                return 0;
                            } catch (JSONException unused) {
                                g.f().d(new e(0, null));
                                ALog.e(str3, "resolve amdc anser failed", str2, new Object[0]);
                                b("-1004", "resolve answer failed", url, i10, 1, amdcStatistic);
                                return 1;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str3 = "awcn.DispatchCore";
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str4 = str7;
                        str3 = "awcn.DispatchCore";
                        str2 = str4;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str2 = str7;
                }
                ALog.d(str3, "amdc process response exception", str2, th, new Object[0]);
                b("-1005", th.getMessage(), url, i10, 1, amdcStatistic);
                return 1;
            } catch (Throwable th7) {
                th = th7;
                ALog.e("awcn.DispatchCore", "send amdc request error", str7, "error", th.getMessage(), "url", str);
                b("-1000", th.getMessage(), url, i10, 1, amdcStatistic);
                return 1;
            }
        } catch (Throwable th8) {
            th = th8;
            url = null;
        }
    }

    public static void e(Map map, AmdcStatistic amdcStatistic) {
        List<anet.channel.strategy.d> listH;
        String strA;
        anet.channel.strategy.d dVarRemove;
        boolean z10;
        String str;
        List<String> listC;
        String strA2;
        String strRemove;
        String str2;
        int i10 = 0;
        char c10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "183180121")) {
            iSurgeon.surgeon$dispatch("183180121", new Object[]{map, amdcStatistic});
            return;
        }
        if (map == null) {
            return;
        }
        if (f15593b.compareAndSet(true, false)) {
            amdcStatistic.isFirst = true;
        }
        boolean zF = anet.channel.b.F();
        Random random = f15596e;
        if (!zF) {
            String strI = r3.a.e() ? "https" : n.a().i(r3.c.a(), "http");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2075982830")) {
                listH = (List) iSurgeon2.surgeon$dispatch("2075982830", new Object[]{strI});
            } else {
                listH = Collections.EMPTY_LIST;
                if (!NetworkStatusHelper.e()) {
                    listH = n.a().h(r3.c.a());
                    ListIterator<anet.channel.strategy.d> listIterator = listH.listIterator();
                    while (listIterator.hasNext()) {
                        anet.channel.strategy.d next = listIterator.next();
                        if (!next.getProtocol().protocol.equalsIgnoreCase(strI)) {
                            listIterator.remove();
                        } else if (j.h() && s3.b.c(next.getIp())) {
                            listIterator.remove();
                        } else if (j.g() || l.a() == 0) {
                            if (s3.b.d(next.getIp())) {
                                listIterator.remove();
                            }
                        }
                    }
                }
            }
            String[] strArrC = j.h() ? r3.c.c() : null;
            boolean z11 = false;
            int i11 = 0;
            while (i11 < 3) {
                HashMap map2 = new HashMap(map);
                if (i11 != 2) {
                    dVarRemove = !listH.isEmpty() ? listH.remove(i10) : null;
                    if (dVarRemove != null) {
                        strA = a(dVarRemove.getPort(), i11, strI, dVarRemove.getIp(), map2);
                    } else {
                        if (strArrC == null || strArrC.length <= 0 || z11) {
                            z10 = z11;
                            str = null;
                        } else {
                            str = strArrC[random.nextInt(strArrC.length)];
                            z10 = true;
                        }
                        boolean z12 = z10;
                        strA = a(i10, i11, strI, str, map2);
                        z11 = z12;
                    }
                } else {
                    String[] strArrB = r3.c.b();
                    strA = (strArrB == null || strArrB.length <= 0) ? a(i10, i11, strI, null, map2) : a(i10, i11, strI, strArrB[random.nextInt(strArrB.length)], map2);
                    dVarRemove = null;
                }
                int iD = d(strA, map2, i11, amdcStatistic);
                if (dVarRemove != null) {
                    anet.channel.strategy.b bVar = new anet.channel.strategy.b();
                    bVar.f4029a = iD == 0;
                    n.a().n(r3.c.a(), dVarRemove, bVar);
                }
                if (iD == 0 || iD == 2) {
                    return;
                }
                i11++;
                i10 = 0;
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1258268835")) {
            iSurgeon3.surgeon$dispatch("-1258268835", new Object[]{map, amdcStatistic});
            return;
        }
        String[] strArrC2 = j.h() ? r3.c.c() : null;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1056939440")) {
            listC = (List) iSurgeon4.surgeon$dispatch("1056939440", new Object[0]);
        } else if (NetworkStatusHelper.e()) {
            listC = Collections.EMPTY_LIST;
        } else {
            listC = anet.channel.strategy.a.f4017g.c();
            ALog.f("awcn.DispatchCore", "getIpList", null, "ipList", listC);
            ListIterator<String> listIterator2 = listC.listIterator();
            while (listIterator2.hasNext()) {
                String next2 = listIterator2.next();
                if (j.h() && s3.b.c(next2)) {
                    listIterator2.remove();
                } else if (j.g() || l.a() == 0) {
                    if (s3.b.d(next2)) {
                        listIterator2.remove();
                    }
                }
            }
            ALog.f("awcn.DispatchCore", "filter IpList", null, "ipList", listC);
        }
        int i12 = 0;
        boolean z13 = false;
        for (int i13 = 3; i12 < i13; i13 = 3) {
            HashMap map3 = new HashMap(map);
            if (i12 != 2) {
                if (listC.isEmpty()) {
                    strRemove = null;
                } else {
                    strRemove = listC.remove(0);
                    Object[] objArr = new Object[2];
                    objArr[0] = "amdcStrategyIp";
                    objArr[c10] = strRemove;
                    ALog.f("awcn.DispatchCore", "senRequest2", null, objArr);
                }
                if (TextUtils.isEmpty(strRemove)) {
                    if (strArrC2 == null || strArrC2.length <= 0 || z13) {
                        str2 = null;
                    } else {
                        str2 = strArrC2[random.nextInt(strArrC2.length)];
                        z13 = true;
                    }
                    strA2 = a(0, i12, "https", str2, map3);
                } else {
                    strA2 = a(0, i12, "https", strRemove, map3);
                }
            } else {
                String[] strArrB2 = r3.c.b();
                strA2 = a(0, i12, "https", (!TextUtils.isEmpty(null) || strArrB2 == null || strArrB2.length <= 0) ? null : strArrB2[random.nextInt(strArrB2.length)], map3);
                strRemove = null;
            }
            int iD2 = d(strA2, map3, i12, amdcStatistic);
            if (!TextUtils.isEmpty(strRemove)) {
                anet.channel.strategy.b bVar2 = new anet.channel.strategy.b();
                bVar2.f4029a = iD2 == 0;
                anet.channel.strategy.a.f4017g.g(strRemove, bVar2);
            }
            if (iD2 == 0 || iD2 == 2) {
                return;
            }
            i12++;
            c10 = 1;
        }
    }

    public static void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698600009")) {
            iSurgeon.surgeon$dispatch("-1698600009", new Object[0]);
        } else if (f15595d == null) {
            try {
                f15595d = (c) s.f("anetwork.channel.AMDCNetworkRequester", "getInstance", null, new Object[0]);
            } catch (Exception e10) {
                ALog.f("awcn.DispatchCore", "sAmdcCustomRequester failed", null, e10);
            }
        }
    }

    public static b g(String str, HashMap map, AmdcStatistic amdcStatistic, String str2) {
        HttpURLConnection httpURLConnection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379644536")) {
            return (b) iSurgeon.surgeon$dispatch("-1379644536", new Object[]{str, map, amdcStatistic, str2});
        }
        amdcStatistic.useOkHttp = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = new b();
        try {
            URL url = new URL(str);
            httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setReadTimeout(20000);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.addRequestProperty("Connection", "close");
                httpURLConnection.addRequestProperty("Accept-Encoding", "gzip");
                httpURLConnection.addRequestProperty("Host", r3.c.a());
                httpURLConnection.setInstanceFollowRedirects(false);
                if (url.getProtocol().equals("https")) {
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f15594c);
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(new r(r3.c.a()));
                }
                ALog.c("awcn.DispatchCore", "amdc request.", str2, "headers", httpURLConnection.getRequestProperties().toString());
                httpURLConnection.getOutputStream().write(s3.b.b(map, "utf-8").getBytes());
                bVar.f15597a = httpURLConnection.getResponseCode();
                bVar.f15600d = httpURLConnection.getHeaderFields();
                bVar.f15599c = c(httpURLConnection.getInputStream(), "gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding()));
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e10) {
                    ALog.d("awcn.DispatchCore", "http disconnect failed", null, e10, new Object[0]);
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    String message = th.getMessage();
                    if (TextUtils.isEmpty(message)) {
                        message = th.toString();
                    }
                    bVar.f15598b = message;
                    bVar.f15597a = -1;
                    ALog.d("awcn.DispatchCore", "amdc request fail", str2, th, new Object[0]);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception e11) {
                            ALog.d("awcn.DispatchCore", "http disconnect failed", null, e11, new Object[0]);
                        }
                    }
                } catch (Throwable th3) {
                    if (httpURLConnection == null) {
                        throw th3;
                    }
                    try {
                        httpURLConnection.disconnect();
                        throw th3;
                    } catch (Exception e12) {
                        ALog.d("awcn.DispatchCore", "http disconnect failed", null, e12, new Object[0]);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
        ALog.f("awcn.DispatchCore", "send amdc urlconnection", null, Log.FIELD_NAME_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return bVar;
    }
}
