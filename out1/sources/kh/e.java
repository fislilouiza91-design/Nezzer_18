package kh;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.alibaba.fastjson.parser.JSONToken;
import ph.o;
import ph.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f14457a = {"Unknown", "Unknown"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f14458b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f14459c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f14460d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f14461e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f14462f = new a();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f14463a;

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.f14463a;
            if (context == null) {
                return;
            }
            e.d(context);
            c.b(this.f14463a);
            Context context2 = this.f14463a;
            synchronized (p.class) {
                p.e(context2, p.f15337a);
            }
        }
    }

    public static class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            o oVarB = o.b();
            a aVar = e.f14462f;
            aVar.f14463a = context;
            oVarB.getClass();
            o.d(aVar);
        }
    }

    public static String a(Context context) {
        try {
            c(context);
            return f14457a[0];
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public static String b(Context context) {
        try {
            c(context);
            String[] strArr = f14457a;
            if (strArr[0].equals("2G/3G")) {
                return strArr[1];
            }
            return strArr[1].equals("5G") ? "5G" : "Unknown";
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public static void c(Context context) {
        if (f14458b) {
            return;
        }
        d(context);
    }

    public static synchronized void d(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                String[] strArr = f14457a;
                strArr[0] = "Unknown";
                strArr[1] = "Unknown";
                return;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                String[] strArr2 = f14457a;
                strArr2[0] = "Unknown";
                strArr2[1] = "Unknown";
                return;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                String[] strArr3 = f14457a;
                strArr3[0] = "Unknown";
                strArr3[1] = "Unknown";
            } else if (1 == activeNetworkInfo.getType()) {
                String[] strArr4 = f14457a;
                strArr4[0] = "Wi-Fi";
                strArr4[1] = "Unknown";
            } else if (activeNetworkInfo.getType() == 0) {
                String[] strArr5 = f14457a;
                strArr5[0] = "2G/3G";
                strArr5[1] = activeNetworkInfo.getSubtypeName();
            }
            if (!f14458b) {
                f14458b = true;
            }
        } catch (Exception e10) {
            ph.e.f("NetworkUtil", e10);
        }
    }

    public static String e() {
        NetworkInfo activeNetworkInfo;
        Context context = fh.c.E.f13359b;
        if (context == null) {
            return "Unknown";
        }
        try {
            if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0 && (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "Wi-Fi";
                }
                if (activeNetworkInfo.getType() == 0) {
                    int subtype = activeNetworkInfo.getSubtype();
                    if (subtype == 20) {
                        return "4G";
                    }
                    switch (subtype) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return "2G";
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case JSONToken.LBRACKET /* 14 */:
                        case 15:
                            return "3G";
                        case JSONToken.RBRACE /* 13 */:
                            return "4G";
                        default:
                            return "Unknown";
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "Unknown";
    }

    public static boolean f(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                return true;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }
}
