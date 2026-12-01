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
import androidx.p004work.WorkRequest;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.appmonitor.offline.TempEvent;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AnalyticsMgr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f8851a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static IAnalytics f8852b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HandlerThread f8853c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static e f8854d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f8857g = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f8855e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f8856f = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static RunMode f8858h = RunMode.Service;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f8859i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f8860j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f8861k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f8862l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f8863m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f8864n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f8865o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f8866p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f8867q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f8868r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f8869s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Map<String, String> f8870t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Map<String, String> f8871u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final List<b> f8872v = com.aliexpress.android.aesearch.category.module.categorynav.d.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ConcurrentHashMap f8873w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f8874x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f8875y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static String f8876z = null;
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
            if (RunMode.Service == AnalyticsMgr.f8858h) {
                IAnalytics iAnalyticsAsInterface = IAnalytics.Stub.asInterface(iBinder);
                AnalyticsMgr.f8852b = iAnalyticsAsInterface;
                ph.e.j("AnalyticsMgr", "onServiceConnected iAnalytics", iAnalyticsAsInterface);
            }
            Object obj = AnalyticsMgr.f8855e;
            synchronized (obj) {
                obj.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            ph.e.f("AnalyticsMgr", "[onServiceDisconnected]");
            Object obj = AnalyticsMgr.f8855e;
            synchronized (obj) {
                obj.notifyAll();
            }
            AnalyticsMgr.f8859i = true;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f8877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f8878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MeasureSet f8879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public DimensionSet f8880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f8881e;
    }

    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (AnalyticsMgr.f8874x) {
                    ph.e.j("AnalyticsMgr", "delay 30 sec to wait the Remote service connected,waiting...");
                    Object obj = AnalyticsMgr.f8855e;
                    synchronized (obj) {
                        try {
                            obj.wait(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
                if (AnalyticsMgr.f8852b == null) {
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
                synchronized (AnalyticsMgr.f8856f) {
                    String strC = ph.a.c(AnalyticsMgr.f8851a.getApplicationContext(), "UTANALYTICS_REMOTE_SERVICE_DELAY_SECOND");
                    int i10 = AnalyticsMgr.A;
                    if (i10 < 0 || i10 > 30) {
                        i10 = 10;
                    }
                    if (!TextUtils.isEmpty(strC)) {
                        try {
                            int iIntValue = Integer.valueOf(strC).intValue();
                            if (iIntValue >= 0 && iIntValue <= 30) {
                                i10 = iIntValue;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (i10 > 0) {
                        ph.e.j("AnalyticsMgr", "delay " + i10 + " second to start service,waiting...");
                        try {
                            AnalyticsMgr.f8856f.wait(i10 * 1000);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
                boolean zA = AnalyticsMgr.a();
                AnalyticsMgr.f8874x = zA;
                ph.e.j("AnalyticsMgr", "isBindSuccess", Boolean.valueOf(zA));
                AnalyticsMgr.f8854d.postAtFrontOfQueue(new c());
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
        if (f8851a == null) {
            return false;
        }
        if (f8858h == RunMode.Service) {
            zBindService = f8851a.getApplicationContext().bindService(new Intent(f8851a.getApplicationContext(), (Class<?>) AnalyticsService.class), B, 1);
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
        if (!f8857g) {
            ph.e.f("AnalyticsMgr", "Please call init() before call other method");
        }
        return f8857g;
    }

    public static void c(RemoteException remoteException) {
        Map<String, String> map;
        ph.e.l("AnalyticsMgr", remoteException, new Object[0]);
        if (remoteException instanceof DeadObjectException) {
            ph.e.f("AnalyticsMgr", "[restart]");
            try {
                if (f8859i) {
                    f8859i = false;
                    e();
                    ph.e.j("AnalyticsMgr", "call Remote init start...");
                    try {
                        f8852b.initUT();
                    } catch (Throwable th2) {
                        ph.e.i("AnalyticsMgr", "initut error", th2);
                        e();
                        try {
                            f8852b.initUT();
                        } catch (Throwable th3) {
                            ph.e.i("AnalyticsMgr", "initut error", th3);
                        }
                    }
                    try {
                        fh.a.a().f13356h = true;
                    } catch (Exception unused) {
                    }
                    ph.e.j("AnalyticsMgr", "call Remote init end");
                    try {
                        f8852b.setRequestAuthInfo(f8863m, f8875y, f8860j, f8862l);
                    } catch (Throwable unused2) {
                    }
                    try {
                        f8852b.setChannel(f8861k);
                    } catch (Throwable unused3) {
                    }
                    try {
                        f8852b.setAppVersion(f8864n);
                    } catch (Throwable unused4) {
                    }
                    try {
                        f8852b.updateUserAccount(f8865o, f8866p, f8876z, f8867q);
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                    try {
                        f8852b.updateSessionProperties(f8870t);
                    } catch (Throwable unused5) {
                    }
                    if (f8868r) {
                        try {
                            f8852b.turnOnDebug();
                        } catch (Throwable unused6) {
                        }
                    }
                    boolean z10 = f8869s;
                    if (z10 && (map = f8871u) != null) {
                        try {
                            f8852b.setSessionProperties(map);
                        } catch (RemoteException e10) {
                            e10.printStackTrace();
                        }
                    } else if (z10) {
                        try {
                            f8852b.turnOffRealTimeDebug();
                        } catch (RemoteException e11) {
                            e11.printStackTrace();
                        }
                    }
                    synchronized (f8872v) {
                        int i10 = 0;
                        while (true) {
                            try {
                                List<b> list = f8872v;
                                if (i10 >= list.size()) {
                                    break;
                                }
                                b bVar = list.get(i10);
                                if (bVar != null) {
                                    try {
                                        String str = bVar.f8877a;
                                        String str2 = bVar.f8878b;
                                        MeasureSet measureSet = bVar.f8879c;
                                        DimensionSet dimensionSet = bVar.f8880d;
                                        boolean z11 = bVar.f8881e;
                                        try {
                                            ph.e.f("register stat event", TempEvent.TAG_MODULE, str, " monitorPoint: ", str2);
                                            f8852b.register4(str, str2, measureSet, dimensionSet, z11);
                                        } catch (RemoteException e12) {
                                            c(e12);
                                        }
                                    } catch (Throwable th5) {
                                        ph.e.i("AnalyticsMgr", "[RegisterTask.run]", th5);
                                    }
                                }
                                i10++;
                            } catch (Throwable th6) {
                                throw th6;
                            }
                        }
                    }
                    for (Map.Entry entry : f8873w.entrySet()) {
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
            if (!f8857g) {
                qh.a.a().getClass();
                ph.e.j("AnalyticsMgr", "[init] start sdk_version", "6.5.11.9");
                f8851a = application;
                HandlerThread handlerThread = new HandlerThread("Analytics_Client");
                f8853c = handlerThread;
                try {
                    handlerThread.start();
                } catch (Throwable th2) {
                    ph.e.i("AnalyticsMgr", "1", th2);
                }
                Looper looper = null;
                for (int i10 = 0; i10 < 3; i10++) {
                    try {
                        looper = f8853c.getLooper();
                        if (looper != null) {
                            break;
                        }
                        try {
                            Thread.sleep(10L);
                        } catch (Throwable th3) {
                            ph.e.i("AnalyticsMgr", "2", th3);
                        }
                    } catch (Throwable th4) {
                        ph.e.i("AnalyticsMgr", Log.DEFAULT_PRIORITY, th4);
                        e eVar = new e(looper);
                        f8854d = eVar;
                        eVar.postAtFrontOfQueue(new d());
                        f8857g = true;
                        ph.e.f("AnalyticsMgr", "外面init完成");
                        Boolean boolValueOf = Boolean.valueOf(f8857g);
                        qh.a.a().getClass();
                        ph.e.m("AnalyticsMgr", "isInit", boolValueOf, "sdk_version", "6.5.11.9");
                    }
                    ph.e.m("AnalyticsMgr", "5", th);
                }
                e eVar2 = new e(looper);
                f8854d = eVar2;
                try {
                    eVar2.postAtFrontOfQueue(new d());
                } catch (Throwable th5) {
                    ph.e.i("AnalyticsMgr", "4", th5);
                }
                f8857g = true;
                ph.e.f("AnalyticsMgr", "外面init完成");
            }
        } catch (Throwable th6) {
            ph.e.m("AnalyticsMgr", "5", th6);
        }
        Boolean boolValueOf2 = Boolean.valueOf(f8857g);
        qh.a.a().getClass();
        ph.e.m("AnalyticsMgr", "isInit", boolValueOf2, "sdk_version", "6.5.11.9");
    }

    public static void e() {
        f8858h = RunMode.Local;
        f8852b = new AnalyticsImp(f8851a);
        ph.e.m("AnalyticsMgr", "Start AppMonitor Service failed,AppMonitor run in local Mode...");
    }

    public static void f(String str, String str2) {
        if (b()) {
            if (ph.m.e(str) || str2 == null) {
                ph.e.i("AnalyticsMgr", "setGlobalProperty", "key is null or key is empty or value is null,please check it!");
            } else {
                f8873w.put(str, str2);
                f8854d.a(new i(str, str2));
            }
        }
    }

    public static void g(String str, String str2, String str3, String str4) {
        ph.e.j("AnalyticsMgr", "userNick", str, "userId", str2, "openId", str3, "userSite", str4);
        if (b()) {
            f8854d.a(new com.alibaba.analytics.a(str, str2, str3, str4));
            f8865o = str;
            if (TextUtils.isEmpty(str2)) {
                f8866p = null;
                f8876z = null;
            } else if (!TextUtils.isEmpty(str3) || !str2.equals(f8866p)) {
                f8866p = str2;
                f8876z = str3;
            }
            f8867q = str4;
        }
    }
}
