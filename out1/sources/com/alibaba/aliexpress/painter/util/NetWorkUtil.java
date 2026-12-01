package com.alibaba.aliexpress.painter.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class NetWorkUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f7966a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ConnectType f7967b = ConnectType.CONNECT_TYPE_WIFI;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static MobileNetworkType f7968c = MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static NetworkSpeed f7969d = NetworkSpeed.GOOD;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.painter.util.NetWorkUtil$2, reason: invalid class name */
    public class AnonymousClass2 extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1118478225")) {
                iSurgeon.surgeon$dispatch("1118478225", new Object[]{this, context, intent});
                return;
            }
            String action = intent.getAction();
            if (action == null || !action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            NetWorkUtil.a(context);
        }
    }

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

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f7971b;

        static {
            int[] iArr = new int[ConnectType.values().length];
            f7971b = iArr;
            try {
                iArr[ConnectType.CONNECT_TYPE_WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7971b[ConnectType.CONNECT_TYPE_MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7971b[ConnectType.CONNECT_TYPE_DISCONNECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[MobileNetworkType.values().length];
            f7970a = iArr2;
            try {
                iArr2[MobileNetworkType.MOBILE_NETWORK_TYPE_2G.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7970a[MobileNetworkType.MOBILE_NETWORK_TYPE_3G.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7970a[MobileNetworkType.MOBILE_NETWORK_TYPE_4G.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7970a[MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface b {
        void a(ConnectType connectType, MobileNetworkType mobileNetworkType);
    }

    public static void a(Context context) {
        ConnectType connectTypeC;
        MobileNetworkType mobileNetworkTypeE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028294838")) {
            iSurgeon.surgeon$dispatch("2028294838", new Object[]{context});
            return;
        }
        try {
            connectTypeC = c(context);
        } catch (Exception e10) {
            e10.getMessage();
            connectTypeC = ConnectType.CONNECT_TYPE_OTHER;
        }
        if (connectTypeC == null) {
            return;
        }
        if (connectTypeC != f7967b) {
            f7967b = connectTypeC;
            if (connectTypeC == ConnectType.CONNECT_TYPE_MOBILE) {
                f7968c = e(context);
            } else {
                f7968c = null;
            }
            h(context);
            return;
        }
        if (connectTypeC != ConnectType.CONNECT_TYPE_MOBILE || (mobileNetworkTypeE = e(context)) == f7968c) {
            return;
        }
        f7968c = mobileNetworkTypeE;
        h(context);
    }

    public static void b(te.h.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390423065")) {
            iSurgeon.surgeon$dispatch("1390423065", new Object[]{bVar});
            return;
        }
        ArrayList arrayList = f7966a;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
        bVar.a(f7967b, f7968c);
    }

    public static ConnectType c(Context context) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604505628")) {
            return (ConnectType) iSurgeon.surgeon$dispatch("-604505628", new Object[]{context});
        }
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                    HashMap map = new HashMap();
                    map.put("deviceModel", Build.MODEL);
                    map.put("zone", "getConnectType");
                    return ConnectType.CONNECT_TYPE_WIFI;
                }
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    return ConnectType.CONNECT_TYPE_DISCONNECT;
                }
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1454014184")) {
                    } else {
                        try {
                            ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
                        } catch (Exception unused) {
                        }
                    }
                    return ConnectType.CONNECT_TYPE_MOBILE;
                }
                if (type != 1) {
                    UUID.randomUUID().toString();
                    return ConnectType.CONNECT_TYPE_OTHER;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "2131468555")) {
                } else {
                    WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
                    if (connectionInfo != null) {
                        connectionInfo.getBSSID();
                    }
                }
                return ConnectType.CONNECT_TYPE_WIFI;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return ConnectType.CONNECT_TYPE_WIFI;
    }

    public static String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1470181575")) {
            return (String) iSurgeon.surgeon$dispatch("-1470181575", new Object[0]);
        }
        int i10 = a.f7971b[f7967b.ordinal()];
        if (i10 == 1) {
            return "wifi";
        }
        if (i10 != 2) {
            return i10 != 3 ? AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN : "disconnect";
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1922795529")) {
            return (String) iSurgeon2.surgeon$dispatch("-1922795529", new Object[0]);
        }
        if (f7968c != null) {
            int i11 = a.f7970a[f7968c.ordinal()];
            if (i11 == 1) {
                return "2G";
            }
            if (i11 == 2) {
                return "3G";
            }
            if (i11 == 3) {
                return "4G";
            }
        }
        return AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
    }

    public static MobileNetworkType e(Context context) {
        NetworkInfo activeNetworkInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308843612")) {
            return (MobileNetworkType) iSurgeon.surgeon$dispatch("-1308843612", new Object[]{context});
        }
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                    new HashMap();
                    return MobileNetworkType.MOBILE_NETWORK_TYPE_4G;
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() == 0 && activeNetworkInfo.isConnected()) {
                    int subtype = activeNetworkInfo.getSubtype();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1001446913")) {
                        return (MobileNetworkType) iSurgeon2.surgeon$dispatch("1001446913", new Object[]{Integer.valueOf(subtype)});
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
                        case JSONToken.LBRACKET /* 14 */:
                        case 15:
                            return MobileNetworkType.MOBILE_NETWORK_TYPE_3G;
                        case JSONToken.RBRACE /* 13 */:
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

    public static NetworkSpeed f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "55776921") ? (NetworkSpeed) iSurgeon.surgeon$dispatch("55776921", new Object[0]) : f7969d;
    }

    public static boolean g(Context context) {
        ConnectivityManager connectivityManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717012193")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1717012193", new Object[]{context})).booleanValue();
        }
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

    public static void h(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187262764")) {
            iSurgeon.surgeon$dispatch("-187262764", new Object[]{context});
            return;
        }
        ConnectType connectType = f7967b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1925470458")) {
            iSurgeon2.surgeon$dispatch("1925470458", new Object[]{connectType, context});
        } else {
            Objects.toString(connectType);
            if (connectType != ConnectType.CONNECT_TYPE_MOBILE || f7968c == null) {
                i(NetworkSpeed.GOOD);
            } else {
                int i10 = a.f7970a[f7968c.ordinal()];
                if (i10 == 1) {
                    i(NetworkSpeed.LOW);
                } else if (i10 != 2) {
                    i(NetworkSpeed.GOOD);
                } else {
                    i(NetworkSpeed.NORMAL);
                }
            }
        }
        ArrayList arrayList = f7966a;
        if (arrayList.size() == 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(f7967b, f7968c);
        }
    }

    public static void i(NetworkSpeed networkSpeed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1789692345")) {
            iSurgeon.surgeon$dispatch("1789692345", new Object[]{networkSpeed});
        } else {
            f7969d = networkSpeed;
            networkSpeed.name();
        }
    }
}
