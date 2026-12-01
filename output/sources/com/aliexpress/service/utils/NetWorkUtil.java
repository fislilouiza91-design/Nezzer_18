package com.aliexpress.service.utils;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class NetWorkUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f39267a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static q f39269c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static PhoneStateListener f39271e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArrayList f39268b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ConnectType f39270d = ConnectType.CONNECT_TYPE_WIFI;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static MobileNetworkType f39272f = MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;

    public enum ConnectType {
        CONNECT_TYPE_WIFI,
        CONNECT_TYPE_MOBILE,
        CONNECT_TYPE_OTHER,
        CONNECT_TYPE_DISCONNECT
    }

    public enum MobileNetworkType {
        MOBILE_NETWORK_TYPE_2G,
        MOBILE_NETWORK_TYPE_3G,
        MOBILE_NETWORK_TYPE_4G,
        MOBILE_NETWORK_TYPE_UNKNOWN
    }

    public class a implements d61.f.a<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f39273a;

        public a(e eVar) {
            this.f39273a = eVar;
        }

        @Override // d61.f.a
        public final Integer run(d61.f.b bVar) throws Throwable {
            int iF = NetWorkUtil.f();
            new Handler(Looper.getMainLooper()).post(new r(this.f39273a, iF));
            return null;
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f39275b;

        static {
            int[] iArr = new int[MobileNetworkType.values().length];
            f39275b = iArr;
            try {
                iArr[MobileNetworkType.MOBILE_NETWORK_TYPE_2G.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39275b[MobileNetworkType.MOBILE_NETWORK_TYPE_3G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39275b[MobileNetworkType.MOBILE_NETWORK_TYPE_4G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39275b[MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConnectType.values().length];
            f39274a = iArr2;
            try {
                iArr2[ConnectType.CONNECT_TYPE_WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f39274a[ConnectType.CONNECT_TYPE_MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f39274a[ConnectType.CONNECT_TYPE_DISCONNECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static abstract class c extends PhoneStateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Application f39276a;

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i12, int i13) {
            NetWorkUtil.a(this.f39276a);
        }
    }

    public static abstract class d extends PhoneStateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Application f39277a;

        @RequiresApi(api = 29)
        public d(Application application) {
            super(new g());
            this.f39277a = application;
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i12, int i13) {
            NetWorkUtil.a(this.f39277a);
        }
    }

    public interface e {
        void a(int i12);
    }

    public interface f {
        void a(ConnectType connectType, MobileNetworkType mobileNetworkType);
    }

    public static class g implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f39278a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f39278a.post(runnable);
        }
    }

    public static void a(Context context) {
        if (k(context)) {
            CopyOnWriteArrayList<f> copyOnWriteArrayList = f39268b;
            if (copyOnWriteArrayList.size() == 0) {
                return;
            }
            for (f fVar : copyOnWriteArrayList) {
                if (fVar != null) {
                    fVar.a(f39270d, f39272f);
                }
            }
        }
    }

    public static void b(f fVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = f39268b;
        if (copyOnWriteArrayList.contains(fVar)) {
            return;
        }
        copyOnWriteArrayList.add(fVar);
        fVar.a(f39270d, f39272f);
    }

    public static ConnectType c(Context context) throws Exception {
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                    return ConnectType.CONNECT_TYPE_WIFI;
                }
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    return ConnectType.CONNECT_TYPE_DISCONNECT;
                }
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    try {
                        ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
                    } catch (Exception unused) {
                    }
                    return ConnectType.CONNECT_TYPE_MOBILE;
                }
                if (type != 1) {
                    UUID.randomUUID().toString();
                    return ConnectType.CONNECT_TYPE_OTHER;
                }
                WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
                if (connectionInfo != null) {
                    connectionInfo.getBSSID();
                }
                return ConnectType.CONNECT_TYPE_WIFI;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return ConnectType.CONNECT_TYPE_WIFI;
    }

    public static String d() {
        int i12 = b.f39274a[f39270d.ordinal()];
        if (i12 == 1) {
            return "wifi";
        }
        if (i12 != 2) {
            return i12 != 3 ? "unknown" : "disconnect";
        }
        if (f39272f != null) {
            int i13 = b.f39275b[f39272f.ordinal()];
            if (i13 == 1) {
                return "2G";
            }
            if (i13 == 2) {
                return "3G";
            }
            if (i13 == 3) {
                return "4G";
            }
        }
        return "unknown";
    }

    public static MobileNetworkType e(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                    return MobileNetworkType.MOBILE_NETWORK_TYPE_4G;
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() == 0 && activeNetworkInfo.isConnected()) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return MobileNetworkType.MOBILE_NETWORK_TYPE_2G;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return MobileNetworkType.MOBILE_NETWORK_TYPE_3G;
                        case 13:
                            return MobileNetworkType.MOBILE_NETWORK_TYPE_4G;
                        default:
                            return MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0032  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:43:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static int f() throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th2;
        int i12 = f39267a;
        if (i12 > 0) {
            return i12;
        }
        String line = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile("/proc/meminfo", "r");
                try {
                    try {
                        line = randomAccessFile.readLine();
                        randomAccessFile.close();
                    } catch (IOException e12) {
                        e = e12;
                        e.printStackTrace();
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        if (line != null) {
                            try {
                                f39267a = Integer.parseInt(line.replace("kB", "").replace("MemTotal:", "").trim()) / 1000;
                            } catch (NumberFormatException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (f39267a < 0) {
                            f39267a = 1024;
                        }
                        return f39267a;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    throw th2;
                }
            } catch (IOException e15) {
                e15.printStackTrace();
            }
        } catch (IOException e16) {
            e = e16;
            randomAccessFile = null;
        } catch (Throwable th4) {
            randomAccessFile = null;
            th2 = th4;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            throw th2;
        }
        if (line != null) {
            f39267a = Integer.parseInt(line.replace("kB", "").replace("MemTotal:", "").trim()) / 1000;
        }
        if (f39267a < 0) {
            f39267a = 1024;
        }
        return f39267a;
    }

    public static void g(e eVar) throws Throwable {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            d61.e.b().b(new a(eVar));
        } else {
            new Handler(Looper.getMainLooper()).post(new r(eVar, f()));
        }
    }

    public static boolean h(Context context) {
        ConnectivityManager connectivityManager;
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0 && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        return activeNetworkInfo.isConnected();
                    }
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    public static void i(Application application) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 33) {
                Context applicationContext = application.getApplicationContext();
                if (f39269c == null) {
                    f39269c = new q();
                }
                applicationContext.registerReceiver(f39269c, intentFilter, 4);
            } else {
                Context applicationContext2 = application.getApplicationContext();
                if (f39269c == null) {
                    f39269c = new q();
                }
                applicationContext2.registerReceiver(f39269c, intentFilter);
            }
            if (i12 >= 29) {
                j(application);
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new com.aliexpress.android.globalhouyi.trigger.m(application, 1), 6000L);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        k(application);
    }

    public static void j(Application application) {
        try {
            if (f39271e == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    f39271e = new o(application);
                } else {
                    p pVar = new p();
                    pVar.f39276a = application;
                    f39271e = pVar;
                }
            }
            f39271e = f39271e;
            ((TelephonyManager) application.getSystemService("phone")).listen(f39271e, 64);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static boolean k(Context context) {
        ConnectType connectTypeC;
        try {
            connectTypeC = c(context);
        } catch (Exception e12) {
            e12.getMessage();
            connectTypeC = ConnectType.CONNECT_TYPE_OTHER;
        }
        if (connectTypeC == null) {
            return false;
        }
        if (connectTypeC != f39270d) {
            f39270d = connectTypeC;
            if (connectTypeC == ConnectType.CONNECT_TYPE_MOBILE) {
                f39272f = e(context);
            } else {
                f39272f = null;
            }
            return true;
        }
        if (connectTypeC == ConnectType.CONNECT_TYPE_MOBILE) {
            f39270d = connectTypeC;
            MobileNetworkType mobileNetworkTypeE = e(context);
            if (mobileNetworkTypeE != f39272f) {
                f39272f = mobileNetworkTypeE;
                return true;
            }
        }
        return false;
    }
}
