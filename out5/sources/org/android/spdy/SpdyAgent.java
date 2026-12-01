package org.android.spdy;

import android.content.Context;
import android.net.Network;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import anet.channel.status.NetworkStatusHelper;
import com.facebook.m;
import com.google.android.gms.internal.auth.t3;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SpdyAgent {

    @Deprecated
    public static final int ACCS_ONLINE_SERVER = 1;

    @Deprecated
    public static final int ACCS_TEST_SERVER = 0;
    private static final String CACHE_TIME_SPLIT = "@@@";
    private static final int JNI_ERR = -1;
    private static final int JNI_OK = 0;
    private static final int KB32 = 32768;
    private static final int KB8 = 8192;
    private static final int MAX_LONG_SESSION_COUNT = 150;
    private static final int MB5 = 5242880;
    private static final String TAG = "tnetsdk.SpdyAgent";
    private static Context context = null;
    private static final ConcurrentHashMap<String, Integer> domainHashMap;
    public static volatile boolean enableDebug = false;
    public static volatile boolean enableTimeGaurd = false;
    private static volatile SpdyAgent gSingleInstance = null;
    private static volatile long initStartTime = 0;
    private static volatile boolean loadTnetSoSucc = false;
    private static int mSessionUniqueIndex;
    private static final Map<String, byte[]> mStorageMap;
    private static final QuicCacher quicSecureSpCache;
    private static final Lock r;
    private static final ReentrantReadWriteLock rwLock;
    private static volatile long sinceInitStartLast;
    private static final Lock w;
    static volatile int wifiConsecutiveFailCount;
    private static final QuicCacher xqcCache;
    private volatile AccsSSLCallback accsSSLCallback;
    private long agentNativePtr;
    private final AtomicBoolean isAgentClosed = new AtomicBoolean();
    private final AtomicBoolean isAgentInit;
    private String proxyPassword;
    private String proxyUsername;
    private final HashMap<String, SpdySession> sessionMgr;
    private final LinkedList<SpdySession> sessionQueue;
    private static final Object loadSolock = new Object();
    private static final Object ssLCallbackLock = new Object();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            iz1.d.f(SpdyAgent.context);
            iz1.c.d(SpdyAgent.context);
            NetWorkStatusUtil.c(SpdyAgent.context);
            iz1.a.a(SpdyAgent.context);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SpdyAgent.this.InitializeSecurityStuff();
            spduLog.Tloge(SpdyAgent.TAG, "[tnetInit]", " Async task cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), "spTime", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SpdyAgent.this.InitializeSecurityStuff();
            spduLog.Tloge(SpdyAgent.TAG, "[tnetInit]", "quic root ca init cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;

        public c(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String string;
            if (iz1.e.P) {
                SpdyAgent.quicSecureSpCache.store(this.a, this.b);
                return;
            }
            String strValueOf = String.valueOf(System.currentTimeMillis());
            if (1 != this.c) {
                StringBuilder sbB = v.b(strValueOf, SpdyAgent.CACHE_TIME_SPLIT);
                sbB.append(this.b);
                string = sbB.toString();
            } else {
                string = this.b;
            }
            SpdyAgent.xqcCache.store(this.a, string);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SpdyAgent.xqcCache.remove(this.a);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SpdyAgent.mStorageMap.remove(this.a);
            if (iz1.e.P) {
                SpdyAgent.quicSecureSpCache.remove(this.a);
            } else {
                SpdyAgent.xqcCache.remove(this.a);
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        public f(int i, String str, String str2, String str3) {
            this.a = i;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            spduLog.logAdapter(this.a, this.b, this.c, this.d, new Object[0]);
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        rwLock = reentrantReadWriteLock;
        r = reentrantReadWriteLock.readLock();
        w = reentrantReadWriteLock.writeLock();
        domainHashMap = new ConcurrentHashMap<>();
        mSessionUniqueIndex = 0;
        xqcCache = new SecurityGuardCacherImp();
        quicSecureSpCache = new jz1.a();
        mStorageMap = new ConcurrentHashMap();
        initStartTime = 0L;
        sinceInitStartLast = 0L;
        enableDebug = false;
        enableTimeGaurd = false;
    }

    private SpdyAgent(Context context2, AccsSSLCallback accsSSLCallback) throws UnsatisfiedLinkError {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.isAgentInit = atomicBoolean;
        this.proxyUsername = null;
        this.proxyPassword = null;
        this.sessionMgr = new HashMap<>(5);
        this.sessionQueue = new LinkedList<>();
        try {
            initStartTime = System.currentTimeMillis();
            setContext(context2);
            if (atomicBoolean.compareAndSet(false, true)) {
                Boolean boolD = t3.d(getContext(), "Home_Page_SecondRefreshOpt");
                if (boolD != null) {
                    iz1.e.X = boolD.booleanValue();
                }
                iz1.d.e(context2);
                loadTnetSoSucc = SoInstallMgrSdk.loadTnetSo();
                SoInstallMgrSdk.loadQuicSo();
                if (iz1.e.a()) {
                    this.agentNativePtr = initAgent(0, iz1.e.F ? 2 : 1, "com.taobao.taobao:channel".equals(t3.c()) ? 1 : 0);
                    setAccsSslCallback(accsSSLCallback);
                    iz1.f.a(new a());
                } else {
                    iz1.d.f(context);
                    iz1.c.d(context);
                    this.agentNativePtr = initAgent(0, iz1.e.F ? 2 : 1, "com.taobao.taobao:channel".equals(t3.c()) ? 1 : 0);
                    this.accsSSLCallback = accsSSLCallback;
                    NetWorkStatusUtil.c(context);
                    iz1.a.a(context);
                    iz1.f.a(new b());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.isAgentClosed.set(false);
        org.android.spdy.a.h.a();
        spduLog.Tloge(TAG, "[tnetInit]", m.a(System.currentTimeMillis(), initStartTime, new StringBuilder(" core cost:")), "thread", Integer.valueOf(iz1.e.F ? 2 : 1));
    }

    private int AndroidVerifyProof(String[] strArr) {
        return QuicProofVerifier.VerifyProof(null, strArr);
    }

    public static void InvlidCharJudge(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            if ((b2 & 255) < 32 || (b2 & 255) > 126) {
                bArr[i] = 63;
            }
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            byte b3 = bArr2[i2];
            if ((b3 & 255) < 32 || (b3 & 255) > 126) {
                bArr2[i2] = 63;
            }
        }
    }

    private void agentIsOpen() {
        if (this.isAgentClosed.get()) {
            throw new SpdyErrorException("SPDY_JNI_ERR_ASYNC_CLOSE", TnetStatusCode.TNET_JNI_ERR_ASYNC_CLOSE);
        }
        checkLoadSo();
    }

    private int bindSocketFd2NetworkInterfaceN(int i, int i2) {
        if (i2 == NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_WIFI.getInterfaceStatus()) {
            if (NetWorkStatusUtil.b == null || Build.VERSION.SDK_INT < 23 || i <= 0) {
                spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind Wifi Fail", "wifi", NetWorkStatusUtil.b, "fd", Integer.valueOf(i));
            } else {
                try {
                    NetWorkStatusUtil.b.bindSocket(ParcelFileDescriptor.fromFd(i).getFileDescriptor());
                    spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind Wifi succ", "fd", Integer.valueOf(i), "wifiNetwork", NetWorkStatusUtil.b);
                    return 0;
                } catch (Throwable th) {
                    spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind Wifi fail", "e", th);
                }
            }
        } else {
            if (i2 != NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_CELLULAR.getInterfaceStatus()) {
                return -1;
            }
            Network network = NetWorkStatusUtil.a;
            try {
                if (NetWorkStatusUtil.a != null && Build.VERSION.SDK_INT >= 23 && (!iz1.a.c() || !iz1.e.b())) {
                    NetWorkStatusUtil.a.bindSocket(ParcelFileDescriptor.fromFd(i).getFileDescriptor());
                    spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind cellular succ", "fd", Integer.valueOf(i), "cellularNetwork", NetWorkStatusUtil.a);
                    return 0;
                }
                spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind Cellular Fail", "cellular", NetWorkStatusUtil.a, "isEnterBgLong", Boolean.valueOf(iz1.a.c()), "isBrandBlock", Boolean.valueOf(iz1.e.b()));
            } catch (Throwable th2) {
                spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind cellular fail", "e", th2);
            }
        }
        return -1;
    }

    private void bioPingRecvCallback(SpdySession spdySession, int i) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[bioPingRecvCallback] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[bioPingRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.bioPingRecvCallback(spdySession, i);
        }
    }

    private void checkLoadSo() throws SpdyErrorException {
        if (loadTnetSoSucc) {
            return;
        }
        try {
            synchronized (loadSolock) {
                try {
                    if (loadTnetSoSucc) {
                        return;
                    }
                    loadTnetSoSucc = SoInstallMgrSdk.loadTnetSo();
                    this.agentNativePtr = initAgent(0, iz1.e.F ? 2 : 1, "com.taobao.taobao:channel".equals(t3.c()) ? 1 : 0);
                    if (!loadTnetSoSucc) {
                        throw new SpdyErrorException("So load fail", TnetStatusCode.TNET_JNI_ERR_LOAD_SO_FAIL);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static boolean checkLoadSucc() {
        return loadTnetSoSucc;
    }

    private native int closeSessionN(long j);

    private byte[] commonCacheLoad(String str, int i) {
        try {
            Map<String, byte[]> map = mStorageMap;
            byte[] bArr = map.get(str);
            if (bArr != null) {
                return bArr;
            }
            if (iz1.e.P) {
                byte[] bArrLoad = quicSecureSpCache.load(str);
                if (bArrLoad == null) {
                    return bArrLoad;
                }
                map.put(str, bArrLoad);
                return bArrLoad;
            }
            byte[] bArrLoad2 = xqcCache.load(str);
            if (bArrLoad2 != null) {
                if (i == 1) {
                    return bArrLoad2;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str2 = new String(bArrLoad2, 0, bArrLoad2.length);
                int iIndexOf = str2.indexOf(CACHE_TIME_SPLIT);
                if (-1 != iIndexOf) {
                    if (iz1.e.u + Long.parseLong(str2.substring(0, iIndexOf)) < jCurrentTimeMillis) {
                        spduLog.Logd("tnet-jni", "xquic cache is expired");
                        iz1.f.a(new d(str));
                    }
                    return str2.substring(iIndexOf + 3).getBytes();
                }
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private void commonCacheRemove(String str, int i) {
        try {
            iz1.f.a(new e(str));
        } catch (Throwable unused) {
        }
    }

    private boolean commonCacheStore(String str, String str2, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            mStorageMap.put(str, str2.getBytes());
            iz1.f.a(new c(str, str2, i));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int configIpStackMode(int i) {
        if (loadTnetSoSucc) {
            return configIpStackModeN(i);
        }
        return -1;
    }

    private static native int configIpStackModeN(int i);

    private native int configLogFileN(String str, int i, int i2);

    private native int configLogFileN(String str, int i, int i2, int i3);

    public static void configSwitchValueByKey(long j, int i, double d2, String str) {
        if (loadTnetSoSucc) {
            configSwitchValueByKeyN(j, i, d2, str);
        }
    }

    private static native int configSwitchValueByKeyN(long j, int i, double d2, String str);

    private native long createSessionN(long j, SpdySession spdySession, int i, byte[] bArr, char c2, byte[] bArr2, char c3, byte[] bArr3, byte[] bArr4, Object obj, int i2, int i3, int i4, byte[] bArr5, int i5, int i6, int i7, int i8, int i9, byte[] bArr6, byte[] bArr7, byte[] bArr8);

    public static byte[] dataproviderToByteArray(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider) {
        headJudge(spdyRequest.getHeaders());
        if (spdyDataProvider == null) {
            return null;
        }
        String strMapBodyToString = mapBodyToString(spdyDataProvider.postBody);
        byte[] bytes = strMapBodyToString != null ? strMapBodyToString.getBytes() : spdyDataProvider.data;
        if (bytes == null || bytes.length < MB5) {
            return bytes;
        }
        throw new SpdyErrorException("INVALID_PARAM:total=" + bytes.length, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    private native int freeAgent(long j);

    private int getActiveInterfaceType() {
        return NetWorkStatusUtil.h.getInterfaceStatus();
    }

    public static Context getContext() {
        if (context == null) {
            context = t3.a();
        }
        return context;
    }

    private int getDomainHashIndex(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap = domainHashMap;
        Integer numValueOf = concurrentHashMap.get(str);
        if (numValueOf == null) {
            int i = mSessionUniqueIndex + 1;
            mSessionUniqueIndex = i;
            concurrentHashMap.put(str, Integer.valueOf(i));
            numValueOf = Integer.valueOf(mSessionUniqueIndex);
        }
        return numValueOf.intValue();
    }

    public static SpdyAgent getInstance(Context context2, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind) throws SpdyErrorException, UnsatisfiedLinkError {
        if (context2 != null && context == null) {
            context = context2;
        }
        return getInstance(context2, spdyVersion, spdySessionKind, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    private int getNetWorkStatus() {
        ?? IsWifi;
        Network network = NetWorkStatusUtil.a;
        boolean zIsMobile = false;
        try {
            boolean z = NetworkStatusHelper.a;
            IsWifi = anet.channel.status.b.c.isWifi();
        } catch (Throwable unused) {
            IsWifi = 0;
        }
        try {
            boolean z2 = NetworkStatusHelper.a;
            zIsMobile = anet.channel.status.b.c.isMobile();
        } catch (Throwable unused2) {
        }
        return zIsMobile ? IsWifi | 2 : IsWifi;
    }

    private byte[] getSSLMeta(SpdySession spdySession) {
        Intenalcb intenalcb;
        if (spdySession != null && (intenalcb = spdySession.intenalcb) != null) {
            return intenalcb.getSSLMeta(spdySession);
        }
        spduLog.Logi(TAG, "[getSSLMeta] - session|session.intenalcb is null");
        return null;
    }

    private byte[] getSSLPublicKey(int i, byte[] bArr) {
        byte[] sSLPublicKey;
        if (iz1.e.a() && isInAllowLaunchTimePass(iz1.e.L) && iz1.e.N && i == 1) {
            spduLog.Tloge(TAG, null, "[getSSLPublicKey] second refresh cdn pubkey to plain", "num", Integer.valueOf(i));
            return null;
        }
        synchronized (ssLCallbackLock) {
            try {
                if (this.accsSSLCallback != null) {
                    sSLPublicKey = this.accsSSLCallback.getSSLPublicKey(i, bArr);
                } else {
                    spduLog.Tloge(TAG, null, "getSSLPublicKey fail, cb is null", new Object[0]);
                    sSLPublicKey = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sSLPublicKey == null) {
            spduLog.Tloge(TAG, null, "getSSLPublicKey fail", Constant.Monitor.C_CONSUME_NOBIZ, this.accsSSLCallback, "num", Integer.valueOf(i), "cipher", bArr);
        }
        return sSLPublicKey;
    }

    private SpdySession getSpdySession(String str) {
        SpdySession spdySession;
        agentIsOpen();
        Lock lock = r;
        lock.lock();
        try {
            SpdySession spdySession2 = this.sessionMgr.get(str);
            boolean z = this.sessionMgr.size() >= MAX_LONG_SESSION_COUNT;
            lock.unlock();
            if (z) {
                throw new SpdyErrorException("SPDY_SESSION_EXCEED_MAXED", TnetStatusCode.TNET_SESSION_EXCEED_MAXED);
            }
            if (spdySession2 != null) {
                spdySession2.increRefCount();
                return spdySession2;
            }
            Lock lock2 = w;
            lock2.lock();
            try {
                spdySession = this.sessionMgr.get(str);
                lock2.unlock();
            } catch (Throwable unused) {
                w.unlock();
                spdySession = null;
            }
            if (spdySession == null) {
                return null;
            }
            spdySession.increRefCount();
            return spdySession;
        } catch (Throwable th) {
            r.unlock();
            throw th;
        }
    }

    public static void headJudge(Map<String, String> map) {
        if (map != null) {
            int length = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                InvlidCharJudge(key.getBytes(), value.getBytes());
                length += value.length() + key.length() + 1;
                securityCheck(length, value.length());
            }
        }
    }

    private native long initAgent(int i, int i2, int i3);

    public static boolean isInAllowLaunchTimePass(long j) {
        if (sinceInitStartLast > j) {
            return false;
        }
        if (initStartTime == 0) {
            initStartTime = System.currentTimeMillis();
        }
        sinceInitStartLast = System.currentTimeMillis() - initStartTime;
        return sinceInitStartLast < j;
    }

    public static boolean isQuicReady() {
        return SoInstallMgrSdk.loadQuicSucc;
    }

    private native void logFileCloseN();

    private native void logFileFlushN();

    private int logOutput(int i, String str, String str2, String str3) {
        if (!iz1.e.c) {
            return -1;
        }
        try {
            iz1.f.c.submit(new f(i, str, str2, str3));
            return 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String mapBodyToString(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map == null) {
            return null;
        }
        int length = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append(key);
            sb.append('=');
            sb.append(value);
            sb.append('&');
            length += value.length() + key.length() + 1;
            tableListJudge(length);
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public static String[] mapToByteArray(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        String[] strArr = new String[map.size() * 2];
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strArr[i] = entry.getKey();
            strArr[i + 1] = entry.getValue();
            i += 2;
        }
        return strArr;
    }

    public static boolean pluginLoadQuicSo(String str) {
        return loadTnetSoSucc && pluginLoadQuicSoN(str) == 0;
    }

    private static native int pluginLoadQuicSoN(String str);

    public static boolean pluginLoadZstdSo(String str) {
        return loadTnetSoSucc && pluginLoadZstdSoN(str) == 0;
    }

    private static native int pluginLoadZstdSoN(String str);

    private int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        Intenalcb intenalcb;
        if (spdySession != null && (intenalcb = spdySession.intenalcb) != null) {
            return intenalcb.putSSLMeta(spdySession, bArr);
        }
        spduLog.Logi(TAG, "[putSSLMeta] - session|session.intenalcb is null");
        return -1;
    }

    public static void registerQuicListener(IPluginFetchCallback iPluginFetchCallback) {
        SoInstallMgrSdk.registerQuicListener(iPluginFetchCallback);
    }

    public static void securityCheck(int i, int i2) {
        if (i >= 32768) {
            throw new SpdyErrorException(androidx.appcompat.view.menu.c.a(i, "INVALID_PARAM:total1="), TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        if (i2 >= 8192) {
            throw new SpdyErrorException(androidx.appcompat.view.menu.c.a(i2, "INVALID_PARAM:value="), TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
    }

    public static void setContext(Context context2) {
        if (context2 == null) {
            context2 = t3.a();
        }
        context = context2;
    }

    private void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyCustomControlFrameFailCallback] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyCustomControlFrameFailCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyCustomControlFrameFailCallback(spdySession, obj, i, i2);
        }
    }

    private void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr, SuperviseData superviseData) {
        SuperviseData superviseData2;
        int i5;
        spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - ");
        if (spdySession == null || (spdySession.intenalcb == null && spdySession.customExtraCb == null)) {
            spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular()) {
            wifiConsecutiveFailCount = 0;
        }
        System.currentTimeMillis();
        SessionCustomExtraCb sessionCustomExtraCb = spdySession.customExtraCb;
        if (sessionCustomExtraCb != null) {
            sessionCustomExtraCb.onCustomFrameRecvCallback(spdySession, obj, i, i2, i3, i4, bArr, superviseData, null);
            superviseData2 = superviseData;
        } else {
            superviseData2 = superviseData;
            spdySession.intenalcb.spdyCustomControlFrameRecvCallback(spdySession, obj, i, i2, i3, i4, bArr);
        }
        if ((spdySession.getMode() & 256) == 0 || (spdySession.getMode() & 16) == 0 || superviseData2 == null || (i5 = superviseData2.unreliableChannelMss) <= spdySession.unreliableChannelMss) {
            return;
        }
        spdySession.unreliableChannelMss = i5;
    }

    private void spdyDataChunkRecvCB(SpdySession spdySession, boolean z, int i, SpdyByteArray spdyByteArray, ByteBuffer byteBuffer, int i2, int i3) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyDataChunkRecvCB] - ");
        if (i2 == 1) {
            spdyByteArray.setDirectBufferMode(true);
            spdyByteArray.setDirectByteBuffer(byteBuffer);
        }
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataChunkRecvCB] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataChunkRecvCB(spdySession, z, j, spdyByteArray, i3);
        }
    }

    private void spdyDataRecvCallback(SpdySession spdySession, boolean z, int i, int i2, int i3) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyDataRecvCallback] - ");
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataRecvCallback(spdySession, z, j, i2, i3);
        }
    }

    private void spdyDataSendCallback(SpdySession spdySession, boolean z, int i, int i2, int i3) {
        Intenalcb intenalcb;
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataSendCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataSendCallback(spdySession, z, j, i2, i3);
        }
    }

    private void spdyPingRecvCallback(SpdySession spdySession, int i, Object obj) {
        spduLog.Logi(TAG, "[spdyPingRecvCallback] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyPingRecvCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular() && i > 0) {
            wifiConsecutiveFailCount = 0;
        }
        spdySession.intenalcb.spdyPingRecvCallback(spdySession, i, obj);
    }

    private void spdyRequestRecvCallback(SpdySession spdySession, int i, int i2) {
        Intenalcb intenalcb;
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyRequestRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyRequestRecvCallback(spdySession, j, i2);
        }
    }

    private void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
        spduLog.Logi(TAG, "[spdySessionCloseCallback] - errorCode = ", i);
        if (spdySession == null) {
            spduLog.Logi(TAG, "[spdySessionCloseCallback] - session|session.intenalcb is null");
            return;
        }
        try {
            if (!spdySession.isBg && iz1.a.b() && i == -2301) {
                superviseConnectInfo.bgForbiddenTime = System.currentTimeMillis() - iz1.a.d;
            }
            spdySession.setSuperviseConnectInfoOnDisconnectedCB(superviseConnectInfo);
            spdySession.checkWifiConsecutiveFailStatus(i);
            spduLog.Tloge(TAG, spdySession.getSessionSeq(), "[SessionCloseCallback]", "errcode", Integer.valueOf(i));
            Intenalcb intenalcb = spdySession.intenalcb;
            if (intenalcb != null) {
                intenalcb.spdySessionCloseCallback(spdySession, obj, superviseConnectInfo, i);
            }
            spdySession.cleanUp();
            spdySession.releasePptr();
        } catch (Throwable th) {
            spdySession.cleanUp();
            throw th;
        }
    }

    private void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        spduLog.Logi(TAG, "[spdySessionConnectCB] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdySessionConnectCB] - session|session.intenalcb is null");
            return;
        }
        spdySession.setSuperviseConnectInfoOnConnectedCB(superviseConnectInfo);
        spduLog.Tloge(TAG, spdySession.getSessionSeq(), "[SessionConnectCB]", "stat", spdySession.getConnectInfoOnConnected());
        spdySession.intenalcb.spdySessionConnectCB(spdySession, superviseConnectInfo);
    }

    private void spdySessionFailedError(SpdySession spdySession, int i, Object obj, SuperviseConnectInfo superviseConnectInfo) {
        spduLog.Logi(TAG, "[spdySessionFailedError] - ");
        if (spdySession == null) {
            spduLog.Logi(TAG, "[spdySessionFailedError] - session|session.intenalcb is null");
            return;
        }
        try {
            spdySession.setSuperviseConnectInfoOnConnectedCB(superviseConnectInfo);
            spdySession.setSuperviseConnectInfoOnDisconnectedCB(superviseConnectInfo);
            spduLog.Tloge(TAG, spdySession.getSessionSeq(), "spdySessionFailedError", "errcode", Integer.valueOf(i), "stat", spdySession.getConnectInfoOnDisConnected());
            spdySession.checkWifiConsecutiveFailStatus(i);
            Intenalcb intenalcb = spdySession.intenalcb;
            if (intenalcb != null) {
                intenalcb.spdySessionFailedError(spdySession, i, obj);
            }
            spdySession.cleanUp();
            spdySession.releasePptr();
        } catch (Throwable th) {
            spdySession.cleanUp();
            throw th;
        }
    }

    private void spdySessionOnWritable(SpdySession spdySession, Object obj, int i) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdySessionOnWritable] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdySessionOnWritable] - session|session.intenalcb is null");
            return;
        }
        try {
            intenalcb.spdySessionOnWritable(spdySession, obj, i);
        } catch (Throwable th) {
            spduLog.Loge(TAG, "[spdySessionOnWritable] - exception:", th);
        }
    }

    private void spdyStreamCloseCallback(SpdySession spdySession, int i, int i2, int i3, SuperviseData superviseData) {
        int i4;
        spduLog.Logi(TAG, "[spdyStreamCloseCallback] - ");
        long j = ((long) i) & 4294967295L;
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyStreamCloseCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular() && i2 == 0) {
            wifiConsecutiveFailCount = 0;
        }
        if (superviseData != null) {
            try {
                superviseData.spdySession = spdySession;
                if (spdySession.isQUIC() && (i4 = superviseData.unreliableChannelMss) != spdySession.unreliableChannelMss) {
                    spdySession.unreliableChannelMss = i4;
                }
                if (spdySession.isTunnel()) {
                    superviseData.tunnelType = spdySession.mSuperviseConnectInfo.tunnelType;
                    if (spdySession.isTunnelProxyClose()) {
                        superviseData.tunnelDegraded = 1;
                        superviseData.tunnelErrorCode = spdySession.mSuperviseConnectInfo.tunnelErrorCode;
                    }
                }
            } catch (Exception unused) {
            }
        }
        spdySession.intenalcb.spdyStreamCloseCallback(spdySession, j, i2, i3, superviseData);
    }

    private void spdyStreamResponseRecv(SpdySession spdySession, int i, byte[] bArr, int[] iArr, int i2) {
        spduLog.Logi(TAG, "[spdyStreamResponseRecv] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyStreamResponseRecv] - session|session.intenalcb is null");
            return;
        }
        String[] strArr = new String[iArr.length];
        org.android.spdy.b bVar = org.android.spdy.b.b;
        int i3 = 0;
        for (int i4 = 0; i4 < iArr.length; i4 += 2) {
            strArr[i4] = bVar.a(ByteBuffer.wrap(bArr, i3, iArr[i4]));
            int i5 = i3 + iArr[i4];
            int i6 = i4 + 1;
            int i7 = iArr[i6];
            if (i7 > 32) {
                strArr[i6] = new String(bArr, i5, i7);
            } else {
                strArr[i6] = bVar.a(ByteBuffer.wrap(bArr, i5, i7));
            }
            i3 = i5 + iArr[i6];
        }
        Map<String, List<String>> mapStringArrayToMap = stringArrayToMap(strArr);
        spdySession.intenalcb.spdyOnStreamResponse(spdySession, ((long) i) & 4294967295L, mapStringArrayToMap, i2);
    }

    public static Map<String, List<String>> stringArrayToMap(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        HashMap map = new HashMap(5);
        int i = 0;
        while (true) {
            int i2 = i + 2;
            if (i2 > strArr.length) {
                return map;
            }
            String str = strArr[i];
            if (str != null) {
                int i3 = i + 1;
                if (strArr[i3] != null) {
                    List arrayList = (List) map.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        map.put(strArr[i], arrayList);
                    }
                    arrayList.add(strArr[i3]);
                    i = i2;
                }
            }
            return null;
        }
    }

    public static void tableListJudge(int i) {
        if (i >= MB5) {
            throw new SpdyErrorException(androidx.appcompat.view.menu.c.a(i, "INVALID_PARAM:total2="), TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
    }

    public static void unregisterQuicListener(IPluginFetchCallback iPluginFetchCallback) {
        SoInstallMgrSdk.unregisterQuicListener(iPluginFetchCallback);
    }

    public void InitializeSecurityStuff() {
        xqcCache.init(context);
        quicSecureSpCache.init(context);
        org.android.spdy.a.h.a();
    }

    @Deprecated
    public native String ResolveHost(String str, String str2, int i);

    public void clearSpdySession(String str) {
        if (str == null) {
            return;
        }
        Lock lock = w;
        lock.lock();
        try {
            this.sessionMgr.remove(str);
            lock.unlock();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                w.unlock();
            }
        }
    }

    public void close() {
        if (iz1.e.v && !this.isAgentClosed.getAndSet(true)) {
            w.lock();
            try {
                SpdySession spdySessionPoll = this.sessionQueue.poll();
                while (true) {
                    SpdySession spdySession = spdySessionPoll;
                    if (spdySession == null) {
                        break;
                    }
                    spdySession.closeInternal();
                    spdySessionPoll = this.sessionQueue.poll();
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } catch (Throwable th2) {
                    w.unlock();
                    throw th2;
                }
            }
            w.unlock();
            long j = this.agentNativePtr;
            if (j != 0) {
                try {
                    freeAgent(j);
                } catch (UnsatisfiedLinkError e2) {
                    e2.printStackTrace();
                }
                this.agentNativePtr = 0L;
            }
            Lock lock = w;
            lock.lock();
            try {
                this.sessionMgr.clear();
            } catch (Throwable th3) {
                try {
                    th3.printStackTrace();
                    lock = w;
                } catch (Throwable th4) {
                    w.unlock();
                    throw th4;
                }
            }
            lock.unlock();
        }
    }

    public int closeSession(long j) {
        return closeSessionN(j);
    }

    public int configLogFile(String str, int i, int i2) {
        if (loadTnetSoSucc) {
            return configLogFileN(str, i, i2);
        }
        return -1;
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i, int i2) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, null, i, i2, -1);
    }

    @Deprecated
    public void disableHeaderCache() {
    }

    public HashMap<String, SpdySession> getAllSession() {
        return this.sessionMgr;
    }

    public void logFileClose() {
        if (loadTnetSoSucc) {
            logFileFlushN();
            logFileCloseN();
        }
    }

    public void logFileFlush() {
        if (loadTnetSoSucc) {
            logFileFlushN();
        }
    }

    public void removeSession(SpdySession spdySession) {
        w.lock();
        try {
            this.sessionQueue.remove(spdySession);
        } finally {
            w.unlock();
        }
    }

    public void setAccsSslCallback(AccsSSLCallback accsSSLCallback) {
        if (accsSSLCallback == null) {
            spduLog.Tloge(TAG, null, "[setAccsSslCallback] cb null", new Object[0]);
            return;
        }
        synchronized (ssLCallbackLock) {
            this.accsSSLCallback = accsSSLCallback;
            spduLog.Tloge(TAG, null, "[setAccsSslCallback]", accsSSLCallback.getClass(), Constant.Monitor.C_CONSUME_NOBIZ, this.accsSSLCallback);
        }
    }

    public void setProxyUsernamePassword(String str, String str2) {
        this.proxyUsername = str;
        this.proxyPassword = str2;
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, SslCertcb sslCertcb, int i) throws SpdyErrorException {
        SpdySession spdySessionCreateSession = createSession(spdyRequest.getAuthority(), spdyRequest.getDomain(), obj, sessionCb, sslCertcb, i, 0, spdyRequest.getConnectionTimeoutMs());
        spdySessionCreateSession.submitRequest(spdyRequest, spdyDataProvider, obj2, spdycb);
        return spdySessionCreateSession;
    }

    @Deprecated
    public void switchAccsServer(int i) {
    }

    public int configLogFile(String str, int i, int i2, int i3) {
        if (loadTnetSoSucc) {
            return configLogFileN(str, i, i2, i3);
        }
        return -1;
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i, int i2, int i3) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, null, i, i2, i3, null, 0, 0, -1, null, null, false, false, false, 0);
    }

    public SpdySession createSession(SessionInfo sessionInfo) throws SpdyErrorException {
        return createSession(sessionInfo.getAuthority(), sessionInfo.getDomain(), sessionInfo.getSessonUserData(), sessionInfo.getSessionCb(), sessionInfo.getSessionCustomExtraCb(), sessionInfo.getMode(), sessionInfo.getPubKeySeqNum(), sessionInfo.getConnectionTimeoutMs(), sessionInfo.getCertHost(), sessionInfo.getXquicCongControl(), sessionInfo.getRecvRateBps(), sessionInfo.getMss(), sessionInfo.getTunnelDomain(), sessionInfo.getTunnelStrategyList(), sessionInfo.getMultiPathCompensateEnable(), sessionInfo.getMultiPathParallelAddSpeedEnable(), sessionInfo.isTryForceCellular(), sessionInfo.getConnectIndex());
    }

    @Deprecated
    public static SpdyAgent getInstance(Context context2, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind, AccsSSLCallback accsSSLCallback) throws SpdyErrorException, UnsatisfiedLinkError {
        if (gSingleInstance == null) {
            synchronized (loadSolock) {
                try {
                    if (gSingleInstance == null) {
                        gSingleInstance = new SpdyAgent(context2, accsSSLCallback);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gSingleInstance;
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, SslCertcb sslCertcb, int i, int i2) throws SpdyErrorException {
        SpdySession spdySessionCreateSession = createSession(spdyRequest.getAuthority(), spdyRequest.getDomain(), obj, sessionCb, sslCertcb, i, i2, spdyRequest.getConnectionTimeoutMs());
        spdySessionCreateSession.submitRequest(spdyRequest, spdyDataProvider, obj2, spdycb);
        return spdySessionCreateSession;
    }

    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, int i, int i2) throws SpdyErrorException {
        return submitRequest(spdyRequest, spdyDataProvider, obj, obj2, spdycb, sessionCb, null, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0222  */
    /* JADX WARN: Code duplicated, block: B:104:0x0237 A[Catch: all -> 0x01cd, TryCatch #2 {all -> 0x01cd, blocks: (B:43:0x0104, B:47:0x0147, B:49:0x015e, B:72:0x0199, B:77:0x01ac, B:86:0x01c7, B:90:0x01e3, B:92:0x01e7, B:94:0x01eb, B:97:0x01fb, B:105:0x024e, B:109:0x026f, B:113:0x027e, B:117:0x0287, B:119:0x035e, B:123:0x0368, B:129:0x0381, B:130:0x0394, B:108:0x026a, B:104:0x0237, B:89:0x01d0, B:83:0x01bf, B:80:0x01b5, B:54:0x0166, B:56:0x016c, B:58:0x0174, B:61:0x0179, B:63:0x017d, B:65:0x0185, B:70:0x018c), top: B:143:0x0104, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0267  */
    /* JADX WARN: Code duplicated, block: B:108:0x026a A[Catch: all -> 0x01cd, TryCatch #2 {all -> 0x01cd, blocks: (B:43:0x0104, B:47:0x0147, B:49:0x015e, B:72:0x0199, B:77:0x01ac, B:86:0x01c7, B:90:0x01e3, B:92:0x01e7, B:94:0x01eb, B:97:0x01fb, B:105:0x024e, B:109:0x026f, B:113:0x027e, B:117:0x0287, B:119:0x035e, B:123:0x0368, B:129:0x0381, B:130:0x0394, B:108:0x026a, B:104:0x0237, B:89:0x01d0, B:83:0x01bf, B:80:0x01b5, B:54:0x0166, B:56:0x016c, B:58:0x0174, B:61:0x0179, B:63:0x017d, B:65:0x0185, B:70:0x018c), top: B:143:0x0104, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x027b  */
    /* JADX WARN: Code duplicated, block: B:112:0x027d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0284  */
    /* JADX WARN: Code duplicated, block: B:116:0x0286  */
    /* JADX WARN: Code duplicated, block: B:119:0x035e A[Catch: all -> 0x01cd, TryCatch #2 {all -> 0x01cd, blocks: (B:43:0x0104, B:47:0x0147, B:49:0x015e, B:72:0x0199, B:77:0x01ac, B:86:0x01c7, B:90:0x01e3, B:92:0x01e7, B:94:0x01eb, B:97:0x01fb, B:105:0x024e, B:109:0x026f, B:113:0x027e, B:117:0x0287, B:119:0x035e, B:123:0x0368, B:129:0x0381, B:130:0x0394, B:108:0x026a, B:104:0x0237, B:89:0x01d0, B:83:0x01bf, B:80:0x01b5, B:54:0x0166, B:56:0x016c, B:58:0x0174, B:61:0x0179, B:63:0x017d, B:65:0x0185, B:70:0x018c), top: B:143:0x0104, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0363  */
    /* JADX WARN: Code duplicated, block: B:123:0x0368 A[Catch: all -> 0x01cd, TRY_LEAVE, TryCatch #2 {all -> 0x01cd, blocks: (B:43:0x0104, B:47:0x0147, B:49:0x015e, B:72:0x0199, B:77:0x01ac, B:86:0x01c7, B:90:0x01e3, B:92:0x01e7, B:94:0x01eb, B:97:0x01fb, B:105:0x024e, B:109:0x026f, B:113:0x027e, B:117:0x0287, B:119:0x035e, B:123:0x0368, B:129:0x0381, B:130:0x0394, B:108:0x026a, B:104:0x0237, B:89:0x01d0, B:83:0x01bf, B:80:0x01b5, B:54:0x0166, B:56:0x016c, B:58:0x0174, B:61:0x0179, B:63:0x017d, B:65:0x0185, B:70:0x018c), top: B:143:0x0104, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0377 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0379  */
    /* JADX WARN: Code duplicated, block: B:129:0x0381 A[Catch: all -> 0x01cd, TRY_ENTER, TryCatch #2 {all -> 0x01cd, blocks: (B:43:0x0104, B:47:0x0147, B:49:0x015e, B:72:0x0199, B:77:0x01ac, B:86:0x01c7, B:90:0x01e3, B:92:0x01e7, B:94:0x01eb, B:97:0x01fb, B:105:0x024e, B:109:0x026f, B:113:0x027e, B:117:0x0287, B:119:0x035e, B:123:0x0368, B:129:0x0381, B:130:0x0394, B:108:0x026a, B:104:0x0237, B:89:0x01d0, B:83:0x01bf, B:80:0x01b5, B:54:0x0166, B:56:0x016c, B:58:0x0174, B:61:0x0179, B:63:0x017d, B:65:0x0185, B:70:0x018c), top: B:143:0x0104, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b5 A[Catch: all -> 0x01cd, TryCatch #2 {all -> 0x01cd, blocks: (B:43:0x0104, B:47:0x0147, B:49:0x015e, B:72:0x0199, B:77:0x01ac, B:86:0x01c7, B:90:0x01e3, B:92:0x01e7, B:94:0x01eb, B:97:0x01fb, B:105:0x024e, B:109:0x026f, B:113:0x027e, B:117:0x0287, B:119:0x035e, B:123:0x0368, B:129:0x0381, B:130:0x0394, B:108:0x026a, B:104:0x0237, B:89:0x01d0, B:83:0x01bf, B:80:0x01b5, B:54:0x0166, B:56:0x016c, B:58:0x0174, B:61:0x0179, B:63:0x017d, B:65:0x0185, B:70:0x018c), top: B:143:0x0104, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bf A[Catch: all -> 0x01cd, TryCatch #2 {all -> 0x01cd, blocks: (B:43:0x0104, B:47:0x0147, B:49:0x015e, B:72:0x0199, B:77:0x01ac, B:86:0x01c7, B:90:0x01e3, B:92:0x01e7, B:94:0x01eb, B:97:0x01fb, B:105:0x024e, B:109:0x026f, B:113:0x027e, B:117:0x0287, B:119:0x035e, B:123:0x0368, B:129:0x0381, B:130:0x0394, B:108:0x026a, B:104:0x0237, B:89:0x01d0, B:83:0x01bf, B:80:0x01b5, B:54:0x0166, B:56:0x016c, B:58:0x0174, B:61:0x0179, B:63:0x017d, B:65:0x0185, B:70:0x018c), top: B:143:0x0104, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d0 A[Catch: all -> 0x01cd, TryCatch #2 {all -> 0x01cd, blocks: (B:43:0x0104, B:47:0x0147, B:49:0x015e, B:72:0x0199, B:77:0x01ac, B:86:0x01c7, B:90:0x01e3, B:92:0x01e7, B:94:0x01eb, B:97:0x01fb, B:105:0x024e, B:109:0x026f, B:113:0x027e, B:117:0x0287, B:119:0x035e, B:123:0x0368, B:129:0x0381, B:130:0x0394, B:108:0x026a, B:104:0x0237, B:89:0x01d0, B:83:0x01bf, B:80:0x01b5, B:54:0x0166, B:56:0x016c, B:58:0x0174, B:61:0x0179, B:63:0x017d, B:65:0x0185, B:70:0x018c), top: B:143:0x0104, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:99:0x021b  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x0381, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x01d0, please report this as an issue */
    private SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SessionCustomExtraCb sessionCustomExtraCb, int i, int i2, int i3, String str3, int i4, int i5, int i6, String str4, ArrayList<StrategyInfo> arrayList, boolean z, boolean z2, boolean z3, int i7) throws Throwable {
        boolean zContains;
        char c2;
        String strConcat;
        byte[] bArr;
        int i8;
        String str5;
        byte[] bArr2;
        int connectTryForceCellular;
        byte[] bytes;
        byte[] bytes2;
        int domainHashIndex;
        String str6;
        byte[] bytes3;
        byte[] bytes4;
        int i9;
        byte[] bytes5;
        SpdySession spdySession;
        char c3;
        long jCreateSessionN;
        byte[] bArr3;
        Object str7;
        boolean z4;
        boolean z5;
        int i10;
        SpdySession spdySession2;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (str == null) {
            throw new SpdyErrorException("invalid param, authority null,", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        if ((i & 2) == 0) {
            int i11 = (iz1.e.O && (i2 == 3 || i2 == 6 || i2 == 8 || i2 == 10)) ? i2 + 1 : i2;
            String hostFromDomain = SpdySession.getHostFromDomain(str2);
            if (TextUtils.isEmpty(hostFromDomain) || (copyOnWriteArrayList = iz1.e.E) == null) {
                zContains = false;
            } else {
                zContains = copyOnWriteArrayList.contains("*") ? true : iz1.e.E.contains(hostFromDomain);
            }
            int i12 = !zContains ? 0 : i7;
            int i13 = (iz1.e.w && z3) ? 1 : 0;
            String[] strArrSplit = str.split("/");
            int iLastIndexOf = strArrSplit[0].lastIndexOf(58);
            String strSubstring = strArrSplit[0].substring(0, iLastIndexOf);
            String strSubstring2 = strArrSplit[0].substring(iLastIndexOf + 1);
            byte[] bytes6 = "0.0.0.0".getBytes();
            if (strArrSplit.length != 1 && (i & 260) == 0) {
                String[] strArrSplit2 = strArrSplit[1].split(":");
                byte[] bytes7 = strArrSplit2[0].getBytes();
                c2 = (char) Integer.parseInt(strArrSplit2[1]);
                bArr = bytes7;
                strConcat = str;
            } else {
                c2 = 0;
                strConcat = str.concat("/0.0.0.0:0");
                bArr = bytes6;
            }
            String str8 = strConcat + str2 + "_" + i + "_" + i13 + "_" + i12;
            SpdySession spdySession3 = getSpdySession(str8);
            if (spdySession3 != null) {
                spduLog.Tloge(TAG, spdySession3.getSessionSeq(), "old session", "ref", Integer.valueOf(spdySession3.getRefCount()), "uniqueKey", str8);
                return spdySession3;
            }
            w.lock();
            try {
                String str9 = strConcat;
                int i14 = i12;
                int i15 = i11;
                try {
                    SpdySession spdySession4 = new SpdySession(0L, this, str9, str2, hostFromDomain, str3, sessionCb, sessionCustomExtraCb, i, i15, obj, str4, arrayList, z, z2, i13);
                    spdySession4.setSessionPoolUniqueKey(str8);
                    int connectFastTimeout = spdySession4.getConnectFastTimeout(i3);
                    byte[] tunnelInfoBytes = spdySession4.getTunnelInfoBytes();
                    spdySession4.preProcessProtocol(tunnelInfoBytes, strSubstring);
                    if ((i & 256) != 0 || (i & 4) != 0) {
                        if (!TextUtils.isEmpty(str3) && (!TextUtils.isEmpty(iz1.e.C) || iz1.e.B != null)) {
                            try {
                                if (iz1.e.W && iz1.e.B.contains(str3)) {
                                    str5 = iz1.e.C;
                                }
                            } catch (Exception e2) {
                                i8 = 1;
                                spduLog.Tloge("tnetsdk.SwitchConfig", null, "[getConnectOptionConfig] error", e2);
                            }
                        }
                        i8 = 1;
                        str5 = null;
                        spdySession4.preProcessProtocol(tunnelInfoBytes, strSubstring);
                        if ((spdySession4.getUsedProtocolMode() & 512) == 0) {
                            bArr2 = null;
                        } else {
                            bArr2 = tunnelInfoBytes;
                        }
                        connectTryForceCellular = spdySession4.getConnectTryForceCellular(z3);
                        if (str3 == null) {
                            bytes = null;
                        } else {
                            bytes = str3.getBytes();
                        }
                        if (str4 == null) {
                            bytes2 = null;
                        } else {
                            bytes2 = str4.getBytes();
                        }
                        if (!zContains && i14 != 0) {
                            domainHashIndex = mSessionUniqueIndex + i8;
                            mSessionUniqueIndex = domainHashIndex;
                        } else {
                            domainHashIndex = getDomainHashIndex(str2 + i);
                        }
                        str6 = this.proxyUsername;
                        if (str6 != null || this.proxyPassword == null) {
                            bytes3 = null;
                            bytes4 = null;
                        } else {
                            bytes3 = str6.getBytes();
                            bytes4 = this.proxyPassword.getBytes();
                        }
                        long j = this.agentNativePtr;
                        byte[] bytes8 = strSubstring.getBytes();
                        char c4 = (char) Integer.parseInt(strSubstring2);
                        byte[] bArr4 = bArr;
                        byte[] bArr5 = bytes2;
                        int usedProtocolMode = spdySession4.getUsedProtocolMode();
                        int sessionParameter = spdySession4.getSessionParameter();
                        int i16 = domainHashIndex;
                        char c5 = c2;
                        if (connectTryForceCellular > 0) {
                            i9 = 1;
                        } else {
                            i9 = 0;
                        }
                        if (str5 == null) {
                            bytes5 = null;
                            spdySession = null;
                            c3 = 1;
                        } else {
                            bytes5 = str5.getBytes();
                            spdySession = null;
                            c3 = 1;
                        }
                        jCreateSessionN = createSessionN(j, spdySession4, i16, bytes8, c4, bArr4, c5, bytes3, bytes4, obj, usedProtocolMode, i15, connectFastTimeout, bytes, i4, sessionParameter, i5, i6, i9, bArr5, bArr2, bytes5);
                        bArr3 = bArr2;
                        String sessionSeq = spdySession4.getSessionSeq();
                        Integer numValueOf = Integer.valueOf(i);
                        Integer numValueOf2 = Integer.valueOf(connectFastTimeout);
                        if (bArr3 == null) {
                            str7 = spdySession;
                        } else {
                            str7 = new String(bArr3);
                        }
                        Integer numValueOf3 = Integer.valueOf(connectTryForceCellular);
                        if ((spdySession4.getUsedProtocolMode() & 2048) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z4);
                        if (i3 != connectFastTimeout) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(z5);
                        Integer numValueOf4 = Integer.valueOf(wifiConsecutiveFailCount);
                        Integer numValueOf5 = Integer.valueOf(spdySession4.getSessionParameter());
                        Integer numValueOf6 = Integer.valueOf(spdySession4.getRefCount());
                        Integer numValueOf7 = Integer.valueOf(i16);
                        Integer numValueOf8 = Integer.valueOf(i14);
                        Integer numValueOf9 = Integer.valueOf(i2);
                        Integer numValueOf10 = Integer.valueOf(i15);
                        String str10 = str5;
                        Object[] objArr = new Object[34];
                        objArr[0] = "authority";
                        objArr[c3] = str9;
                        objArr[2] = "domain";
                        objArr[3] = str2;
                        objArr[4] = "certHost";
                        objArr[5] = str3;
                        objArr[6] = "protocol";
                        objArr[7] = numValueOf;
                        objArr[8] = "timeOut";
                        objArr[9] = numValueOf2;
                        objArr[10] = "tunnel";
                        objArr[11] = str7;
                        objArr[12] = "cellular";
                        objArr[13] = numValueOf3;
                        objArr[14] = "path";
                        objArr[15] = boolValueOf;
                        objArr[16] = "timeoutChange";
                        objArr[17] = boolValueOf2;
                        objArr[18] = "wifiFailCnt";
                        objArr[19] = numValueOf4;
                        objArr[20] = "para";
                        objArr[21] = numValueOf5;
                        objArr[22] = "option";
                        objArr[23] = str10;
                        objArr[24] = "ref";
                        objArr[25] = numValueOf6;
                        objArr[26] = PowerMsg4WW.KEY_INDEX;
                        objArr[27] = numValueOf7;
                        objArr[28] = "cIndex";
                        objArr[29] = numValueOf8;
                        objArr[30] = "seqNum";
                        objArr[31] = numValueOf9;
                        objArr[32] = "newSeq";
                        objArr[33] = numValueOf10;
                        spduLog.Tloge(TAG, sessionSeq, "create new session", objArr);
                        if ((jCreateSessionN & 1) == 1) {
                            i10 = (int) (jCreateSessionN >> c3);
                            jCreateSessionN = 0;
                        } else {
                            i10 = 0;
                        }
                        if (jCreateSessionN != 0) {
                            spdySession4.setSessionNativePtr(jCreateSessionN);
                            this.sessionMgr.put(str8, spdySession4);
                            this.sessionQueue.add(spdySession4);
                            spdySession2 = spdySession4;
                        } else {
                            if (i10 == 0) {
                                throw new SpdyErrorException("create session error: " + i10, i10);
                            }
                            spdySession2 = spdySession;
                        }
                        w.unlock();
                        return spdySession2;
                    }
                    str5 = null;
                    i8 = 1;
                    spdySession4.preProcessProtocol(tunnelInfoBytes, strSubstring);
                    if ((spdySession4.getUsedProtocolMode() & 512) == 0) {
                        bArr2 = null;
                    } else {
                        bArr2 = tunnelInfoBytes;
                    }
                    connectTryForceCellular = spdySession4.getConnectTryForceCellular(z3);
                    if (str3 == null) {
                        bytes = null;
                    } else {
                        bytes = str3.getBytes();
                    }
                    if (str4 == null) {
                        bytes2 = null;
                    } else {
                        bytes2 = str4.getBytes();
                    }
                    if (!zContains) {
                        domainHashIndex = getDomainHashIndex(str2 + i);
                    } else {
                        domainHashIndex = getDomainHashIndex(str2 + i);
                    }
                    str6 = this.proxyUsername;
                    if (str6 != null) {
                        bytes3 = null;
                        bytes4 = null;
                    } else {
                        bytes3 = null;
                        bytes4 = null;
                    }
                    long j2 = this.agentNativePtr;
                    byte[] bytes9 = strSubstring.getBytes();
                    char c6 = (char) Integer.parseInt(strSubstring2);
                    byte[] bArr6 = bArr;
                    byte[] bArr7 = bytes2;
                    int usedProtocolMode2 = spdySession4.getUsedProtocolMode();
                    int sessionParameter2 = spdySession4.getSessionParameter();
                    int i17 = domainHashIndex;
                    char c7 = c2;
                    if (connectTryForceCellular > 0) {
                        i9 = 1;
                    } else {
                        i9 = 0;
                    }
                    if (str5 == null) {
                        bytes5 = null;
                        spdySession = null;
                        c3 = 1;
                    } else {
                        bytes5 = str5.getBytes();
                        spdySession = null;
                        c3 = 1;
                    }
                    jCreateSessionN = createSessionN(j2, spdySession4, i17, bytes9, c6, bArr6, c7, bytes3, bytes4, obj, usedProtocolMode2, i15, connectFastTimeout, bytes, i4, sessionParameter2, i5, i6, i9, bArr7, bArr2, bytes5);
                    bArr3 = bArr2;
                    String sessionSeq2 = spdySession4.getSessionSeq();
                    Integer numValueOf11 = Integer.valueOf(i);
                    Integer numValueOf12 = Integer.valueOf(connectFastTimeout);
                    if (bArr3 == null) {
                        str7 = spdySession;
                    } else {
                        str7 = new String(bArr3);
                    }
                    Integer numValueOf13 = Integer.valueOf(connectTryForceCellular);
                    if ((spdySession4.getUsedProtocolMode() & 2048) != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z4);
                    if (i3 != connectFastTimeout) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(z5);
                    Integer numValueOf14 = Integer.valueOf(wifiConsecutiveFailCount);
                    Integer numValueOf15 = Integer.valueOf(spdySession4.getSessionParameter());
                    Integer numValueOf16 = Integer.valueOf(spdySession4.getRefCount());
                    Integer numValueOf17 = Integer.valueOf(i17);
                    Integer numValueOf18 = Integer.valueOf(i14);
                    Integer numValueOf19 = Integer.valueOf(i2);
                    Integer numValueOf110 = Integer.valueOf(i15);
                    String str11 = str5;
                    Object[] objArr2 = new Object[34];
                    objArr2[0] = "authority";
                    objArr2[c3] = str9;
                    objArr2[2] = "domain";
                    objArr2[3] = str2;
                    objArr2[4] = "certHost";
                    objArr2[5] = str3;
                    objArr2[6] = "protocol";
                    objArr2[7] = numValueOf11;
                    objArr2[8] = "timeOut";
                    objArr2[9] = numValueOf12;
                    objArr2[10] = "tunnel";
                    objArr2[11] = str7;
                    objArr2[12] = "cellular";
                    objArr2[13] = numValueOf13;
                    objArr2[14] = "path";
                    objArr2[15] = boolValueOf3;
                    objArr2[16] = "timeoutChange";
                    objArr2[17] = boolValueOf4;
                    objArr2[18] = "wifiFailCnt";
                    objArr2[19] = numValueOf14;
                    objArr2[20] = "para";
                    objArr2[21] = numValueOf15;
                    objArr2[22] = "option";
                    objArr2[23] = str11;
                    objArr2[24] = "ref";
                    objArr2[25] = numValueOf16;
                    objArr2[26] = PowerMsg4WW.KEY_INDEX;
                    objArr2[27] = numValueOf17;
                    objArr2[28] = "cIndex";
                    objArr2[29] = numValueOf18;
                    objArr2[30] = "seqNum";
                    objArr2[31] = numValueOf19;
                    objArr2[32] = "newSeq";
                    objArr2[33] = numValueOf110;
                    spduLog.Tloge(TAG, sessionSeq2, "create new session", objArr2);
                    if ((jCreateSessionN & 1) == 1) {
                        i10 = (int) (jCreateSessionN >> c3);
                        jCreateSessionN = 0;
                    } else {
                        i10 = 0;
                    }
                    if (jCreateSessionN != 0) {
                        spdySession4.setSessionNativePtr(jCreateSessionN);
                        this.sessionMgr.put(str8, spdySession4);
                        this.sessionQueue.add(spdySession4);
                        spdySession2 = spdySession4;
                    } else {
                        if (i10 == 0) {
                            throw new SpdyErrorException("create session error: " + i10, i10);
                        }
                        spdySession2 = spdySession;
                    }
                    w.unlock();
                    return spdySession2;
                } catch (Throwable th) {
                    th = th;
                    w.unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                w.unlock();
                throw th;
            }
        }
        throw new SpdyErrorException("SPDY disable", TnetStatusCode.TNET_JNI_ERR_NOT_SUPPORT_API);
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, int i) throws SpdyErrorException {
        return submitRequest(spdyRequest, spdyDataProvider, obj, obj2, spdycb, sessionCb, (SslCertcb) null, i);
    }
}
