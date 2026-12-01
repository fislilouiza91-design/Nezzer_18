package com.aliexpress.android.aeflash.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class NetworkUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final NetworkUtils f17629a = new NetworkUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList f17630b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static ConnectType f17631c = ConnectType.CONNECT_TYPE_WIFI;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static MobileNetworkType f17632d = MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aeflash/utils/NetworkUtils$ConnectType;", "", "(Ljava/lang/String;I)V", "CONNECT_TYPE_WIFI", "CONNECT_TYPE_MOBILE", "CONNECT_TYPE_OTHER", "CONNECT_TYPE_DISCONNECT", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum ConnectType {
        CONNECT_TYPE_WIFI,
        CONNECT_TYPE_MOBILE,
        CONNECT_TYPE_OTHER,
        CONNECT_TYPE_DISCONNECT
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aeflash/utils/NetworkUtils$MobileNetworkType;", "", "(Ljava/lang/String;I)V", "MOBILE_NETWORK_TYPE_2G", "MOBILE_NETWORK_TYPE_3G", "MOBILE_NETWORK_TYPE_4G", "MOBILE_NETWORK_TYPE_UNKNOWN", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum MobileNetworkType {
        MOBILE_NETWORK_TYPE_2G,
        MOBILE_NETWORK_TYPE_3G,
        MOBILE_NETWORK_TYPE_4G,
        MOBILE_NETWORK_TYPE_UNKNOWN
    }

    public interface a {
        void a();
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17633a;

        static {
            int[] iArr = new int[MobileNetworkType.values().length];
            iArr[MobileNetworkType.MOBILE_NETWORK_TYPE_2G.ordinal()] = 1;
            iArr[MobileNetworkType.MOBILE_NETWORK_TYPE_3G.ordinal()] = 2;
            iArr[MobileNetworkType.MOBILE_NETWORK_TYPE_4G.ordinal()] = 3;
            iArr[MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN.ordinal()] = 4;
            f17633a = iArr;
            int[] iArr2 = new int[ConnectType.values().length];
            iArr2[ConnectType.CONNECT_TYPE_WIFI.ordinal()] = 1;
            iArr2[ConnectType.CONNECT_TYPE_MOBILE.ordinal()] = 2;
            iArr2[ConnectType.CONNECT_TYPE_DISCONNECT.ordinal()] = 3;
        }
    }

    public static final void a(Context context) {
        ConnectType connectTypeB;
        MobileNetworkType mobileNetworkTypeD;
        NetworkUtils networkUtils = f17629a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848342614")) {
            iSurgeon.surgeon$dispatch("-848342614", new Object[]{networkUtils, context});
            return;
        }
        try {
            connectTypeB = networkUtils.b(context);
        } catch (Throwable th2) {
            th2.getMessage();
            connectTypeB = ConnectType.CONNECT_TYPE_OTHER;
        }
        if (connectTypeB == null) {
            return;
        }
        if (connectTypeB != f17631c) {
            f17631c = connectTypeB;
            f17632d = connectTypeB == ConnectType.CONNECT_TYPE_MOBILE ? networkUtils.d(context) : null;
            networkUtils.f(context);
        } else {
            if (connectTypeB != ConnectType.CONNECT_TYPE_MOBILE || (mobileNetworkTypeD = networkUtils.d(context)) == f17632d) {
                return;
            }
            f17632d = mobileNetworkTypeD;
            networkUtils.f(context);
        }
    }

    @SuppressLint({"WrongConstant"})
    @NotNull
    public final ConnectType b(@Nullable Context context) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240288672")) {
            return (ConnectType) iSurgeon.surgeon$dispatch("1240288672", new Object[]{this, context});
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            kotlin.jvm.internal.i.e(packageManager, "context.packageManager");
            if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                HashMap map = new HashMap();
                String MODEL = Build.MODEL;
                kotlin.jvm.internal.i.e(MODEL, "MODEL");
                map.put("deviceModel", MODEL);
                map.put("zone", "getConnectType");
                return ConnectType.CONNECT_TYPE_WIFI;
            }
            Object systemService = context.getSystemService("connectivity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return ConnectType.CONNECT_TYPE_DISCONNECT;
            }
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                kotlin.jvm.internal.i.l("", c(context));
                return ConnectType.CONNECT_TYPE_MOBILE;
            }
            if (type != 1) {
                kotlin.jvm.internal.i.l("", UUID.randomUUID().toString());
                return ConnectType.CONNECT_TYPE_OTHER;
            }
            kotlin.jvm.internal.i.l("", e(context));
            return ConnectType.CONNECT_TYPE_WIFI;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return ConnectType.CONNECT_TYPE_WIFI;
        }
    }

    @NotNull
    public final String c(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "850150668")) {
            return (String) iSurgeon.surgeon$dispatch("850150668", new Object[]{this, context});
        }
        try {
            Object systemService = context.getSystemService("phone");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
            }
            String networkOperator = ((TelephonyManager) systemService).getNetworkOperator();
            kotlin.jvm.internal.i.e(networkOperator, "{\n            val teleph…networkOperator\n        }");
            return networkOperator;
        } catch (Throwable unused) {
            return "null";
        }
    }

    @SuppressLint({"WrongConstant"})
    @NotNull
    public final MobileNetworkType d(@Nullable Context context) {
        NetworkInfo activeNetworkInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1602864864")) {
            return (MobileNetworkType) iSurgeon.surgeon$dispatch("1602864864", new Object[]{this, context});
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            kotlin.jvm.internal.i.e(packageManager, "context.getPackageManager()");
            if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                new HashMap();
                return MobileNetworkType.MOBILE_NETWORK_TYPE_4G;
            }
            Object systemService = context.getSystemService("connectivity");
            if (systemService == null) {
                return MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;
            }
            if ((systemService instanceof ConnectivityManager) && (activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo()) != null && activeNetworkInfo.getType() == 0 && activeNetworkInfo.isConnected()) {
                int subtype = activeNetworkInfo.getSubtype();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "400694525")) {
                    return (MobileNetworkType) iSurgeon2.surgeon$dispatch("400694525", new Object[]{this, Integer.valueOf(subtype)});
                }
                switch (subtype) {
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
            return MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;
        } catch (Throwable unused) {
        }
    }

    @Nullable
    public final String e(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553280513")) {
            return (String) iSurgeon.surgeon$dispatch("-1553280513", new Object[]{this, context});
        }
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.net.wifi.WifiManager");
        }
        WifiInfo connectionInfo = ((WifiManager) systemService).getConnectionInfo();
        if (connectionInfo == null) {
            return null;
        }
        return connectionInfo.getBSSID();
    }

    public final void f(Context context) {
        MobileNetworkType mobileNetworkType;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-33831736")) {
            iSurgeon.surgeon$dispatch("-33831736", new Object[]{this, context});
            return;
        }
        ConnectType currentConnectType = f17631c;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1404231678")) {
            iSurgeon2.surgeon$dispatch("1404231678", new Object[]{this, currentConnectType, context});
        } else {
            kotlin.jvm.internal.i.f(currentConnectType, "currentConnectType");
            kotlin.jvm.internal.i.l(currentConnectType, "updateIsLowNetworkMode:currentConnectType = ");
            if (currentConnectType == ConnectType.CONNECT_TYPE_MOBILE && (mobileNetworkType = f17632d) != null) {
                int i12 = b.f17633a[mobileNetworkType.ordinal()];
            }
        }
        ArrayList arrayList = f17630b;
        if (arrayList.size() == 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a();
        }
    }
}
