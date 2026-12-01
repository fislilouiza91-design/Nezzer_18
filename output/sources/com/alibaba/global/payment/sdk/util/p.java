package com.alibaba.global.payment.sdk.util;

import com.alibaba.global.payment.sdk.pojo.TrackParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import io.reactivex.annotations.SchedulerSupport;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentTrackHelper.kt\ncom/alibaba/global/payment/sdk/util/PaymentTrackHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p f13282a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static HashMap<String, String> f13283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static String f13284c;

    @JvmStatic
    public static final void a(@NotNull String page, @NotNull String eventName, @NotNull String spmB, @NotNull String str, @Nullable Map map) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418017723")) {
            iSurgeon.surgeon$dispatch("418017723", new Object[]{page, eventName, map, spmB, str});
            return;
        }
        kotlin.jvm.internal.i.f(page, "page");
        kotlin.jvm.internal.i.f(eventName, "eventName");
        kotlin.jvm.internal.i.f(spmB, "spmB");
        try {
            dp0.o oVar = yj.a.f74281f;
            if (oVar != null) {
                oVar.d(page, eventName, "a1z65." + spmB + '.' + str + ".0", f13282a.i(map));
                lVar = kotlin.l.f58020a;
            } else {
                lVar = null;
            }
            Result.m197constructorimpl(lVar);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Deprecated(message = "with spm plz!")
    @JvmStatic
    public static final void b(@NotNull String str, @NotNull String eventName, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588069415")) {
            iSurgeon.surgeon$dispatch("1588069415", new Object[]{str, eventName, map});
        } else {
            kotlin.jvm.internal.i.f(eventName, "eventName");
            a(str, eventName, "payment", SchedulerSupport.CUSTOM, f13282a.i(map));
        }
    }

    @JvmStatic
    public static final void c(@NotNull String eventName, @Nullable Map<String, String> map, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370437563")) {
            iSurgeon.surgeon$dispatch("370437563", new Object[]{eventName, map, str});
            return;
        }
        kotlin.jvm.internal.i.f(eventName, "eventName");
        String str2 = sj.f.f68317c;
        if (str2 == null) {
            str2 = "payment";
        }
        String str3 = sj.f.f68318d;
        a(str2, eventName, str3 != null ? str3 : "payment", str, map);
    }

    @JvmStatic
    public static final void d(@NotNull String str, @NotNull String eventName, @Nullable HashMap map) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856828622")) {
            iSurgeon.surgeon$dispatch("856828622", new Object[]{str, eventName, map});
            return;
        }
        kotlin.jvm.internal.i.f(eventName, "eventName");
        try {
            dp0.o oVar = yj.a.f74281f;
            if (oVar != null) {
                oVar.e(str, eventName, f13282a.i(map));
                lVar = kotlin.l.f58020a;
            } else {
                lVar = null;
            }
            Result.m197constructorimpl(lVar);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Deprecated(message = "with pagename plz!")
    @JvmStatic
    public static final void e(@NotNull String eventName, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509124456")) {
            iSurgeon.surgeon$dispatch("-509124456", new Object[]{eventName, map});
        } else {
            kotlin.jvm.internal.i.f(eventName, "eventName");
            d("payment", eventName, f13282a.i(map));
        }
    }

    @JvmStatic
    public static final void f(@NotNull String str, @NotNull String eventName, @NotNull String str2, @NotNull String str3, @Nullable Map map) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390274932")) {
            iSurgeon.surgeon$dispatch("-1390274932", new Object[]{str, eventName, map, str2, str3});
            return;
        }
        kotlin.jvm.internal.i.f(eventName, "eventName");
        try {
            dp0.o oVar = yj.a.f74281f;
            if (oVar != null) {
                oVar.f(str, eventName, "a1z65." + str2 + '.' + str3 + ".0", f13282a.i(map));
                lVar = kotlin.l.f58020a;
            } else {
                lVar = null;
            }
            Result.m197constructorimpl(lVar);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Deprecated(message = "with spm plz!")
    @JvmStatic
    public static final void g(@NotNull String str, @NotNull String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-408011400")) {
            iSurgeon.surgeon$dispatch("-408011400", new Object[]{str, str2, map});
        } else {
            f(str, str2, "payment", SchedulerSupport.CUSTOM, f13282a.i(map));
        }
    }

    @JvmStatic
    public static final void h(@NotNull String eventName, @Nullable Map<String, String> map, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625643252")) {
            iSurgeon.surgeon$dispatch("-1625643252", new Object[]{eventName, map, str});
            return;
        }
        kotlin.jvm.internal.i.f(eventName, "eventName");
        String str2 = sj.f.f68317c;
        if (str2 == null) {
            str2 = "payment";
        }
        String str3 = sj.f.f68318d;
        f(str2, eventName, str3 != null ? str3 : "payment", str, map);
    }

    public final TrackParams i(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "687068102")) {
            return (TrackParams) iSurgeon.surgeon$dispatch("687068102", new Object[]{this, map});
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        HashMap<String, String> map3 = f13283b;
        if (map3 != null) {
            map2.putAll(map3);
        }
        String strQ = fk.a.f52859a.q();
        if (strQ != null) {
            map2.put("paymentFromPage", strQ);
        }
        return new TrackParams(map2);
    }

    @Nullable
    public final HashMap<String, String> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "913322456") ? (HashMap) iSurgeon.surgeon$dispatch("913322456", new Object[]{this}) : f13283b;
    }

    @Nullable
    public final synchronized String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845710084")) {
            return (String) iSurgeon.surgeon$dispatch("-845710084", new Object[]{this});
        }
        if (x.c(f13284c)) {
            l();
        }
        return f13284c;
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997477872")) {
            iSurgeon.surgeon$dispatch("1997477872", new Object[]{this});
            return;
        }
        try {
            f13284c = "Payment_" + ne.a.b(com.aidc.immortal.a.f8351a);
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void m(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152491858")) {
            iSurgeon.surgeon$dispatch("1152491858", new Object[]{this, map});
        } else {
            f13283b = map;
        }
    }

    public final void n(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589399958")) {
            iSurgeon.surgeon$dispatch("-589399958", new Object[]{this, str});
        } else {
            f13284c = str;
        }
    }
}
