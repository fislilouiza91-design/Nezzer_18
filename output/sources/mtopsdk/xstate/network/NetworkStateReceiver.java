package mtopsdk.xstate.network;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Locale;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.d;
import mtopsdk.mtop.util.e;
import mtopsdk.xstate.NetworkClassEnum;
import mtopsdk.xstate.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkStateReceiver extends BroadcastReceiver {
    static final int TYPE_BLUETOOTH = 7;
    static final int TYPE_DUMMY = 8;
    static final int TYPE_ETHERNET = 9;
    static final int TYPE_MOBILE = 0;
    static final int TYPE_MOBILE_CBS = 12;
    static final int TYPE_MOBILE_DUN = 4;
    static final int TYPE_MOBILE_EMERGENCY = 15;
    static final int TYPE_MOBILE_FOTA = 10;
    static final int TYPE_MOBILE_HIPRI = 5;
    static final int TYPE_MOBILE_IA = 14;
    static final int TYPE_MOBILE_IMS = 11;
    static final int TYPE_MOBILE_MMS = 2;
    static final int TYPE_MOBILE_SUPL = 3;
    static final int TYPE_PROXY = 16;
    static final int TYPE_VPN = 17;
    static final int TYPE_WIFI = 1;
    static final int TYPE_WIFI_P2P = 13;
    static final int TYPE_WIMAX = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ConnectivityManager f62432a = null;
    public static volatile String apn = "unknown";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WifiManager f62433b = null;
    public static volatile String bssid = "";
    public static volatile String ssid = "";

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f62434a;

        public a(Context context) {
            this.f62434a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                NetworkStateReceiver.this.updateNetworkStatus(this.f62434a);
            } catch (Throwable th2) {
                TBSdkLog.e("mtopsdk.NetworkStateReceiver", null, "[onReceive] updateNetworkStatus error", th2);
            }
        }
    }

    public static String a(int i12) {
        switch (i12) {
            case 0:
                return "MOBILE";
            case 1:
                return "WIFI";
            case 2:
                return "MOBILE_MMS";
            case 3:
                return "MOBILE_SUPL";
            case 4:
                return "MOBILE_DUN";
            case 5:
                return "MOBILE_HIPRI";
            case 6:
                return "WIMAX";
            case 7:
                return "BLUETOOTH";
            case 8:
                return "DUMMY";
            case 9:
                return "ETHERNET";
            case 10:
                return "MOBILE_FOTA";
            case 11:
                return "MOBILE_IMS";
            case 12:
                return "MOBILE_CBS";
            case 13:
                return "WIFI_P2P";
            case 14:
                return "MOBILE_IA";
            case 15:
                return "MOBILE_EMERGENCY";
            case 16:
                return "PROXY";
            case 17:
                return "VPN";
            default:
                return Integer.toString(i12);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.NetworkStateReceiver", null, "[onReceive] networkStateReceiver onReceive");
        }
        e.h(new a(context));
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0157 A[PHI: r2
      0x0157: PHI (r2v13 java.lang.String) = 
      (r2v5 java.lang.String)
      (r2v6 java.lang.String)
      (r2v7 java.lang.String)
      (r2v8 java.lang.String)
      (r2v9 java.lang.String)
      (r2v10 java.lang.String)
      (r2v11 java.lang.String)
      (r2v12 java.lang.String)
     binds: [B:60:0x0155, B:63:0x015f, B:66:0x0168, B:69:0x0171, B:72:0x017a, B:75:0x0183, B:78:0x018c, B:81:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    @TargetApi(3)
    public void updateNetworkStatus(Context context) {
        NetworkInfo activeNetworkInfo;
        NetworkClassEnum networkClassEnum;
        String str;
        WifiInfo connectionInfo;
        if (context == null) {
            return;
        }
        try {
            if (f62432a == null) {
                f62432a = (ConnectivityManager) context.getSystemService("connectivity");
            }
            activeNetworkInfo = f62432a.getActiveNetworkInfo();
        } catch (Throwable th2) {
            TBSdkLog.e("mtopsdk.NetworkStateReceiver", null, "getNetworkInfo error.", th2);
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.NetworkStateReceiver", null, "[updateNetworkStatus]no network");
            }
            NetworkClassEnum networkClassEnum2 = NetworkClassEnum.NET_NO;
            b.f(null, "nq", networkClassEnum2.getNetClass());
            b.f(null, "netType", networkClassEnum2.getNetClass());
            return;
        }
        int type = activeNetworkInfo.getType();
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.NetworkStateReceiver", null, "[updateNetworkStatus] NetworkInfo isConnected=" + activeNetworkInfo.isConnected() + ", isAvailable=" + activeNetworkInfo.isAvailable() + ", type=" + a(type));
        }
        if (type != 0) {
            if (type != 1) {
                if (type != 9) {
                    String strA = a(type);
                    b.f(null, "nq", strA);
                    b.f(null, "netType", strA);
                    return;
                } else {
                    NetworkClassEnum networkClassEnum3 = NetworkClassEnum.NET_ETHERNET;
                    b.f(null, "nq", networkClassEnum3.getNetClass());
                    b.f(null, "netType", networkClassEnum3.getNetClass());
                    return;
                }
            }
            if (d.b().U) {
                bssid = "02:00:00:00:00:00";
                ssid = "<unknown ssid>";
            } else {
                try {
                    if (f62433b == null) {
                        f62433b = (WifiManager) context.getSystemService("wifi");
                    }
                    connectionInfo = f62433b.getConnectionInfo();
                } catch (Throwable th3) {
                    TBSdkLog.e("mtopsdk.NetworkStateReceiver", null, "[updateNetworkStatus]getWifiInfo error.", th3);
                    connectionInfo = null;
                }
                if (connectionInfo != null) {
                    bssid = connectionInfo.getBSSID();
                    ssid = connectionInfo.getSSID();
                }
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.NetworkStateReceiver", null, "[updateNetworkStatus]WIFI network.ssid= " + ssid + ", bssid=" + bssid);
            }
            NetworkClassEnum networkClassEnum4 = NetworkClassEnum.NET_WIFI;
            b.f(null, "nq", networkClassEnum4.getNetClass());
            b.f(null, "netType", networkClassEnum4.getNetClass());
            return;
        }
        int subtype = activeNetworkInfo.getSubtype();
        if (subtype != 20) {
            switch (subtype) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    networkClassEnum = NetworkClassEnum.NET_2G;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    networkClassEnum = NetworkClassEnum.NET_3G;
                    break;
                case 13:
                    networkClassEnum = NetworkClassEnum.NET_4G;
                    break;
                default:
                    networkClassEnum = NetworkClassEnum.NET_UNKONWN;
                    break;
            }
        } else {
            networkClassEnum = NetworkClassEnum.NET_5G;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.NetworkStateReceiver", null, "[updateNetworkStatus]Mobile network," + networkClassEnum.getNetClass());
        }
        String extraInfo = activeNetworkInfo.getExtraInfo();
        String str2 = "unknown";
        if (!TextUtils.isEmpty(extraInfo)) {
            String lowerCase = extraInfo.toLowerCase(Locale.US);
            String str3 = "cmwap";
            if (lowerCase.contains("cmwap")) {
                str2 = str3;
            } else {
                str3 = "uniwap";
                if (lowerCase.contains("uniwap")) {
                    str2 = str3;
                } else {
                    str3 = "3gwap";
                    if (lowerCase.contains("3gwap")) {
                        str2 = str3;
                    } else {
                        str3 = "ctwap";
                        if (lowerCase.contains("ctwap")) {
                            str2 = str3;
                        } else {
                            str3 = "cmnet";
                            if (lowerCase.contains("cmnet")) {
                                str2 = str3;
                            } else {
                                str3 = "uninet";
                                if (lowerCase.contains("uninet")) {
                                    str2 = str3;
                                } else {
                                    str3 = "3gnet";
                                    if (lowerCase.contains("3gnet")) {
                                        str2 = str3;
                                    } else {
                                        str3 = "ctnet";
                                        if (lowerCase.contains("ctnet")) {
                                            str2 = str3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        apn = str2;
        b.f(null, "nq", networkClassEnum.getNetClass());
        switch (subtype) {
            case 1:
                str = "GPRS";
                break;
            case 2:
                str = "EDGE";
                break;
            case 3:
                str = "UMTS";
                break;
            case 4:
                str = "CDMA";
                break;
            case 5:
                str = "CDMA - EvDo rev. 0";
                break;
            case 6:
                str = "CDMA - EvDo rev. A";
                break;
            case 7:
                str = "CDMA - 1xRTT";
                break;
            case 8:
                str = "HSDPA";
                break;
            case 9:
                str = "HSUPA";
                break;
            case 10:
                str = "HSPA";
                break;
            case 11:
                str = "iDEN";
                break;
            case 12:
                str = "CDMA - EvDo rev. B";
                break;
            case 13:
                str = "LTE";
                break;
            case 14:
                str = "CDMA - eHRPD";
                break;
            case 15:
                str = "HSPA+";
                break;
            default:
                str = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                break;
        }
        b.f(null, "netType", str);
    }
}
