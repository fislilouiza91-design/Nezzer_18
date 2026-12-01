package bc0;

import aa0.w0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final o a = new o();

    @Nullable
    public static Boolean b;

    @Nullable
    public static Boolean c;

    @Nullable
    public static Boolean d;

    @Nullable
    public static Boolean e;

    @Nullable
    public static Boolean f;

    @Nullable
    public static Boolean g;

    static {
        zg0.a.c("ahe_orange_control", new w0(1));
    }

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451494495")) {
            iSurgeon.surgeon$dispatch("-1451494495", new Object[]{str, map});
            return;
        }
        if (map != null) {
            try {
                o oVar = a;
                Boolean boolValueOf = Boolean.valueOf("true".equals(map.get("enable_reset_looper")));
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-289609")) {
                    iSurgeon2.surgeon$dispatch("-289609", new Object[]{oVar, boolValueOf});
                } else {
                    b = boolValueOf;
                }
                Boolean boolValueOf2 = Boolean.valueOf("true".equals(map.get("enable_gif_downgrade")));
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "295562602")) {
                    iSurgeon3.surgeon$dispatch("295562602", new Object[]{oVar, boolValueOf2});
                } else {
                    c = boolValueOf2;
                }
                Boolean boolValueOf3 = Boolean.valueOf("true".equals(map.get("enable_price_text_center")));
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "184796341")) {
                    iSurgeon4.surgeon$dispatch("184796341", new Object[]{oVar, boolValueOf3});
                } else {
                    d = boolValueOf3;
                }
                Boolean boolValueOf4 = Boolean.valueOf("true".equals(map.get("enable_touch_delegate")));
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-2023017637")) {
                    iSurgeon5.surgeon$dispatch("-2023017637", new Object[]{oVar, boolValueOf4});
                } else {
                    e = boolValueOf4;
                }
                Boolean boolValueOf5 = Boolean.valueOf("true".equals(map.get("enable_new_rtl")));
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-407004925")) {
                    iSurgeon6.surgeon$dispatch("-407004925", new Object[]{oVar, boolValueOf5});
                } else {
                    f = boolValueOf5;
                }
                Boolean boolValueOf6 = Boolean.valueOf("true".equals(map.get("enable_detail_batch_hot")));
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-1964418563")) {
                    iSurgeon7.surgeon$dispatch("-1964418563", new Object[]{oVar, boolValueOf6});
                } else {
                    g = boolValueOf6;
                }
                ib0.a aVarC = ib0.a.c();
                ISurgeon iSurgeon8 = $surgeonFlag;
                Boolean bool = InstrumentAPI.support(iSurgeon8, "699058953") ? (Boolean) iSurgeon8.surgeon$dispatch("699058953", new Object[]{oVar}) : d;
                kotlin.jvm.internal.i.c(bool);
                aVarC.u("enable_price_text_center", bool.booleanValue());
                ib0.a aVarC2 = ib0.a.c();
                ISurgeon iSurgeon9 = $surgeonFlag;
                Boolean bool2 = InstrumentAPI.support(iSurgeon9, "1247277767") ? (Boolean) iSurgeon9.surgeon$dispatch("1247277767", new Object[]{oVar}) : b;
                kotlin.jvm.internal.i.c(bool2);
                aVarC2.u("enable_reset_looper", bool2.booleanValue());
                ib0.a aVarC3 = ib0.a.c();
                ISurgeon iSurgeon10 = $surgeonFlag;
                Boolean bool3 = InstrumentAPI.support(iSurgeon10, "-599671220") ? (Boolean) iSurgeon10.surgeon$dispatch("-599671220", new Object[]{oVar}) : c;
                kotlin.jvm.internal.i.c(bool3);
                aVarC3.u("enable_gif_downgrade", bool3.booleanValue());
                ib0.a aVarC4 = ib0.a.c();
                ISurgeon iSurgeon11 = $surgeonFlag;
                Boolean bool4 = InstrumentAPI.support(iSurgeon11, "-312950109") ? (Boolean) iSurgeon11.surgeon$dispatch("-312950109", new Object[]{oVar}) : e;
                kotlin.jvm.internal.i.c(bool4);
                aVarC4.u("enable_touch_delegate", bool4.booleanValue());
                ib0.a aVarC5 = ib0.a.c();
                ISurgeon iSurgeon12 = $surgeonFlag;
                Boolean bool5 = InstrumentAPI.support(iSurgeon12, "-1477864301") ? (Boolean) iSurgeon12.surgeon$dispatch("-1477864301", new Object[]{oVar}) : f;
                kotlin.jvm.internal.i.c(bool5);
                aVarC5.u("enable_new_rtl", bool5.booleanValue());
                ib0.a aVarC6 = ib0.a.c();
                ISurgeon iSurgeon13 = $surgeonFlag;
                Boolean bool6 = InstrumentAPI.support(iSurgeon13, "-603553703") ? (Boolean) iSurgeon13.surgeon$dispatch("-603553703", new Object[]{oVar}) : g;
                kotlin.jvm.internal.i.c(bool6);
                aVarC6.u("enable_detail_batch_hot", bool6.booleanValue());
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    @JvmStatic
    public static final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-235802721") ? ((Boolean) iSurgeon.surgeon$dispatch("-235802721", new Object[0])).booleanValue() : a9.f.b("ae_android_ahe_switch", "cart_pre_hot", "true", "true");
    }

    @JvmStatic
    public static final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530645106")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-530645106", new Object[0])).booleanValue();
        }
        if (g == null) {
            o oVar = a;
            synchronized (oVar) {
                try {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if ((InstrumentAPI.support(iSurgeon2, "-603553703") ? (Boolean) iSurgeon2.surgeon$dispatch("-603553703", new Object[]{oVar}) : g) == null) {
                        Boolean boolValueOf = Boolean.valueOf(ib0.a.c().a("enable_detail_batch_hot", true));
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1964418563")) {
                            iSurgeon3.surgeon$dispatch("-1964418563", new Object[]{oVar, boolValueOf});
                        } else {
                            g = boolValueOf;
                        }
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Boolean bool = g;
        kotlin.jvm.internal.i.c(bool);
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-723026988")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-723026988", new Object[0])).booleanValue();
        }
        if (c == null) {
            c = Boolean.valueOf(ib0.a.c().a("enable_gif_downgrade", true));
        }
        Boolean bool = c;
        kotlin.jvm.internal.i.c(bool);
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983243192")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1983243192", new Object[0])).booleanValue();
        }
        if (f == null) {
            o oVar = a;
            synchronized (oVar) {
                try {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if ((InstrumentAPI.support(iSurgeon2, "-1477864301") ? (Boolean) iSurgeon2.surgeon$dispatch("-1477864301", new Object[]{oVar}) : f) == null) {
                        Boolean boolValueOf = Boolean.valueOf(ib0.a.c().a("enable_new_rtl", true));
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-407004925")) {
                            iSurgeon3.surgeon$dispatch("-407004925", new Object[]{oVar, boolValueOf});
                        } else {
                            f = boolValueOf;
                        }
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Boolean bool = f;
        kotlin.jvm.internal.i.c(bool);
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "493382424") ? ((Boolean) iSurgeon.surgeon$dispatch("493382424", new Object[0])).booleanValue() : a9.f.b("ae_android_ahe_switch", "placeorder_pre_hot", "true", "true");
    }

    @JvmStatic
    public static final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693231605")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("693231605", new Object[0])).booleanValue();
        }
        if (d == null) {
            o oVar = a;
            synchronized (oVar) {
                try {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if ((InstrumentAPI.support(iSurgeon2, "699058953") ? (Boolean) iSurgeon2.surgeon$dispatch("699058953", new Object[]{oVar}) : d) == null) {
                        Boolean boolValueOf = Boolean.valueOf(ib0.a.c().a("enable_price_text_center", true));
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "184796341")) {
                            iSurgeon3.surgeon$dispatch("184796341", new Object[]{oVar, boolValueOf});
                        } else {
                            d = boolValueOf;
                        }
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Boolean bool = d;
        kotlin.jvm.internal.i.c(bool);
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371951061")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("371951061", new Object[0])).booleanValue();
        }
        if (b == null) {
            b = Boolean.valueOf(ib0.a.c().a("enable_reset_looper", true));
        }
        Boolean bool = b;
        kotlin.jvm.internal.i.c(bool);
        return bool.booleanValue();
    }

    @JvmStatic
    public static final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156026172")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1156026172", new Object[0])).booleanValue();
        }
        if (e == null) {
            o oVar = a;
            synchronized (oVar) {
                try {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if ((InstrumentAPI.support(iSurgeon2, "-312950109") ? (Boolean) iSurgeon2.surgeon$dispatch("-312950109", new Object[]{oVar}) : e) == null) {
                        Boolean boolValueOf = Boolean.valueOf(ib0.a.c().a("enable_touch_delegate", true));
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-2023017637")) {
                            iSurgeon3.surgeon$dispatch("-2023017637", new Object[]{oVar, boolValueOf});
                        } else {
                            e = boolValueOf;
                        }
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Boolean bool = e;
        kotlin.jvm.internal.i.c(bool);
        return bool.booleanValue();
    }
}
