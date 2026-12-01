package org.android.spdy;

import com.google.android.gms.internal.auth.t3;
import com.taobao.android.remoteso.RemoteSo;
import com.taobao.android.remoteso.api.fetcher.FetchCallback;
import com.taobao.orange.OConstant;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SoInstallMgrSdk {
    private static final String QUIC_SO_NAME = "xquic";
    private static final String TAG = "tnetsdk.SoInstallMgrSdk";
    private static final String TNET_SO_NAME = "tnet-4.0.0";
    private static final String ZSTD_SO_NAME = "zstd";
    private static String mQuicSoPath;
    private static String mZstdSoPath;
    private static final AtomicBoolean isLocalSOInit = new AtomicBoolean(false);
    private static final CopyOnWriteArraySet<IPluginFetchCallback> quicListeners = new CopyOnWriteArraySet<>();
    static volatile long fetchLocalSOStartTime = 0;
    private static long fetchQuicTime = 0;
    static volatile boolean loadQuicSucc = false;
    static int loadQuicStat = -1;
    private static final AtomicBoolean isRemoteSOInit = new AtomicBoolean(false);
    static volatile long fetchRemoteSOStartTime = 0;
    private static long fetchZstdTime = 0;
    static int loadZstdStat = -1;

    public static class a implements FetchCallback {
    }

    public static class b implements FetchCallback {
    }

    public static void fetchLocalSoAndPluginLoad() {
        if (isLocalSOInit.compareAndSet(false, true)) {
            fetchLocalSOStartTime = System.currentTimeMillis();
            fetchQuicSoAndPluginLoad();
        }
    }

    public static void fetchQuicSoAndPluginLoad() {
        if (!iz1.e.x || "com.taobao.taobao:channel".equals(t3.c())) {
            spduLog.Tloge(TAG, null, "disable load quic", "enable", Boolean.valueOf(iz1.e.x), "process", t3.c());
            loadQuicStat = 0;
            return;
        }
        try {
            RemoteSo.fetcher().fetchAsync(QUIC_SO_NAME, new a());
        } catch (Throwable th) {
            loadQuicStat = 3;
            spduLog.Tloge(TAG, null, "[RemoteXquic] fail", "qcStat", 3, "e", th);
        }
    }

    public static void fetchRemoteSoAndPluginLoad() {
        if (isRemoteSOInit.compareAndSet(false, true)) {
            fetchRemoteSOStartTime = System.currentTimeMillis();
            fetchZstdSoAndPluginLoad();
        }
    }

    public static void fetchZstdSoAndPluginLoad() {
        if (!iz1.e.y) {
            loadZstdStat = 0;
            return;
        }
        try {
            RemoteSo.fetcher().fetchAsync(ZSTD_SO_NAME, new b());
        } catch (Throwable th) {
            loadZstdStat = 3;
            spduLog.Tloge(TAG, null, "[RemoteZstd] fail", "e", th);
        }
    }

    public static Long getFetchQuicTime() {
        long jCurrentTimeMillis = fetchQuicTime;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - fetchLocalSOStartTime;
        }
        return Long.valueOf(jCurrentTimeMillis);
    }

    public static Long getFetchZstdTime() {
        long jCurrentTimeMillis = fetchZstdTime;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - fetchRemoteSOStartTime;
        }
        return Long.valueOf(jCurrentTimeMillis);
    }

    public static boolean initSo(String str, int i) {
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean loadQuicSo() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SpdyAgent.pluginLoadQuicSo("libxquic.so");
            z = true;
        } catch (Throwable th) {
            th.printStackTrace();
            z = false;
        }
        spduLog.Tloge(TAG, null, "loadQuic so", OConstant.MEASURE_FILE_COST_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "succ", Boolean.valueOf(z));
        loadQuicSucc = z;
        return z;
    }

    public static boolean loadTnetSo() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            System.loadLibrary(TNET_SO_NAME);
            z = true;
        } catch (Throwable th) {
            th.printStackTrace();
            z = false;
        }
        spduLog.Tloge(TAG, null, "loadTnet so", OConstant.MEASURE_FILE_COST_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "succ", Boolean.valueOf(z));
        return z;
    }

    public static void registerQuicListener(IPluginFetchCallback iPluginFetchCallback) {
        if (iPluginFetchCallback != null) {
            quicListeners.add(iPluginFetchCallback);
        }
    }

    public static void unregisterQuicListener(IPluginFetchCallback iPluginFetchCallback) {
        quicListeners.remove(iPluginFetchCallback);
    }
}
