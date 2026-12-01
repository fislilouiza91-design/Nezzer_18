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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Network f65010a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Network f65011b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f65012c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f65013d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f65014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static StringBuilder f65015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ConnectivityManager f65016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile InterfaceStatus f65017h = InterfaceStatus.ACTIVE_INTERFACE_NONE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CopyOnWriteArraySet<c> f65018i = new CopyOnWriteArraySet<>();

    public enum InterfaceStatus {
        ACTIVE_INTERFACE_NONE(0),
        ACTIVE_INTERFACE_CELLULAR(1),
        ACTIVE_INTERFACE_WIFI(2),
        ACTIVE_INTERFACE_MULTI(3);

        private int interfaceStatus;

        InterfaceStatus(int i12) {
            this.interfaceStatus = i12;
        }

        public int getInterfaceStatus() {
            return this.interfaceStatus;
        }

        public void setInterfaceStatus(int i12) {
            this.interfaceStatus = i12;
        }
    }

    public static class a extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            super.onAvailable(network);
            NetWorkStatusUtil.f65010a = network;
            NetWorkStatusUtil.e(InterfaceStatus.ACTIVE_INTERFACE_CELLULAR, true);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_CELLULAR onAvailable", "cellularNetwork", network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            super.onLost(network);
            NetWorkStatusUtil.f65010a = null;
            NetWorkStatusUtil.e(InterfaceStatus.ACTIVE_INTERFACE_CELLULAR, false);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_CELLULAR onLost", "cellularNetwork", network);
        }
    }

    public static class b extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            super.onAvailable(network);
            NetWorkStatusUtil.f65011b = network;
            NetWorkStatusUtil.e(InterfaceStatus.ACTIVE_INTERFACE_WIFI, true);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_WIFI onAvailable", "wifiNetwork", network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            super.onLost(network);
            NetWorkStatusUtil.f65011b = null;
            NetWorkStatusUtil.e(InterfaceStatus.ACTIVE_INTERFACE_WIFI, false);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_WIFI onLost", "wifiNetwork", network);
        }
    }

    public interface c {
        void a(InterfaceStatus interfaceStatus, boolean z12);
    }

    public static String a() {
        try {
            if (f65015f == null) {
                StringBuilder sb2 = new StringBuilder(32);
                f65015f = sb2;
                sb2.append("err=");
                sb2.append(f65013d);
                sb2.append(",level=");
                sb2.append(Build.VERSION.SDK_INT);
                sb2.append(",hmOs=");
                sb2.append(t3.e());
                sb2.append(",hmVersin=");
                sb2.append(t3.b());
                sb2.append(",hmWhite=");
                sb2.append(iz1.e.c(t3.b()));
                if (f65014e != null) {
                    StringBuilder sb3 = f65015f;
                    sb3.append(",exMsg=");
                    sb3.append(f65014e);
                }
            }
        } catch (Exception unused) {
        }
        StringBuilder sb4 = f65015f;
        return sb4 != null ? sb4.toString() : "null";
    }

    @TargetApi(21)
    public static void b(Context context) {
        if (f65016g == null) {
            f65016g = (ConnectivityManager) context.getSystemService("connectivity");
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(0).addCapability(12);
        f65016g.requestNetwork(builder.build(), new a());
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
        boolean z12;
        if (context != null) {
            try {
                if (iz1.e.f56738d && (!t3.e() || iz1.e.c(t3.b()))) {
                    b(context);
                    d(context);
                    f65012c = true;
                    f65013d = 0;
                } else if (context == null) {
                    f65013d = 1;
                } else if (iz1.e.f56738d) {
                    if (t3.e() || iz1.e.c(t3.b())) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        f65013d = 4;
                    }
                } else {
                    f65013d = 2;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "registerNetwork error", e12);
                f65014e = e12.getMessage();
                f65013d = 5;
            }
        } else if (context == null) {
            f65013d = 1;
        } else if (iz1.e.f56738d) {
            f65013d = 2;
        } else {
            if (t3.e()) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (!z12) {
                f65013d = 4;
            }
        }
        spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "[registerNetwork]", "succ", Boolean.valueOf(f65013d == 0), TLogEventConst.PARAM_ERR_CODE, Integer.valueOf(f65013d));
    }

    @TargetApi(21)
    public static void d(Context context) {
        if (f65016g == null) {
            f65016g = (ConnectivityManager) context.getSystemService("connectivity");
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(1).addCapability(12);
        f65016g.requestNetwork(builder.build(), new b());
        spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "registerWifiNetwork success", new Object[0]);
    }

    public static void e(InterfaceStatus interfaceStatus, boolean z12) {
        int interfaceStatus2;
        int interfaceStatus3;
        int interfaceStatus4 = f65017h.getInterfaceStatus();
        InterfaceStatus interfaceStatus5 = InterfaceStatus.ACTIVE_INTERFACE_WIFI;
        if (interfaceStatus != interfaceStatus5) {
            InterfaceStatus interfaceStatus6 = InterfaceStatus.ACTIVE_INTERFACE_CELLULAR;
            if (interfaceStatus == interfaceStatus6) {
                if (z12) {
                    interfaceStatus3 = interfaceStatus6.getInterfaceStatus();
                    interfaceStatus4 |= interfaceStatus3;
                } else {
                    interfaceStatus2 = interfaceStatus6.getInterfaceStatus();
                    interfaceStatus4 &= ~interfaceStatus2;
                }
            }
        } else if (z12) {
            interfaceStatus3 = interfaceStatus5.getInterfaceStatus();
            interfaceStatus4 |= interfaceStatus3;
        } else {
            interfaceStatus2 = interfaceStatus5.getInterfaceStatus();
            interfaceStatus4 &= ~interfaceStatus2;
        }
        if (f65017h.getInterfaceStatus() != interfaceStatus4) {
            f65017h.setInterfaceStatus(interfaceStatus4);
        }
        Iterator<c> it = f65018i.iterator();
        while (it.hasNext()) {
            it.next().a(interfaceStatus, z12);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "onNetworkStatusChanged", "updataType", interfaceStatus, "isAvaiable", Boolean.valueOf(z12));
        }
    }
}
