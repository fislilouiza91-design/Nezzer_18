package com.alibaba.global.payment.sdk.util;

import com.alibaba.global.payment.sdk.pojo.TrackParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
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
    public static final p f11171a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static HashMap<String, String> f11172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static String f11173c;

    @JvmStatic
    public static final void a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Map map) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418017723")) {
            iSurgeon.surgeon$dispatch("418017723", new Object[]{str, str2, map, str3, str4});
            return;
        }
        kotlin.jvm.internal.i.f(str, "page");
        kotlin.jvm.internal.i.f(str2, "eventName");
        kotlin.jvm.internal.i.f(str3, "spmB");
        try {
            dp0.o oVar = yj.a.f17352f;
            if (oVar != null) {
                oVar.d(str, str2, "a1z65." + str3 + '.' + str4 + ".0", f11171a.i(map));
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Deprecated(message = "with spm plz!")
    @JvmStatic
    public static final void b(@NotNull String str, @NotNull String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588069415")) {
            iSurgeon.surgeon$dispatch("1588069415", new Object[]{str, str2, map});
        } else {
            kotlin.jvm.internal.i.f(str2, "eventName");
            a(str, str2, "payment", "custom", f11171a.i(map));
        }
    }

    @JvmStatic
    public static final void c(@NotNull String str, @Nullable Map<String, String> map, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370437563")) {
            iSurgeon.surgeon$dispatch("370437563", new Object[]{str, map, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "eventName");
        String str3 = sj.f.f15911c;
        if (str3 == null) {
            str3 = "payment";
        }
        String str4 = sj.f.f15912d;
        a(str3, str, str4 != null ? str4 : "payment", str2, map);
    }

    @JvmStatic
    public static final void d(@NotNull String str, @NotNull String str2, @Nullable HashMap map) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856828622")) {
            iSurgeon.surgeon$dispatch("856828622", new Object[]{str, str2, map});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "eventName");
        try {
            dp0.o oVar = yj.a.f17352f;
            if (oVar != null) {
                oVar.e(str, str2, f11171a.i(map));
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Deprecated(message = "with pagename plz!")
    @JvmStatic
    public static final void e(@NotNull String str, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509124456")) {
            iSurgeon.surgeon$dispatch("-509124456", new Object[]{str, map});
        } else {
            kotlin.jvm.internal.i.f(str, "eventName");
            d("payment", str, f11171a.i(map));
        }
    }

    @JvmStatic
    public static final void f(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Map map) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390274932")) {
            iSurgeon.surgeon$dispatch("-1390274932", new Object[]{str, str2, map, str3, str4});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "eventName");
        try {
            dp0.o oVar = yj.a.f17352f;
            if (oVar != null) {
                oVar.f(str, str2, "a1z65." + str3 + '.' + str4 + ".0", f11171a.i(map));
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Deprecated(message = "with spm plz!")
    @JvmStatic
    public static final void g(@NotNull String str, @NotNull String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-408011400")) {
            iSurgeon.surgeon$dispatch("-408011400", new Object[]{str, str2, map});
        } else {
            f(str, str2, "payment", "custom", f11171a.i(map));
        }
    }

    @JvmStatic
    public static final void h(@NotNull String str, @Nullable Map<String, String> map, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625643252")) {
            iSurgeon.surgeon$dispatch("-1625643252", new Object[]{str, map, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "eventName");
        String str3 = sj.f.f15911c;
        if (str3 == null) {
            str3 = "payment";
        }
        String str4 = sj.f.f15912d;
        f(str3, str, str4 != null ? str4 : "payment", str2, map);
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
        HashMap<String, String> map3 = f11172b;
        if (map3 != null) {
            map2.putAll(map3);
        }
        String strQ = fk.a.f13387a.q();
        if (strQ != null) {
            map2.put("paymentFromPage", strQ);
        }
        return new TrackParams(map2);
    }

    @Nullable
    public final HashMap<String, String> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "913322456") ? (HashMap) iSurgeon.surgeon$dispatch("913322456", new Object[]{this}) : f11172b;
    }

    @Nullable
    public final synchronized String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845710084")) {
            return (String) iSurgeon.surgeon$dispatch("-845710084", new Object[]{this});
        }
        if (x.c(f11173c)) {
            l();
        }
        return f11173c;
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997477872")) {
            iSurgeon.surgeon$dispatch("1997477872", new Object[]{this});
            return;
        }
        try {
            f11173c = "Payment_" + ne.a.b(com.aidc.immortal.a.f6247a);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void m(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152491858")) {
            iSurgeon.surgeon$dispatch("1152491858", new Object[]{this, map});
        } else {
            f11172b = map;
        }
    }

    public final void n(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589399958")) {
            iSurgeon.surgeon$dispatch("-589399958", new Object[]{this, str});
        } else {
            f11173c = str;
        }
    }
}
