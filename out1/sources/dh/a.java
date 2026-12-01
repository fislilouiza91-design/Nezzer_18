package dh;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.push.pojo.EventReport;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.EmptyBody;
import com.aliexpress.module.push.service.util.PushTrackUtil;
import java.util.HashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static r f12918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static r f12919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f12920d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f12917a = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final kotlin.collections.j<Long> f12921e = new kotlin.collections.j<>();

    public static kotlin.l a(String str, d61.f.e eVar) {
        kotlin.collections.j<Long> jVar;
        r rVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612073949")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-612073949", new Object[]{str, eVar});
        }
        a aVar = f12917a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-309290621")) {
            iSurgeon2.surgeon$dispatch("-309290621", new Object[]{aVar, str});
        } else if ("enter".equals(str)) {
            if (f12920d) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1381452715")) {
                    iSurgeon3.surgeon$dispatch("-1381452715", new Object[]{aVar});
                } else {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        while (true) {
                            jVar = f12921e;
                            if (jVar.isEmpty()) {
                                break;
                            }
                            if (!jVar.isEmpty()) {
                                if (jCurrentTimeMillis - ((Number) jVar.b[jVar.a]).longValue() <= 300000) {
                                    break;
                                }
                                jVar.removeFirst();
                            } else {
                                throw new NoSuchElementException("ArrayDeque is empty.");
                            }
                        }
                        jVar.addLast(Long.valueOf(jCurrentTimeMillis));
                        if (jVar.size() >= 3 && jCurrentTimeMillis - xf.b.c("app_frequently_switching_last_report_time") >= 600000) {
                            aVar.c();
                            xf.b.h(jCurrentTimeMillis, "app_frequently_switching_last_report_time");
                            jVar.clear();
                        }
                    } catch (Throwable th2) {
                        sf.a.b("AppEventReporter", kotlin.jvm.internal.i.l(th2.getMessage(), "recordSwitchAndMaybeReport error:"));
                        HashMap map = new HashMap();
                        map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
                        aj1.j.f("Page_Push", "recordSwitchAndMaybeReport_Error", map);
                    }
                }
                f12920d = false;
            }
        } else if ("exit".equals(str)) {
            f12920d = true;
        }
        if (com.aliexpress.service.utils.a.n(com.aidc.immortal.a.f6247a)) {
            if (f12918b == null) {
                f12918b = new r(k.f(), FelinCountDownView.MIN_MILL);
            }
            r rVar2 = f12918b;
            if (rVar2 != null) {
                rVar2.b(k.f());
            }
            if (f12919c == null) {
                f12919c = new r(k.e(), FelinCountDownView.HOURS_MILL);
            }
            r rVar3 = f12919c;
            if (rVar3 != null) {
                rVar3.b(k.e());
            }
            r rVar4 = f12918b;
            if (rVar4 != null && rVar4.a() && (rVar = f12919c) != null && rVar.a()) {
                if ("enter".equals(str) && k.o()) {
                    PushTrackUtil.trackMtopEvent("send", "app_enter_report", "mtop.alibaba.global.ug.ut.device.app.event.report");
                    EventReport eventReport = new EventReport();
                    eventReport.setRequests(str);
                    try {
                        EmptyBody emptyBody = (EmptyBody) eventReport.request();
                        PushTrackUtil.trackMtopEvent("success", "app_enter_report", "mtop.alibaba.global.ug.ut.device.app.event.report");
                        sf.a.a("AppEventReporter", "report enter event result:" + emptyBody + ",process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
                    } catch (Throwable th3) {
                        sf.a.b("AppEventReporter", kotlin.jvm.internal.i.l(th3.getMessage(), "report enter event error:"));
                        PushTrackUtil.trackMtopEvent("fail", "app_enter_report", "mtop.alibaba.global.ug.ut.device.app.event.report");
                    }
                }
                if ("exit".equals(str) && k.p()) {
                    PushTrackUtil.trackMtopEvent("send", "app_exit_report", "mtop.alibaba.global.ug.ut.device.app.event.report");
                    EventReport eventReport2 = new EventReport();
                    eventReport2.setRequests(str);
                    try {
                        EmptyBody emptyBody2 = (EmptyBody) eventReport2.request();
                        PushTrackUtil.trackMtopEvent("success", "app_exit_report", "mtop.alibaba.global.ug.ut.device.app.event.report");
                        sf.a.a("AppEventReporter", "reportEvent exit event result:" + emptyBody2 + ",process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
                    } catch (Throwable th4) {
                        PushTrackUtil.trackMtopEvent("fail", "app_exit_report", "mtop.alibaba.global.ug.ut.device.app.event.report");
                        sf.a.b("AppEventReporter", kotlin.jvm.internal.i.l(th4.getMessage(), "report exit event error:"));
                    }
                }
            } else {
                aj1.j.f("Page_Push", "reportEvent_limit", new HashMap());
            }
        } else {
            HashMap map2 = new HashMap();
            map2.put("eventName", str);
            aj1.j.f("Page_Push", "reportEvent_noNetwork", map2);
        }
        return kotlin.l.a;
    }

    @JvmStatic
    public static final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340698863")) {
            iSurgeon.surgeon$dispatch("340698863", new Object[]{str});
            return;
        }
        try {
            sf.a.a("AppEventReporter", "reportEvent,eventName:" + str + ",enableReportAppEnter:" + k.o() + ",enableReportAppExit:" + k.p());
            d61.e.b().b(new com.aliexpress.android.tracking.ui.render.b(str, 1));
        } catch (Throwable th2) {
            sf.a.b("AppEventReporter", kotlin.jvm.internal.i.l(th2.getMessage(), "reportEvent error:"));
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
            aj1.j.f("Page_Push", "reportEvent_Error", map);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675238081")) {
            iSurgeon.surgeon$dispatch("-1675238081", new Object[]{this});
            return;
        }
        sf.a.a("AppEventReporter", "reportFrequentSwitching");
        HashMap map = new HashMap();
        map.put("eventName", "ACTION_APP_FREQUENTLY_SWITCHING");
        aj1.j.d("Page_Push", "DeviceEventReport", map);
    }
}
