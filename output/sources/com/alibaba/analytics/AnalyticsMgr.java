package com.alibaba.analytics;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AnalyticsMgr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f10958a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static IAnalytics f10959b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HandlerThread f10960c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static e f10961d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f10964g = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f10962e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f10963f = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static RunMode f10965h = RunMode.Service;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f10966i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f10967j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f10968k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f10969l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f10970m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f10971n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f10972o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f10973p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f10974q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f10975r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f10976s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Map<String, String> f10977t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Map<String, String> f10978u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final List<b> f10979v = com.aliexpress.android.aesearch.category.module.categorynav.d.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ConcurrentHashMap f10980w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f10981x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f10982y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static String f10983z = null;
    public static int A = 10;
    public static final a B = new a();

    public enum RunMode {
        Local,
        Service
    }

    public static class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ph.e.f("AnalyticsMgr", "onServiceConnected mConnection", AnalyticsMgr.B);
            if (RunMode.Service == AnalyticsMgr.f10965h) {
                IAnalytics iAnalyticsAsInterface = IAnalytics.Stub.asInterface(iBinder);
                AnalyticsMgr.f10959b = iAnalyticsAsInterface;
                ph.e.j("AnalyticsMgr", "onServiceConnected iAnalytics", iAnalyticsAsInterface);
            }
            Object obj = AnalyticsMgr.f10962e;
            synchronized (obj) {
                obj.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            ph.e.f("AnalyticsMgr", "[onServiceDisconnected]");
            Object obj = AnalyticsMgr.f10962e;
            synchronized (obj) {
                obj.notifyAll();
            }
            AnalyticsMgr.f10966i = true;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f10985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MeasureSet f10986c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public DimensionSet f10987d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f10988e;
    }

    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (AnalyticsMgr.f10981x) {
                    ph.e.j("AnalyticsMgr", "delay 30 sec to wait the Remote service connected,waiting...");
                    Object obj = AnalyticsMgr.f10962e;
                    synchronized (obj) {
                        try {
                            obj.wait(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                }
                if (AnalyticsMgr.f10959b == null) {
                    ph.e.j("AnalyticsMgr", "cannot get remote analytics object,new local object");
                    AnalyticsMgr.e();
                }
                new l().run();
            } catch (Throwable th2) {
                ph.e.i("AnalyticsMgr", "7", th2);
            }
        }
    }

    public static class d implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                ph.e.j("AnalyticsMgr", "延时启动任务");
                synchronized (AnalyticsMgr.f10963f) {
                    String strC = ph.a.c(AnalyticsMgr.f10958a.getApplicationContext(), "UTANALYTICS_REMOTE_SERVICE_DELAY_SECOND");
                    int i12 = AnalyticsMgr.A;
                    if (i12 < 0 || i12 > 30) {
                        i12 = 10;
                    }
                    if (!TextUtils.isEmpty(strC)) {
                        try {
                            int iIntValue = Integer.valueOf(strC).intValue();
                            if (iIntValue >= 0 && iIntValue <= 30) {
                                i12 = iIntValue;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (i12 > 0) {
                        ph.e.j("AnalyticsMgr", "delay " + i12 + " second to start service,waiting...");
                        try {
                            AnalyticsMgr.f10963f.wait(i12 * 1000);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                }
                boolean zA = AnalyticsMgr.a();
                AnalyticsMgr.f10981x = zA;
                ph.e.j("AnalyticsMgr", "isBindSuccess", Boolean.valueOf(zA));
                AnalyticsMgr.f10961d.postAtFrontOfQueue(new c());
            } catch (Throwable th2) {
                ph.e.i("AnalyticsMgr", "6", th2);
            }
        }
    }

    public static class e extends Handler {
        public final void a(Runnable runnable) {
            if (runnable == null) {
                return;
            }
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = runnable;
                sendMessage(messageObtain);
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                Object obj = message.obj;
                if (obj != null && (obj instanceof Runnable)) {
                    try {
                        ((Runnable) obj).run();
                    } catch (Throwable th2) {
                        ph.e.h("AnalyticsMgr", th2, new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                ph.e.h("AnalyticsMgr", th3, new Object[0]);
            }
            super.handleMessage(message);
        }
    }

    public static boolean a() {
        boolean zBindService;
        if (f10958a == null) {
            return false;
        }
        if (f10965h == RunMode.Service) {
            zBindService = f10958a.getApplicationContext().bindService(new Intent(f10958a.getApplicationContext(), (Class<?>) AnalyticsService.class), B, 1);
            if (!zBindService) {
                e();
            }
        } else {
            e();
            zBindService = false;
        }
        ph.e.j("AnalyticsMgr", "bindsuccess", Boolean.valueOf(zBindService));
        return zBindService;
    }

    public static boolean b() {
        if (!f10964g) {
            ph.e.f("AnalyticsMgr", "Please call init() before call other method");
        }
        return f10964g;
    }

    public static void c(RemoteException remoteException) {
        Map<String, String> map;
        ph.e.l("AnalyticsMgr", remoteException, new Object[0]);
        if (remoteException instanceof DeadObjectException) {
            ph.e.f("AnalyticsMgr", "[restart]");
            try {
                if (f10966i) {
                    f10966i = false;
                    e();
                    ph.e.j("AnalyticsMgr", "call Remote init start...");
                    try {
                        f10959b.initUT();
                    } catch (Throwable th2) {
                        ph.e.i("AnalyticsMgr", "initut error", th2);
                        e();
                        try {
                            f10959b.initUT();
                        } catch (Throwable th3) {
                            ph.e.i("AnalyticsMgr", "initut error", th3);
                        }
                    }
                    try {
                        fh.a.a().f52808h = true;
                    } catch (Exception unused) {
                    }
                    ph.e.j("AnalyticsMgr", "call Remote init end");
                    try {
                        f10959b.setRequestAuthInfo(f10970m, f10982y, f10967j, f10969l);
                    } catch (Throwable unused2) {
                    }
                    try {
                        f10959b.setChannel(f10968k);
                    } catch (Throwable unused3) {
                    }
                    try {
                        f10959b.setAppVersion(f10971n);
                    } catch (Throwable unused4) {
                    }
                    try {
                        f10959b.updateUserAccount(f10972o, f10973p, f10983z, f10974q);
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                    try {
                        f10959b.updateSessionProperties(f10977t);
                    } catch (Throwable unused5) {
                    }
                    if (f10975r) {
                        try {
                            f10959b.turnOnDebug();
                        } catch (Throwable unused6) {
                        }
                    }
                    boolean z12 = f10976s;
                    if (z12 && (map = f10978u) != null) {
                        try {
                            f10959b.setSessionProperties(map);
                        } catch (RemoteException e12) {
                            e12.printStackTrace();
                        }
                    } else if (z12) {
                        try {
                            f10959b.turnOffRealTimeDebug();
                        } catch (RemoteException e13) {
                            e13.printStackTrace();
                        }
                    }
                    synchronized (f10979v) {
                        int i12 = 0;
                        while (true) {
                            try {
                                List<b> list = f10979v;
                                if (i12 >= list.size()) {
                                    break;
                                }
                                b bVar = list.get(i12);
                                if (bVar != null) {
                                    try {
                                        String str = bVar.f10984a;
                                        String str2 = bVar.f10985b;
                                        MeasureSet measureSet = bVar.f10986c;
                                        DimensionSet dimensionSet = bVar.f10987d;
                                        boolean z13 = bVar.f10988e;
                                        try {
                                            ph.e.f("register stat event", "module", str, " monitorPoint: ", str2);
                                            f10959b.register4(str, str2, measureSet, dimensionSet, z13);
                                        } catch (RemoteException e14) {
                                            c(e14);
                                        }
                                    } catch (Throwable th5) {
                                        ph.e.i("AnalyticsMgr", "[RegisterTask.run]", th5);
                                    }
                                }
                                i12++;
                            } catch (Throwable th6) {
                                throw th6;
                            }
                        }
                    }
                    for (Map.Entry entry : f10980w.entrySet()) {
                        f((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            } catch (Throwable th7) {
                ph.e.i("AnalyticsMgr", "[restart]", th7);
            }
        }
    }

    public static synchronized void d(Application application) {
        try {
            if (!f10964g) {
                qh.a.a().getClass();
                ph.e.j("AnalyticsMgr", "[init] start sdk_version", "6.5.11.9");
                f10958a = application;
                HandlerThread handlerThread = new HandlerThread("Analytics_Client");
                f10960c = handlerThread;
                try {
                    handlerThread.start();
                } catch (Throwable th2) {
                    ph.e.i("AnalyticsMgr", "1", th2);
                }
                Looper looper = null;
                for (int i12 = 0; i12 < 3; i12++) {
                    try {
                        looper = f10960c.getLooper();
                        if (looper != null) {
                            break;
                        }
                        try {
                            Thread.sleep(10L);
                        } catch (Throwable th3) {
                            ph.e.i("AnalyticsMgr", "2", th3);
                        }
                    } catch (Throwable th4) {
                        ph.e.i("AnalyticsMgr", "3", th4);
                        e eVar = new e(looper);
                        f10961d = eVar;
                        eVar.postAtFrontOfQueue(new d());
                        f10964g = true;
                        ph.e.f("AnalyticsMgr", "外面init完成");
                        Boolean boolValueOf = Boolean.valueOf(f10964g);
                        qh.a.a().getClass();
                        ph.e.m("AnalyticsMgr", "isInit", boolValueOf, HianalyticsBaseData.SDK_VERSION, "6.5.11.9");
                    }
                    ph.e.m("AnalyticsMgr", "5", th);
                }
                e eVar2 = new e(looper);
                f10961d = eVar2;
                try {
                    eVar2.postAtFrontOfQueue(new d());
                } catch (Throwable th5) {
                    ph.e.i("AnalyticsMgr", "4", th5);
                }
                f10964g = true;
                ph.e.f("AnalyticsMgr", "外面init完成");
            }
        } catch (Throwable th6) {
            ph.e.m("AnalyticsMgr", "5", th6);
        }
        Boolean boolValueOf2 = Boolean.valueOf(f10964g);
        qh.a.a().getClass();
        ph.e.m("AnalyticsMgr", "isInit", boolValueOf2, HianalyticsBaseData.SDK_VERSION, "6.5.11.9");
    }

    public static void e() {
        f10965h = RunMode.Local;
        f10959b = new AnalyticsImp(f10958a);
        ph.e.m("AnalyticsMgr", "Start AppMonitor Service failed,AppMonitor run in local Mode...");
    }

    public static void f(String str, String str2) {
        if (b()) {
            if (ph.m.e(str) || str2 == null) {
                ph.e.i("AnalyticsMgr", "setGlobalProperty", "key is null or key is empty or value is null,please check it!");
            } else {
                f10980w.put(str, str2);
                f10961d.a(new i(str, str2));
            }
        }
    }

    public static void g(String str, String str2, String str3, String str4) {
        ph.e.j("AnalyticsMgr", "userNick", str, "userId", str2, CommonConstant.KEY_OPEN_ID, str3, "userSite", str4);
        if (b()) {
            f10961d.a(new com.alibaba.analytics.a(str, str2, str3, str4));
            f10972o = str;
            if (TextUtils.isEmpty(str2)) {
                f10973p = null;
                f10983z = null;
            } else if (!TextUtils.isEmpty(str3) || !str2.equals(f10973p)) {
                f10973p = str2;
                f10983z = str3;
            }
            f10974q = str4;
        }
    }
}
