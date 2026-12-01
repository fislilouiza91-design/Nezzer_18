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

        public static void commit(String str, String str2, double d12) {
            Counter.commit(str, str2, d12);
        }

        public static void setSampling(int i12) {
        }

        public static void setStatisticsInterval(int i12) {
        }
    }

    public static class Stat {
        public static void begin(final String str, final String str2, final String str3) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.stat_begin(str, str2, str3);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static boolean checkSampled(String str, String str2) {
            IAnalytics iAnalytics = AnalyticsMgr.f10959b;
            if (iAnalytics == null) {
                return false;
            }
            try {
                return iAnalytics.stat_checkSampled(str, str2);
            } catch (RemoteException unused) {
                return false;
            }
        }

        public static void commit(String str, String str2, double d12) {
            commit(str, str2, (DimensionValueSet) null, d12);
        }

        public static Transaction createTransaction(String str, String str2) {
            return createTransaction(str, str2, null);
        }

        public static void end(final String str, final String str2, final String str3) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.stat_end(str, str2, str3);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void setSampling(final int i12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.stat_setSampling(i12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void setStatisticsInterval(final int i12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.stat_setStatisticsInterval(i12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void commit(final String str, final String str2, final DimensionValueSet dimensionValueSet, final double d12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.stat_commit2(str, str2, dimensionValueSet, d12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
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
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Stat.6
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.stat_commit3(str, str2, dimensionValueSet, measureValueSet);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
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
                for (int i12 = 0; i12 < strArr2.length; i12++) {
                    dimensionValueSetCreate.setValue(strArr[i12], strArr2[i12]);
                }
            }
            if (strArr3 != null && strArr4 != null && strArr3.length == strArr4.length) {
                measureValueSetCreate = MeasureValueSet.create();
                for (int i13 = 0; i13 < strArr4.length; i13++) {
                    if (TextUtils.isEmpty(strArr4[i13])) {
                        dDoubleValue = 0.0d;
                    } else {
                        try {
                            dDoubleValue = Double.valueOf(strArr4[i13]).doubleValue();
                        } catch (Exception unused) {
                            e.f("measure's value cannot convert to double. measurevalue:" + strArr4[i13], new Object[0]);
                            dDoubleValue = 0.0d;
                        }
                    }
                    measureValueSetCreate.setValue(strArr3[i13], dDoubleValue);
                }
            } else {
                e.f("measure is null ,or lenght not match", new Object[0]);
            }
            commit(str, str2, dimensionValueSetCreate, measureValueSetCreate);
        }
    }

    private static void addRegisterEntity(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z12) {
        try {
            AnalyticsMgr.b bVar = new AnalyticsMgr.b();
            bVar.f10984a = str;
            bVar.f10985b = str2;
            bVar.f10986c = measureSet;
            bVar.f10987d = dimensionSet;
            bVar.f10988e = z12;
            AnalyticsMgr.f10979v.add(bVar);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkInit() {
        if (!AnalyticsMgr.f10964g) {
            e.f("AppMonitor", "Please call init() before call other method");
        }
        return AnalyticsMgr.f10964g;
    }

    private static Runnable createRegisterTask(final String str, final String str2, final MeasureSet measureSet, final DimensionSet dimensionSet, final boolean z12) {
        return new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.f("AppMonitor", "register stat event. module: ", str, " monitorPoint: ", str2);
                    AnalyticsMgr.f10959b.register4(str, str2, measureSet, dimensionSet, z12);
                } catch (RemoteException e12) {
                    AnalyticsMgr.c(e12);
                }
            }
        };
    }

    @Deprecated
    public static synchronized void destroy() {
    }

    public static void enableLog(final boolean z12) {
        if (checkInit()) {
            AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f10959b.enableLog(z12);
                    } catch (RemoteException e12) {
                        AnalyticsMgr.c(e12);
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
            return (String) AnalyticsMgr.f10980w.get(str);
        }
        return null;
    }

    @Deprecated
    public static synchronized void init(Application application) {
        AnalyticsMgr.d(application);
    }

    public static void register(final String str, final String str2, final MeasureSet measureSet) {
        if (checkInit()) {
            AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f10959b.register1(str, str2, measureSet);
                    } catch (RemoteException e12) {
                        AnalyticsMgr.c(e12);
                    }
                }
            });
            addRegisterEntity(str, str2, measureSet, null, false);
        }
    }

    private static void registerInternal(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z12, boolean z13) {
        if (checkInit()) {
            e.f("AppMonitor", "[registerInternal] : module:", str, "monitorPoint:", str2, "measures:", measureSet, "dimensions:", dimensionSet, "isCommitDetail:", Boolean.valueOf(z12), "isInternal:", Boolean.valueOf(z13));
            if (!z13) {
                addRegisterEntity(str, str2, measureSet, dimensionSet, z12);
            }
            AnalyticsMgr.f10961d.a(createRegisterTask(str, str2, measureSet, dimensionSet, z12));
        }
    }

    public static void removeGlobalProperty(String str) {
        if (AnalyticsMgr.b() && !m.e(str)) {
            ConcurrentHashMap concurrentHashMap = AnalyticsMgr.f10980w;
            if (concurrentHashMap.containsKey(str)) {
                concurrentHashMap.remove(str);
                AnalyticsMgr.f10961d.a(new j(str));
            }
        }
    }

    @Deprecated
    public static void setChannel(String str) {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.f10961d.a(new p(str));
            AnalyticsMgr.f10968k = str;
        }
    }

    public static void setGlobalProperty(String str, String str2) {
        AnalyticsMgr.f(str, str2);
    }

    @Deprecated
    public static void setRequestAuthInfo(boolean z12, String str, String str2) {
        throw new RuntimeException("this interface is deprecated after sdk version 6.3.0，please call Analytics.getInstance().setAppApplicationInstance(Application application,IUTApplication utcallback) ");
    }

    public static void setSampling(final int i12) {
        if (checkInit()) {
            AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f10959b.setSampling(i12);
                    } catch (RemoteException e12) {
                        AnalyticsMgr.c(e12);
                    }
                }
            });
        }
    }

    public static void setStatisticsInterval(final int i12) {
        if (checkInit()) {
            AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f10959b.setStatisticsInterval1(i12);
                    } catch (RemoteException e12) {
                        AnalyticsMgr.c(e12);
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
            AnalyticsMgr.f10961d.a(new n());
            AnalyticsMgr.f10976s = false;
        }
    }

    @Deprecated
    public static void turnOnRealTimeDebug(Map<String, String> map) {
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.f10961d.a(new com.alibaba.analytics.m(map));
            AnalyticsMgr.f10978u = map;
            AnalyticsMgr.f10976s = true;
        }
    }

    public static void updateMeasure(final String str, final String str2, final String str3, final double d12, final double d13, final double d14) {
        e.f("AppMonitor", "[updateMeasure]");
        if (checkInit()) {
            AnalyticsMgr.f10961d.post(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f10959b.updateMeasure(str, str2, str3, d12, d13, d14);
                    } catch (RemoteException e12) {
                        AnalyticsMgr.c(e12);
                    }
                }
            });
        }
    }

    public static class Alarm {
        @Deprecated
        public static boolean checkSampled(String str, String str2) {
            IAnalytics iAnalytics = AnalyticsMgr.f10959b;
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
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.alarm_commitFail1(str, str2, str3, str4);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void commitSuccess(final String str, final String str2) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.alarm_commitSuccess1(str, str2);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void setSampling(final int i12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.alarm_setSampling(i12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void setStatisticsInterval(final int i12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.alarm_setStatisticsInterval(i12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void commitFail(final String str, final String str2, final String str3, final String str4, final String str5) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.6
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.alarm_commitFail2(str, str2, str3, str4, str5);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void commitSuccess(final String str, final String str2, final String str3) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Alarm.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.alarm_commitSuccess2(str, str2, str3);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }
    }

    public static class Counter {
        @Deprecated
        public static boolean checkSampled(String str, String str2) {
            IAnalytics iAnalytics = AnalyticsMgr.f10959b;
            if (iAnalytics == null) {
                return false;
            }
            try {
                return iAnalytics.counter_checkSampled(str, str2);
            } catch (RemoteException unused) {
                return false;
            }
        }

        public static void commit(final String str, final String str2, final double d12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Counter.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.counter_commit1(str, str2, d12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void setSampling(final int i12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Counter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.counter_setSampling(i12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void setStatisticsInterval(final int i12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Counter.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.counter_setStatisticsInterval(i12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }

        public static void commit(final String str, final String str2, final String str3, final double d12) {
            if (AppMonitor.checkInit()) {
                AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.Counter.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AnalyticsMgr.f10959b.counter_commit2(str, str2, str3, d12);
                        } catch (RemoteException e12) {
                            AnalyticsMgr.c(e12);
                        }
                    }
                });
            }
        }
    }

    public static void setStatisticsInterval(EventType eventType, final int i12) {
        if (checkInit()) {
            final int event = getEvent(eventType);
            AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f10959b.setStatisticsInterval2(event, i12);
                    } catch (RemoteException e12) {
                        AnalyticsMgr.c(e12);
                    }
                }
            });
        }
    }

    public static void register(final String str, final String str2, final MeasureSet measureSet, final boolean z12) {
        if (checkInit()) {
            AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f10959b.register2(str, str2, measureSet, z12);
                    } catch (RemoteException e12) {
                        AnalyticsMgr.c(e12);
                    }
                }
            });
            addRegisterEntity(str, str2, measureSet, null, z12);
        }
    }

    public static void register(final String str, final String str2, final MeasureSet measureSet, final DimensionSet dimensionSet) {
        e.f("外注册任务被业务方调用", "module", str, "monitorPoint", str2);
        if (checkInit()) {
            AnalyticsMgr.f10961d.a(new Runnable() { // from class: com.alibaba.mtl.appmonitor.AppMonitor.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        e.f("外注册任务开始执行", "module", str, "monitorPoint", str2);
                        AnalyticsMgr.f10959b.register3(str, str2, measureSet, dimensionSet);
                    } catch (RemoteException e12) {
                        AnalyticsMgr.c(e12);
                    }
                }
            });
            addRegisterEntity(str, str2, measureSet, dimensionSet, false);
        }
    }

    public static void register(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z12) {
        if (checkInit()) {
            registerInternal(str, str2, measureSet, dimensionSet, z12, false);
        }
    }

    public static void register(String str, String str2, String[] strArr, String[] strArr2, boolean z12) {
        DimensionSet dimensionSetCreate;
        e.f("AppMonitor", "[c interface] module", str, "monitorPoint", str2);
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
            register(str, str2, measureSetCreate, dimensionSetCreate, z12);
            return;
        }
        e.f("AppMonitor", "register failed:no measure");
    }
}
