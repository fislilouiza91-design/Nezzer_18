package com.aliexpress.android.aeflash.health;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.types.tracking.model.CarrierInfoItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.update.service.IUpdateService;
import com.aliexpress.service.app.BaseApplication;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean d = false;
    public static boolean e = false;
    public static int f = 1433600;
    public static int g = 1433600;

    @NotNull
    public static String h = "";
    public static int i;

    @NotNull
    public static List<String> j = kotlin.collections.r.g(new String[]{"PlaceOrderActivity", "PlaceOrderOneClickActivity", "PlaceOrderHalfScreenActivity", "PayPalCompatActivity", "VenmoHelperActivity", "AEGlobalPaymentActivity", "PayWebViewActivity", "AEGlobalPaymentResultActivity", "AEOneClickPaymentResultActivity", "AERePaymentActivity", "AEWalletBindCardActivity", "AEWalletBindCardPopupActivity", "AEWalletPopoverActivity"});
    public static long k = 1800;

    @Nullable
    public ScheduledThreadPoolExecutor a;

    @Nullable
    public ScheduledFuture<?> b;

    @Nullable
    public ScheduledFuture<?> c;

    /* JADX INFO: renamed from: com.aliexpress.android.aeflash.health.a$a, reason: collision with other inner class name */
    public static final class RunnableC0035a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final BackgroundKiller$startTask$1 a;

        public RunnableC0035a(@NotNull BackgroundKiller$startTask$1 backgroundKiller$startTask$1) {
            this.a = backgroundKiller$startTask$1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            EmptyList emptyList;
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1187215948")) {
                iSurgeon.surgeon$dispatch("-1187215948", new Object[]{this});
                return;
            }
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ISurgeon iSurgeon2 = $surgeonFlag;
                Map<String, String> mapA = InstrumentAPI.support(iSurgeon2, "211114427") ? (Map) iSurgeon2.surgeon$dispatch("211114427", new Object[]{this}) : z.a();
                if (mapA != null) {
                    linkedHashMap.putAll(mapA);
                }
                String str = (String) linkedHashMap.get("VmRSS");
                int i2 = str == null ? 0 : Integer.parseInt(kotlin.text.t.p(kotlin.text.t.p(str, "kB", InitSecurityBridge.BLANK_STRING), "KB", InitSecurityBridge.BLANK_STRING));
                String str2 = (String) linkedHashMap.get("VmSwap");
                if (str2 != null) {
                    i = Integer.parseInt(kotlin.text.t.p(kotlin.text.t.p(str2, "kB", InitSecurityBridge.BLANK_STRING), "KB", InitSecurityBridge.BLANK_STRING));
                }
                List activities = BaseApplication.getActivities();
                if (activities == null) {
                    emptyList = null;
                } else {
                    List list = activities;
                    EmptyList arrayList = new ArrayList(kotlin.collections.s.m(list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Activity) it.next()).getClass().getSimpleName());
                    }
                    emptyList = arrayList;
                }
                if (emptyList == null) {
                    emptyList = EmptyList.INSTANCE;
                }
                if (i2 + i > a.f) {
                    for (String str3 : (Iterable) emptyList) {
                        if (a.j.contains(str3)) {
                            kotlin.jvm.internal.i.l(str3, "meet page black condition ");
                            return;
                        }
                    }
                    boolean z = a.d;
                    this.a.invoke();
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
            }
        }
    }

    public static final class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1901417733")) {
                iSurgeon.surgeon$dispatch("-1901417733", new Object[0]);
                return;
            }
            try {
                List<Activity> activities = BaseApplication.getActivities();
                if (activities != null) {
                    for (Activity activity : activities) {
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                }
                Process.killProcess(Process.myPid());
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1188340063")) {
                iSurgeon.surgeon$dispatch("1188340063", new Object[]{this});
            } else if (a.d) {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.aeflash.health.b());
            }
        }
    }

    public static final class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final BackgroundKiller$startTaskInRepeatMode$1 a;

        @NotNull
        public final BackgroundKiller$startTaskInRepeatMode$2 b;

        public c(@NotNull BackgroundKiller$startTaskInRepeatMode$1 backgroundKiller$startTaskInRepeatMode$1, @NotNull BackgroundKiller$startTaskInRepeatMode$2 backgroundKiller$startTaskInRepeatMode$2) {
            this.a = backgroundKiller$startTaskInRepeatMode$1;
            this.b = backgroundKiller$startTaskInRepeatMode$2;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1555758360")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1555758360", new Object[]{this})).intValue();
            }
            try {
                File[] fileArrListFiles = new File("/proc/" + Process.myPid() + "/fd").listFiles();
                if (fileArrListFiles != null) {
                    return fileArrListFiles.length;
                }
                Result.constructor-impl(kotlin.l.a);
                return 0;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            EmptyList arrayList;
            boolean z;
            String string;
            Integer integer;
            int iIntValue;
            Integer integer2;
            Integer integer3;
            Integer integer4;
            Integer integer5;
            Integer integer6;
            boolean z2 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1238627183")) {
                iSurgeon.surgeon$dispatch("1238627183", new Object[]{this});
                return;
            }
            try {
                BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                ISurgeon iSurgeon2 = $surgeonFlag;
                Map<String, String> mapA = InstrumentAPI.support(iSurgeon2, "-2129221216") ? (Map) iSurgeon2.surgeon$dispatch("-2129221216", new Object[]{this}) : z.a();
                if (mapA != null) {
                    linkedHashMap2.putAll(mapA);
                    kotlin.l lVar = kotlin.l.a;
                }
                String str = (String) linkedHashMap2.get("VmRSS");
                int i = str == null ? 0 : Integer.parseInt(kotlin.text.t.p(kotlin.text.t.p(str, "kB", InitSecurityBridge.BLANK_STRING), "KB", InitSecurityBridge.BLANK_STRING));
                String str2 = (String) linkedHashMap2.get("VmSwap");
                int i2 = str2 == null ? 0 : Integer.parseInt(kotlin.text.t.p(kotlin.text.t.p(str2, "kB", InitSecurityBridge.BLANK_STRING), "KB", InitSecurityBridge.BLANK_STRING));
                String str3 = (String) linkedHashMap2.get("VmSize");
                int i3 = str3 == null ? 0 : Integer.parseInt(kotlin.text.t.p(kotlin.text.t.p(str3, "kB", InitSecurityBridge.BLANK_STRING), "KB", InitSecurityBridge.BLANK_STRING));
                List activities = BaseApplication.getActivities();
                Integer integer7 = null;
                if (activities == null) {
                    arrayList = null;
                } else {
                    List list = activities;
                    arrayList = new ArrayList(kotlin.collections.s.m(list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Activity) it.next()).getClass().getSimpleName());
                    }
                }
                if (arrayList == null) {
                    arrayList = EmptyList.INSTANCE;
                }
                String strA = p.a.a();
                int i4 = a.g;
                if (TextUtils.isEmpty(a.h)) {
                    z = false;
                } else {
                    try {
                        JSONObject object = JSON.parseObject(a.h);
                        IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
                        if (serviceInstance == null || (string = Integer.valueOf(serviceInstance.getDeviceLevel()).toString()) == null) {
                            string = "0";
                        }
                        long jB = dh0.t.b(baseInitApplication);
                        if (jB <= 2097152) {
                            JSONObject jSONObject = object.getJSONObject("2");
                            if (jSONObject == null) {
                                integer6 = null;
                            } else {
                                integer6 = jSONObject.getInteger(string);
                                if (integer6 == null) {
                                    integer6 = jSONObject.getInteger("0");
                                }
                            }
                            iIntValue = integer6 == null ? a.g : integer6.intValue();
                        } else if (jB <= 4194304) {
                            JSONObject jSONObject2 = object.getJSONObject(CarrierInfoItem.ACTION_NAV);
                            if (jSONObject2 == null) {
                                integer4 = null;
                            } else {
                                integer4 = jSONObject2.getInteger(string);
                                if (integer4 == null) {
                                    integer4 = jSONObject2.getInteger("0");
                                }
                            }
                            iIntValue = integer4 == null ? a.g : integer4.intValue();
                        } else if (jB <= 6291456) {
                            JSONObject jSONObject3 = object.getJSONObject("6");
                            if (jSONObject3 == null) {
                                integer3 = null;
                            } else {
                                integer3 = jSONObject3.getInteger(string);
                                if (integer3 == null) {
                                    integer3 = jSONObject3.getInteger("0");
                                }
                            }
                            iIntValue = integer3 == null ? a.g : integer3.intValue();
                        } else if (jB <= 8388608) {
                            JSONObject jSONObject4 = object.getJSONObject("8");
                            if (jSONObject4 == null) {
                                integer2 = null;
                            } else {
                                integer2 = jSONObject4.getInteger(string);
                                if (integer2 == null) {
                                    integer2 = jSONObject4.getInteger("0");
                                }
                            }
                            iIntValue = integer2 == null ? a.g : integer2.intValue();
                        } else {
                            JSONObject jSONObject5 = object.getJSONObject("0");
                            if (jSONObject5 == null) {
                                integer = null;
                            } else {
                                integer = jSONObject5.getInteger(string);
                                if (integer == null) {
                                    integer = jSONObject5.getInteger("0");
                                }
                            }
                            iIntValue = integer == null ? a.g : integer.intValue();
                        }
                        i4 = iIntValue;
                        if ("armeabi-v7a".equals(strA)) {
                            JSONObject jSONObject6 = object.getJSONObject("cpu32");
                            if (jSONObject6 != null) {
                                integer7 = jSONObject6.getInteger("0");
                            }
                            int iIntValue2 = integer7 == null ? i4 : integer7.intValue();
                            JSONObject jSONObject7 = object.getJSONObject("cpu32");
                            int iIntValue3 = Integer.MAX_VALUE;
                            if (jSONObject7 != null && (integer5 = jSONObject7.getInteger("vm")) != null) {
                                iIntValue3 = integer5.intValue();
                            }
                            z = i + i2 > iIntValue2 || i3 > iIntValue3;
                        } else {
                            z = false;
                        }
                        try {
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th) {
                            th = th;
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z = false;
                    }
                }
                if (a.i != 0) {
                    int iA = a();
                    if (iA > a.i) {
                        linkedHashMap.put("fd_flag", "1");
                        z2 = true;
                    }
                    linkedHashMap.put("fd_size", String.valueOf(iA));
                }
                if (i + i2 > i4 || z || z2) {
                    for (String str4 : (Iterable) arrayList) {
                        if (a.j.contains(str4)) {
                            kotlin.jvm.internal.i.l(str4, "meet page black condition ");
                            return;
                        }
                    }
                    boolean z3 = a.d;
                    invoke(linkedHashMap);
                } else {
                    invoke(linkedHashMap);
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th3) {
                obj = Result.constructor-impl(kotlin.g.a(th3));
            }
            Throwable th4 = Result.exceptionOrNull-impl(obj);
            if (th4 != null) {
                th4.printStackTrace();
                kotlin.l lVar2 = kotlin.l.a;
            }
        }
    }

    public final void a(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592521273")) {
            iSurgeon.surgeon$dispatch("-592521273", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "configs");
        d = "true".equals(map.get("bkEnable"));
        String str = map.get("bkMemLimit");
        f = str == null ? 1433600 : Integer.parseInt(str);
        String str2 = map.get("bkFdLimit");
        i = str2 == null ? 0 : Integer.parseInt(str2);
        String str3 = map.get("bkPageBlack");
        List<String> listM = str3 == null ? null : kotlin.text.w.M(str3, new String[]{","}, 0, 6);
        if (listM == null) {
            listM = j;
        }
        j = listM;
        String str4 = map.get("bkDelayTime");
        k = str4 == null ? 1800L : Long.parseLong(str4);
        if ("armeabi-v7a".equals(p.a.a())) {
            String str5 = map.get("bkDelayTime32");
            Long lValueOf = str5 != null ? Long.valueOf(Long.parseLong(str5)) : null;
            k = lValueOf == null ? k : lValueOf.longValue();
        }
        e = "true".equals(map.get("bkRepeat"));
        String str6 = map.get("bkRpMemLimit");
        g = str6 != null ? Integer.parseInt(str6) : 1433600;
        String str7 = map.get("memoryLimitConfig");
        if (str7 == null) {
            str7 = InitSecurityBridge.BLANK_STRING;
        }
        h = str7;
    }

    public final void b(@NotNull ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842353402")) {
            iSurgeon.surgeon$dispatch("842353402", new Object[]{this, scheduledThreadPoolExecutor});
        } else {
            kotlin.jvm.internal.i.f(scheduledThreadPoolExecutor, "executor");
            this.a = scheduledThreadPoolExecutor;
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.aliexpress.android.aeflash.health.BackgroundKiller$startTaskInRepeatMode$1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.aeflash.health.BackgroundKiller$startTaskInRepeatMode$2] */
    public final void c() {
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009594772")) {
            iSurgeon.surgeon$dispatch("2009594772", new Object[]{this});
            return;
        }
        if (d) {
            if (!e) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1394150746")) {
                    iSurgeon2.surgeon$dispatch("1394150746", new Object[]{this});
                    return;
                }
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.a;
                if (scheduledThreadPoolExecutor == null) {
                    return;
                }
                scheduledThreadPoolExecutor.execute(new RunnableC0035a(new BackgroundKiller$startTask$1(this)));
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "762294775")) {
                iSurgeon3.surgeon$dispatch("762294775", new Object[]{this});
                return;
            }
            ScheduledFuture<?> scheduledFuture = this.b;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = this.a;
            if (scheduledThreadPoolExecutor2 == null) {
                scheduledFutureScheduleAtFixedRate = null;
            } else {
                c cVar = new c(new kv1.l<Map<String, String>, kotlin.l>() { // from class: com.aliexpress.android.aeflash.health.BackgroundKiller$startTaskInRepeatMode$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull Map<String, String> map) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1873901977")) {
                            iSurgeon4.surgeon$dispatch("-1873901977", new Object[]{this, map});
                            return;
                        }
                        kotlin.jvm.internal.i.f(map, "it");
                        if (a.d) {
                            map.put("task_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = this.a;
                            if (scheduledThreadPoolExecutor3 == null) {
                                return;
                            }
                            scheduledThreadPoolExecutor3.execute(new HealthWatcher.a("bk_condition", map));
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Map<String, String>) obj);
                        return kotlin.l.a;
                    }
                }, new kv1.l<Map<String, String>, kotlin.l>() { // from class: com.aliexpress.android.aeflash.health.BackgroundKiller$startTaskInRepeatMode$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull Map<String, String> map) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-912287960")) {
                            iSurgeon4.surgeon$dispatch("-912287960", new Object[]{this, map});
                            return;
                        }
                        kotlin.jvm.internal.i.f(map, "it");
                        if (a.d) {
                            map.put("task_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = this.a;
                            if (scheduledThreadPoolExecutor3 != null) {
                                scheduledThreadPoolExecutor3.execute(new HealthWatcher.a("bk_kill", map));
                            }
                            ScheduledFuture<?> scheduledFuture2 = this.c;
                            if (scheduledFuture2 != null) {
                                scheduledFuture2.cancel(false);
                            }
                            a aVar = this;
                            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor4 = aVar.a;
                            aVar.c = scheduledThreadPoolExecutor4 == null ? null : scheduledThreadPoolExecutor4.schedule(new a.b(), 5L, TimeUnit.SECONDS);
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Map<String, String>) obj);
                        return kotlin.l.a;
                    }
                });
                long j2 = k;
                scheduledFutureScheduleAtFixedRate = scheduledThreadPoolExecutor2.scheduleAtFixedRate(cVar, j2, j2, TimeUnit.SECONDS);
            }
            this.b = scheduledFutureScheduleAtFixedRate;
        }
    }

    public final void d() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657212065")) {
            iSurgeon.surgeon$dispatch("-1657212065", new Object[]{this});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1504783631")) {
                iSurgeon2.surgeon$dispatch("1504783631", new Object[]{this});
            } else {
                ScheduledFuture<?> scheduledFuture = this.b;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledFuture<?> scheduledFuture2 = this.c;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                }
                this.b = null;
                this.c = null;
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }
}
