package com.aliexpress.adc.sre.white;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import com.taobao.message.kit.constant.NetworkConstants;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f15759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f15760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f15761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f15762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public DetectType f15763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public DetectTiming f15766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public DetectTiming f15767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15768j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f15770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f15771m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f15772n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f15773o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f15774p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f15775q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f15776r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public List<String> f15777s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public List<String> f15778t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public String f15779u;

    public c(int i12, int i13, float f12, float f13, boolean z12, int i14, @NotNull String str) {
        this.f15763e = DetectType.TYPE_CV;
        DetectTiming detectTiming = DetectTiming.TIME_ON_PAGE_RENDER_END;
        this.f15766h = detectTiming;
        this.f15767i = detectTiming;
        this.f15779u = "";
        this.f15763e = DetectType.TYPE_JS;
        this.f15765g = i13;
        this.f15764f = i12;
        this.f15768j = z12;
        this.f15761c = f12;
        this.f15762d = f13;
        this.f15774p = i14;
        this.f15779u = str;
    }

    public final boolean a(@Nullable JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600672695")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1600672695", new Object[]{this, str, jSONObject})).booleanValue();
        }
        if (!str.equals("destroy")) {
            WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.f15717d;
            if (whiteDetectConfig.J()) {
                if (!f()) {
                    return true;
                }
                if (h()) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2004351379") ? ((Boolean) iSurgeon2.surgeon$dispatch("-2004351379", new Object[]{this})).booleanValue() : this.f15759a >= ((double) whiteDetectConfig.f0()) || this.f15761c >= whiteDetectConfig.g0()) {
                        Object obj = jSONObject != null ? jSONObject.get("pageId") : null;
                        if (!y.A(whiteDetectConfig.y(), obj instanceof String ? (String) obj : null)) {
                            Object obj2 = jSONObject != null ? jSONObject.get(NetworkConstants.ResponseDataKey.RESPONSE_CODE) : null;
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
                                List listM = w.M((CharSequence) obj4, new String[]{Constants.Symbol.COLON}, 0, 6);
                                if (listM.size() == 2) {
                                    int i12 = Integer.parseInt((String) listM.get(0));
                                    long j12 = Long.parseLong((String) listM.get(1));
                                    if (!linkedHashMap.containsKey(Integer.valueOf(i12))) {
                                        linkedHashMap.put(Integer.valueOf(i12), Long.valueOf(j12));
                                    }
                                }
                            }
                        }
                        Result.m197constructorimpl(kotlin.l.f58020a);
                    } catch (Throwable th2) {
                        Result.m197constructorimpl(kotlin.g.a(th2));
                    }
                    if (!linkedHashMap.containsKey(4)) {
                        return true;
                    }
                    Long l12 = (Long) linkedHashMap.get(0);
                    long jLongValue = l12 != null ? l12.longValue() : 0L;
                    Long l13 = (Long) linkedHashMap.get(1);
                    long jLongValue2 = l13 != null ? l13.longValue() : 0L;
                    Long l14 = (Long) linkedHashMap.get(2);
                    long jLongValue3 = l14 != null ? l14.longValue() : 0L;
                    Long l15 = (Long) linkedHashMap.get(3);
                    long jLongValue4 = l15 != null ? l15.longValue() : 0L;
                    Long l16 = (Long) linkedHashMap.get(4);
                    return c() <= jLongValue || c() <= jLongValue2 || c() <= jLongValue3 || c() <= jLongValue4 || c() <= (l16 != null ? l16.longValue() : 0L);
                }
            }
        }
        return false;
    }

    public final double b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "484286654") ? ((Double) iSurgeon.surgeon$dispatch("484286654", new Object[]{this})).doubleValue() : this.f15760b;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "534257662") ? ((Long) iSurgeon.surgeon$dispatch("534257662", new Object[]{this})).longValue() : Math.max(this.f15770l, this.f15771m);
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261652079")) {
            return (Map) iSurgeon.surgeon$dispatch("-1261652079", new Object[]{this});
        }
        Pair pair = new Pair("detectValid", String.valueOf(f()));
        Pair pair2 = new Pair("topContentRatio", String.valueOf(this.f15759a));
        Pair pair3 = new Pair("bottomContentRatio", String.valueOf(this.f15760b));
        Pair pair4 = new Pair("topElementCount", String.valueOf(this.f15764f));
        Pair pair5 = new Pair("bottomElementCount", String.valueOf(this.f15765g));
        Pair pair6 = new Pair("jsTiming", String.valueOf(this.f15766h.getCode()));
        Pair pair7 = new Pair("cvTiming", String.valueOf(this.f15767i.getCode()));
        Pair pair8 = new Pair("topElementRatio", String.valueOf(Math.min(this.f15761c, 1.0f)));
        Pair pair9 = new Pair("bottomElementRatio", String.valueOf(Math.min(this.f15762d, 1.0f)));
        Pair pair10 = new Pair("detectTime", String.valueOf(c()));
        Pair pair11 = new Pair("jsDetectTime", String.valueOf(this.f15770l));
        Pair pair12 = new Pair("cvDetectTime", String.valueOf(this.f15771m));
        Pair pair13 = new Pair("jsCost", String.valueOf(this.f15772n));
        Pair pair14 = new Pair("cvCost", String.valueOf(this.f15773o));
        Pair pair15 = new Pair("jsCount", String.valueOf(this.f15774p));
        Pair pair16 = new Pair("cvCount", String.valueOf(this.f15775q));
        String str = this.f15779u;
        if (str.length() == 0) {
            str = "null";
        }
        Pair pair17 = new Pair("streamEnd", str);
        Pair pair18 = new Pair("isActive", String.valueOf(this.f15776r));
        Pair pair19 = new Pair("pageStates", nr.b.a(this.f15777s));
        Pair pair20 = new Pair("detectTimings", nr.b.a(this.f15778t));
        WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.f15717d;
        return i0.i(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, new Pair("jsValidReport", nr.b.b(whiteDetectConfig.b0())), new Pair("allValidReport", nr.b.b(whiteDetectConfig.z())));
    }

    public final double e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-848800814") ? ((Double) iSurgeon.surgeon$dispatch("-848800814", new Object[]{this})).doubleValue() : this.f15759a;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1436942185") ? ((Boolean) iSurgeon.surgeon$dispatch("-1436942185", new Object[]{this})).booleanValue() : this.f15769k;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "344549346") ? ((Boolean) iSurgeon.surgeon$dispatch("344549346", new Object[]{this})).booleanValue() : this.f15768j;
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
        WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.f15717d;
        return this.f15761c < whiteDetectConfig.g0() || this.f15762d < whiteDetectConfig.s();
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-407957414")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-407957414", new Object[]{this})).booleanValue();
        }
        WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.f15717d;
        return this.f15759a < ((double) whiteDetectConfig.f0()) || this.f15760b < ((double) whiteDetectConfig.r());
    }

    public final void k(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707447165")) {
            iSurgeon.surgeon$dispatch("-707447165", new Object[]{this, Long.valueOf(j12)});
        } else if (this.f15763e == DetectType.TYPE_CV) {
            this.f15773o = j12;
        } else {
            this.f15772n = j12;
        }
    }

    public final void l(@NotNull List pageStates, @NotNull List detectTimings, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1987051160")) {
            iSurgeon.surgeon$dispatch("-1987051160", new Object[]{this, Boolean.valueOf(z12), pageStates, detectTimings});
            return;
        }
        kotlin.jvm.internal.i.f(pageStates, "pageStates");
        kotlin.jvm.internal.i.f(detectTimings, "detectTimings");
        this.f15776r = z12;
        this.f15777s = pageStates;
        this.f15778t = detectTimings;
    }

    public final void m(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558003706")) {
            iSurgeon.surgeon$dispatch("-1558003706", new Object[]{this, Long.valueOf(j12)});
        } else if (this.f15763e == DetectType.TYPE_CV) {
            this.f15771m = j12;
        } else {
            this.f15770l = j12;
        }
    }

    public final void n(@NotNull DetectTiming timing) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290190589")) {
            iSurgeon.surgeon$dispatch("-290190589", new Object[]{this, timing});
            return;
        }
        kotlin.jvm.internal.i.f(timing, "timing");
        if (this.f15763e == DetectType.TYPE_CV) {
            this.f15767i = timing;
        } else {
            this.f15766h = timing;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263007250")) {
            return (String) iSurgeon.surgeon$dispatch("263007250", new Object[]{this});
        }
        DetectType detectType = DetectType.TYPE_CV;
        double d12 = this.f15760b;
        double d13 = this.f15759a;
        boolean z12 = this.f15768j;
        DetectType detectType2 = this.f15763e;
        if (detectType2 == detectType) {
            return z12 + ", topRatio=" + d13 + ", bottomRatio=" + d12 + ", cvTiming=" + this.f15767i + ')';
        }
        DetectType detectType3 = DetectType.TYPE_JS;
        int i12 = this.f15765g;
        int i13 = this.f15764f;
        if (detectType2 == detectType3) {
            return "(, topCount=" + i13 + ", bottomCount=" + i12 + ", topElementRatio=" + this.f15761c + ", bottomElementRatio=" + this.f15762d + ", jsTiming=" + this.f15766h + ')';
        }
        return z12 + ", topRatio=" + d13 + ", bottomRatio=" + d12 + ", topCount=" + i13 + ", bottomCount=" + i12 + ", jsTiming=" + this.f15766h + ", cvTiming=" + this.f15767i + ')';
    }
}
