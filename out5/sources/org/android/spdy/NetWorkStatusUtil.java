package org.android.spdy;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import com.google.android.gms.internal.auth.t3;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class NetWorkStatusUtil {
    public static volatile Network a = null;
    public static volatile Network b = null;
    public static boolean c = false;
    public static int d = -1;
    public static String e;
    public static StringBuilder f;
    public static ConnectivityManager g;
    public static volatile InterfaceStatus h = InterfaceStatus.ACTIVE_INTERFACE_NONE;
    public static final CopyOnWriteArraySet<c> i = new CopyOnWriteArraySet<>();

    public enum InterfaceStatus {
        ACTIVE_INTERFACE_NONE(0),
        ACTIVE_INTERFACE_CELLULAR(1),
        ACTIVE_INTERFACE_WIFI(2),
        ACTIVE_INTERFACE_MULTI(3);

        private int interfaceStatus;

        InterfaceStatus(int i) {
            this.interfaceStatus = i;
        }

        public int getInterfaceStatus() {
            return this.interfaceStatus;
        }

        public void setInterfaceStatus(int i) {
            this.interfaceStatus = i;
        }
    }

    public static class a extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            super.onAvailable(network);
            NetWorkStatusUtil.a = network;
            NetWorkStatusUtil.e(InterfaceStatus.ACTIVE_INTERFACE_CELLULAR, true);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_CELLULAR onAvailable", "cellularNetwork", network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            super.onLost(network);
            NetWorkStatusUtil.a = null;
            NetWorkStatusUtil.e(InterfaceStatus.ACTIVE_INTERFACE_CELLULAR, false);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_CELLULAR onLost", "cellularNetwork", network);
        }
    }

    public static class b extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            super.onAvailable(network);
            NetWorkStatusUtil.b = network;
            NetWorkStatusUtil.e(InterfaceStatus.ACTIVE_INTERFACE_WIFI, true);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_WIFI onAvailable", "wifiNetwork", network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            super.onLost(network);
            NetWorkStatusUtil.b = null;
            NetWorkStatusUtil.e(InterfaceStatus.ACTIVE_INTERFACE_WIFI, false);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_WIFI onLost", "wifiNetwork", network);
        }
    }

    public interface c {
        void a(InterfaceStatus interfaceStatus, boolean z);
    }

    public static String a() {
        try {
            if (f == null) {
                StringBuilder sb = new StringBuilder(32);
                f = sb;
                sb.append("err=");
                sb.append(d);
                sb.append(",level=");
                sb.append(Build.VERSION.SDK_INT);
                sb.append(",hmOs=");
                sb.append(t3.e());
                sb.append(",hmVersin=");
                sb.append(t3.b());
                sb.append(",hmWhite=");
                sb.append(iz1.e.c(t3.b()));
                if (e != null) {
                    StringBuilder sb2 = f;
                    sb2.append(",exMsg=");
                    sb2.append(e);
                }
            }
        } catch (Exception unused) {
        }
        StringBuilder sb3 = f;
        return sb3 != null ? sb3.toString() : "null";
    }

    @TargetApi(21)
    public static void b(Context context) {
        if (g == null) {
            g = (ConnectivityManager) context.getSystemService("connectivity");
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(0).addCapability(12);
        g.requestNetwork(builder.build(), new a());
        spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "registerCellularNetwork success", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0032 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0014, B:13:0x0023, B:17:0x0032, B:18:0x0035, B:20:0x0039, B:21:0x003c, B:23:0x0042, B:29:0x0052), top: B:38:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0014, B:13:0x0023, B:17:0x0032, B:18:0x0035, B:20:0x0039, B:21:0x003c, B:23:0x0042, B:29:0x0052), top: B:38:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0039 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0014, B:13:0x0023, B:17:0x0032, B:18:0x0035, B:20:0x0039, B:21:0x003c, B:23:0x0042, B:29:0x0052), top: B:38:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0014, B:13:0x0023, B:17:0x0032, B:18:0x0035, B:20:0x0039, B:21:0x003c, B:23:0x0042, B:29:0x0052), top: B:38:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052 A[Catch: Exception -> 0x002e, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0014, B:13:0x0023, B:17:0x0032, B:18:0x0035, B:20:0x0039, B:21:0x003c, B:23:0x0042, B:29:0x0052), top: B:38:0x000a }] */
    public static void c(Context context) {
        boolean z;
        if (context != null) {
            try {
                if (iz1.e.d && (!t3.e() || iz1.e.c(t3.b()))) {
                    b(context);
                    d(context);
                    c = true;
                    d = 0;
                } else if (context == null) {
                    d = 1;
                } else if (iz1.e.d) {
                    if (t3.e() || iz1.e.c(t3.b())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        d = 4;
                    }
                } else {
                    d = 2;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "registerNetwork error", e2);
                e = e2.getMessage();
                d = 5;
            }
        } else if (context == null) {
            d = 1;
        } else if (iz1.e.d) {
            d = 2;
        } else {
            if (t3.e()) {
                z = true;
            } else {
                z = true;
            }
            if (!z) {
                d = 4;
            }
        }
        spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "[registerNetwork]", "succ", Boolean.valueOf(d == 0), TLogEventConst.PARAM_ERR_CODE, Integer.valueOf(d));
    }

    @TargetApi(21)
    public static void d(Context context) {
        if (g == null) {
            g = (ConnectivityManager) context.getSystemService("connectivity");
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(1).addCapability(12);
        g.requestNetwork(builder.build(), new b());
        spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "registerWifiNetwork success", new Object[0]);
    }

    public static void e(InterfaceStatus interfaceStatus, boolean z) {
        int interfaceStatus2;
        int interfaceStatus3;
        int interfaceStatus4 = h.getInterfaceStatus();
        InterfaceStatus interfaceStatus5 = InterfaceStatus.ACTIVE_INTERFACE_WIFI;
        if (interfaceStatus != interfaceStatus5) {
            InterfaceStatus interfaceStatus6 = InterfaceStatus.ACTIVE_INTERFACE_CELLULAR;
            if (interfaceStatus == interfaceStatus6) {
                if (z) {
                    interfaceStatus3 = interfaceStatus6.getInterfaceStatus();
                    interfaceStatus4 |= interfaceStatus3;
                } else {
                    interfaceStatus2 = interfaceStatus6.getInterfaceStatus();
                    interfaceStatus4 &= ~interfaceStatus2;
                }
            }
        } else if (z) {
            interfaceStatus3 = interfaceStatus5.getInterfaceStatus();
            interfaceStatus4 |= interfaceStatus3;
        } else {
            interfaceStatus2 = interfaceStatus5.getInterfaceStatus();
            interfaceStatus4 &= ~interfaceStatus2;
        }
        if (h.getInterfaceStatus() != interfaceStatus4) {
            h.setInterfaceStatus(interfaceStatus4);
        }
        Iterator<c> it = i.iterator();
        while (it.hasNext()) {
            it.next().a(interfaceStatus, z);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "onNetworkStatusChanged", "updataType", interfaceStatus, "isAvaiable", Boolean.valueOf(z));
        }
    }
}
