package com.aliexpress.adc.sre.white;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nDetectResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetectResult.kt\ncom/aliexpress/adc/sre/white/DetectResult\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n1#2:256\n1855#3,2:257\n*S KotlinDebug\n*F\n+ 1 DetectResult.kt\ncom/aliexpress/adc/sre/white/DetectResult\n*L\n230#1:257,2\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public double a;
    public double b;
    public float c;
    public float d;

    @NotNull
    public DetectType e;
    public int f;
    public int g;

    @NotNull
    public DetectTiming h;

    @NotNull
    public DetectTiming i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public int p;
    public int q;
    public boolean r;

    @Nullable
    public List<String> s;

    @Nullable
    public List<String> t;

    @NotNull
    public String u;

    public c(int i, int i2, float f, float f2, boolean z, int i3, @NotNull String str) {
        this.e = DetectType.TYPE_CV;
        DetectTiming detectTiming = DetectTiming.TIME_ON_PAGE_RENDER_END;
        this.h = detectTiming;
        this.i = detectTiming;
        this.u = InitSecurityBridge.BLANK_STRING;
        this.e = DetectType.TYPE_JS;
        this.g = i2;
        this.f = i;
        this.j = z;
        this.c = f;
        this.d = f2;
        this.p = i3;
        this.u = str;
    }

    public final boolean a(@Nullable JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600672695")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1600672695", new Object[]{this, str, jSONObject})).booleanValue();
        }
        if (!str.equals("destroy")) {
            WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
            if (whiteDetectConfig.J()) {
                if (!f()) {
                    return true;
                }
                if (h()) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2004351379") ? ((Boolean) iSurgeon2.surgeon$dispatch("-2004351379", new Object[]{this})).booleanValue() : this.a >= ((double) whiteDetectConfig.f0()) || this.c >= whiteDetectConfig.g0()) {
                        Object obj = jSONObject != null ? jSONObject.get("pageId") : null;
                        if (!y.A(whiteDetectConfig.y(), obj instanceof String ? (String) obj : null)) {
                            Object obj2 = jSONObject != null ? jSONObject.get("responseCode") : null;
                            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                            if (num != null && num.intValue() == 200) {
                                return true;
                            }
                        }
                    }
                    JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("requestHTMLStages") : null;
                    Object obj3 = jSONObject != null ? jSONObject.get("htmlLoadStage") : null;
                    Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
                    if ((num2 != null ? num2.intValue() : -1) == -1) {
                        return true;
                    }
                    if (jSONArray == null || jSONArray.isEmpty()) {
                        return true;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    try {
                        for (Object obj4 : jSONArray) {
                            if (obj4 instanceof String) {
                                List listM = w.M((CharSequence) obj4, new String[]{":"}, 0, 6);
                                if (listM.size() == 2) {
                                    int i = Integer.parseInt((String) listM.get(0));
                                    long j = Long.parseLong((String) listM.get(1));
                                    if (!linkedHashMap.containsKey(Integer.valueOf(i))) {
                                        linkedHashMap.put(Integer.valueOf(i), Long.valueOf(j));
                                    }
                                }
                            }
                        }
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (!linkedHashMap.containsKey(4)) {
                        return true;
                    }
                    Long l = (Long) linkedHashMap.get(0);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    Long l2 = (Long) linkedHashMap.get(1);
                    long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                    Long l3 = (Long) linkedHashMap.get(2);
                    long jLongValue3 = l3 != null ? l3.longValue() : 0L;
                    Long l4 = (Long) linkedHashMap.get(3);
                    long jLongValue4 = l4 != null ? l4.longValue() : 0L;
                    Long l5 = (Long) linkedHashMap.get(4);
                    return c() <= jLongValue || c() <= jLongValue2 || c() <= jLongValue3 || c() <= jLongValue4 || c() <= (l5 != null ? l5.longValue() : 0L);
                }
            }
        }
        return false;
    }

    public final double b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "484286654") ? ((Double) iSurgeon.surgeon$dispatch("484286654", new Object[]{this})).doubleValue() : this.b;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "534257662") ? ((Long) iSurgeon.surgeon$dispatch("534257662", new Object[]{this})).longValue() : Math.max(this.l, this.m);
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261652079")) {
            return (Map) iSurgeon.surgeon$dispatch("-1261652079", new Object[]{this});
        }
        Pair pair = new Pair("detectValid", String.valueOf(f()));
        Pair pair2 = new Pair("topContentRatio", String.valueOf(this.a));
        Pair pair3 = new Pair("bottomContentRatio", String.valueOf(this.b));
        Pair pair4 = new Pair("topElementCount", String.valueOf(this.f));
        Pair pair5 = new Pair("bottomElementCount", String.valueOf(this.g));
        Pair pair6 = new Pair("jsTiming", String.valueOf(this.h.getCode()));
        Pair pair7 = new Pair("cvTiming", String.valueOf(this.i.getCode()));
        Pair pair8 = new Pair("topElementRatio", String.valueOf(Math.min(this.c, 1.0f)));
        Pair pair9 = new Pair("bottomElementRatio", String.valueOf(Math.min(this.d, 1.0f)));
        Pair pair10 = new Pair("detectTime", String.valueOf(c()));
        Pair pair11 = new Pair("jsDetectTime", String.valueOf(this.l));
        Pair pair12 = new Pair("cvDetectTime", String.valueOf(this.m));
        Pair pair13 = new Pair("jsCost", String.valueOf(this.n));
        Pair pair14 = new Pair("cvCost", String.valueOf(this.o));
        Pair pair15 = new Pair("jsCount", String.valueOf(this.p));
        Pair pair16 = new Pair("cvCount", String.valueOf(this.q));
        String str = this.u;
        if (str.length() == 0) {
            str = "null";
        }
        Pair pair17 = new Pair("streamEnd", str);
        Pair pair18 = new Pair("isActive", String.valueOf(this.r));
        Pair pair19 = new Pair("pageStates", nr.b.a(this.s));
        Pair pair20 = new Pair("detectTimings", nr.b.a(this.t));
        WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
        return i0.i(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, new Pair("jsValidReport", nr.b.b(whiteDetectConfig.b0())), new Pair("allValidReport", nr.b.b(whiteDetectConfig.z()))});
    }

    public final double e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-848800814") ? ((Double) iSurgeon.surgeon$dispatch("-848800814", new Object[]{this})).doubleValue() : this.a;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1436942185") ? ((Boolean) iSurgeon.surgeon$dispatch("-1436942185", new Object[]{this})).booleanValue() : this.k;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "344549346") ? ((Boolean) iSurgeon.surgeon$dispatch("344549346", new Object[]{this})).booleanValue() : this.j;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365748075")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-365748075", new Object[]{this})).booleanValue();
        }
        return j() && i();
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258381973")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1258381973", new Object[]{this})).booleanValue();
        }
        WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
        return this.c < whiteDetectConfig.g0() || this.d < whiteDetectConfig.s();
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-407957414")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-407957414", new Object[]{this})).booleanValue();
        }
        WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
        return this.a < ((double) whiteDetectConfig.f0()) || this.b < ((double) whiteDetectConfig.r());
    }

    public final void k(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707447165")) {
            iSurgeon.surgeon$dispatch("-707447165", new Object[]{this, Long.valueOf(j)});
        } else if (this.e == DetectType.TYPE_CV) {
            this.o = j;
        } else {
            this.n = j;
        }
    }

    public final void l(@NotNull List list, @NotNull List list2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1987051160")) {
            iSurgeon.surgeon$dispatch("-1987051160", new Object[]{this, Boolean.valueOf(z), list, list2});
            return;
        }
        kotlin.jvm.internal.i.f(list, "pageStates");
        kotlin.jvm.internal.i.f(list2, "detectTimings");
        this.r = z;
        this.s = list;
        this.t = list2;
    }

    public final void m(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558003706")) {
            iSurgeon.surgeon$dispatch("-1558003706", new Object[]{this, Long.valueOf(j)});
        } else if (this.e == DetectType.TYPE_CV) {
            this.m = j;
        } else {
            this.l = j;
        }
    }

    public final void n(@NotNull DetectTiming detectTiming) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290190589")) {
            iSurgeon.surgeon$dispatch("-290190589", new Object[]{this, detectTiming});
            return;
        }
        kotlin.jvm.internal.i.f(detectTiming, "timing");
        if (this.e == DetectType.TYPE_CV) {
            this.i = detectTiming;
        } else {
            this.h = detectTiming;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263007250")) {
            return (String) iSurgeon.surgeon$dispatch("263007250", new Object[]{this});
        }
        DetectType detectType = DetectType.TYPE_CV;
        double d = this.b;
        double d2 = this.a;
        boolean z = this.j;
        DetectType detectType2 = this.e;
        if (detectType2 == detectType) {
            return z + ", topRatio=" + d2 + ", bottomRatio=" + d + ", cvTiming=" + this.i + ')';
        }
        DetectType detectType3 = DetectType.TYPE_JS;
        int i = this.g;
        int i2 = this.f;
        if (detectType2 == detectType3) {
            return "(, topCount=" + i2 + ", bottomCount=" + i + ", topElementRatio=" + this.c + ", bottomElementRatio=" + this.d + ", jsTiming=" + this.h + ')';
        }
        return z + ", topRatio=" + d2 + ", bottomRatio=" + d + ", topCount=" + i2 + ", bottomCount=" + i + ", jsTiming=" + this.h + ", cvTiming=" + this.i + ')';
    }
}
