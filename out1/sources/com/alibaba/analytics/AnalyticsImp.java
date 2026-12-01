package com.alibaba.analytics;

import android.app.Application;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.appmonitor.offline.TempEvent;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.ut.mini.UTAnalyticsDelegate;
import com.ut.mini.core.sign.UTBaseRequestAuthentication;
import com.ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AnalyticsImp extends IAnalytics.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f8850a;

    public AnalyticsImp(Application application) {
        f8850a = application;
    }

    public static Application getApplication() {
        return f8850a;
    }

    @Override // com.alibaba.analytics.IAnalytics
    public boolean alarm_checkSampled(String str, String str2) throws RemoteException {
        try {
            return com.alibaba.appmonitor.sample.a.d().c(str, str2, Boolean.TRUE, null);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
            return false;
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_commitFail1(String str, String str2, String str3, String str4) throws RemoteException {
        try {
            gi.a.C0128a.a(str, str2, null, str3, str4);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_commitFail2(String str, String str2, String str3, String str4, String str5) throws RemoteException {
        try {
            gi.a.C0128a.a(str, str2, str3, str4, str5);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_commitSuccess1(String str, String str2) throws RemoteException {
        try {
            gi.a.C0128a.b(str, str2, null);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_commitSuccess2(String str, String str2, String str3) throws RemoteException {
        try {
            gi.a.C0128a.b(str, str2, str3);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_setSampling(int i10) throws RemoteException {
        try {
            com.alibaba.appmonitor.sample.a.d().h(EventType.ALARM, i10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_setStatisticsInterval(int i10) throws RemoteException {
        try {
            EventType eventType = EventType.ALARM;
            eventType.setStatisticsInterval(i10);
            gi.a.e(eventType, i10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public boolean counter_checkSampled(String str, String str2) throws RemoteException {
        try {
            return com.alibaba.appmonitor.sample.a.d().f(EventType.COUNTER, str, str2, null);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
            return false;
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void counter_commit1(String str, String str2, double d10) throws RemoteException {
        try {
            gi.a.b.a(str, str2, null, d10);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void counter_commit2(String str, String str2, String str3, double d10) throws RemoteException {
        try {
            gi.a.b.a(str, str2, str3, d10);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void counter_setSampling(int i10) throws RemoteException {
        try {
            com.alibaba.appmonitor.sample.a.d().h(EventType.COUNTER, i10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void counter_setStatisticsInterval(int i10) throws RemoteException {
        try {
            EventType eventType = EventType.COUNTER;
            eventType.setStatisticsInterval(i10);
            gi.a.e(eventType, i10);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void destroy() throws RemoteException {
        try {
            gi.a.a();
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void dispatchLocalHits() throws RemoteException {
        try {
            com.alibaba.analytics.core.sync.c cVar = com.alibaba.analytics.core.sync.c.f8995k;
            cVar.getClass();
            ph.e.d();
            ph.o oVarB = ph.o.b();
            oh.p pVar = cVar.f9000e;
            oVarB.getClass();
            ph.o.d(pVar);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void enableLog(boolean z10) throws RemoteException {
        try {
            boolean z11 = gi.a.f13611a;
            ph.e.f("AppMonitorDelegate", "[enableLog]");
            ph.e.f15322a = z10;
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public String getValue(String str) throws RemoteException {
        try {
            if ("sw_plugin".equals(str)) {
                return com.alibaba.analytics.core.config.f.g().f(str);
            }
            if ("tpk_md5".equals(str)) {
                fh.c cVar = fh.c.E;
                if (cVar.f13377t == null) {
                    return null;
                }
                return CodeInputView.EMPTY_TEXT + cVar.f13377t.hashCode();
            }
            if ("tpk_string".equals(str)) {
                return fh.c.E.f13377t;
            }
            if ("session_timestamp".equals(str)) {
                return CodeInputView.EMPTY_TEXT + com.alibaba.analytics.core.logbuilder.e.f8964j.a();
            }
            if ("autoExposure".equalsIgnoreCase(str)) {
                return com.alibaba.analytics.core.config.f.g().f(str);
            }
            return null;
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void init() throws RemoteException {
        try {
            initUT();
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void initUT() throws RemoteException {
        ph.e.f("AnalyticsImp", "initUT start..");
        fh.c.E.g(f8850a);
        ph.e.f("AnalyticsImp", "initUT end..");
    }

    @Override // com.alibaba.analytics.IAnalytics
    public boolean offlinecounter_checkSampled(String str, String str2) throws RemoteException {
        return com.alibaba.appmonitor.sample.a.d().f(EventType.COUNTER, str, str2, null);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void offlinecounter_commit(String str, String str2, double d10) throws RemoteException {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (gi.a.f13613c) {
                    fh.c cVar = fh.c.E;
                    EventType eventType = EventType.COUNTER;
                    if (eventType.isOpen()) {
                        if (!gi.a.c()) {
                            if (com.alibaba.appmonitor.sample.a.d().f(eventType, str, str2, null)) {
                            }
                        }
                        ph.e.f("commitOffLineCount", TempEvent.TAG_MODULE, str, "monitorPoint", str2, "value", Double.valueOf(d10));
                        com.alibaba.appmonitor.event.a.j().f(eventType.getEventId(), str, str2, null, d10, null, null, null);
                        return;
                    }
                }
                ph.e.f("log discard !", TempEvent.TAG_MODULE, str, "monitorPoint", str2);
                return;
            }
            ph.e.m("AppMonitorDelegate", "module & monitorPoint must not null");
        } catch (Throwable th2) {
            ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void offlinecounter_setSampling(int i10) throws RemoteException {
        com.alibaba.appmonitor.sample.a.d().h(EventType.COUNTER, i10);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void offlinecounter_setStatisticsInterval(int i10) throws RemoteException {
        try {
            EventType eventType = EventType.COUNTER;
            eventType.setStatisticsInterval(i10);
            gi.a.e(eventType, i10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void onBackground() throws RemoteException {
        try {
            saveCacheDataToLocal();
            ph.q.a(false);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void onForeground() throws RemoteException {
        try {
            ph.q.a(true);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void register1(String str, String str2, MeasureSet measureSet) throws RemoteException {
        try {
            gi.a.d(str, str2, measureSet, null, false);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void register2(String str, String str2, MeasureSet measureSet, boolean z10) throws RemoteException {
        try {
            gi.a.d(str, str2, measureSet, null, z10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void register3(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) throws RemoteException {
        try {
            gi.a.d(str, str2, measureSet, dimensionSet, false);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void register4(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z10) throws RemoteException {
        try {
            gi.a.d(str, str2, measureSet, dimensionSet, z10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void removeGlobalProperty(String str) throws RemoteException {
        try {
            gi.a.f13614d.remove(str);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void saveCacheDataToLocal() throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().saveCacheDataToLocal();
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public String selfCheck(String str) throws RemoteException {
        return null;
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void sessionTimeout() throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().sessionTimeout();
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setAppVersion(String str) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().setAppVersion(str);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setChannel(String str) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().setChannel(str);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setGlobalProperty(String str, String str2) throws RemoteException {
        try {
            boolean z10 = gi.a.f13611a;
            if (ph.m.e(str) || str2 == null) {
                return;
            }
            gi.a.f13614d.put(str, str2);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setRequestAuthInfo(boolean z10, boolean z11, String str, String str2) throws RemoteException {
        try {
            boolean z12 = gi.a.f13611a;
            UTSecurityThridRequestAuthentication uTSecurityThridRequestAuthentication = z10 ? new UTSecurityThridRequestAuthentication(str, str2) : new UTBaseRequestAuthentication(str, str2, z11);
            fh.c cVar = fh.c.E;
            cVar.f13361d = uTSecurityThridRequestAuthentication;
            cVar.f13360c = uTSecurityThridRequestAuthentication.getAppkey();
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setSampling(int i10) throws RemoteException {
        try {
            boolean z10 = gi.a.f13611a;
            ph.e.f("AppMonitorDelegate", "[setSampling]");
            for (EventType eventType : EventType.values()) {
                eventType.setDefaultSampling(i10);
                com.alibaba.appmonitor.sample.a.d().h(eventType, i10);
            }
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setSessionProperties(Map map) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().setSessionProperties(map);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setStatisticsInterval1(int i10) throws RemoteException {
        try {
            boolean z10 = gi.a.f13611a;
            for (EventType eventType : EventType.values()) {
                eventType.setStatisticsInterval(i10);
                gi.a.e(eventType, i10);
            }
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setStatisticsInterval2(int i10, int i11) throws RemoteException {
        try {
            gi.a.e(EventType.getEventType(i10), i11);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void startMainProcess(long j10) throws RemoteException {
        try {
            ph.e.f("AnalyticsImp", "startMainProcess", Long.valueOf(j10));
            if (j10 == 0) {
                return;
            }
            fh.c cVar = fh.c.E;
            long j11 = cVar.f13379v;
            if (j11 == 0) {
                cVar.f13379v = j10;
                return;
            }
            if (j11 != j10) {
                sessionTimeout();
                if (j10 - j11 > 600000) {
                    cVar.f13379v = j10;
                    setSessionProperties(new HashMap());
                }
            }
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_begin(String str, String str2, String str3) throws RemoteException {
        try {
            gi.a.c.a(str, str2, str3);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public boolean stat_checkSampled(String str, String str2) throws RemoteException {
        return com.alibaba.appmonitor.sample.a.d().f(EventType.STAT, str, str2, null);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_commit1(String str, String str2, double d10) throws RemoteException {
        try {
            gi.a.c.b(str, str2, null, d10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_commit2(String str, String str2, DimensionValueSet dimensionValueSet, double d10) throws RemoteException {
        try {
            gi.a.c.b(str, str2, dimensionValueSet, d10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_commit3(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) throws RemoteException {
        try {
            gi.a.c.c(str, str2, dimensionValueSet, measureValueSet);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_end(String str, String str2, String str3) throws RemoteException {
        try {
            gi.a.c.d(str, str2, str3);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_setSampling(int i10) throws RemoteException {
        try {
            com.alibaba.appmonitor.sample.a.d().h(EventType.STAT, i10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_setStatisticsInterval(int i10) throws RemoteException {
        try {
            EventType eventType = EventType.STAT;
            eventType.setStatisticsInterval(i10);
            gi.a.e(eventType, i10);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void transaction_begin(Transaction transaction, String str) throws RemoteException {
        try {
            gi.e.b(transaction, str);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void transaction_end(Transaction transaction, String str) throws RemoteException {
        try {
            gi.e.c(transaction, str);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void transferLog(Map map) throws RemoteException {
        ph.e.d();
        try {
            fh.c cVar = fh.c.E;
            if (!cVar.f13374q) {
                cVar.g(f8850a);
            }
            UTAnalyticsDelegate.getInstance().transferLog(map);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void triggerUpload() throws RemoteException {
        try {
            gi.a.f();
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void turnOffRealTimeDebug() throws RemoteException {
        try {
            fh.c.E.r();
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void turnOnDebug() throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().turnOnDebug();
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void turnOnRealTimeDebug(Map map) throws RemoteException {
        try {
            fh.c cVar = fh.c.E;
            cVar.a(map);
            cVar.p(map);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void updateMeasure(String str, String str2, String str3, double d10, double d11, double d12) throws RemoteException {
        Metric metric;
        boolean z10 = gi.a.f13611a;
        ph.e.f("AppMonitorDelegate", "[updateMeasure]");
        try {
            if (!gi.a.f13613c || ph.m.d(str) || ph.m.d(str2) || (metric = MetricRepo.getRepo().getMetric(str, str2)) == null || metric.getMeasureSet() == null) {
                return;
            }
            metric.getMeasureSet().upateMeasure(new Measure(str3, Double.valueOf(d12), Double.valueOf(d10), Double.valueOf(d11)));
        } catch (Exception unused) {
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void updateSessionProperties(Map map) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().updateSessionProperties(map);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void updateUserAccount(String str, String str2, String str3, String str4) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().updateUserAccount(str, str2, str3, str4);
        } catch (VerifyError e10) {
            ph.e.h(null, e10, new Object[0]);
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }
}
