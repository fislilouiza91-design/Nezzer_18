package com.aliexpress.turtle;

import android.app.Activity;
import android.app.ActivityThreadProxy;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.widget.Toast;
import anet.channel.session.h;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.fastjson.JSON;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import com.aliexpress.turtle.base.pojo.ActivityManagerFixStrategy;
import com.aliexpress.turtle.base.pojo.ActivityStackStrategy;
import com.aliexpress.turtle.base.pojo.AopStrategy;
import com.aliexpress.turtle.base.pojo.CrashStrategy;
import com.aliexpress.turtle.base.pojo.EmasStatStrategy;
import com.aliexpress.turtle.base.pojo.LperfStatStrategy;
import com.aliexpress.turtle.base.pojo.MemoryStrategy;
import com.aliexpress.turtle.base.pojo.ThreadExceptionStrategy;
import com.aliexpress.turtle.base.pojo.WindowCallbackFixStrategy;
import com.aliexpress.turtle.base.util.TraceTime;
import com.aliexpress.turtle.perf.pojo.OnceTime;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.play.core.splitinstall.internal.e0;
import com.google.android.play.core.splitinstall.internal.i0;
import dh0.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import q71.c;
import q71.d;
import q71.e;
import q71.f;
import q71.g;
import q71.i;
import s71.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Tshell {
    private static final String TAG = "Tshell";
    private static boolean sInitialized = false;
    private static volatile Tshell sInstance;
    private static final Object sLock = new Object();
    private static Handler sMainHandler = new Handler(Looper.getMainLooper());
    private static final boolean DEBUG = false;
    private static LinkedList<Activity> sActivityList = new LinkedList<>();

    public static class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Tshell.sActivityList.add(activity);
            b.b().getClass();
            b.g(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Tshell.sActivityList.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            b.b().getClass();
            b.l(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            b.b().getClass();
            b.o(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    private Tshell() {
    }

    private static void checkInitialized() {
        if (!sInitialized) {
            throw new TshellInitializedError("You must invoke initialize() first");
        }
    }

    public static Tshell getInstance() {
        checkInitialized();
        if (sInstance == null) {
            synchronized (Tshell.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new Tshell();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public static void initialize(Application application, HashMap<String, String> map) {
        boolean z = DEBUG;
        if (z) {
            Objects.toString(application);
            u.c(application.getApplicationContext());
            Process.myPid();
        }
        if (sInitialized) {
            return;
        }
        synchronized (sLock) {
            try {
                if (!sInitialized) {
                    TraceTime.TimeRecord timeRecordA = z ? TraceTime.a("Tshell.initialize") : null;
                    initializeImpl(application, map);
                    if (z) {
                        TraceTime.b(timeRecordA);
                    }
                    sInitialized = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void initializeImpl(Application application, HashMap<String, String> map) {
        int motuLogCount;
        try {
            boolean z = DEBUG;
            if (z) {
                Objects.toString(application);
                u.c(application.getApplicationContext());
                Process.myPid();
            }
            z51.a.b(4);
            g.a().a = application;
            g.a().b = map;
            TraceTime.TimeRecord timeRecordA = z ? TraceTime.a("TSharedPreferences") : null;
            i.a();
            if (z) {
                TraceTime.b(timeRecordA);
            }
            if (z) {
                timeRecordA = TraceTime.a("registerActivityLifecycleCallbacks");
            }
            if (application != null && !e0.d) {
                application.registerActivityLifecycleCallbacks(new a());
            }
            if (z) {
                TraceTime.b(timeRecordA);
            }
            if (z) {
                timeRecordA = TraceTime.a("StrategyManager");
            }
            f.f();
            if (z) {
                TraceTime.b(timeRecordA);
            }
            if (z) {
                timeRecordA = TraceTime.a("hookInstrumentation");
            }
            if (!e0.a) {
                try {
                    LperfStatStrategy lperfStatStrategyE = f.f().e();
                    t71.a.a = lperfStatStrategyE;
                    if (lperfStatStrategyE == null) {
                        int i = Build.VERSION.SDK_INT;
                        if (i < 28 || i <= 30) {
                            t71.a.c();
                        }
                    } else if (lperfStatStrategyE.isEnabled() && t71.a.a.isSdkVersionEnabled(Build.VERSION.SDK_INT)) {
                        t71.a.c();
                    }
                } catch (Throwable unused) {
                }
            }
            boolean z2 = DEBUG;
            if (z2) {
                TraceTime.b(timeRecordA);
            }
            if (z2) {
                timeRecordA = TraceTime.a("hookActivityManager");
            }
            if (!e0.b) {
                f.f().getClass();
                if (Build.VERSION.SDK_INT <= 30) {
                    t71.a.b();
                }
            }
            if (z2) {
                TraceTime.b(timeRecordA);
            }
            if (z2) {
                timeRecordA = TraceTime.a("hookActivityThreadHandler");
            }
            if (!e0.c) {
                ActivityThreadProxy.getInstance().hookActivityThreadHandler();
            }
            if (z2) {
                TraceTime.b(timeRecordA);
            }
            if (z2) {
                timeRecordA = TraceTime.a("PerfStat.initialize");
            }
            if (!e0.d) {
                b.b().getClass();
                b.c();
            }
            if (z2) {
                TraceTime.b(timeRecordA);
            }
            if (z2) {
                timeRecordA = TraceTime.a("CrashInfoStat.initialize");
            }
            if (!e0.e) {
                try {
                    CrashStrategy crashStrategyB = f.f().b();
                    if (crashStrategyB != null && crashStrategyB.isEnabled()) {
                        if (crashStrategyB.isStatUCCrashInfo()) {
                            com.aliexpress.turtle.base.util.a.c();
                        }
                        if (crashStrategyB.isEnabledControl() && (motuLogCount = crashStrategyB.getMotuLogCount()) > 1) {
                            com.aliexpress.turtle.base.util.a.a(motuLogCount);
                        }
                        if (crashStrategyB.isStatMotuCrashInfo()) {
                            com.aliexpress.turtle.base.util.a.b();
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            boolean z3 = DEBUG;
            if (z3) {
                TraceTime.b(timeRecordA);
            }
            if (z3) {
                Objects.toString(application);
                u.c(application.getApplicationContext());
                Process.myPid();
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public void addBlackPage(String str) {
        b.b().getClass();
        b.a(str);
    }

    public void addComplexPage(String str) {
        b.b().getClass();
        u71.a.a().c.add(str);
    }

    public void addWhitePage(String str) {
        b.b().getClass();
        u71.a.a().b.add(str);
    }

    public void dump() {
        OnceTime onceTime;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        b.b().getClass();
        u71.a aVarA = u71.a.a();
        aVarA.getClass();
        l.e("PageList", "PageList dump", new Object[0]);
        ArrayList arrayList = aVarA.a;
        if (arrayList != null) {
            l.e("PageList", "blackList：" + arrayList.toString(), new Object[0]);
        }
        s71.a aVar = s71.a.i;
        aVar.getClass();
        boolean zD = t71.a.d();
        LinkedHashMap linkedHashMap = s71.a.h;
        OnceTime onceTime2 = null;
        if (!zD) {
            String str7 = "activityOnVisibleTime";
            String str8 = "GlobalLperfStats";
            l.j(str8, "normalStatDump", new Object[0]);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (linkedHashMap != null) {
                linkedHashMap2.put("processStartTime", linkedHashMap.get("processStartTime"));
                linkedHashMap2.put("applicationInitTime", linkedHashMap.get("applicationInitTime"));
                linkedHashMap2.put("applicationAttachContextStartTime", linkedHashMap.get("applicationAttachContextStartTime"));
                linkedHashMap2.put("applicationAttachContextEndTime", linkedHashMap.get("applicationAttachContextEndTime"));
                linkedHashMap2.put("applicationOnCreateStartTime", linkedHashMap.get("applicationOnCreateStartTime"));
                linkedHashMap2.put("applicationOnCreateEndTime", linkedHashMap.get("applicationOnCreateEndTime"));
                linkedHashMap2.put("activityOnCreateTime", linkedHashMap.get("activityOnCreateTime"));
                linkedHashMap2.put("activityOnStartTime", linkedHashMap.get("activityOnStartTime"));
                linkedHashMap2.put("activityOnResumeTime", linkedHashMap.get("activityOnResumeTime"));
                linkedHashMap2.put("activityOnDrawTime", linkedHashMap.get("activityOnDrawTime"));
                linkedHashMap2.put(str7, linkedHashMap.get(str7));
                linkedHashMap2.put("activityOnInteractiveTime", linkedHashMap.get("activityOnInteractiveTime"));
            }
            Iterator it = linkedHashMap2.values().iterator();
            while (it.hasNext()) {
                OnceTime onceTime3 = (OnceTime) it.next();
                if (onceTime3 == null) {
                    onceTime = onceTime3;
                    str = str8;
                } else if (onceTime2 != null) {
                    long time = onceTime3.getTime() - onceTime2.getTime();
                    StringBuilder sb = new StringBuilder();
                    onceTime = onceTime3;
                    sb.append(onceTime.toString());
                    sb.append(", neighborInterval:");
                    sb.append(time);
                    sb.append("ms");
                    str = str8;
                    l.e(str, sb.toString(), new Object[0]);
                } else {
                    onceTime = onceTime3;
                    str = str8;
                    l.e(str, onceTime.toString(), new Object[0]);
                }
                str8 = str;
                it = it;
                onceTime2 = onceTime;
                str7 = str7;
            }
            String str9 = str7;
            String str10 = str8;
            String strA = s71.a.a();
            String str11 = aVar.a;
            l.c(str10, "Application ColdStart Process.start<->Activity.onInteractive total cost:" + s71.a.c("processStartTime", "activityOnInteractiveTime") + "ms", new Object[0]);
            l.c(str10, "Application Application.<init><->Activity.onInteractive total cost:" + s71.a.c("applicationInitTime", "activityOnInteractiveTime") + "ms", new Object[0]);
            l.j(str10, o.c(h.d(str10, o.c(h.d(str10, "Application Application.<init><->Activity.onResume total cost:" + s71.a.c("applicationInitTime", "activityOnResumeTime") + "ms", new Object[0], "Application ", strA), " total cost:", "applicationInitTime", "applicationOnCreateEndTime", "ms"), new Object[0], "Application ", strA), ".<init> cost:", "applicationInitTime", "applicationAttachContextStartTime", "ms"), new Object[0]);
            StringBuilder sb2 = new StringBuilder("Application ");
            sb2.append(strA);
            l.j(str10, o.c(sb2, ".attachBaseContext cost:", "applicationAttachContextStartTime", "applicationAttachContextEndTime", "ms"), new Object[0]);
            StringBuilder sb3 = new StringBuilder("Application ");
            sb3.append(strA);
            l.j(str10, o.c(sb3, ".onCreate cost:", "applicationOnCreateStartTime", "applicationOnCreateEndTime", "ms"), new Object[0]);
            StringBuilder sb4 = new StringBuilder("Activity ");
            sb4.append(str11);
            StringBuilder sbD = h.d(str10, o.c(sb4, " total cost:", "applicationOnCreateEndTime", "activityOnInteractiveTime", "ms"), new Object[0], "Activity ", str11);
            com.lazada.msg.ui.component.translationpanel.i.b(sbD, " ", strA, ".onCreateEnd<->", str11);
            l.c(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(h.d(str10, o.c(sbD, ".onCreate cost:", "applicationOnCreateEndTime", "activityOnCreateTime", "ms"), new Object[0], "Activity ", str11), ".onCreate<->.onStart cost:", "activityOnCreateTime", "activityOnStartTime", "ms"), new Object[0], "Activity ", str11), ".onStart<->.onResume cost:", "activityOnStartTime", "activityOnResumeTime", "ms"), new Object[0], "Activity ", str11), ".onCreate<->.onResume cost:", "activityOnCreateTime", "activityOnResumeTime", "ms"), new Object[0], "Activity ", str11), ".onResume<->.onDraw cost:", "activityOnResumeTime", "activityOnDrawTime", "ms"), new Object[0], "Activity ", str11), ".onDraw<->.onVisible cost:", "activityOnDrawTime", str9, "ms"), new Object[0], "Activity ", str11), ".onResume<->.onVisible cost:", "activityOnResumeTime", str9, "ms"), new Object[0], "Activity ", str11), ".onCreate<->.onVisible cost:", "activityOnCreateTime", str9, "ms"), new Object[0], "Activity ", str11), ".onVisible<->.onInteractive cost:", str9, "activityOnInteractiveTime", "ms"), new Object[0], "Activity ", str11), ".onResume<->.onInteractive cost:", "activityOnResumeTime", "activityOnInteractiveTime", "ms"), new Object[0], "Activity ", str11), ".onCreate<->.onInteractive cost:", "activityOnCreateTime", "activityOnInteractiveTime", "ms"), new Object[0]);
            return;
        }
        l.j("GlobalLperfStats", "hookStatDump", new Object[0]);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        String str12 = "activityOnStartEndTime";
        String str13 = "GlobalLperfStats";
        String str14 = "activityOnStartStartTime";
        String str15 = "ms";
        if (linkedHashMap != null) {
            linkedHashMap3.put("processStartTime", linkedHashMap.get("processStartTime"));
            linkedHashMap3.put("applicationInitTime", linkedHashMap.get("applicationInitTime"));
            linkedHashMap3.put("applicationAttachContextStartTime", linkedHashMap.get("applicationAttachContextStartTime"));
            linkedHashMap3.put("applicationAttachContextEndTime", linkedHashMap.get("applicationAttachContextEndTime"));
            linkedHashMap3.put("applicationOnCreateStartTime", linkedHashMap.get("applicationOnCreateStartTime"));
            linkedHashMap3.put("applicationOnCreateEndTime", linkedHashMap.get("applicationOnCreateEndTime"));
            linkedHashMap3.put("activityInitTime", linkedHashMap.get("activityInitTime"));
            linkedHashMap3.put("activityOnCreateStartTime", linkedHashMap.get("activityOnCreateStartTime"));
            linkedHashMap3.put("activityOnCreateEndTime", linkedHashMap.get("activityOnCreateEndTime"));
            linkedHashMap3.put("activityOnStartStartTime", linkedHashMap.get("activityOnStartStartTime"));
            linkedHashMap3.put("activityOnStartEndTime", linkedHashMap.get("activityOnStartEndTime"));
            linkedHashMap3.put("activityOnResumeStartTime", linkedHashMap.get("activityOnResumeStartTime"));
            linkedHashMap3.put("activityOnDrawTime", linkedHashMap.get("activityOnDrawTime"));
            str2 = "activityOnResumeEndTime";
            linkedHashMap3.put(str2, linkedHashMap.get(str2));
            str3 = "activityOnVisibleTime";
            linkedHashMap3.put(str3, linkedHashMap.get(str3));
            str4 = "activityOnInteractiveTime";
            linkedHashMap3.put(str4, linkedHashMap.get(str4));
        } else {
            str2 = "activityOnResumeEndTime";
            str3 = "activityOnVisibleTime";
            str4 = "activityOnInteractiveTime";
        }
        Iterator it2 = linkedHashMap3.values().iterator();
        while (it2.hasNext()) {
            OnceTime onceTime4 = (OnceTime) it2.next();
            if (onceTime4 != null) {
                if (onceTime2 != null) {
                    long time2 = onceTime4.getTime() - onceTime2.getTime();
                    onceTime2 = onceTime4;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(onceTime2.toString());
                    sb5.append(", neighborInterval:");
                    sb5.append(time2);
                    str6 = str15;
                    sb5.append(str6);
                    str5 = str13;
                    l.e(str5, sb5.toString(), new Object[0]);
                } else {
                    str12 = str12;
                    it2 = it2;
                    onceTime2 = onceTime4;
                    str3 = str3;
                    str5 = str13;
                    str6 = str15;
                    l.e(str5, onceTime2.toString(), new Object[0]);
                }
                str15 = str6;
                str14 = str14;
                str12 = str12;
                str3 = str3;
                it2 = it2;
                str13 = str5;
            } else {
                onceTime2 = onceTime4;
                str5 = str13;
                str6 = str15;
            }
            str15 = str6;
            str14 = str14;
            str12 = str12;
            str3 = str3;
            it2 = it2;
            str13 = str5;
        }
        String str16 = str12;
        String str17 = str3;
        String str18 = str13;
        String str19 = str15;
        String strA2 = s71.a.a();
        String str20 = aVar.a;
        l.c(str18, "Application ColdStart Process.start<->Activity.onInteractive total cost:" + s71.a.c("processStartTime", str4) + str19, new Object[0]);
        l.c(str18, "Application Application.<init><->Activity.onInteractive total cost:" + s71.a.c("applicationInitTime", str4) + str19, new Object[0]);
        l.j(str18, o.c(h.d(str18, o.c(h.d(str18, "Application Application.<init><->Activity.onResumeEnd total cost:" + s71.a.c("applicationInitTime", str2) + str19, new Object[0], "Application ", strA2), " total cost:", "applicationInitTime", "applicationOnCreateEndTime", str19), new Object[0], "Application ", strA2), ".<init> cost:", "applicationInitTime", "applicationAttachContextStartTime", str19), new Object[0]);
        StringBuilder sb6 = new StringBuilder("Application ");
        sb6.append(strA2);
        String str21 = str2;
        l.j(str18, o.c(sb6, ".attachBaseContext cost:", "applicationAttachContextStartTime", "applicationAttachContextEndTime", str19), new Object[0]);
        StringBuilder sb7 = new StringBuilder("Application ");
        sb7.append(strA2);
        l.j(str18, o.c(sb7, ".onCreate cost:", "applicationOnCreateStartTime", "applicationOnCreateEndTime", str19), new Object[0]);
        StringBuilder sb8 = new StringBuilder("Activity ");
        sb8.append(str20);
        l.j(str18, o.c(h.d(str18, o.c(sb8, " total cost:", "activityInitTime", str4, str19), new Object[0], "Activity ", str20), ".<init> cost:", "activityInitTime", "activityOnCreateStartTime", str19), new Object[0]);
        StringBuilder sb9 = new StringBuilder("Activity ");
        sb9.append(str20);
        l.j(str18, o.c(sb9, ".onCreate cost:", "activityOnCreateStartTime", "activityOnCreateEndTime", str19), new Object[0]);
        StringBuilder sb10 = new StringBuilder("Activity ");
        sb10.append(str20);
        l.j(str18, o.c(sb10, ".onStart cost:", str14, str16, str19), new Object[0]);
        StringBuilder sb11 = new StringBuilder("Activity ");
        sb11.append(str20);
        l.j(str18, o.c(sb11, ".onResume cost:", "activityOnResumeStartTime", str21, str19), new Object[0]);
        StringBuilder sb12 = new StringBuilder("Activity ");
        sb12.append(str20);
        l.c(str18, o.c(h.d(str18, o.c(h.d(str18, o.c(h.d(str18, o.c(h.d(str18, o.c(h.d(str18, o.c(sb12, ".onCreate<->.onResume cost:", "activityOnCreateStartTime", str21, str19), new Object[0], "Activity ", str20), ".onResume<->.onVisible cost:", str21, str17, str19), new Object[0], "Activity ", str20), ".onCreate<->.onVisible cost:", "activityOnCreateStartTime", str17, str19), new Object[0], "Activity ", str20), ".onVisible<->.onInteractive cost:", str17, str4, str19), new Object[0], "Activity ", str20), ".onResume<->.onInteractive cost:", str21, str4, str19), new Object[0], "Activity ", str20), ".onCreate<->.onInteractive cost:", "activityOnCreateStartTime", str4, str19), new Object[0]);
    }

    public boolean enabledWindowCallbackProxy() {
        f.f().getClass();
        z51.a.a();
        return false;
    }

    public void finishAllActivity() {
        try {
            Iterator<Activity> it = sActivityList.iterator();
            while (it.hasNext()) {
                it.next().finish();
            }
        } catch (Throwable unused) {
        }
    }

    public ActivityStackStrategy getActivityStackStrategy() {
        f fVarF = f.f();
        ActivityStackStrategy activityStackStrategy = fVarF.e;
        if (activityStackStrategy != null) {
            return activityStackStrategy;
        }
        try {
            if (!i0.e) {
                String strB = i.a().b("memory_ac_strategy");
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        int i = ie.a.a;
                        fVarF.e = (ActivityStackStrategy) JSON.parseObject(strB, ActivityStackStrategy.class);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fVarF.e;
    }

    public CrashStrategy getCrashStrategy() {
        return f.f().b();
    }

    public int getDeviceLevel() {
        f.f().getClass();
        return v.a();
    }

    public float getDeviceScore() {
        f.f().getClass();
        return v.b();
    }

    public EmasStatStrategy getEmasStatStrategy() {
        return f.f().c();
    }

    public MemoryStrategy getMemoryStrategy() {
        f fVarF = f.f();
        MemoryStrategy memoryStrategy = fVarF.h;
        if (memoryStrategy != null) {
            return memoryStrategy;
        }
        try {
            if (!i0.h) {
                String strB = i.a().b("memory_strategy");
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        int i = ie.a.a;
                        fVarF.h = (MemoryStrategy) JSON.parseObject(strB, MemoryStrategy.class);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fVarF.h;
    }

    public ThreadExceptionStrategy getThreadExceptionStrategy() {
        f fVarF = f.f();
        ThreadExceptionStrategy threadExceptionStrategy = fVarF.c;
        if (threadExceptionStrategy != null) {
            return threadExceptionStrategy;
        }
        try {
            if (!i0.c) {
                String strB = i.a().b("threadExceptionStrategy");
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        int i = ie.a.a;
                        fVarF.c = (ThreadExceptionStrategy) JSON.parseObject(strB, ThreadExceptionStrategy.class);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fVarF.c;
    }

    public HashMap<String, String> getTrackMaps() {
        b.b().getClass();
        s71.a aVar = s71.a.i;
        aVar.getClass();
        HashMap<String, String> map = new HashMap<>();
        try {
            for (OnceTime onceTime : s71.a.h.values()) {
                if (onceTime != null) {
                    map.put(onceTime.getTimeFrame(), String.valueOf(onceTime.getTime()));
                }
            }
            map.putAll(aVar.b());
        } catch (Throwable unused) {
        }
        return map;
    }

    public void hookToast(Toast toast) {
        try {
            t71.b.a(toast);
        } catch (Throwable unused) {
        }
    }

    public boolean inBlackList(String str) {
        b.b().getClass();
        return u71.a.a().a.contains(str);
    }

    public boolean inComplexPage(String str) {
        b.b().getClass();
        return u71.a.a().c.contains(str);
    }

    public boolean inWhiteList(String str) {
        b.b().getClass();
        return u71.a.a().b.contains(str);
    }

    public boolean isWhiteListEmpty() {
        b.b().getClass();
        return u71.a.a().b.isEmpty();
    }

    public void killProcess(int i) {
        try {
            finishAllActivity();
            Process.killProcess(i);
            System.exit(0);
        } catch (Throwable unused) {
        }
    }

    public void onConfigUpdate(String str, Map<String, String> map) {
        AopStrategy aopStrategy;
        ActivityStackStrategy activityStackStrategy;
        ActivityManagerFixStrategy activityManagerFixStrategy;
        WindowCallbackFixStrategy windowCallbackFixStrategy;
        f fVarF = f.f();
        fVarF.getClass();
        try {
            if (!x.a("remote_app_config", str) || map == null) {
                return;
            }
            String str2 = map.get("lperf_stat_strategy");
            if (!TextUtils.isEmpty(str2)) {
                i.a().c("hookStrategy", str2);
            }
            String str3 = map.get("emas_stat_strategy");
            if (!TextUtils.isEmpty(str3)) {
                i.a().c("emasStatStrategy", str3);
            }
            String str4 = map.get("emasStatStrategyV2");
            if (!TextUtils.isEmpty(str4)) {
                i.a().c("emasStatStrategyV2", str4);
            }
            String str5 = map.get("threadExceptionStrategy");
            if (!TextUtils.isEmpty(str5)) {
                i.a().c("threadExceptionStrategy", str5);
            }
            String str6 = map.get("aopStrategy");
            boolean zIsEmpty = TextUtils.isEmpty(str6);
            Handler handler = fVarF.j;
            MemoryStrategy memoryStrategy = null;
            if (!zIsEmpty) {
                try {
                    int i = ie.a.a;
                    aopStrategy = (AopStrategy) JSON.parseObject(str6, AopStrategy.class);
                } catch (Throwable unused) {
                    aopStrategy = null;
                }
                if (aopStrategy != null) {
                    handler.post(new q71.a(fVarF, aopStrategy));
                }
                i.a().c("aopStrategy", str6);
            }
            String str7 = map.get("activitythread_handler_strategy");
            if (!TextUtils.isEmpty(str7)) {
                i.a().c("activitythread_handler_strategy", str7);
            }
            String str8 = map.get("memory_ac_strategy");
            if (!TextUtils.isEmpty(str8)) {
                try {
                    int i2 = ie.a.a;
                    activityStackStrategy = (ActivityStackStrategy) JSON.parseObject(str8, ActivityStackStrategy.class);
                } catch (Throwable unused2) {
                    activityStackStrategy = null;
                }
                if (activityStackStrategy != null) {
                    handler.post(new q71.b(fVarF, activityStackStrategy));
                }
                i.a().c("memory_ac_strategy", str8);
            }
            String str9 = map.get("activitymanager_proxy_strategy");
            if (!TextUtils.isEmpty(str9)) {
                i.a().c("activitymanager_proxy_strategy", str9);
            }
            String str10 = map.get("activitymanager_fix_strategy");
            if (!TextUtils.isEmpty(str10)) {
                try {
                    int i3 = ie.a.a;
                    activityManagerFixStrategy = (ActivityManagerFixStrategy) JSON.parseObject(str10, ActivityManagerFixStrategy.class);
                } catch (Throwable unused3) {
                    activityManagerFixStrategy = null;
                }
                if (activityManagerFixStrategy != null) {
                    handler.post(new c(fVarF, activityManagerFixStrategy));
                }
                i.a().c("activitymanager_fix_strategy", str10);
            }
            String str11 = map.get("windowcallback_proxy_strategy");
            if (!TextUtils.isEmpty(str11)) {
                i.a().c("windowcallback_proxy_strategy", str11);
            }
            String str12 = map.get("windowcallback_fix_strategy");
            if (!TextUtils.isEmpty(str12)) {
                try {
                    int i4 = ie.a.a;
                    windowCallbackFixStrategy = (WindowCallbackFixStrategy) JSON.parseObject(str12, WindowCallbackFixStrategy.class);
                } catch (Throwable unused4) {
                    windowCallbackFixStrategy = null;
                }
                if (windowCallbackFixStrategy != null) {
                    handler.post(new d(fVarF, windowCallbackFixStrategy));
                }
                i.a().c("windowcallback_fix_strategy", str12);
            }
            String str13 = map.get("memory_strategy");
            if (!TextUtils.isEmpty(str13)) {
                i.a().c("memory_strategy", str13);
                try {
                    int i5 = ie.a.a;
                    memoryStrategy = (MemoryStrategy) JSON.parseObject(str13, MemoryStrategy.class);
                } catch (Throwable unused5) {
                }
                if (memoryStrategy != null) {
                    handler.post(new e(fVarF, memoryStrategy));
                }
            }
            String str14 = map.get("exceptionStrategy");
            if (TextUtils.isEmpty(str14)) {
                return;
            }
            i.a().c("exceptionStrategy", str14);
        } catch (Throwable unused6) {
        }
    }

    public void onDeviceLevelChanged(int i, float f) {
        SharedPreferences.Editor editorEdit;
        f.f().getClass();
        if (f <= BitmapDescriptorFactory.HUE_RED || f >= 100.0f) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = i.a().a;
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
                return;
            }
            editorEdit.putFloat("t_device_score", f);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    public void onPageChanged(String str, int i, long j) {
        if (i == 1) {
            b.b().getClass();
            b.h(str, j);
            return;
        }
        if (i == 2) {
            b.b().getClass();
            b.p(str, j);
        } else if (i == 3) {
            b.b().getClass();
            b.i(str, j);
        } else {
            if (i != 4) {
                return;
            }
            b.b().getClass();
            u71.a.a().b(str);
        }
    }

    public void putString(String str, String str2) {
        i.a().c(str, str2);
    }

    public void setActivityInitTime(Activity activity) {
        b.b().getClass();
        b.d(activity);
    }

    public void setActivityOnCreateEndTime(Activity activity) {
        b.b().getClass();
        b.e(activity);
    }

    public void setActivityOnCreateStartTime(Activity activity) {
        b.b().getClass();
        b.f(activity);
    }

    public void setActivityOnCreateTime(Activity activity) {
        b.b().getClass();
        b.g(activity);
    }

    public void setActivityOnDrawTime(String str, long j) {
        b.b().getClass();
        b.h(str, j);
    }

    public void setActivityOnInteractiveTime(String str, long j) {
        b.b().getClass();
        b.i(str, j);
    }

    public void setActivityOnResumeEndTime(Activity activity) {
        b.b().getClass();
        b.j(activity);
    }

    public void setActivityOnResumeStartTime(Activity activity) {
        b.b().getClass();
        b.k(activity);
    }

    public void setActivityOnResumeTime(Activity activity) {
        b.b().getClass();
        b.l(activity);
    }

    public void setActivityOnSmoothInteractiveTime(String str, long j) {
        b.b().getClass();
        u71.a.a().b(str);
    }

    public void setActivityOnStartEndTime(Activity activity) {
        b.b().getClass();
        b.m(activity);
    }

    public void setActivityOnStartStartTime(Activity activity) {
        b.b().getClass();
        b.n(activity);
    }

    public void setActivityOnStartTime(Activity activity) {
        b.b().getClass();
        b.o(activity);
    }

    public void setActivityOnVisibleTime(String str, long j) {
        b.b().getClass();
        b.p(str, j);
    }

    public void setApplicationAttachContextEndTime(long j) {
        b.b().getClass();
        b.q(j);
    }

    public void setApplicationAttachContextStartTime(long j) {
        b.b().getClass();
        b.r(j);
    }

    public void setApplicationInitTime(long j) {
        b.b().getClass();
        b.s(j);
    }

    public void setApplicationOnCreateEndTime(long j) {
        if (t71.a.d()) {
            return;
        }
        b.b().getClass();
        b.t(j);
    }

    public void setApplicationOnCreateStartTime(long j) {
        if (t71.a.d()) {
            return;
        }
        b.b().getClass();
        b.u(j);
    }

    public void killProcess() {
        killProcess(Process.myPid());
    }
}
