package com.uc.webview.export.multiprocess;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class PreStartup {
    private static final String TAG = "PreStartup";
    private static h[] sChildSvcConnections;
    private static j[] sLauncherThreads;
    private static k sServiceConfig;
    private static boolean sU4CoreIsRunning;

    public static int bind(int i, ServiceConnection serviceConnection) {
        h hVar;
        int i2;
        synchronized (PreStartup.class) {
            try {
                h[] hVarArr = sChildSvcConnections;
                if (hVarArr == null || i < 0 || i >= hVarArr.length || (hVar = hVarArr[i]) == null || (i2 = hVar.e) == 3 || i2 == 5) {
                    return -1;
                }
                return hVar.a(serviceConnection);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean connectionValid(int i) {
        boolean z = false;
        synchronized (PreStartup.class) {
            try {
                sU4CoreIsRunning = true;
                h[] hVarArr = sChildSvcConnections;
                if (hVarArr != null && i >= 0 && i < hVarArr.length) {
                    h hVar = hVarArr[i];
                    if (hVar != null) {
                        com.uc.webview.export.multiprocess.helper.d.b(TAG, "check connection: %s", hVar);
                        int i2 = hVar.e;
                        if (i2 != 3 && i2 != 5) {
                            z = true;
                        }
                        return z;
                    }
                    com.uc.webview.export.multiprocess.helper.d.b(TAG, "Can't find connection for proc id %d", Integer.valueOf(i));
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static long getBindTime(int i) {
        h hVar;
        synchronized (PreStartup.class) {
            try {
                h[] hVarArr = sChildSvcConnections;
                if (hVarArr == null || i < 0 || i >= hVarArr.length || (hVar = hVarArr[i]) == null) {
                    return 0L;
                }
                return hVar.j - hVar.i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Handler getLauncherHandlerImpl(int i) {
        j orCreateLauncherThreadImpl = getOrCreateLauncherThreadImpl(i);
        if (orCreateLauncherThreadImpl == null) {
            return null;
        }
        return orCreateLauncherThreadImpl.c;
    }

    public static HandlerThread getLauncherHandlerThread(int i) {
        i iVar;
        synchronized (PreStartup.class) {
            sU4CoreIsRunning = true;
            j orCreateLauncherThreadImpl = getOrCreateLauncherThreadImpl(i);
            iVar = orCreateLauncherThreadImpl == null ? null : orCreateLauncherThreadImpl.b;
        }
        return iVar;
    }

    private static j getOrCreateLauncherThreadImpl(int i) {
        String str;
        j[] jVarArr = sLauncherThreads;
        if (jVarArr == null) {
            return null;
        }
        boolean z = sServiceConfig.a;
        if (!z) {
            i = 0;
        }
        if (jVarArr[i] == null) {
            if (!z) {
                str = "U4_ProLauncherThread";
            } else if (i == 0) {
                str = "U4_NRProcLauncherThread";
            } else {
                str = i == 1 ? "U4_IRProcLauncherThread" : "U4_GProcLauncherThread";
            }
            jVarArr[i] = new j(str);
        }
        return sLauncherThreads[i];
    }

    public static void setContext(Context context) {
        if (context != null) {
            WeakReference weakReference = com.uc.webview.export.multiprocess.helper.e.a;
            if (weakReference == null || weakReference.get() == null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                } catch (Throwable unused) {
                }
                com.uc.webview.export.multiprocess.helper.e.a = new WeakReference(context);
            }
        }
    }

    public static void setEnable(boolean z) {
        if (com.uc.webview.export.multiprocess.helper.e.a() == null) {
            return;
        }
        com.uc.webview.export.multiprocess.helper.d.b(TAG, "setEnable(%b)", Boolean.valueOf(z));
        com.uc.webview.export.multiprocess.helper.e.a("enable", z);
    }

    public static void startup() {
        startup(com.uc.webview.export.multiprocess.helper.e.a());
    }

    private static void startupSync(Context context) {
        l[] lVarArrA;
        WeakReference weakReference;
        Context applicationContext;
        if (sU4CoreIsRunning) {
            com.uc.webview.export.multiprocess.helper.d.a(5, TAG, "U4 core is running, ignore startup", null);
            return;
        }
        if (sServiceConfig != null) {
            return;
        }
        if (context != null && ((weakReference = com.uc.webview.export.multiprocess.helper.e.a) == null || weakReference.get() == null)) {
            try {
                applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
            } catch (Throwable unused) {
            }
            com.uc.webview.export.multiprocess.helper.e.a = new WeakReference(applicationContext);
        }
        try {
            Context applicationContext2 = context.getApplicationContext();
            if (applicationContext2 != null) {
                context = applicationContext2;
            }
        } catch (Throwable unused2) {
        }
        k kVar = new k();
        sServiceConfig = kVar;
        try {
            lVarArrA = kVar.a();
        } catch (Throwable th) {
            com.uc.webview.export.multiprocess.helper.d.a(6, TAG, "Parse service config from SharedPreferences exception", th);
            lVarArrA = null;
        }
        if (lVarArrA == null) {
            return;
        }
        sLauncherThreads = new j[3];
        sChildSvcConnections = new h[3];
        int[] iArr = {1, 0, 2};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            for (l lVar : lVarArrA) {
                if (lVar != null && lVar.a == i2) {
                    h hVar = new h(context, lVar);
                    sChildSvcConnections[lVar.a] = hVar;
                    String str = hVar.k;
                    Object[] objArr = {hVar.c};
                    if (com.uc.webview.export.multiprocess.helper.d.b) {
                        String strA = com.uc.webview.export.multiprocess.helper.d.a("start(launcher: %s)...", objArr);
                        Throwable thA = com.uc.webview.export.multiprocess.helper.d.a(objArr);
                        if (thA != null) {
                            com.uc.webview.export.multiprocess.helper.d.a(2, str, strA, thA);
                        } else {
                            com.uc.webview.export.multiprocess.helper.d.a(2, str, strA, null);
                        }
                    }
                    hVar.c.post(new c(hVar));
                    break;
                }
            }
        }
    }

    private static void stopUnwantedService(int i, int[] iArr, String[] strArr) {
        if (com.uc.webview.export.multiprocess.helper.e.a() == null) {
            return;
        }
        com.uc.webview.export.multiprocess.helper.d.a(4, TAG, "stopUnwantedService", null);
        synchronized (PreStartup.class) {
            try {
                if (i > 0) {
                    if (sChildSvcConnections != null) {
                        int i2 = 0;
                        while (true) {
                            h[] hVarArr = sChildSvcConnections;
                            if (i2 >= hVarArr.length) {
                                break;
                            }
                            h hVar = hVarArr[i2];
                            if (hVar != null) {
                                int length = iArr.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length) {
                                        com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "no need anymore - %s", hVar.b);
                                        if (Looper.myLooper() != hVar.c.getLooper()) {
                                            hVar.c.post(new d(hVar));
                                        } else if (hVar.d) {
                                            com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "unbindService %s", hVar.f);
                                            try {
                                                hVar.a.unbindService(hVar);
                                            } catch (Throwable unused) {
                                            }
                                            hVar.d = false;
                                        }
                                        sChildSvcConnections[i2] = null;
                                        break;
                                    }
                                    if (iArr[i3] == hVar.b.a) {
                                        break;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                } else if (sChildSvcConnections != null) {
                    int i4 = 0;
                    while (true) {
                        h[] hVarArr2 = sChildSvcConnections;
                        if (i4 >= hVarArr2.length) {
                            break;
                        }
                        h hVar2 = hVarArr2[i4];
                        if (hVar2 != null) {
                            if (Looper.myLooper() != hVar2.c.getLooper()) {
                                hVar2.c.post(new d(hVar2));
                            } else if (hVar2.d) {
                                com.uc.webview.export.multiprocess.helper.d.b(hVar2.k, "unbindService %s", hVar2.f);
                                try {
                                    hVar2.a.unbindService(hVar2);
                                } catch (Throwable unused2) {
                                }
                                hVar2.d = false;
                            }
                            sChildSvcConnections[i4] = null;
                        }
                        i4++;
                    }
                    sChildSvcConnections = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void unbind(int i) {
        h hVar;
        synchronized (PreStartup.class) {
            try {
                h[] hVarArr = sChildSvcConnections;
                if (hVarArr != null && i >= 0 && i < hVarArr.length && (hVar = hVarArr[i]) != null) {
                    if (Looper.myLooper() != hVar.c.getLooper()) {
                        hVar.c.post(new d(hVar));
                    } else if (hVar.d) {
                        com.uc.webview.export.multiprocess.helper.d.b(hVar.k, "unbindService %s", hVar.f);
                        try {
                            hVar.a.unbindService(hVar);
                        } catch (Throwable unused) {
                        }
                        hVar.d = false;
                    }
                    sChildSvcConnections[i] = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void updateSetting(int i, int[] iArr, String[] strArr, boolean z) {
        if (com.uc.webview.export.multiprocess.helper.e.a() == null) {
            return;
        }
        com.uc.webview.export.multiprocess.helper.e.a("enable", i > 0);
        synchronized (PreStartup.class) {
            try {
                com.uc.webview.export.multiprocess.helper.e.a("ALT", z);
                if (i <= 0) {
                    com.uc.webview.export.multiprocess.helper.d.a(5, TAG, "updateSetting: disable", null);
                    com.uc.webview.export.multiprocess.helper.e.a("proc_ids", "");
                    com.uc.webview.export.multiprocess.helper.e.a("svc_names", "");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(iArr[i2]);
                        sb.append(',');
                    }
                    sb.setLength(sb.length() - 1);
                    String string = sb.toString();
                    com.uc.webview.export.multiprocess.helper.e.a("proc_ids", string);
                    sb.setLength(0);
                    for (int i3 = 0; i3 < i; i3++) {
                        sb.append(strArr[i3]);
                        sb.append(',');
                    }
                    sb.setLength(sb.length() - 1);
                    String string2 = sb.toString();
                    com.uc.webview.export.multiprocess.helper.e.a("svc_names", string2);
                    com.uc.webview.export.multiprocess.helper.d.b(TAG, "updateSetting: [%s] [%s]", string, string2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void updateSettingAndStopUnwantedService(int i, int[] iArr, String[] strArr, boolean z) {
        if (com.uc.webview.export.multiprocess.helper.e.a() == null) {
            return;
        }
        updateSetting(i, iArr, strArr, z);
        stopUnwantedService(i, iArr, strArr);
    }

    @Api
    public static void startup(Context context) {
        if (context == null) {
            return;
        }
        String strA = com.uc.webview.export.multiprocess.helper.e.a(context);
        if (TextUtils.isEmpty(strA) || strA.contains(":")) {
            return;
        }
        synchronized (PreStartup.class) {
            startupSync(context);
        }
    }
}
