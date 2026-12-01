package anet.channel.status;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import androidx.appcompat.app.p;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import q3.e;
import q3.i;
import u3.j;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Context f3972a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f3973b = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f3981j;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Method f3991t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Network f3992u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile NetworkStatusHelper.NetworkStatus f3974c = NetworkStatusHelper.NetworkStatus.NONE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f3975d = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f3976e = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile String f3977f = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile String f3978g = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile String f3979h = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile String f3980i = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile Pair<String, Integer> f3982k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile boolean f3983l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile List<InetAddress> f3984m = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile boolean f3985n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile boolean f3986o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static ConnectivityManager f3987p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static TelephonyManager f3988q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static WifiManager f3989r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static SubscriptionManager f3990s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f3993v = new a();

    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: anet.channel.status.b$a$a, reason: collision with other inner class name */
        public class RunnableC0038a implements Runnable {
            @Override // java.lang.Runnable
            public final void run() {
                b.b();
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            ALog.c("awcn.NetworkStatusMonitor", "receiver:" + intent.getAction(), null, new Object[0]);
            t3.b.g(new RunnableC0038a());
        }
    }

    public static void a() {
        if (anet.channel.b.N0()) {
            if ("samsung".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT <= 30) {
                ALog.e("awcn.NetworkStatusMonitor", "close multi path in samsung under android 11.", null, new Object[0]);
                return;
            }
            if (s.g() && !anet.channel.b.x0(s.b())) {
                ALog.e("awcn.NetworkStatusMonitor", "close multi path in harmonyOS system.", null, new Object[0]);
                return;
            }
            ALog.e("awcn.NetworkStatusMonitor", "[registerCellularNetworkCallback]", null, new Object[0]);
            f3987p.requestNetwork(new NetworkRequest.Builder().addTransportType(0).addCapability(12).build(), new i());
        }
    }

    public static void b() {
        NetworkInfo networkInfoD;
        boolean z10;
        ALog.c("awcn.NetworkStatusMonitor", "[checkNetworkStatus]", null, new Object[0]);
        NetworkStatusHelper.NetworkStatus networkStatus = f3974c;
        String str = f3976e;
        String str2 = f3977f;
        boolean z11 = f3981j;
        String strC = c();
        try {
            try {
                networkInfoD = d();
                z10 = false;
            } catch (Exception e10) {
                ALog.d("awcn.NetworkStatusMonitor", "getNetworkInfo exception", null, e10, new Object[0]);
                k(NetworkStatusHelper.NetworkStatus.NONE, AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                networkInfoD = null;
                z10 = true;
            }
            try {
                if (!z10) {
                    l();
                    if (networkInfoD == null || !networkInfoD.isConnected()) {
                        k(NetworkStatusHelper.NetworkStatus.NO, "no network");
                        ALog.f("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "no network");
                    } else {
                        ALog.f("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "info.isConnected", Boolean.valueOf(networkInfoD.isConnected()), "info.isAvailable", Boolean.valueOf(networkInfoD.isAvailable()), "info.getType", Integer.valueOf(networkInfoD.getType()));
                        if (networkInfoD.getType() == 0) {
                            String subtypeName = networkInfoD.getSubtypeName();
                            boolean zIsEmpty = TextUtils.isEmpty(subtypeName);
                            String strReplace = CodeInputView.EMPTY_TEXT;
                            if (!zIsEmpty) {
                                strReplace = subtypeName.replace(" ", CodeInputView.EMPTY_TEXT);
                            }
                            k(h(networkInfoD.getSubtype(), strReplace), strReplace);
                            f3976e = g(networkInfoD.getExtraInfo());
                            f();
                        } else if (networkInfoD.getType() == 1) {
                            k(NetworkStatusHelper.NetworkStatus.WIFI, "wifi");
                            if (anet.channel.b.P()) {
                                f3978g = "02:00:00:00:00:00";
                                f3977f = "<unknown ssid>";
                            } else {
                                WifiInfo wifiInfoE = e();
                                if (wifiInfoE != null) {
                                    f3978g = wifiInfoE.getBSSID();
                                    f3977f = wifiInfoE.getSSID();
                                }
                            }
                            f3979h = "wifi";
                            f3980i = "wifi";
                            f3982k = i();
                            z2.b.a().getClass();
                        } else {
                            k(NetworkStatusHelper.NetworkStatus.NONE, AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                        }
                        f3983l = networkInfoD.isRoaming();
                        j.i();
                    }
                }
                if (f3974c == networkStatus && f3976e.equalsIgnoreCase(str) && f3977f.equalsIgnoreCase(str2) && f3981j == z11) {
                    return;
                }
                NetworkStatusHelper.f();
                g3.a.f13434b.b("Network_Changed", strC + " -> " + c());
                t3.b.g(new anet.channel.status.a(f3974c));
            } catch (Exception e11) {
                e = e11;
                ALog.d("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, e, new Object[0]);
            }
        } catch (Exception e12) {
            e = e12;
            ALog.d("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, e, new Object[0]);
        }
    }

    public static String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f3974c.getType());
        sb2.append("_");
        sb2.append(f3975d);
        sb2.append("_");
        sb2.append(f3981j ? "useVpn" : "notUseVpn");
        if (f3974c != NetworkStatusHelper.NetworkStatus.NO && f3974c != NetworkStatusHelper.NetworkStatus.NONE) {
            if (f3974c.isMobile()) {
                sb2.append("_");
                sb2.append(f3976e);
                sb2.append("_");
                sb2.append(f3979h);
            } else {
                sb2.append("_");
                sb2.append(f3977f);
                sb2.append("_");
                sb2.append(f3978g);
            }
        }
        return sb2.toString();
    }

    public static NetworkInfo d() {
        if (f3987p == null) {
            f3987p = (ConnectivityManager) f3972a.getSystemService("connectivity");
        }
        return f3987p.getActiveNetworkInfo();
    }

    public static WifiInfo e() {
        try {
            if (f3989r == null) {
                f3989r = (WifiManager) f3972a.getSystemService("wifi");
            }
            return f3989r.getConnectionInfo();
        } catch (Throwable th2) {
            ALog.d("awcn.NetworkStatusMonitor", "getWifiInfo", null, th2, new Object[0]);
            return null;
        }
    }

    public static void f() {
        try {
            if (f3988q == null) {
                f3988q = (TelephonyManager) f3972a.getSystemService("phone");
            }
            f3980i = f3988q.getSimOperator();
            if (Build.VERSION.SDK_INT >= 22) {
                if (f3990s == null) {
                    SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(f3972a);
                    f3990s = subscriptionManagerFrom;
                    f3991t = subscriptionManagerFrom.getClass().getDeclaredMethod("getDefaultDataSubscriptionInfo", new Class[0]);
                }
                Method method = f3991t;
                if (method != null) {
                    f3979h = e.a(method.invoke(f3990s, new Object[0])).getCarrierName().toString();
                }
            }
        } catch (Exception unused) {
        }
    }

    public static String g(String str) {
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.contains("cmwap")) {
                return "cmwap";
            }
            if (lowerCase.contains("uniwap")) {
                return "uniwap";
            }
            if (lowerCase.contains("3gwap")) {
                return "3gwap";
            }
            if (lowerCase.contains("ctwap")) {
                return "ctwap";
            }
            if (lowerCase.contains("cmnet")) {
                return "cmnet";
            }
            if (lowerCase.contains("uninet")) {
                return "uninet";
            }
            if (lowerCase.contains("3gnet")) {
                return "3gnet";
            }
            if (lowerCase.contains("ctnet")) {
                return "ctnet";
            }
        }
        return AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
    }

    public static NetworkStatusHelper.NetworkStatus h(int i10, String str) {
        switch (i10) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return NetworkStatusHelper.NetworkStatus.G2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case JSONToken.LBRACKET /* 14 */:
            case 15:
            case JSONToken.COLON /* 17 */:
                return NetworkStatusHelper.NetworkStatus.G3;
            case JSONToken.RBRACE /* 13 */:
            case 18:
            case 19:
                return NetworkStatusHelper.NetworkStatus.G4;
            case 20:
                return NetworkStatusHelper.NetworkStatus.G5;
            default:
                return (str.equalsIgnoreCase("TD-SCDMA") || str.equalsIgnoreCase("WCDMA") || str.equalsIgnoreCase("CDMA2000")) ? NetworkStatusHelper.NetworkStatus.G3 : NetworkStatusHelper.NetworkStatus.NONE;
        }
    }

    public static Pair<String, Integer> i() {
        try {
            String property = System.getProperty("http.proxyHost");
            if (TextUtils.isEmpty(property)) {
                return null;
            }
            return Pair.create(property, Integer.valueOf(Integer.parseInt(System.getProperty("http.proxyPort"))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static void j() {
        NetworkInfo networkInfoD;
        boolean z10;
        if (f3985n || f3972a == null) {
            return;
        }
        try {
            f3972a.registerReceiver(f3993v, p.a("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception unused) {
            ALog.e("awcn.NetworkStatusMonitor", "registerReceiver failed", null, new Object[0]);
        }
        if (anet.channel.b.M()) {
            ALog.c("awcn.NetworkStatusMonitor", "[initNetworkStatus]", null, new Object[0]);
            NetworkStatusHelper.NetworkStatus networkStatus = f3974c;
            String str = f3976e;
            String str2 = f3977f;
            String strC = c();
            try {
                try {
                    networkInfoD = d();
                    z10 = false;
                } catch (Exception e10) {
                    ALog.d("awcn.NetworkStatusMonitor", "getNetworkInfo exception", null, e10, new Object[0]);
                    k(NetworkStatusHelper.NetworkStatus.NONE, AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                    networkInfoD = null;
                    z10 = true;
                }
                if (!z10) {
                    l();
                    if (networkInfoD == null || !networkInfoD.isConnected()) {
                        k(NetworkStatusHelper.NetworkStatus.NO, "no network");
                        ALog.f("awcn.NetworkStatusMonitor", "initNetworkStatus", null, "no network");
                    } else {
                        ALog.f("awcn.NetworkStatusMonitor", "initNetworkStatus", null, "info.isConnected", Boolean.valueOf(networkInfoD.isConnected()), "info.isAvailable", Boolean.valueOf(networkInfoD.isAvailable()), "info.getType", Integer.valueOf(networkInfoD.getType()));
                        if (networkInfoD.getType() == 0) {
                            String subtypeName = networkInfoD.getSubtypeName();
                            boolean zIsEmpty = TextUtils.isEmpty(subtypeName);
                            String strReplace = CodeInputView.EMPTY_TEXT;
                            if (!zIsEmpty) {
                                strReplace = subtypeName.replace(" ", CodeInputView.EMPTY_TEXT);
                            }
                            k(h(networkInfoD.getSubtype(), strReplace), strReplace);
                            f3976e = g(networkInfoD.getExtraInfo());
                            f();
                        } else if (networkInfoD.getType() == 1) {
                            k(NetworkStatusHelper.NetworkStatus.WIFI, "wifi");
                            if (anet.channel.b.P()) {
                                f3978g = "02:00:00:00:00:00";
                                f3977f = "<unknown ssid>";
                            } else {
                                WifiInfo wifiInfoE = e();
                                if (wifiInfoE != null) {
                                    f3978g = wifiInfoE.getBSSID();
                                    f3977f = wifiInfoE.getSSID();
                                }
                            }
                            f3979h = "wifi";
                            f3980i = "wifi";
                            f3982k = i();
                            z2.b.a().getClass();
                        } else {
                            k(NetworkStatusHelper.NetworkStatus.NONE, AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
                        }
                        f3983l = networkInfoD.isRoaming();
                        t3.b.g(new q3.j());
                    }
                }
                if (f3974c != networkStatus || !f3976e.equalsIgnoreCase(str) || !f3977f.equalsIgnoreCase(str2)) {
                    NetworkStatusHelper.f();
                    g3.a.f13434b.b("Network_Changed", strC + " -> " + c());
                    t3.b.g(new anet.channel.status.a(f3974c));
                }
            } catch (Exception e11) {
                ALog.d("awcn.NetworkStatusMonitor", "initNetworkStatus", null, e11, new Object[0]);
            }
        } else {
            b();
        }
        f3985n = true;
    }

    public static void k(NetworkStatusHelper.NetworkStatus networkStatus, String str) {
        f3974c = networkStatus;
        f3975d = str;
        f3976e = CodeInputView.EMPTY_TEXT;
        f3977f = CodeInputView.EMPTY_TEXT;
        f3978g = CodeInputView.EMPTY_TEXT;
        f3982k = null;
        f3979h = CodeInputView.EMPTY_TEXT;
        f3980i = CodeInputView.EMPTY_TEXT;
    }

    public static void l() {
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23) {
                ConnectivityManager connectivityManager = f3987p;
                if (connectivityManager == null) {
                    f3987p = (ConnectivityManager) f3972a.getSystemService("connectivity");
                }
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(i10 >= 23 ? f3987p.getActiveNetwork() : null);
                f3981j = networkCapabilities != null && networkCapabilities.hasTransport(4);
            }
        } catch (Throwable th2) {
            ALog.d("awcn.NetworkStatusMonitor", "updateVpnInfo error", null, th2, new Object[0]);
        }
    }
}
