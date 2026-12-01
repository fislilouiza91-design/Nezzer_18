package com.alibaba.mtl.appmonitor;

import android.app.Application;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.IAnalytics;
import com.alibaba.analytics.j;
import com.alibaba.analytics.n;
import com.alibaba.analytics.p;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ph.e;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AppMonitor {
    private static final String TAG = "AppMonitor";

    @Deprecated
    public static class OffLineCounter {
        public static boolean checkSampled(String str, String str2) {
            return false;
        }

        public static void commit(String str, String str2, double d) {
            Counter.commit(str, str2, d);
        }

        public static void setSampling(int i) {
        }

        public static void setStatisticsInterval(int i) {
        }
    }

    public static class Stat {
        public static void begin(final String str, final String str2, final String str3) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.stat_begin(str, str2, str3);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static boolean checkSampled(String str, String str2) {
            IAnalytics iAnalytics = AnalyticsMgr.b;
            if (iAnalytics == null) {
                return false;
            }
            try {
                return iAnalytics.stat_checkSampled(str, str2);
            } catch (RemoteException unused) {
                return false;
            }
        }

        public static void commit(String str, String str2, double d) {
            commit(str, str2, (DimensionValueSet) null, d);
        }

        public static Transaction createTransaction(String str, String str2) {
            return createTransaction(str, str2, null);
        }

        public static void end(final String str, final String str2, final String str3) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.stat_end(str, str2, str3);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void setSampling(final int i) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.stat_setSampling(i);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void setStatisticsInterval(final int i) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.stat_setStatisticsInterval(i);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void commit(final String str, final String str2, final DimensionValueSet dimensionValueSet, final double d) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.stat_commit2(str, str2, dimensionValueSet, d);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static Transaction createTransaction(String str, String str2, DimensionValueSet dimensionValueSet) {
            return new Transaction(Integer.valueOf(EventType.STAT.getEventId()), str, str2, dimensionValueSet);
        }

        public static void commit(final String str, final String str2, final DimensionValueSet dimensionValueSet, final MeasureValueSet measureValueSet) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.6
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.stat_commit3(str, str2, dimensionValueSet, measureValueSet);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void commit(String str, String str2, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
            DimensionValueSet dimensionValueSetCreate;
            double dDoubleValue;
            e.f("[commit from jni]", new Object[0]);
            MeasureValueSet measureValueSetCreate = null;
            if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
                dimensionValueSetCreate = null;
            } else {
                dimensionValueSetCreate = DimensionValueSet.create();
                for (int i = 0; i < strArr2.length; i++) {
                    dimensionValueSetCreate.setValue(strArr[i], strArr2[i]);
                }
            }
            if (strArr3 != null && strArr4 != null && strArr3.length == strArr4.length) {
                measureValueSetCreate = MeasureValueSet.create();
                for (int i2 = 0; i2 < strArr4.length; i2++) {
                    if (TextUtils.isEmpty(strArr4[i2])) {
                        dDoubleValue = 0.0d;
                    } else {
                        try {
                            dDoubleValue = Double.valueOf(strArr4[i2]).doubleValue();
                        } catch (Exception unused) {
                            e.f("measure's value cannot convert to double. measurevalue:" + strArr4[i2], new Object[0]);
                            dDoubleValue = 0.0d;
                        }
                    }
                    measureValueSetCreate.setValue(strArr3[i2], dDoubleValue);
                }
            } else {
                e.f("measure is null ,or lenght not match", new Object[0]);
            }
            commit(str, str2, dimensionValueSetCreate, measureValueSetCreate);
        }
    }

    private static void addRegisterEntity(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z) {
        try {
            AnalyticsMgr.b bVar = new AnalyticsMgr.b();
            bVar.a = str;
            bVar.b = str2;
            bVar.c = measureSet;
            bVar.d = dimensionSet;
            bVar.e = z;
            AnalyticsMgr.v.add(bVar);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkInit() {
        if (!AnalyticsMgr.g) {
            e.f("AppMonitor", new Object[]{"Please call init() before call other method"});
        }
        return AnalyticsMgr.g;
    }

    private static Runnable createRegisterTask(final String str, final String str2, final MeasureSet measureSet, final DimensionSet dimensionSet, final boolean z) {
        return new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.f("AppMonitor", new Object[]{"register stat event. module: ", str, " monitorPoint: ", str2});
                    AnalyticsMgr.b.register4(str, str2, measureSet, dimensionSet, z);
                } catch (RemoteException e) {
                    AnalyticsMgr.c(e);
                }
            }
        };
    }

    @Deprecated
    public static synchronized void destroy() {
    }

    public static void enableLog(final boolean z) {
        if (checkInit()) {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.enableLog(z);
                    } catch (RemoteException e) {
                        AnalyticsMgr.c(e);
                    }
                }
            });
        }
    }

    private static int getEvent(EventType eventType) {
        return eventType.getEventId();
    }

    public static String getGlobalProperty(String str) {
        if (AnalyticsMgr.b() && str != null) {
            return (String) AnalyticsMgr.w.get(str);
        }
        return null;
    }

    @Deprecated
    public static synchronized void init(Application application) {
        AnalyticsMgr.d(application);
    }

    public static void register(final String str, final String str2, final MeasureSet measureSet) {
        if (checkInit()) {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.register1(str, str2, measureSet);
                    } catch (RemoteException e) {
                        AnalyticsMgr.c(e);
                    }
                }
            });
            addRegisterEntity(str, str2, measureSet, null, false);
        }
    }

    private static void registerInternal(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z, boolean z2) {
        if (checkInit()) {
            e.f("AppMonitor", new Object[]{"[registerInternal] : module:", str, "monitorPoint:", str2, "measures:", measureSet, "dimensions:", dimensionSet, "isCommitDetail:", Boolean.valueOf(z), "isInternal:", Boolean.valueOf(z2)});
            if (!z2) {
                addRegisterEntity(str, str2, measureSet, dimensionSet, z);
            }
            AnalyticsMgr.d.a(createRegisterTask(str, str2, measureSet, dimensionSet, z));
        }
    }

    public static void removeGlobalProperty(String str) {
        if (AnalyticsMgr.b() && !m.e(str)) {
            ConcurrentHashMap concurrentHashMap = AnalyticsMgr.w;
            if (concurrentHashMap.containsKey(str)) {
                concurrentHashMap.remove(str);
                AnalyticsMgr.d.a(new j(str));
            }
        }
    }

    @Deprecated
    public static void setChannel(String str) {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new p(str));
            AnalyticsMgr.k = str;
        }
    }

    public static void setGlobalProperty(String str, String str2) {
        AnalyticsMgr.f(str, str2);
    }

    @Deprecated
    public static void setRequestAuthInfo(boolean z, String str, String str2) {
        throw new RuntimeException("this interface is deprecated after sdk version 6.3.0，please call Analytics.getInstance().setAppApplicationInstance(Application application,IUTApplication utcallback) ");
    }

    public static void setSampling(final int i) {
        if (checkInit()) {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.setSampling(i);
                    } catch (RemoteException e) {
                        AnalyticsMgr.c(e);
                    }
                }
            });
        }
    }

    public static void setStatisticsInterval(final int i) {
        if (checkInit()) {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.setStatisticsInterval1(i);
                    } catch (RemoteException e) {
                        AnalyticsMgr.c(e);
                    }
                }
            });
        }
    }

    @Deprecated
    public static synchronized void triggerUpload() {
    }

    @Deprecated
    public static void turnOffRealTimeDebug() {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new n());
            AnalyticsMgr.s = false;
        }
    }

    @Deprecated
    public static void turnOnRealTimeDebug(Map<String, String> map) {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new com.alibaba.analytics.m(map));
            AnalyticsMgr.u = map;
            AnalyticsMgr.s = true;
        }
    }

    public static void updateMeasure(final String str, final String str2, final String str3, final double d, final double d2, final double d3) {
        e.f("AppMonitor", new Object[]{"[updateMeasure]"});
        if (checkInit()) {
            AnalyticsMgr.d.post(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.updateMeasure(str, str2, str3, d, d2, d3);
                    } catch (RemoteException e) {
                        AnalyticsMgr.c(e);
                    }
                }
            });
        }
    }

    public static class Alarm {
        @Deprecated
        public static boolean checkSampled(String str, String str2) {
            IAnalytics iAnalytics = AnalyticsMgr.b;
            if (iAnalytics == null) {
                return false;
            }
            try {
                return iAnalytics.alarm_checkSampled(str, str2);
            } catch (RemoteException unused) {
                return false;
            }
        }

        public static void commitFail(final String str, final String str2, final String str3, final String str4) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.alarm_commitFail1(str, str2, str3, str4);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void commitSuccess(final String str, final String str2) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.alarm_commitSuccess1(str, str2);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void setSampling(final int i) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.alarm_setSampling(i);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void setStatisticsInterval(final int i) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.alarm_setStatisticsInterval(i);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void commitFail(final String str, final String str2, final String str3, final String str4, final String str5) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.6
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.alarm_commitFail2(str, str2, str3, str4, str5);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void commitSuccess(final String str, final String str2, final String str3) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.alarm_commitSuccess2(str, str2, str3);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }
    }

    public static class Counter {
        @Deprecated
        public static boolean checkSampled(String str, String str2) {
            IAnalytics iAnalytics = AnalyticsMgr.b;
            if (iAnalytics == null) {
                return false;
            }
            try {
                return iAnalytics.counter_checkSampled(str, str2);
            } catch (RemoteException unused) {
                return false;
            }
        }

        public static void commit(final String str, final String str2, final double d) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Counter.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.counter_commit1(str, str2, d);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void setSampling(final int i) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Counter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.counter_setSampling(i);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void setStatisticsInterval(final int i) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Counter.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.counter_setStatisticsInterval(i);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }

        public static void commit(final String str, final String str2, final String str3, final double d) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Counter.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.b.counter_commit2(str, str2, str3, d);
                        } catch (RemoteException e) {
                            AnalyticsMgr.c(e);
                        }
                    }
                });
            }
        }
    }

    public static void setStatisticsInterval(EventType eventType, final int i) {
        if (checkInit()) {
            final int event = getEvent(eventType);
            AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.setStatisticsInterval2(event, i);
                    } catch (RemoteException e) {
                        AnalyticsMgr.c(e);
                    }
                }
            });
        }
    }

    public static void register(final String str, final String str2, final MeasureSet measureSet, final boolean z) {
        if (checkInit()) {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.b.register2(str, str2, measureSet, z);
                    } catch (RemoteException e) {
                        AnalyticsMgr.c(e);
                    }
                }
            });
            addRegisterEntity(str, str2, measureSet, null, z);
        }
    }

    public static void register(final String str, final String str2, final MeasureSet measureSet, final DimensionSet dimensionSet) {
        e.f("外注册任务被业务方调用", new Object[]{"module", str, "monitorPoint", str2});
        if (checkInit()) {
            AnalyticsMgr.d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        e.f("外注册任务开始执行", new Object[]{"module", str, "monitorPoint", str2});
                        AnalyticsMgr.b.register3(str, str2, measureSet, dimensionSet);
                    } catch (RemoteException e) {
                        AnalyticsMgr.c(e);
                    }
                }
            });
            addRegisterEntity(str, str2, measureSet, dimensionSet, false);
        }
    }

    public static void register(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z) {
        if (checkInit()) {
            registerInternal(str, str2, measureSet, dimensionSet, z, false);
        }
    }

    public static void register(String str, String str2, String[] strArr, String[] strArr2, boolean z) {
        DimensionSet dimensionSetCreate;
        e.f("AppMonitor", new Object[]{"[c interface] module", str, "monitorPoint", str2});
        if (strArr != null) {
            MeasureSet measureSetCreate = MeasureSet.create();
            for (String str3 : strArr) {
                measureSetCreate.addMeasure(str3);
            }
            if (strArr2 != null) {
                dimensionSetCreate = DimensionSet.create();
                for (String str4 : strArr2) {
                    dimensionSetCreate.addDimension(str4);
                }
            } else {
                dimensionSetCreate = null;
            }
            register(str, str2, measureSetCreate, dimensionSetCreate, z);
            return;
        }
        e.f("AppMonitor", new Object[]{"register failed:no measure"});
    }
}
