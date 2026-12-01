package com.aliexpress.app.launch;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.launcher.monitor.d;
import com.aliexpress.service.utils.u;
import com.aliexpress.turtle.base.util.TraceTime;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import dh0.f;
import dh0.p;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "201291737")) {
                iSurgeon.surgeon$dispatch("201291737", new Object[]{this});
            } else {
                try {
                    UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__shipToCountry", e.q().g());
                } catch (Exception unused) {
                }
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1927860495")) {
                iSurgeon.surgeon$dispatch("1927860495", new Object[]{this});
                return;
            }
            try {
                UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("_darkmode", f.d() ? "1" : "0");
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        public final void c() {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1512195533")) {
                iSurgeon.surgeon$dispatch("-1512195533", new Object[]{this});
                return;
            }
            if (u.a(com.aidc.immortal.a.a)) {
                TraceTime.TimeRecord timeRecordA = TraceTime.a("appGlobalUT");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2075280576")) {
                    iSurgeon2.surgeon$dispatch("2075280576", new Object[]{this});
                } else {
                    try {
                        if (TextUtils.isEmpty(UTAnalytics.getInstance().getDefaultTracker().getGlobalProperty("global-utparam"))) {
                            String strN = AEGlobalExperimentSDK.a.n();
                            if (!TextUtils.isEmpty(strN)) {
                                UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("global-utparam", strN);
                            }
                            obj = Result.constructor-impl(l.a);
                            Throwable th = Result.exceptionOrNull-impl(obj);
                            if (th != null) {
                                th.printStackTrace();
                            }
                        }
                    } catch (Throwable th2) {
                        obj = Result.constructor-impl(g.a(th2));
                    }
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "603332157")) {
                    iSurgeon3.surgeon$dispatch("603332157", new Object[]{this});
                } else {
                    try {
                        AtomicBoolean atomicBoolean = d.b;
                        d.a.a.getClass();
                        UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__firstInstall", android.taobao.windvane.connect.b.b ? "1" : "0");
                    } catch (Exception unused) {
                    }
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1221211176")) {
                    iSurgeon4.surgeon$dispatch("1221211176", new Object[]{this});
                } else {
                    a();
                    BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.aliexpress.app.launch.AddUTGlobalParamsMgr$Companion$addCountryCodeInUT$countryChangedEventReceiver$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "1857829371")) {
                                iSurgeon5.surgeon$dispatch("1857829371", new Object[]{this, context, intent});
                                return;
                            }
                            i.f(context, "context");
                            i.f(intent, "intent");
                            b.a.a();
                        }
                    };
                    BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                    if (baseInitApplication != null) {
                        l2.a.b(baseInitApplication).c(broadcastReceiver, new IntentFilter("country_changed_broadcast_event"));
                    }
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1104031804")) {
                    iSurgeon5.surgeon$dispatch("-1104031804", new Object[]{this});
                } else {
                    try {
                        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
                        a41.a aVar = a41.a.b;
                        defaultTracker.setGlobalProperty("__newDeviceScore", String.valueOf(aVar.b()));
                        UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__newDeviceLevel", String.valueOf(aVar.a()));
                        Result.constructor-impl(l.a);
                    } catch (Throwable th3) {
                        Result.constructor-impl(g.a(th3));
                    }
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "2089321099")) {
                    iSurgeon6.surgeon$dispatch("2089321099", new Object[]{this});
                } else {
                    try {
                        UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("_systemLang", tg0.i.i() + '_' + e.q().t());
                    } catch (Exception unused2) {
                    }
                }
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "449075011")) {
                    iSurgeon7.surgeon$dispatch("449075011", new Object[]{this});
                } else {
                    try {
                        UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__isNewLaunch", String.valueOf(p.h()));
                    } catch (Exception unused3) {
                    }
                }
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "1840721502")) {
                    iSurgeon8.surgeon$dispatch("1840721502", new Object[]{this});
                } else {
                    b();
                    BroadcastReceiver broadcastReceiver2 = new BroadcastReceiver() { // from class: com.aliexpress.app.launch.AddUTGlobalParamsMgr$Companion$addDarkModeInUT$darkModeChangedEventReceiver$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            ISurgeon iSurgeon9 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon9, "-1436601804")) {
                                iSurgeon9.surgeon$dispatch("-1436601804", new Object[]{this, context, intent});
                                return;
                            }
                            i.f(context, "context");
                            i.f(intent, "intent");
                            b.a.b();
                        }
                    };
                    BaseInitApplication baseInitApplication2 = com.aidc.immortal.a.a;
                    if (baseInitApplication2 != null) {
                        l2.a.b(baseInitApplication2).c(broadcastReceiver2, new IntentFilter("dark_mode_change_broadcast"));
                    }
                }
                TraceTime.b(timeRecordA);
                v90.e.a.j("appGlobalUT", timeRecordA);
            }
        }
    }
}
