package pp;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Result;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();
    public static boolean b;

    @Nullable
    public static b c;

    public interface a {
        void a(int i, boolean z);
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public String a;

        @Nullable
        public String b;

        @Nullable
        public String c;

        public b() {
            try {
                this.a = tg0.e.q().g();
                this.b = bb0.b.j().getAppCurrencyCode();
                String appLanguage = tg0.i.e().getAppLanguage();
                this.c = appLanguage == null ? "en_US" : appLanguage;
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void a(@NotNull a aVar) {
            boolean z = true;
            int i = 2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1116651143")) {
                iSurgeon.surgeon$dispatch("1116651143", new Object[]{this, aVar});
                return;
            }
            try {
                String strG = tg0.e.q().g();
                String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
                String appLanguage = tg0.i.e().getAppLanguage();
                if (appLanguage == null) {
                    appLanguage = "en_US";
                }
                if (!t.m(this.b, appCurrencyCode, false)) {
                    i = 1;
                } else if (t.m(this.c, appLanguage, false)) {
                    i = !t.m(this.a, strG, false) ? 3 : 0;
                }
                if (i <= 0) {
                    z = false;
                }
                if (z) {
                    com.aliexpress.adc.utils.d.A("[preSchedule] changed currentInfo:" + this.a + "-> " + strG + ", " + this.b + "-> " + appCurrencyCode + ", " + this.c + "-> " + appLanguage);
                }
                aVar.a(i, z);
                this.a = strG;
                this.b = appCurrencyCode;
                this.c = appLanguage;
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1043809596")) {
                iSurgeon.surgeon$dispatch("-1043809596", new Object[]{this});
                return;
            }
            com.aliexpress.adc.utils.d.A("[preSchedule] currentInfo: " + this.a + ", " + this.b + ", " + this.c);
        }
    }

    public static final class c implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ EventBean a;

        public c(EventBean eventBean) {
            this.a = eventBean;
        }

        @Override // pp.h.a
        public final void a(int i, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-809692401")) {
                iSurgeon.surgeon$dispatch("-809692401", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i)});
                return;
            }
            EventBean eventBean = this.a;
            if (z) {
                try {
                    h hVar = h.a;
                    kotlin.jvm.internal.i.e(eventBean, "it");
                    hVar.d(eventBean, i);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    return;
                }
            }
            com.aliexpress.adc.utils.d.A("[preSchedule] env change: " + eventBean.getEventName() + " + " + eventBean.getEventId() + ", changed:" + z + ", stat: " + i);
            Result.constructor-impl(kotlin.l.a);
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550318616")) {
            iSurgeon.surgeon$dispatch("-1550318616", new Object[0]);
        } else {
            b = true;
        }
    }

    public static void b(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32828066")) {
            iSurgeon.surgeon$dispatch("-32828066", new Object[]{eventBean});
            return;
        }
        b bVar = c;
        if (bVar != null) {
            bVar.a(new c(eventBean));
        }
    }

    public static void c(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273368195")) {
            iSurgeon.surgeon$dispatch("-273368195", new Object[]{eventBean});
            return;
        }
        com.aliexpress.adc.utils.d.A("[preSchedule] env change: " + eventBean.getEventName() + " + " + eventBean.getEventId() + " login change ");
        a.d(eventBean, -1);
    }

    public final void d(EventBean eventBean, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377476946")) {
            iSurgeon.surgeon$dispatch("377476946", new Object[]{this, eventBean, Integer.valueOf(i)});
            return;
        }
        if (eventBean.getEventId() == 500 && !b) {
            com.aliexpress.adc.utils.d.c("preSchedule", "env change, ignore: " + eventBean.getEventName() + " + " + eventBean.getEventId());
            return;
        }
        if (kotlin.jvm.internal.i.a(eventBean.getEventName(), "AccountEvent") || kotlin.jvm.internal.i.a(eventBean.getEventName(), "shipToEvent")) {
            String str = "env change, ignore: " + eventBean.getEventName() + " + " + eventBean.getEventId();
            com.aliexpress.adc.adapter.prerender.j.f(19, PerformanceApi.METHOD_REPORT, str, false);
            com.aliexpress.adc.utils.d.c("preSchedule", str);
            return;
        }
        String str2 = "env change: " + eventBean.getEventName() + " + " + eventBean.getEventId() + " + " + i;
        com.aliexpress.adc.utils.d.c("preSchedule", str2);
        cr.e eVarC = ir.c.a().c();
        if (eVarC != null) {
            eVarC.clearAll();
        }
        com.aliexpress.adc.adapter.prerender.a.a.a();
        if (!kotlin.jvm.internal.i.a(eventBean.getEventName(), "AccountEvent")) {
            com.aliexpress.adc.prefetch.html.j.a.b(str2);
        }
        if (!b || eventBean.getEventId() == 500) {
            return;
        }
        com.aliexpress.adc.utils.d.c("PreRender", "observerEnvChanged " + eventBean);
    }

    public final void e() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387955214")) {
            iSurgeon.surgeon$dispatch("387955214", new Object[]{this});
            return;
        }
        try {
            h hVar = a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-278474955")) {
                iSurgeon2.surgeon$dispatch("-278474955", new Object[]{hVar});
            } else {
                if (c == null) {
                    c = new b();
                }
                b bVar = c;
                if (bVar != null) {
                    bVar.b();
                }
            }
            EventCenter.b().e(new f(), new EventType[]{EventType.build("APP_SETTING_CHANGE", SecExceptionCode.SEC_ERROR_DYN_ENC), EventType.build("APP_SETTING_CHANGE", SecExceptionCode.SEC_ERROR_DYN_STORE), EventType.build("APP_SETTING_CHANGE", SecExceptionCode.SEC_ERROR_STA_ENC)});
            EventCenter.b().e(new g(), new EventType[]{EventType.build("AccountEvent", 100), EventType.build("AccountEvent", 102), EventType.build("shipToEvent", 100)});
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1037291175")) {
                iSurgeon3.surgeon$dispatch("1037291175", new Object[]{hVar});
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new com.aliexpress.app.a(1), ((long) 30) * 1000);
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("preSchedule", String.valueOf(th2), new Object[0]);
        }
    }
}
