package com.aidc.netdetect;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.g0;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.ConnProtocol;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.aidc.netdetect.detect.DetectConfig;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.module.cart.anc.biz.components.bottom_carousel.UniBottomCarouselVH;
import com.aliexpress.module.cart.us.bottom_atmosphere.UniBottomCarouselVM;
import com.taobao.tlog.adapter.AdapterForTLog;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.d0;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NetDetectInner {
    private static final int IPPROTO_ICMP = 1;
    private static final int IPPROTO_IP = 0;
    private static final int IPPROTO_UDP = 17;
    private static final long MIN_REQ_NETWORK_INTERVAL = 15000;
    private static final String TAG = "netd.NetDetect";
    private static v6.e gHttpCredentialCallback = null;
    private static boolean gPrivacyAuthorized = false;
    private static JSONObject intervalPing = null;
    private static JSONObject intervalTcpPing = null;
    private static long lastReqCellularTime = 0;
    private static long mCellularNetId = 0;
    private static int mCurrNetworkRequestNum = 0;
    private static boolean mInited = false;
    private static x mOkhttpClient = null;
    private static boolean sReportDnsServer = false;
    private static Map<String, q> taskMap;
    private static List<m> mCmdList = new ArrayList();
    private static Object intervalDetectionLock = new Object();
    private static boolean intervalDetectionFinished = true;
    private static Map<String, JSONObject> intervalDetectionMap = null;
    private static SSLContext sslContext = null;
    static final X509TrustManager[] trustAllCerts = {new j()};

    public static class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    public static class b implements okhttp3.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v6.c f6301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ v6.f f6302b;

        public b(v6.c cVar, v6.f fVar) {
            this.f6301a = cVar;
            this.f6302b = fVar;
        }

        public final void a(okhttp3.f fVar, IOException iOException) {
            fh.b.b(NetDetectInner.TAG, "startHttpPing onFailure:\n" + iOException.getMessage() + "\n" + iOException.toString());
        }

        public final void b(okhttp3.f fVar, d0 d0Var) throws IOException {
            fh.b.c(NetDetectInner.TAG, "httpping onResponse code: " + d0Var.e);
            try {
                d0Var.k(this.f6301a.f16593o);
            } catch (Throwable unused) {
            }
            d0Var.close();
            this.f6302b.a(fVar);
        }
    }

    public static class c extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Channel.b f6303a;

        public c(Channel.b bVar) {
            this.f6303a = bVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            Channel.b bVar = this.f6303a;
            NetDetectInner.cleanNetReqNum();
            try {
                long jB = Channel.b(network);
                if (!Channel.b.g(network).f6298a) {
                    fh.b.b(NetDetectInner.TAG, "startDetect can not active cellular");
                } else {
                    NetDetectInner.updateCmdList(bVar, jB);
                    NetDetectInner.setCellularNetId(jB);
                }
            } catch (Throwable th2) {
                fh.b.b(NetDetectInner.TAG, "getCellularNetId onAvailable exception:" + th2.getMessage() + "\n" + th2.toString());
            }
        }
    }

    public static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v6.k f6305a;

        public h(v6.k kVar) {
            this.f6305a = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InetAddress byName;
            String hostAddress;
            if (TextUtils.isEmpty(this.f6305a.f16615k)) {
                v6.k kVar = this.f6305a;
                synchronized (kVar) {
                    try {
                        String str = kVar.f16613i;
                        ConcurrentHashMap concurrentHashMap = v6.k.f16611w;
                        if (concurrentHashMap.containsKey(str)) {
                            hostAddress = (String) concurrentHashMap.get(str);
                        } else {
                            try {
                                byName = InetAddress.getByName(str);
                            } catch (Exception unused) {
                                fh.b.b("TnetConfig", "resolve ip by local dns failed: " + str);
                                byName = null;
                            }
                            if (byName != null) {
                                hostAddress = byName.getHostAddress();
                                v6.k.f16611w.put(str, hostAddress);
                            } else {
                                hostAddress = null;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (TextUtils.isEmpty(hostAddress)) {
                    fh.b.b(NetDetectInner.TAG, "not resolve ip by local dns, task return: " + this.f6305a.f6329a + ", host:" + this.f6305a.f16613i);
                    return;
                }
                this.f6305a.f16615k = hostAddress;
                fh.b.c(NetDetectInner.TAG, "resolve ip by local dns, task: " + this.f6305a.f6329a + ", host:" + this.f6305a.f16613i + ",ip: " + this.f6305a.f16615k);
                this.f6305a.f16624t = 1;
            }
        }
    }

    public static class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v6.c f6306a;

        public class a implements p {
            @Override // com.aidc.netdetect.NetDetectInner.p
            public final void a(String str, String str2, long j10, JSONObject jSONObject, Object obj, n nVar) {
            }

            @Override // com.aidc.netdetect.NetDetectInner.p
            public final void b(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, v6.c cVar, n nVar) {
                int i10 = cVar.f16590l;
                if (i10 <= 0) {
                    return;
                }
                for (int i11 = 1; i11 <= i10; i11++) {
                    String strAddToTaskMap = NetDetectInner.addToTaskMap(new q(str, jSONObject, cVar));
                    if (strAddToTaskMap != null) {
                        cVar.f6329a = str;
                        cVar.f16589k = strAddToTaskMap;
                        SSLContext sSLContext = NetDetectInner.sslContext;
                        X509TrustManager x509TrustManager = NetDetectInner.trustAllCerts[0];
                        v6.d dVar = new v6.d();
                        dVar.f16594a = sSLContext;
                        dVar.f16595b = x509TrustManager;
                        cVar.f16591m = dVar;
                        dVar.f16596c = NetDetectInner.sslContext.getSocketFactory();
                        NetDetectInner.startHttp(socketFactory, cVar, i11);
                        StringBuilder sb2 = new StringBuilder("start http ping ");
                        sb2.append(i11);
                        sb2.append("/");
                        sb2.append(i10);
                        sb2.append(", ");
                        sb2.append(cVar.f16586h);
                        sb2.append(", host:");
                        sb2.append(cVar.f16588j);
                        sb2.append(", ip:");
                        com.lazada.msg.ui.component.translationpanel.i.b(sb2, cVar.f16587i, " by ", str2, " with connectionType: ");
                        sb2.append(str2);
                        sb2.append(", key: ");
                        sb2.append(strAddToTaskMap);
                        fh.b.c(NetDetectInner.TAG, sb2.toString());
                    }
                    try {
                        Thread.sleep(2000L);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }

        public i(v6.c cVar) {
            this.f6306a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = new a();
            v6.c cVar = this.f6306a;
            NetDetectInner.startDetect(aVar, cVar, cVar.f6329a);
        }
    }

    public static class j implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public final X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public static class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Channel.b f6307a;
    }

    public static class n {
    }

    public static class o implements okhttp3.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f6308b;

        public final List<InetAddress> lookup(String str) throws UnknownHostException {
            InetAddress byName = InetAddress.getByName(this.f6308b);
            ArrayList arrayList = new ArrayList();
            arrayList.add(byName);
            return arrayList;
        }
    }

    public interface p {
        void a(String str, String str2, long j10, JSONObject jSONObject, Object obj, n nVar);

        void b(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, v6.c cVar, n nVar);
    }

    public static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f6310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final JSONObject f6311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final DetectConfig f6312d;

        public q(String str, JSONObject jSONObject, DetectConfig detectConfig) {
            this.f6309a = str;
            this.f6312d = detectConfig;
            this.f6311c = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void OverLayDetect(p pVar, String str, String str2, SocketFactory socketFactory, long j10, JSONObject jSONObject, Object obj, n nVar) {
        try {
            if (obj instanceof v6.c) {
                pVar.b(str, str2, socketFactory, jSONObject, (v6.c) obj, nVar);
            } else {
                pVar.a(str, str2, j10, jSONObject, obj, nVar);
            }
        } catch (Throwable th2) {
            fh.b.b(TAG, "OverLayDetect error: " + Log.getStackTraceString(th2));
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("errCode", (Object) "OverLayDetectError");
                jSONObject2.put("errMsg", (Object) th2.getMessage());
                jSONObject2.put("domain", (Object) (obj instanceof DetectConfig ? ((DetectConfig) obj).f6330b : CodeInputView.EMPTY_TEXT));
                jSONObject2.put(WVPluginManager.KEY_METHOD, (Object) obj.getClass().getSimpleName());
                w6.a.a(jSONObject2, true);
            } catch (Throwable th3) {
                fh.b.b(TAG, "OverLayDetect reportExceptionPoint exception:" + Log.getStackTraceString(th3));
            }
        }
    }

    private static synchronized void addCurrNetReqNum() {
        mCurrNetworkRequestNum++;
        lastReqCellularTime = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized String addToTaskMap(q qVar) {
        String string;
        try {
            string = UUID.randomUUID().toString();
            if (taskMap == null) {
                taskMap = new HashMap();
            }
            qVar.f6310b = System.currentTimeMillis();
            taskMap.put(string, qVar);
        } catch (Throwable th2) {
            throw th2;
        }
        return string;
    }

    public static boolean checkInit() {
        try {
            if (!mInited) {
                init();
            }
        } catch (Throwable unused) {
        }
        return mInited;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void cleanNetReqNum() {
        mCurrNetworkRequestNum = 0;
    }

    private static void destroyCmdList() {
        try {
            mCellularNetId = 0L;
            synchronized (mCmdList) {
                try {
                    Iterator<m> it = mCmdList.iterator();
                    while (it.hasNext()) {
                        it.next().f6307a.j();
                    }
                    mCmdList.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            fh.b.b(TAG, "destroyCmdList: " + th3.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void directCallback(DetectConfig detectConfig, int i10, String str) {
        v6.g gVar;
        String str2;
        if (detectConfig.f6335g != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (detectConfig instanceof v6.b) {
                    jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "dns");
                } else if (detectConfig instanceof v6.g) {
                    jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "mtr");
                } else if (detectConfig instanceof v6.h) {
                    jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "ping");
                } else if (detectConfig instanceof v6.j) {
                    jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "tcpping");
                } else if (detectConfig instanceof v6.c) {
                    jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "http");
                } else if (!(detectConfig instanceof v6.k)) {
                    return;
                } else {
                    jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "tnet");
                }
                jSONObject.put("domain", (Object) detectConfig.f6330b);
                jSONObject.put("errCode", (Object) Integer.valueOf(i10));
                jSONObject.put("errMsg", (Object) str);
                if ((detectConfig instanceof v6.g) && (str2 = (gVar = (v6.g) detectConfig).f16607j) != null && !str2.isEmpty()) {
                    jSONObject.put("falco_id", (Object) gVar.f16607j);
                }
                detectConfig.f6335g.b(detectConfig.f6334f, jSONObject.toString());
            } catch (Throwable th2) {
                fh.b.b(TAG, "directCallback exception:" + Log.getStackTraceString(th2));
            }
        }
    }

    public static void enableDebug(boolean z10) {
        if (checkInit()) {
            enableLogDebug(z10 ? 1 : 0);
        }
    }

    private static native void enableLogDebug(int i10);

    private static native int executingTasksNum();

    private static void fillExtensionInfo(JSONObject jSONObject, q qVar) throws JSONException {
        String str;
        v6.g gVar;
        String str2;
        String string = jSONObject.getString(WVPluginManager.KEY_METHOD);
        DetectConfig detectConfig = qVar.f6312d;
        if (detectConfig == null) {
            fh.b.b(TAG, "fillExtensionInfo exception, detectConfig is null");
            return;
        }
        if (string == null) {
            string.equalsIgnoreCase("dns");
        }
        String str3 = detectConfig.f6331c;
        Object obj = (str3 == null || str3.equalsIgnoreCase(CodeInputView.EMPTY_TEXT)) ? "app" : detectConfig.f6331c;
        Object obj2 = qVar.f6311c;
        if (obj2 != null && reportDnsServer()) {
            jSONObject.put("netInfo", obj2);
        }
        if (jSONObject.containsKey("host_ip") && jSONObject.getString("host_ip") != null) {
            com.aidc.netdetect.g gVar2 = detectConfig.f6334f;
            if (g0.b(gVar2)) {
                jSONObject.put("host", gVar2.f6340a);
            }
        }
        if ((detectConfig instanceof v6.g) && (str2 = (gVar = (v6.g) detectConfig).f16607j) != null && !str2.isEmpty()) {
            jSONObject.put("falco_id", gVar.f16607j);
        }
        if (gPrivacyAuthorized) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("brand", (Object) Build.BRAND);
            jSONObject2.put("model", (Object) Build.MODEL);
            jSONObject2.put("os_type", (Object) "Android");
            jSONObject2.put("osv", (Object) Build.VERSION.RELEASE);
            jSONObject2.put(AHECanIUseDataParser.AHE_API_TYPE, (Object) Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("deviceInfo", (Object) jSONObject2);
        }
        try {
            if (gPrivacyAuthorized) {
                PackageInfo packageInfo = w6.c.a().getPackageManager().getPackageInfo(w6.c.a().getPackageName(), 0);
                String string2 = w6.c.a().getResources().getString(packageInfo.applicationInfo.labelRes);
                String str4 = packageInfo.versionName;
                int i10 = packageInfo.versionCode;
                String str5 = packageInfo.packageName;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("appName", (Object) string2);
                jSONObject3.put("appId", (Object) str5);
                jSONObject3.put("appVersion", (Object) str4);
                jSONObject3.put("appVersionCode", (Object) Integer.valueOf(i10));
                jSONObject.put("appInfo", (Object) jSONObject3);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        Application application = w6.c.f16752a;
        if ((detectConfig instanceof v6.o) && (str = ((v6.o) detectConfig).f16650j) != null && str.equalsIgnoreCase("quic")) {
            jSONObject.put(WVPluginManager.KEY_METHOD, "quic");
        }
        jSONObject.put("taskId", qVar.f6309a);
        jSONObject.put("src", obj);
        jSONObject.put("ts", Long.valueOf(qVar.f6310b));
        jSONObject.put("sdkVer", SDKVersion.getVersion());
        jSONObject.put("sdkBuild", SDKVersion.getBuildTime());
    }

    private static String fixDomain(String str) {
        if (str == null || !str.contains(":")) {
            return str;
        }
        String[] strArrSplit = str.split(":");
        return strArrSplit.length == 2 ? strArrSplit[0] : str;
    }

    private static synchronized q getAndDelTaskConfig(String str) {
        Map<String, q> map = taskMap;
        if (map == null) {
            return null;
        }
        if (!map.containsKey(str)) {
            return null;
        }
        q qVarRemove = taskMap.remove(str);
        qVarRemove.getClass();
        return qVarRemove;
    }

    private static long getCellularNetId(long j10) {
        if (j10 == mCellularNetId) {
            Channel.b bVar = new Channel.b(w6.c.a().getApplicationContext());
            if (System.currentTimeMillis() > lastReqCellularTime + MIN_REQ_NETWORK_INTERVAL) {
                fh.b.c(TAG, "getCellularNetId request new network");
                requestCellular(bVar, new c(bVar));
            }
        }
        fh.b.a(TAG, "######getCellularNetId: " + mCellularNetId);
        return mCellularNetId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getTnetIpByLocalDns(v6.k kVar) {
        final ReentrantLock reentrantLock;
        if (TextUtils.isEmpty(kVar.f16615k)) {
            final h hVar = new h(kVar);
            synchronized (kVar) {
                try {
                    if (kVar.f16626v == null) {
                        kVar.f16626v = new ReentrantLock();
                    }
                    reentrantLock = kVar.f16626v;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            final int i10 = 0;
            Future<?> futureSubmit = com.aidc.netdetect.q.f6387b.submit(new Runnable() { // from class: com.aidc.netdetect.p
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            NetDetectInner.h hVar2 = (NetDetectInner.h) hVar;
                            ReentrantLock reentrantLock2 = (ReentrantLock) reentrantLock;
                            reentrantLock2.lock();
                            try {
                                hVar2.run();
                                return;
                            } finally {
                                reentrantLock2.unlock();
                            }
                        default:
                            UniBottomCarouselVH.VH.X((UniBottomCarouselVH.VH) reentrantLock, (UniBottomCarouselVM) hVar);
                            return;
                    }
                }
            });
            try {
                futureSubmit.get(1L, timeUnit);
            } catch (InterruptedException | ExecutionException unused) {
                fh.b.c("netd.ThreadPoolExeFactory", "task interrupted");
            } catch (TimeoutException unused2) {
                futureSubmit.cancel(true);
                fh.b.c("netd.ThreadPoolExeFactory", "task timed out and was cancelled.");
            }
        }
    }

    public static void init() {
        if (mInited) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (loadLib()) {
            netspeedInit();
            try {
                SSLContext sSLContext = SSLContext.getInstance("SSL");
                sslContext = sSLContext;
                sSLContext.init(null, trustAllCerts, new SecureRandom());
            } catch (Throwable unused) {
            }
            fh.b.c(TAG, com.facebook.m.a(System.currentTimeMillis(), jCurrentTimeMillis, new StringBuilder("NetDetectInner init finish, use time: ")));
            mInited = true;
        }
    }

    public static boolean isCellularNetwork(Channel.ConnectionType connectionType) {
        return connectionType == Channel.ConnectionType.CONNECTION_2G || connectionType == Channel.ConnectionType.CONNECTION_3G || connectionType == Channel.ConnectionType.CONNECTION_4G || connectionType == Channel.ConnectionType.CONNECTION_5G;
    }

    private static synchronized boolean isNetReqOverflow() {
        if (mCurrNetworkRequestNum > 0) {
            return true;
        }
        return System.currentTimeMillis() < lastReqCellularTime + MIN_REQ_NETWORK_INTERVAL;
    }

    public static boolean isPrivacyAuthorized() {
        return gPrivacyAuthorized;
    }

    private static native int libEnable();

    private static boolean loadLib() {
        try {
            System.loadLibrary("aidcnetdetect");
            return true;
        } catch (Throwable th2) {
            fh.b.b(TAG, "loadLib fail: " + Log.getStackTraceString(th2));
            return false;
        }
    }

    private static native int netspeedInit();

    /* JADX WARN: Code duplicated, block: B:28:0x005c A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:4:0x0009, B:8:0x0011, B:14:0x001a, B:20:0x002c, B:22:0x0050, B:26:0x0058, B:28:0x005c, B:19:0x0029), top: B:36:0x0009, inners: #1 }] */
    public static synchronized void notify(String str, String str2, String str3) {
        v6.a aVar;
        try {
            q andDelTaskConfig = getAndDelTaskConfig(str2);
            if (andDelTaskConfig == null) {
                return;
            }
            DetectConfig detectConfig = andDelTaskConfig.f6312d;
            if (detectConfig == null) {
                return;
            }
            JSONObject object = null;
            if (str3 != null) {
                try {
                    object = JSON.parseObject(str3);
                    fillExtensionInfo(object, andDelTaskConfig);
                    str3 = object.toString();
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                fh.b.c(TAG, "notify taskId " + str + ", key " + str2 + ",  result: " + str3);
                if (object == null && procOncePingDetection(str, object)) {
                    return;
                }
                aVar = detectConfig.f6335g;
                if (aVar != null) {
                    aVar.b(detectConfig.f6334f, str3);
                }
            } else {
                fh.b.c(TAG, "notify taskId " + str + ", key " + str2 + ",  result: " + str3);
                if (object == null) {
                }
                aVar = detectConfig.f6335g;
                if (aVar != null) {
                    aVar.b(detectConfig.f6334f, str3);
                }
            }
        } catch (Throwable th2) {
            fh.b.b(TAG, "notify exception: " + Log.getStackTraceString(th2));
        }
    }

    private static boolean procOncePingDetection(String str, JSONObject jSONObject) {
        Map<String, JSONObject> map;
        JSONObject jSONObject2;
        try {
            synchronized (intervalDetectionLock) {
                try {
                    if (!intervalDetectionFinished && (map = intervalDetectionMap) != null) {
                        JSONObject jSONObject3 = map.get(str);
                        if (jSONObject3 == null) {
                            return false;
                        }
                        JSONObject object = JSON.parseObject(jSONObject3.toString());
                        String string = jSONObject.getString(WVPluginManager.KEY_METHOD);
                        String string2 = jSONObject.getString("interface");
                        String string3 = jSONObject.getString("netInfo");
                        String string4 = jSONObject.getString("host_ip");
                        int intValue = jSONObject.getIntValue("size");
                        Double d10 = jSONObject.getDouble("avg");
                        d10.doubleValue();
                        object.put("rtt", (Object) d10);
                        object.put("size", (Object) Integer.valueOf(intValue));
                        if (string.equalsIgnoreCase("ping")) {
                            jSONObject2 = intervalPing;
                        } else {
                            if (!string.equalsIgnoreCase("tcpping")) {
                                return true;
                            }
                            jSONObject2 = intervalTcpPing;
                        }
                        JSONObject jSONObject4 = jSONObject2.getJSONObject("result");
                        if (jSONObject4 == null) {
                            fh.b.b(TAG, "procOncePingDetection get detection result failed");
                            return true;
                        }
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("hostIp");
                        if (jSONObject5 == null) {
                            jSONObject5 = new JSONObject();
                            jSONObject4.put("hostIp", (Object) jSONObject5);
                        }
                        jSONObject5.put(string2, (Object) string4);
                        JSONObject jSONObject6 = jSONObject4.getJSONObject("netInfo");
                        if (jSONObject6 == null) {
                            jSONObject6 = new JSONObject();
                            jSONObject4.put("netInfo", (Object) jSONObject6);
                        }
                        jSONObject6.put(string2, (Object) string3);
                        JSONArray jSONArray = jSONObject4.getJSONArray(string2);
                        if (jSONArray == null) {
                            jSONArray = new JSONArray();
                            jSONObject4.put(string2, (Object) jSONArray);
                        }
                        jSONArray.add(object);
                        return true;
                    }
                    return false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    private static String procSynthesizeDetection(com.aidc.netdetect.e eVar, JSONObject jSONObject) {
        throw null;
    }

    public static boolean reportDnsServer() {
        return sReportDnsServer;
    }

    private static void requestCellular(Channel.b bVar, ConnectivityManager.NetworkCallback networkCallback) {
        if (bVar == null || networkCallback == null) {
            fh.b.b(TAG, "requestCellular: param null");
            return;
        }
        if (isNetReqOverflow()) {
            if (fh.b.f13357a != null) {
                c1.c.b(AHESnapshotModel.KEY_W, TAG, "requestCellular: req overflow");
                AdapterForTLog.logw(TAG, "requestCellular: req overflow");
                return;
            }
            return;
        }
        destroyCmdList();
        synchronized (mCmdList) {
            m mVar = new m();
            mVar.f6307a = bVar;
            System.currentTimeMillis();
            mCmdList.add(mVar);
        }
        addCurrNetReqNum();
        if (fh.b.f13357a != null) {
            c1.c.b(AHESnapshotModel.KEY_W, TAG, "requestCellular: start request");
            AdapterForTLog.logw(TAG, "requestCellular: start request");
        }
        try {
            if (Channel.b.f6296b != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    td0.h.b(w6.c.a().getApplicationContext());
                } else {
                    Application application = w6.c.f16752a;
                }
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addCapability(12).addTransportType(0);
                bVar.f6297a = networkCallback;
                Objects.toString(networkCallback);
                Channel.b.f6296b.requestNetwork(builder.build(), networkCallback);
            }
        } catch (Throwable th2) {
            th2.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setCellularNetId(long j10) {
        fh.b.a(TAG, "######setCellularNetId: " + j10);
        mCellularNetId = j10;
    }

    public static void setReoprtDnsServer(boolean z10) {
        sReportDnsServer = z10;
    }

    private static void sleep(int i10) {
        try {
            Thread.sleep(i10);
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public static void startDetect(p pVar, Object obj, String str) {
        if (libEnable() == 0) {
            fh.b.a(TAG, "startDetect app not valid");
            directCallback((DetectConfig) obj, -90002, "not authorization");
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (str != null) {
            try {
                if (str.isEmpty()) {
                    str = UUID.randomUUID().toString();
                }
            } catch (Throwable th2) {
                fh.b.b(TAG, "startDetect exception: " + th2.getMessage());
                return;
            }
        } else {
            str = UUID.randomUUID().toString();
        }
        String str2 = str;
        if (i10 < 23) {
            new Channel.b(w6.c.a().getApplicationContext());
            ConnectivityManager connectivityManager = Channel.b.f6296b;
            Channel.c cVarH = connectivityManager == null ? null : Channel.b.h(connectivityManager.getActiveNetworkInfo());
            OverLayDetect(pVar, str2, Channel.c(Channel.a(cVarH.f6299b, cVarH.f6300c, cVarH.f6298a)), null, -1L, Channel.b.e(), obj, new n());
            return;
        }
        n nVar = new n();
        new Channel.b(w6.c.a().getApplicationContext());
        Channel.c cVarF = Channel.b.f();
        Channel.ConnectionType connectionTypeA = Channel.a(cVarF.f6299b, cVarF.f6300c, cVarF.f6298a);
        fh.b.a(TAG, "current network " + Channel.c(connectionTypeA) + ", netId: " + Channel.b.b());
        ((DetectConfig) obj).getClass();
        fh.b.a(TAG, "multiplePortsDetect not on");
        if (Channel.b.b() == -1) {
            directCallback((DetectConfig) obj, -9004, "current network NONE");
        } else {
            OverLayDetect(pVar, str2, Channel.c(connectionTypeA), null, -1L, Channel.b.d(Channel.b.f6296b.getActiveNetwork()), obj, nVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startDns(String str, String str2, long j10, String str3, String str4, String str5, String str6, int i10);

    public static void startDnsInner(v6.b bVar) {
        if (checkInit()) {
            if (isPrivacyAuthorized()) {
                bVar.f6330b = fixDomain(bVar.f6330b);
                startDetect(new l(), bVar, bVar.f6329a);
            } else {
                bVar.getClass();
                directCallback(bVar, -90005, "must offer nameServer when privacy was not authorized");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startHttp(SocketFactory socketFactory, v6.c cVar, int i10) {
        SSLSocketFactory socketFactory2;
        X509TrustManager x509TrustManager;
        SSLContext sSLContext;
        try {
            String str = cVar.f16586h;
            String str2 = cVar.f6329a;
            if (str2 == null || str2.isEmpty()) {
                cVar.f6329a = UUID.randomUUID().toString();
            }
            v6.d dVar = cVar.f16591m;
            if (dVar != null) {
                x509TrustManager = dVar.f16595b;
                sSLContext = dVar.f16594a;
                socketFactory2 = dVar.f16596c;
            } else {
                socketFactory2 = null;
                x509TrustManager = null;
                sSLContext = null;
            }
            if (x509TrustManager != null || sSLContext != null) {
                if (x509TrustManager == null) {
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    trustManagerFactory.init((KeyStore) null);
                    TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                    if (trustManagers.length == 1) {
                        TrustManager trustManager = trustManagers[0];
                        if (trustManager instanceof X509TrustManager) {
                            x509TrustManager = (X509TrustManager) trustManager;
                        } else {
                            fh.b.b(TAG, "Unexpected default trust managers:" + Arrays.toString(trustManagers));
                        }
                    } else {
                        fh.b.b(TAG, "Unexpected default trust managers:" + Arrays.toString(trustManagers));
                    }
                }
                if (sSLContext == null) {
                    sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                }
                if (socketFactory2 == null) {
                    socketFactory2 = sSLContext.getSocketFactory();
                }
            }
            startHttpDetectInner(str, socketFactory, cVar, x509TrustManager, socketFactory2, i10);
        } catch (Throwable th2) {
            fh.b.b(TAG, "startHttpPing: " + th2.getMessage() + "\n" + Log.getStackTraceString(th2));
        }
    }

    private static void startHttpDetectInner(String str, SocketFactory socketFactory, v6.c cVar, X509TrustManager x509TrustManager, SSLSocketFactory sSLSocketFactory, int i10) {
        v6.f fVar = new v6.f();
        fVar.f16598b = new AtomicBoolean(false);
        v6.f.f16597i.getAndIncrement();
        JSONObject jSONObject = new JSONObject();
        fVar.f16599c = jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        fVar.f16602f = jSONObject2;
        jSONObject2.put("currDetectCount", (Object) Integer.valueOf(i10));
        try {
            jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "http");
            jSONObject.put("taskId", (Object) cVar.f6329a);
            jSONObject.put("url", (Object) cVar.f16586h);
            jSONObject.put("currDetectCount", (Object) Integer.valueOf(i10));
            fVar.f16603g = cVar.f6329a;
            fVar.f16604h = cVar.f16589k;
            String str2 = "app";
            String str3 = cVar.f6331c;
            if (str3 != null && !str3.equalsIgnoreCase(CodeInputView.EMPTY_TEXT)) {
                str2 = cVar.f6331c;
            }
            jSONObject.put("src", (Object) str2);
        } catch (Throwable th2) {
            fh.b.b("netd.HttpEventListener", CodeInputView.EMPTY_TEXT + th2.getMessage());
        }
        if (mOkhttpClient == null) {
            okhttp3.j jVar = new okhttp3.j(5, 30L, TimeUnit.SECONDS);
            x.a aVarB = new x().b();
            aVarB.b = jVar;
            if (sSLSocketFactory != null && x509TrustManager != null) {
                aVarB.g(sSLSocketFactory, x509TrustManager);
            } else if (sSLSocketFactory != null) {
                if (!sSLSocketFactory.equals(aVarB.q)) {
                    aVarB.B = null;
                }
                aVarB.q = sSLSocketFactory;
                okhttp3.internal.platform.i.c.getClass();
                X509TrustManager x509TrustManagerO = okhttp3.internal.platform.i.a.o(sSLSocketFactory);
                if (x509TrustManagerO == null) {
                    throw new IllegalStateException("Unable to extract the trust manager on " + okhttp3.internal.platform.i.a + ", sslSocketFactory is " + sSLSocketFactory.getClass());
                }
                aVarB.r = x509TrustManagerO;
                okhttp3.internal.platform.i iVar = okhttp3.internal.platform.i.a;
                X509TrustManager x509TrustManager2 = aVarB.r;
                kotlin.jvm.internal.i.c(x509TrustManager2);
                aVarB.w = iVar.b(x509TrustManager2);
            }
            if (sSLSocketFactory != null) {
                aVarB.d(new a());
            }
            mOkhttpClient = new x(aVarB);
        }
        x.a aVarB2 = mOkhttpClient.b();
        byte[] bArr = wy1.d.a;
        aVarB2.e = new wy1.b(fVar);
        long j10 = cVar.f16592n;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        aVarB2.b(j10, timeUnit);
        aVarB2.f(cVar.f16592n, timeUnit);
        aVarB2.h(cVar.f16592n, timeUnit);
        aVarB2.f = false;
        if (socketFactory != null) {
            if (socketFactory instanceof SSLSocketFactory) {
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
            }
            if (!socketFactory.equals(aVarB2.p)) {
                aVarB2.B = null;
            }
            aVarB2.p = socketFactory;
        }
        String str4 = cVar.f16587i;
        if (str4 != null && !str4.equalsIgnoreCase(CodeInputView.EMPTY_TEXT)) {
            String str5 = cVar.f16587i;
            o oVar = new o();
            oVar.f6308b = str5;
            aVarB2.c(oVar);
        }
        x xVar = new x(aVarB2);
        y.a aVar = new y.a();
        aVar.g(str);
        if (!TextUtils.isEmpty(cVar.f16588j)) {
            aVar.c("host", cVar.f16588j);
        }
        xVar.a(aVar.b()).C(new b(cVar, fVar));
    }

    public static void startHttpPingInner(v6.c cVar) {
        if (checkInit()) {
            i iVar = new i(cVar);
            if (Looper.getMainLooper() == Looper.myLooper()) {
                com.aidc.netdetect.q.f6386a.submit(iVar);
            } else {
                iVar.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startMtr(String str, String str2, int i10, long j10, String str3, String str4, int i11, int i12, int i13, int i14, int i15);

    public static void startMtrInner(v6.g gVar) {
        fh.b.a(TAG, "startMtr with context:" + gVar.f6334f);
        if (checkInit()) {
            gVar.f6330b = fixDomain(gVar.f6330b);
            startDetect(new d(), gVar, gVar.f6329a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startPing(String str, String str2, long j10, String str3, String str4, int i10, int i11, int i12, int i13, int i14);

    public static void startPingInner(v6.h hVar) {
        if (checkInit()) {
            hVar.f6330b = fixDomain(hVar.f6330b);
            startDetect(new e(), hVar, hVar.f6329a);
        }
    }

    public static void startQuicDetectInner(v6.i iVar) {
        String[] strArr = {SplashScreen.track.spmD, "1", "2", com.alibaba.analytics.core.model.Log.DEFAULT_PRIORITY, "4", "5", "6", "7", "8", q0.q.UNKNOWN_FAILED, "a", "b", "c", "d", "e", "f"};
        String string = "08";
        String string2 = "08";
        for (int i10 = 0; i10 < 14; i10++) {
            int iNextInt = new Random().nextInt(16);
            StringBuilder sbA = m0.b.a(string2);
            sbA.append(strArr[iNextInt]);
            string2 = sbA.toString();
        }
        String strB = android.taobao.windvane.jsbridge.api.d.b(string2, "00");
        for (int i11 = 0; i11 < 14; i11++) {
            int iNextInt2 = new Random().nextInt(16);
            StringBuilder sbA2 = m0.b.a(string);
            sbA2.append(strArr[iNextInt2]);
            string = sbA2.toString();
        }
        String strC = com.facebook.m.c("cdfa0fa0fa", strB, android.taobao.windvane.jsbridge.api.d.b(string, "00"), "090079292ba16441fc04449dea258f047e9b62c40a13e4f3c107f92b205ad3ce5265e3d239b438cec63981bc7f6e684b18be9be9a2890682c81b769c6d6865d4ea8e174ac2394ac511a59f82a4cc6144a8dc67b833b416b05b110769e4777522eb26f9c38f34c564e2b319a547edf7a88f3073d89c61a7041b22cc6b55e66b8fc93d9d72e7bb1603b41ba93e840797751bd5898c14fb101cd65514a31d860504f90ddb983f995e33b80453637002e640ca1de59fdcf794764afbf21937ad355d5784559b9303e67ea0ae5d7f9569a17cfb068b80e58bcfdcfddd0ed569876165d1d83684b81475742802c36d608acc8d440588607027ecd81af71712d8b92a1e2129b6d979d1f5ec256fff475ae3e6ba2de1589e43e9e301652939ce58494e88b9f23dd2ae419a5d5d9a5ea96bc1c0d5f1240ec7275eeb11c04555436bb2dccedf729a849f0caea3e0092c52e9110bc18f4ec6ef7dce7c5eb60ec3801b181f36ed088dcf8392136e9fec551b53eec6c9a3890671333faffd643e419bb7cbec66cf75f1ffa7f6c924f8d055f714583df5613281606cd7ec964ea61c2dc4cddc10144b69138f282bed2aa2242f1a729d20581495d6c725570931a3fbf12bb1426a5f57486cb8f6b5803214032687715b970faf5e43ceff9ab9c33025f2cb31a8d5da288b88659edb8bf337c1b19b7a9014fea687d98c528b590399e7e65c47171d1eabc5815abf3de8d12fd53942c216c2f3d54f9a44b5bd14c927c4d2d99290f72eaf517697ccffb3e7248673a49eb7fa5e16a4c80cbf42503aa61c345b0b0ae0217b3d9a4f0adad8af0a3599c1f109b149d543225e1580d0d7ac1440f12ca1fbe569fac75a5a8546b5fd55f0af4ad6a15123665fa9923cfbd6d1aad5935950f26d6e2573c1ee01307d16e502573a0498c9c0b8ddc1543c4dd7ae387cc364ad8eed604979479a6a8e34492e3f34b496d26b98000456eea0438b012889e0673e5c30cd31ad3ebc6f307b9b79d0c7dc59846bff0baaa8f1aa2525cf80c42987163740b0207684c961e1b73a330c6ee6c529f9b36e81213e2e25dcfd29316dc5a2943a6dd7bd48a991070ce0c4d2c505bae6a480ccd7c9827228698f5c167875b935dfc65413797fbade34a296ea1633ab7121520eff3f47de34ec8bd0731567a467ad278b70aae835f230d252310dc9cec3adadf4abdda2515b0568f77174a31a07e71348a90ad0d3ac94ddbcbc54e073d710aa4e671fffece1ba126c686642060b759606683b49e464fa611e6ea6a4a167d8f6334aa2a27ad26632da9ffae891feb5c192953c693569efe09c780957502fffc000824659b393ccf717391f3b6adac2587c61ff0a89c4fa5318604b42620fb4f08c042158729917ad1f11966c4ec0f6f85e706cf40c67a0110e1a1fe4f5a58444b43131759b6887c5df0d088378bb1e0676f920a44a78382c7761f318cc69c47421c232db4877b759943a16ff06301258fed67ac4c9ac798d2e5067fed19812094dbdd3a74bdb3bcd97aee4c0598cb5d4fe1cf70c6be50554ac4cbe1ec2016eeaee8327888a66d71bbf2e289b03be02e70271f2d275c8062af4488a054dcaf1066b51d88d3790364046ee447680a2710807d2a7a8734bfba83b144db99d9364e62752532339fe3f6ed60c9ee7c3e4773e6d462edf0bae58");
        iVar.f16650j = "quic";
        iVar.f16649i = strC;
        startUdpDetectInner(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startTcpPing(String str, String str2, long j10, String str3, String str4, int i10, int i11, int i12, int i13, int i14);

    public static void startTcpPingInner(v6.j jVar) {
        if (checkInit()) {
            jVar.f6330b = fixDomain(jVar.f6330b);
            startDetect(new f(), jVar, jVar.f6329a);
        }
    }

    public static void startTnetInner(v6.k kVar) {
        if (checkInit()) {
            g gVar = new g(kVar);
            if (Looper.getMainLooper() == Looper.myLooper()) {
                com.aidc.netdetect.q.f6386a.submit(gVar);
            } else {
                gVar.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int startUdpDetect(String str, String str2, long j10, String str3, String str4, int i10, String str5, int i11, int i12, int i13, int i14, int i15, int i16);

    public static void startUdpDetectInner(v6.o oVar) {
        if (checkInit()) {
            oVar.f6330b = fixDomain(oVar.f6330b);
            startDetect(new k(), oVar, oVar.f6329a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateCmdList(Channel.b bVar, long j10) {
        try {
            ArrayList<m> arrayList = new ArrayList();
            synchronized (mCmdList) {
                try {
                    for (m mVar : mCmdList) {
                        if (mVar.f6307a != bVar) {
                            arrayList.add(mVar);
                        }
                    }
                    for (m mVar2 : arrayList) {
                        mVar2.f6307a.j();
                        mCmdList.remove(mVar2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            fh.b.b(TAG, "updateCmdList: " + th3.toString());
        }
    }

    private static Network waitCellularActive() {
        int i10;
        Channel.b bVar;
        synchronized (mCmdList) {
            try {
                bVar = mCmdList.size() > 0 ? mCmdList.get(0).f6307a : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bVar != null) {
            sleep(500);
            new Channel.b(w6.c.a().getApplicationContext());
            ConnectivityManager connectivityManager = Channel.b.f6296b;
            for (Network network : connectivityManager == null ? new Network[0] : connectivityManager.getAllNetworks()) {
                Channel.c cVarG = Channel.b.g(network);
                Channel.ConnectionType connectionTypeA = Channel.a(cVarG.f6299b, cVarG.f6300c, cVarG.f6298a);
                Channel.b(network);
                if (!Channel.b.i(network)) {
                    fh.b.a(TAG, "not has internet capability");
                } else if ((connectionTypeA == Channel.ConnectionType.CONNECTION_2G || connectionTypeA == Channel.ConnectionType.CONNECTION_3G || connectionTypeA == Channel.ConnectionType.CONNECTION_4G || connectionTypeA == Channel.ConnectionType.CONNECTION_5G) && cVarG.f6298a) {
                    return network;
                }
            }
        }
        return null;
    }

    public static void registerHttpCredentialCallback(v6.e eVar) {
    }

    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v6.k f6304a;

        public g(v6.k kVar) {
            this.f6304a = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            v6.k kVar = this.f6304a;
            if (TextUtils.isEmpty(kVar.f16615k)) {
                try {
                    NetDetectInner.getTnetIpByLocalDns(kVar);
                } catch (Throwable th2) {
                    fh.b.b(NetDetectInner.TAG, "getTnetIpByLocalDns exception: " + th2.getMessage());
                }
                if (TextUtils.isEmpty(kVar.f16615k)) {
                    fh.b.c(NetDetectInner.TAG, "get tnet ip by localdns is empty. " + kVar.f16613i + ", url:" + kVar.f16614j);
                    return;
                }
            }
            NetDetectInner.startDetect(new a(), kVar, kVar.f6329a);
        }

        public class a implements p {
            @Override // com.aidc.netdetect.NetDetectInner.p
            public final void a(String str, String str2, long j10, JSONObject jSONObject, Object obj, n nVar) {
                int i10;
                int i11;
                anet.channel.k kVar;
                v6.k kVar2 = (v6.k) obj;
                int i12 = kVar2.f16623s;
                if (i12 <= 0) {
                    return;
                }
                for (int i13 = 1; i13 <= i12; i13 = i10 + 1) {
                    String strAddToTaskMap = NetDetectInner.addToTaskMap(new q(str, jSONObject, kVar2));
                    if (strAddToTaskMap != null) {
                        kVar2.f6329a = str;
                        kVar2.f16622r = strAddToTaskMap;
                        v6.m mVar = v6.m.f16634c;
                        mVar.getClass();
                        RequestStatistic requestStatistic = new RequestStatistic(kVar2.f16613i, "tnet_detect");
                        requestStatistic.start = System.currentTimeMillis();
                        requestStatistic.isReqMain = Looper.myLooper() == Looper.getMainLooper();
                        String str3 = kVar2.f16614j;
                        String str4 = kVar2.f16613i;
                        String str5 = kVar2.f16615k;
                        int i14 = kVar2.f16616l;
                        int i15 = kVar2.f16624t;
                        String str6 = kVar2.f16617m;
                        String str7 = kVar2.f16618n;
                        String str8 = kVar2.f16619o;
                        String str9 = kVar2.f16620p;
                        HashMap map = new HashMap();
                        int i16 = i13;
                        String str10 = kVar2.f16621q;
                        if (str10 != null) {
                            try {
                                JSONObject object = JSON.parseObject(str10);
                                for (String str11 : object.keySet()) {
                                    i11 = i14;
                                    try {
                                        JSONObject jSONObject2 = object;
                                        map.put(str11, String.valueOf(object.get(str11)));
                                        object = jSONObject2;
                                        i14 = i11;
                                    } catch (Throwable unused) {
                                    }
                                }
                            } catch (Throwable unused2) {
                            }
                            i11 = i14;
                        } else {
                            i11 = i14;
                        }
                        int i17 = kVar2.f16625u;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str4);
                        sb2.append("_");
                        sb2.append(str5);
                        sb2.append("_");
                        v6.k kVar3 = kVar2;
                        StringBuilder sb3 = new StringBuilder(str6);
                        if (!TextUtils.isEmpty(str8)) {
                            sb3.append("_");
                            sb3.append(str8);
                        }
                        if (!TextUtils.isEmpty(str7)) {
                            sb3.append("_");
                            sb3.append(str7);
                        }
                        sb2.append(sb3.toString());
                        String string = sb2.toString();
                        if (!mVar.f16635a.containsKey(string) || (kVar = (anet.channel.k) mVar.f16635a.get(string)) == null || !kVar.isAvailable() || kVar.isDeprecated) {
                            i10 = i16;
                            TnetSpdySession tnetSpdySession = new TnetSpdySession(anet.channel.g.d(), new e3.a(android.taobao.windvane.embed.a.c("https://", str4), a8.a.c(v6.m.f16633b, new StringBuilder("tnetDetect")), new v6.n(str5, i15, str9, map, i11, ConnProtocol.valueOf(str6, str8, str7), i17, i17)));
                            com.aidc.netdetect.f fVar = com.aidc.netdetect.a.a().f6319d;
                            tnetSpdySession.initConfig(anet.channel.c.b(fVar != null ? fVar.f6337b : null, anet.channel.g.g()));
                            tnetSpdySession.initSessionInfo(null);
                            kVar2 = kVar3;
                            tnetSpdySession.registerEventcb(4095, new v6.l(mVar, string, str3, kVar3, requestStatistic, i10));
                            tnetSpdySession.mSessionStat.isCommitted = true;
                            tnetSpdySession.connect();
                        } else {
                            requestStatistic.isSessionReused = 1;
                            kVar2 = kVar3;
                            mVar.b(kVar, str3, kVar2, requestStatistic, i16);
                            i10 = i16;
                        }
                        StringBuilder sbB = androidx.recyclerview.widget.b.b(i10, "start tnet detect ", i12, "/", ", ");
                        sbB.append(kVar2.f16614j);
                        sbB.append(", host:");
                        sbB.append(kVar2.f16613i);
                        sbB.append(", ip:");
                        com.lazada.msg.ui.component.translationpanel.i.b(sbB, kVar2.f16615k, " by ", str2, " with connectionType: ");
                        sbB.append(str2);
                        sbB.append(", key: ");
                        sbB.append(strAddToTaskMap);
                        fh.b.c(NetDetectInner.TAG, sbB.toString());
                    } else {
                        i10 = i13;
                    }
                    try {
                        Thread.sleep(2000L);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                }
            }

            @Override // com.aidc.netdetect.NetDetectInner.p
            public final void b(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, v6.c cVar, n nVar) {
            }
        }
    }

    public static class d implements p {
        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void a(String str, String str2, long j10, JSONObject jSONObject, Object obj, n nVar) {
            String strAddToTaskMap;
            String strAddToTaskMap2;
            v6.g gVar = (v6.g) obj;
            if (w6.c.c(str) || w6.c.c(str2) || w6.c.c(gVar.f6330b)) {
                NetDetectInner.directCallback(gVar, -90004, "param null, internal error");
                return;
            }
            String str3 = gVar.f16608k;
            if (str3 != null && ((str3.equalsIgnoreCase("all") || gVar.f16608k.equalsIgnoreCase("icmp")) && (strAddToTaskMap2 = NetDetectInner.addToTaskMap(new q(str, jSONObject, gVar))) != null)) {
                NetDetectInner.startMtr(strAddToTaskMap2, str, 1, j10, str2, gVar.f6330b, gVar.f16605h, gVar.f16606i, gVar.f6332d, gVar.f6333e, 0);
            }
            String str4 = gVar.f16608k;
            if (str4 != null) {
                if ((str4.equalsIgnoreCase("all") || gVar.f16608k.equalsIgnoreCase("udp")) && (strAddToTaskMap = NetDetectInner.addToTaskMap(new q(str, jSONObject, gVar))) != null) {
                    NetDetectInner.startMtr(strAddToTaskMap, str, 17, j10, str2, gVar.f6330b, gVar.f16605h, gVar.f16606i, gVar.f6332d, gVar.f6333e, 0);
                    fh.b.c(NetDetectInner.TAG, "start mtr " + gVar.f6330b + ", maxTimes: " + gVar.f6332d + " by" + str2 + " with netId: " + j10);
                }
            }
        }

        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void b(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, v6.c cVar, n nVar) {
        }
    }

    public static class e implements p {
        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void a(String str, String str2, long j10, JSONObject jSONObject, Object obj, n nVar) {
            v6.h hVar = (v6.h) obj;
            if (w6.c.c(str) || w6.c.c(str2) || w6.c.c(hVar.f6330b)) {
                NetDetectInner.directCallback(hVar, -90004, "param null, internal error");
                return;
            }
            String strAddToTaskMap = NetDetectInner.addToTaskMap(new q(str, jSONObject, hVar));
            if (strAddToTaskMap != null) {
                NetDetectInner.startPing(strAddToTaskMap, str, j10, str2, hVar.f6330b, hVar.f16609h, hVar.f6332d, hVar.f6333e, 0, 0);
                fh.b.c(NetDetectInner.TAG, "start ping " + hVar.f6330b + ", times: " + hVar.f6332d + ", interval: 0 by " + str2 + " with netId: " + j10);
            }
        }

        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void b(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, v6.c cVar, n nVar) {
        }
    }

    public static class f implements p {
        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void a(String str, String str2, long j10, JSONObject jSONObject, Object obj, n nVar) {
            v6.j jVar = (v6.j) obj;
            String strAddToTaskMap = NetDetectInner.addToTaskMap(new q(str, jSONObject, jVar));
            if (strAddToTaskMap != null) {
                NetDetectInner.startTcpPing(strAddToTaskMap, str, j10, str2, jVar.f6330b, jVar.f16610h, jVar.f6332d, jVar.f6333e, 0, 0);
                fh.b.c(NetDetectInner.TAG, "start tcpping " + jVar.f6330b + ":" + jVar.f16610h + ", maxtimes: " + jVar.f6332d + ", interval: 0 by " + str2 + " with netId: " + j10);
            }
        }

        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void b(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, v6.c cVar, n nVar) {
        }
    }

    public static class k implements p {
        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void a(String str, String str2, long j10, JSONObject jSONObject, Object obj, n nVar) {
            int i10;
            int i11;
            v6.o oVar = (v6.o) obj;
            if (oVar.f16650j == "quic") {
                i10 = 1;
                i11 = 1;
            } else {
                i10 = 0;
                i11 = 0;
            }
            String strAddToTaskMap = NetDetectInner.addToTaskMap(new q(str, jSONObject, oVar));
            if (strAddToTaskMap != null) {
                NetDetectInner.startUdpDetect(strAddToTaskMap, str, j10, str2, oVar.f6330b, oVar.f16648h, oVar.f16649i, oVar.f6332d, oVar.f6333e, 0, 0, i10, i11);
                fh.b.c(NetDetectInner.TAG, "start udp detect " + oVar.f6330b + ":" + oVar.f16648h + ", maxTimes: " + oVar.f6332d + ", interval: 0 by " + str2 + " with netId: " + j10);
            }
        }

        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void b(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, v6.c cVar, n nVar) {
        }
    }

    public static class l implements p {
        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void a(String str, String str2, long j10, JSONObject jSONObject, Object obj, n nVar) {
            String string;
            v6.b bVar = (v6.b) obj;
            String strAddToTaskMap = NetDetectInner.addToTaskMap(new q(str, jSONObject, bVar));
            if (strAddToTaskMap != null) {
                bVar.getClass();
                try {
                    string = jSONObject.getString("dns");
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    string = null;
                }
                String str3 = string;
                if (w6.c.c(str3) || w6.c.c(bVar.f6330b)) {
                    NetDetectInner.directCallback(bVar, -90003, "param domain or nameServer null");
                    return;
                }
                if (w6.c.c(bVar.f16585h)) {
                    bVar.f16585h = "A";
                }
                if (w6.c.c(strAddToTaskMap) || w6.c.c(str) || w6.c.c(str2)) {
                    NetDetectInner.directCallback(bVar, -90004, "param null, internal error");
                    return;
                }
                NetDetectInner.startDns(strAddToTaskMap, str, j10, str2, bVar.f6330b, str3, bVar.f16585h, bVar.f6333e);
                StringBuilder sb2 = new StringBuilder("start dns ");
                com.lazada.msg.ui.component.translationpanel.i.b(sb2, bVar.f6330b, ", server: ", str3, ", type: ");
                com.lazada.msg.ui.component.translationpanel.i.b(sb2, bVar.f16585h, " by ", str2, " with netId: ");
                sb2.append(j10);
                fh.b.c(NetDetectInner.TAG, sb2.toString());
            }
        }

        @Override // com.aidc.netdetect.NetDetectInner.p
        public final void b(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, v6.c cVar, n nVar) {
        }
    }
}
