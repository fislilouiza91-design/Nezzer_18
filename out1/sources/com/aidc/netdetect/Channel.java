package com.aidc.netdetect;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.taobao.windvane.extra.uc.v;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.net.InetAddress;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class Channel {

    public enum ConnectionType {
        CONNECTION_UNKNOWN,
        CONNECTION_ETHERNET,
        CONNECTION_WIFI,
        CONNECTION_5G,
        CONNECTION_4G,
        CONNECTION_3G,
        CONNECTION_2G,
        CONNECTION_UNKNOWN_CELLULAR,
        CONNECTION_BLUETOOTH,
        CONNECTION_VPN,
        CONNECTION_NONE
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6295a;

        static {
            int[] iArr = new int[ConnectionType.values().length];
            f6295a = iArr;
            try {
                iArr[ConnectionType.CONNECTION_2G.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_3G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_4G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_5G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_WIFI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_BLUETOOTH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_ETHERNET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_NONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_UNKNOWN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_VPN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6295a[ConnectionType.CONNECTION_UNKNOWN_CELLULAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ConnectivityManager f6296b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ConnectivityManager.NetworkCallback f6297a;

        public b(Context context) {
            f6296b = (ConnectivityManager) context.getSystemService("connectivity");
        }

        @SuppressLint({"NetApi"})
        public static JSONObject a(Network network, String str, String str2) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (NetDetectInner.reportDnsServer()) {
                    jSONObject.put("dns", (Object) c(network));
                }
                jSONObject.put("defaultNet", (Object) str);
                jSONObject.put("usedNet", (Object) str2);
                return jSONObject;
            } catch (Throwable th2) {
                th2.getMessage();
                th2.toString();
                return jSONObject;
            }
        }

        @SuppressLint({"NewApi"})
        public static long b() {
            ConnectivityManager connectivityManager = f6296b;
            if (!(connectivityManager != null)) {
                return -1L;
            }
            try {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (i(activeNetwork)) {
                    return Channel.b(activeNetwork);
                }
                return -1L;
            } catch (Throwable unused) {
                return -1L;
            }
        }

        @SuppressLint({"NewApi"})
        public static String c(Network network) {
            LinkProperties linkProperties;
            ConnectivityManager connectivityManager = f6296b;
            if (connectivityManager == null || network == null || (linkProperties = connectivityManager.getLinkProperties(network)) == null) {
                return null;
            }
            String string = CodeInputView.EMPTY_TEXT;
            for (InetAddress inetAddress : linkProperties.getDnsServers()) {
                if (string.equalsIgnoreCase(CodeInputView.EMPTY_TEXT)) {
                    StringBuilder sbA = m0.b.a(string);
                    sbA.append(inetAddress.getHostAddress());
                    string = sbA.toString();
                } else {
                    StringBuilder sbB = v.b(string, ",");
                    sbB.append(inetAddress.getHostAddress());
                    string = sbB.toString();
                }
            }
            return string;
        }

        @SuppressLint({"NetApi"})
        public static JSONObject d(Network network) {
            JSONObject jSONObject = new JSONObject();
            try {
                c cVarG = g(network);
                String strC = Channel.c(Channel.a(cVarG.f6299b, cVarG.f6300c, cVarG.f6298a));
                c cVarF = f();
                return a(network, Channel.c(Channel.a(cVarF.f6299b, cVarF.f6300c, cVarF.f6298a)), strC);
            } catch (Throwable th2) {
                th2.getMessage();
                th2.toString();
                return jSONObject;
            }
        }

        @SuppressLint({"NewApi"})
        public static JSONObject e() {
            JSONObject jSONObject = new JSONObject();
            Network network = null;
            try {
                Network[] allNetworks = f6296b.getAllNetworks();
                NetworkInfo activeNetworkInfo = f6296b.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    for (Network network2 : allNetworks) {
                        NetworkInfo networkInfo = f6296b.getNetworkInfo(network2);
                        if (networkInfo != null && networkInfo.isConnected() && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                            if (networkInfo.toString().equals(activeNetworkInfo.toString())) {
                                network = network2;
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
                th2.toString();
            }
            try {
                c cVarG = g(network);
                String strC = Channel.c(Channel.a(cVarG.f6299b, cVarG.f6300c, cVarG.f6298a));
                return a(network, strC, strC);
            } catch (Throwable th3) {
                th3.getMessage();
                th3.toString();
                return jSONObject;
            }
        }

        @SuppressLint({"NewApi"})
        public static c f() {
            ConnectivityManager connectivityManager = f6296b;
            if (connectivityManager == null) {
                return new c(-1, -1, false);
            }
            try {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                return activeNetwork == null ? new c(-1, -1, false) : h(f6296b.getNetworkInfo(activeNetwork));
            } catch (Throwable th2) {
                th2.getMessage();
                th2.toString();
                return new c(-1, -1, false);
            }
        }

        @SuppressLint({"NewApi"})
        public static c g(Network network) {
            ConnectivityManager connectivityManager;
            NetworkInfo activeNetworkInfo;
            if (network == null || (connectivityManager = f6296b) == null) {
                return new c(-1, -1, false);
            }
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
            if (networkInfo == null) {
                network.toString();
                return new c(-1, -1, false);
            }
            if (networkInfo.getType() != 17) {
                NetworkCapabilities networkCapabilities = f6296b.getNetworkCapabilities(network);
                if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
                    return h(networkInfo);
                }
                boolean zIsConnected = networkInfo.isConnected();
                networkInfo.getType();
                networkInfo.getSubtype();
                return new c(17, -1, zIsConnected);
            }
            if (networkInfo.getType() != 17) {
                return h(networkInfo);
            }
            if (Build.VERSION.SDK_INT < 23 || !network.equals(f6296b.getActiveNetwork()) || (activeNetworkInfo = f6296b.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 17) {
                return new c(17, -1, networkInfo.isConnected());
            }
            boolean zIsConnected2 = networkInfo.isConnected();
            activeNetworkInfo.getType();
            activeNetworkInfo.getSubtype();
            return new c(17, -1, zIsConnected2);
        }

        public static c h(NetworkInfo networkInfo) {
            return (networkInfo == null || !networkInfo.isConnected()) ? new c(-1, -1, false) : new c(networkInfo.getType(), networkInfo.getSubtype(), true);
        }

        @SuppressLint({"NewApi"})
        public static boolean i(Network network) {
            NetworkCapabilities networkCapabilities;
            ConnectivityManager connectivityManager = f6296b;
            return (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null || !networkCapabilities.hasCapability(12)) ? false : true;
        }

        @SuppressLint({"NewApi"})
        public final void j() {
            ConnectivityManager.NetworkCallback networkCallback;
            try {
                if (!(f6296b != null) || (networkCallback = this.f6297a) == null) {
                    return;
                }
                Objects.toString(networkCallback);
                f6296b.unregisterNetworkCallback(this.f6297a);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f6298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6300c;

        public c(int i10, int i11, boolean z10) {
            this.f6298a = z10;
            this.f6299b = i10;
            this.f6300c = i11;
        }
    }

    public static ConnectionType a(int i10, int i11, boolean z10) {
        if (!z10) {
            return ConnectionType.CONNECTION_NONE;
        }
        if (i10 == 0) {
            switch (i11) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return ConnectionType.CONNECTION_2G;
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
                    return ConnectionType.CONNECTION_3G;
                case JSONToken.RBRACE /* 13 */:
                case 18:
                    return ConnectionType.CONNECTION_4G;
                case 19:
                default:
                    return ConnectionType.CONNECTION_UNKNOWN_CELLULAR;
                case 20:
                    return ConnectionType.CONNECTION_5G;
            }
        }
        if (i10 == 1) {
            return ConnectionType.CONNECTION_WIFI;
        }
        if (i10 == 6) {
            return ConnectionType.CONNECTION_4G;
        }
        if (i10 == 7) {
            return ConnectionType.CONNECTION_BLUETOOTH;
        }
        if (i10 != 9) {
            return i10 != 17 ? ConnectionType.CONNECTION_UNKNOWN : ConnectionType.CONNECTION_VPN;
        }
        return ConnectionType.CONNECTION_ETHERNET;
    }

    @SuppressLint({"NewApi"})
    public static long b(Network network) {
        return Build.VERSION.SDK_INT >= 23 ? network.getNetworkHandle() : Integer.parseInt(network.toString());
    }

    public static String c(ConnectionType connectionType) {
        switch (a.f6295a[connectionType.ordinal()]) {
            case 1:
                return "2G";
            case 2:
                return "3G";
            case 3:
                return "4G";
            case 4:
                return "5G";
            case 5:
                return "WIFI";
            case 6:
                return "BLUETOOTH";
            case 7:
                return "ETHERNET";
            case 8:
                return "NONE";
            case 9:
            default:
                return "UNKNOWN";
            case 10:
                return "VPN";
            case 11:
                return "UNKNOWN_CELLULAR";
        }
    }
}
