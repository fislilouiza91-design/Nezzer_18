package com.uc.webview.export.multiprocess;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.taobao.analysis.v3.Constants;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class PreStartup {
    private static final String TAG = "PreStartup";
    private static h[] sChildSvcConnections;
    private static j[] sLauncherThreads;
    private static k sServiceConfig;
    private static boolean sU4CoreIsRunning;

    public static int bind(int i12, ServiceConnection serviceConnection) {
        h hVar;
        int i13;
        synchronized (PreStartup.class) {
            try {
                h[] hVarArr = sChildSvcConnections;
                if (hVarArr == null || i12 < 0 || i12 >= hVarArr.length || (hVar = hVarArr[i12]) == null || (i13 = hVar.f49338e) == 3 || i13 == 5) {
                    return -1;
                }
                return hVar.a(serviceConnection);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean connectionValid(int i12) {
        boolean z12 = false;
        synchronized (PreStartup.class) {
            try {
                sU4CoreIsRunning = true;
                h[] hVarArr = sChildSvcConnections;
                if (hVarArr != null && i12 >= 0 && i12 < hVarArr.length) {
                    h hVar = hVarArr[i12];
                    if (hVar != null) {
                        com.uc.webview.export.multiprocess.helper.d.b(TAG, "check connection: %s", hVar);
                        int i13 = hVar.f49338e;
                        if (i13 != 3 && i13 != 5) {
                            z12 = true;
                        }
                        return z12;
                    }
                    com.uc.webview.export.multiprocess.helper.d.b(TAG, "Can't find connection for proc id %d", Integer.valueOf(i12));
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static long getBindTime(int i12) {
        h hVar;
        synchronized (PreStartup.class) {
            try {
                h[] hVarArr = sChildSvcConnections;
                if (hVarArr == null || i12 < 0 || i12 >= hVarArr.length || (hVar = hVarArr[i12]) == null) {
                    return 0L;
                }
                return hVar.f49343j - hVar.f49342i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Handler getLauncherHandlerImpl(int i12) {
        j orCreateLauncherThreadImpl = getOrCreateLauncherThreadImpl(i12);
        if (orCreateLauncherThreadImpl == null) {
            return null;
        }
        return orCreateLauncherThreadImpl.f49357c;
    }

    public static HandlerThread getLauncherHandlerThread(int i12) {
        i iVar;
        synchronized (PreStartup.class) {
            sU4CoreIsRunning = true;
            j orCreateLauncherThreadImpl = getOrCreateLauncherThreadImpl(i12);
            iVar = orCreateLauncherThreadImpl == null ? null : orCreateLauncherThreadImpl.f49356b;
        }
        return iVar;
    }

    private static j getOrCreateLauncherThreadImpl(int i12) {
        String str;
        j[] jVarArr = sLauncherThreads;
        if (jVarArr == null) {
            return null;
        }
        boolean z12 = sServiceConfig.f49358a;
        if (!z12) {
            i12 = 0;
        }
        if (jVarArr[i12] == null) {
            if (!z12) {
                str = "U4_ProLauncherThread";
            } else if (i12 == 0) {
                str = "U4_NRProcLauncherThread";
            } else {
                str = i12 == 1 ? "U4_IRProcLauncherThread" : "U4_GProcLauncherThread";
            }
            jVarArr[i12] = new j(str);
        }
        return sLauncherThreads[i12];
    }

    public static void setContext(Context context) {
        if (context != null) {
            WeakReference weakReference = com.uc.webview.export.multiprocess.helper.e.f49353a;
            if (weakReference == null || weakReference.get() == null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                } catch (Throwable unused) {
                }
                com.uc.webview.export.multiprocess.helper.e.f49353a = new WeakReference(context);
            }
        }
    }

    public static void setEnable(boolean z12) {
        if (com.uc.webview.export.multiprocess.helper.e.a() == null) {
            return;
        }
        com.uc.webview.export.multiprocess.helper.d.b(TAG, "setEnable(%b)", Boolean.valueOf(z12));
        com.uc.webview.export.multiprocess.helper.e.a("enable", z12);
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
        if (context != null && ((weakReference = com.uc.webview.export.multiprocess.helper.e.f49353a) == null || weakReference.get() == null)) {
            try {
                applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
            } catch (Throwable unused) {
            }
            com.uc.webview.export.multiprocess.helper.e.f49353a = new WeakReference(applicationContext);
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
        } catch (Throwable th2) {
            com.uc.webview.export.multiprocess.helper.d.a(6, TAG, "Parse service config from SharedPreferences exception", th2);
            lVarArrA = null;
        }
        if (lVarArrA == null) {
            return;
        }
        sLauncherThreads = new j[3];
        sChildSvcConnections = new h[3];
        int[] iArr = {1, 0, 2};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr[i12];
            for (l lVar : lVarArrA) {
                if (lVar != null && lVar.f49359a == i13) {
                    h hVar = new h(context, lVar);
                    sChildSvcConnections[lVar.f49359a] = hVar;
                    String str = hVar.f49344k;
                    Object[] objArr = {hVar.f49336c};
                    if (com.uc.webview.export.multiprocess.helper.d.f49351b) {
                        String strA = com.uc.webview.export.multiprocess.helper.d.a("start(launcher: %s)...", objArr);
                        Throwable thA = com.uc.webview.export.multiprocess.helper.d.a(objArr);
                        if (thA != null) {
                            com.uc.webview.export.multiprocess.helper.d.a(2, str, strA, thA);
                        } else {
                            com.uc.webview.export.multiprocess.helper.d.a(2, str, strA, null);
                        }
                    }
                    hVar.f49336c.post(new c(hVar));
                    break;
                }
            }
        }
    }

    private static void stopUnwantedService(int i12, int[] iArr, String[] strArr) {
        if (com.uc.webview.export.multiprocess.helper.e.a() == null) {
            return;
        }
        com.uc.webview.export.multiprocess.helper.d.a(4, TAG, "stopUnwantedService", null);
        synchronized (PreStartup.class) {
            try {
                if (i12 > 0) {
                    if (sChildSvcConnections != null) {
                        int i13 = 0;
                        while (true) {
                            h[] hVarArr = sChildSvcConnections;
                            if (i13 >= hVarArr.length) {
                                break;
                            }
                            h hVar = hVarArr[i13];
                            if (hVar != null) {
                                int length = iArr.length;
                                int i14 = 0;
                                while (true) {
                                    if (i14 >= length) {
                                        com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "no need anymore - %s", hVar.f49335b);
                                        if (Looper.myLooper() != hVar.f49336c.getLooper()) {
                                            hVar.f49336c.post(new d(hVar));
                                        } else if (hVar.f49337d) {
                                            com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "unbindService %s", hVar.f49339f);
                                            try {
                                                hVar.f49334a.unbindService(hVar);
                                            } catch (Throwable unused) {
                                            }
                                            hVar.f49337d = false;
                                        }
                                        sChildSvcConnections[i13] = null;
                                        break;
                                    }
                                    if (iArr[i14] == hVar.f49335b.f49359a) {
                                        break;
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                            i13++;
                        }
                    }
                } else if (sChildSvcConnections != null) {
                    int i15 = 0;
                    while (true) {
                        h[] hVarArr2 = sChildSvcConnections;
                        if (i15 >= hVarArr2.length) {
                            break;
                        }
                        h hVar2 = hVarArr2[i15];
                        if (hVar2 != null) {
                            if (Looper.myLooper() != hVar2.f49336c.getLooper()) {
                                hVar2.f49336c.post(new d(hVar2));
                            } else if (hVar2.f49337d) {
                                com.uc.webview.export.multiprocess.helper.d.b(hVar2.f49344k, "unbindService %s", hVar2.f49339f);
                                try {
                                    hVar2.f49334a.unbindService(hVar2);
                                } catch (Throwable unused2) {
                                }
                                hVar2.f49337d = false;
                            }
                            sChildSvcConnections[i15] = null;
                        }
                        i15++;
                    }
                    sChildSvcConnections = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void unbind(int i12) {
        h hVar;
        synchronized (PreStartup.class) {
            try {
                h[] hVarArr = sChildSvcConnections;
                if (hVarArr != null && i12 >= 0 && i12 < hVarArr.length && (hVar = hVarArr[i12]) != null) {
                    if (Looper.myLooper() != hVar.f49336c.getLooper()) {
                        hVar.f49336c.post(new d(hVar));
                    } else if (hVar.f49337d) {
                        com.uc.webview.export.multiprocess.helper.d.b(hVar.f49344k, "unbindService %s", hVar.f49339f);
                        try {
                            hVar.f49334a.unbindService(hVar);
                        } catch (Throwable unused) {
                        }
                        hVar.f49337d = false;
                    }
                    sChildSvcConnections[i12] = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void updateSetting(int i12, int[] iArr, String[] strArr, boolean z12) {
        if (com.uc.webview.export.multiprocess.helper.e.a() == null) {
            return;
        }
        com.uc.webview.export.multiprocess.helper.e.a("enable", i12 > 0);
        synchronized (PreStartup.class) {
            try {
                com.uc.webview.export.multiprocess.helper.e.a("ALT", z12);
                if (i12 <= 0) {
                    com.uc.webview.export.multiprocess.helper.d.a(5, TAG, "updateSetting: disable", null);
                    com.uc.webview.export.multiprocess.helper.e.a("proc_ids", "");
                    com.uc.webview.export.multiprocess.helper.e.a("svc_names", "");
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    for (int i13 = 0; i13 < i12; i13++) {
                        sb2.append(iArr[i13]);
                        sb2.append(',');
                    }
                    sb2.setLength(sb2.length() - 1);
                    String string = sb2.toString();
                    com.uc.webview.export.multiprocess.helper.e.a("proc_ids", string);
                    sb2.setLength(0);
                    for (int i14 = 0; i14 < i12; i14++) {
                        sb2.append(strArr[i14]);
                        sb2.append(',');
                    }
                    sb2.setLength(sb2.length() - 1);
                    String string2 = sb2.toString();
                    com.uc.webview.export.multiprocess.helper.e.a("svc_names", string2);
                    com.uc.webview.export.multiprocess.helper.d.b(TAG, "updateSetting: [%s] [%s]", string, string2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void updateSettingAndStopUnwantedService(int i12, int[] iArr, String[] strArr, boolean z12) {
        if (com.uc.webview.export.multiprocess.helper.e.a() == null) {
            return;
        }
        updateSetting(i12, iArr, strArr, z12);
        stopUnwantedService(i12, iArr, strArr);
    }

    @Api
    public static void startup(Context context) {
        if (context == null) {
            return;
        }
        String strA = com.uc.webview.export.multiprocess.helper.e.a(context);
        if (TextUtils.isEmpty(strA) || strA.contains(Constants.Symbol.COLON)) {
            return;
        }
        synchronized (PreStartup.class) {
            startupSync(context);
        }
    }
}
