package c5;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoAbilitySpan;
import com.taobao.analysis.v3.FalcoBusinessSpan;
import com.taobao.analysis.v3.FalcoContainerSpan;
import com.taobao.analysis.v3.FalcoGlobalTracer;
import com.taobao.analysis.v3.FalcoSpan;
import com.taobao.analysis.v3.FalcoStage;
import com.taobao.analysis.v3.FalcoTracer;
import com.taobao.android.abilitykit.utils.JsonUtil;
import com.taobao.opentracing.api.SpanContext;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static FalcoAbilitySpan a(SpanContext spanContext) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349006364")) {
            return (FalcoAbilitySpan) iSurgeon.surgeon$dispatch("-1349006364", new Object[]{spanContext, "AHE", "Atomic"});
        }
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer != null && (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("AHE", "Atomic")) != null) {
                if (spanContext != null) {
                    falcoSpanBuilderBuildSpan.asChildOf(spanContext);
                }
                return falcoSpanBuilderBuildSpan.startAbilitySpan();
            }
            return null;
        } catch (Throwable th2) {
            n4.a.b(th2);
            return null;
        }
    }

    public static FalcoAbilitySpan b(Map map) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        SpanContext spanContextExtractMapToContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015620578")) {
            return (FalcoAbilitySpan) iSurgeon.surgeon$dispatch("2015620578", new Object[]{map, "AHE", "Atomic"});
        }
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer != null && (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("AHE", "Atomic")) != null) {
                if (map != null && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(map)) != null) {
                    falcoSpanBuilderBuildSpan.asChildOf(spanContextExtractMapToContext);
                }
                return falcoSpanBuilderBuildSpan.startAbilitySpan();
            }
            return null;
        } catch (Throwable th2) {
            n4.a.b(th2);
            return null;
        }
    }

    public static FalcoBusinessSpan c(String str, String str2) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142640227")) {
            return (FalcoBusinessSpan) iSurgeon.surgeon$dispatch("-2142640227", new Object[]{str, str2});
        }
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer != null && (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, str2)) != null) {
                return falcoSpanBuilderBuildSpan.startBusinessSpan();
            }
            return null;
        } catch (Throwable th2) {
            n4.a.b(th2);
            return null;
        }
    }

    public static FalcoContainerSpan d(String str, SpanContext spanContext) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448834300")) {
            return (FalcoContainerSpan) iSurgeon.surgeon$dispatch("-1448834300", new Object[]{spanContext, "AHE", str});
        }
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer != null && (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("AHE", str)) != null) {
                if (spanContext != null) {
                    falcoSpanBuilderBuildSpan.asChildOf(spanContext);
                }
                return falcoSpanBuilderBuildSpan.startContainerSpan();
            }
            return null;
        } catch (Throwable th2) {
            n4.a.b(th2);
            return null;
        }
    }

    public static FalcoContainerSpan e(String str, Map map) {
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan;
        SpanContext spanContextExtractMapToContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330087692")) {
            return (FalcoContainerSpan) iSurgeon.surgeon$dispatch("-330087692", new Object[]{map, "AHE", str});
        }
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer != null && (falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("AHE", str)) != null) {
                if (map != null && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(map)) != null) {
                    falcoSpanBuilderBuildSpan.asChildOf(spanContextExtractMapToContext);
                }
                return falcoSpanBuilderBuildSpan.startContainerSpan();
            }
            return null;
        } catch (Throwable th2) {
            n4.a.b(th2);
            return null;
        }
    }

    @Nullable
    public static FalcoStage f(FalcoContainerSpan falcoContainerSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439319074")) {
            return (FalcoStage) iSurgeon.surgeon$dispatch("1439319074", new Object[]{falcoContainerSpan});
        }
        if (falcoContainerSpan == null) {
            return null;
        }
        try {
            return falcoContainerSpan.customStage("AHEAbility");
        } catch (Throwable th2) {
            n4.a.b(th2);
            return null;
        }
    }

    @Nullable
    public static FalcoStage g(FalcoContainerSpan falcoContainerSpan, @Nullable JSONObject jSONObject) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427442360")) {
            return (FalcoStage) iSurgeon.surgeon$dispatch("427442360", new Object[]{falcoContainerSpan, jSONObject});
        }
        if (falcoContainerSpan != null) {
            try {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "433226876")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("433226876", new Object[]{jSONObject})).booleanValue();
                } else if (TextUtils.isEmpty(JsonUtil.getString(jSONObject, "stage", CodeInputView.EMPTY_TEXT))) {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    return falcoContainerSpan.customStage(JsonUtil.getString(jSONObject, "stage", CodeInputView.EMPTY_TEXT));
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
        return null;
    }

    public static void h(FalcoStage falcoStage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682116811")) {
            iSurgeon.surgeon$dispatch("1682116811", new Object[]{falcoStage});
            return;
        }
        if (falcoStage == null) {
            return;
        }
        try {
            b5.a.f("AHEOpenTracerUtil", "finishStage： " + falcoStage.name());
            falcoStage.finish(Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public static Map i(FalcoContainerSpan falcoContainerSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-514338359")) {
            return (Map) iSurgeon.surgeon$dispatch("-514338359", new Object[]{falcoContainerSpan});
        }
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null || falcoContainerSpan == null) {
                return null;
            }
            return falcoTracer.injectContextToMap(falcoContainerSpan.context());
        } catch (Throwable th2) {
            n4.a.b(th2);
            return null;
        }
    }

    public static Map<String, String> j(FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668837256")) {
            return (Map) iSurgeon.surgeon$dispatch("1668837256", new Object[]{falcoSpan});
        }
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null || falcoSpan == null) {
            return null;
        }
        return falcoTracer.injectContextToMap(falcoSpan.context());
    }

    public static void k(FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1620770604")) {
            iSurgeon.surgeon$dispatch("1620770604", new Object[]{falcoSpan});
        } else {
            if (falcoSpan == null) {
                return;
            }
            try {
                falcoSpan.finish();
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public static void l(FalcoSpan falcoSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48547152")) {
            iSurgeon.surgeon$dispatch("48547152", new Object[]{falcoSpan});
        } else {
            if (falcoSpan == null) {
                return;
            }
            try {
                falcoSpan.startTime();
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public static void m(FalcoAbilitySpan falcoAbilitySpan, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1313457597")) {
            iSurgeon.surgeon$dispatch("-1313457597", new Object[]{falcoAbilitySpan, str});
            return;
        }
        if (falcoAbilitySpan == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            falcoAbilitySpan.releaseLog(str);
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public static void n(FalcoContainerSpan falcoContainerSpan, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "763325239")) {
            iSurgeon.surgeon$dispatch("763325239", new Object[]{falcoContainerSpan, str});
        } else {
            if (falcoContainerSpan == null) {
                return;
            }
            try {
                falcoContainerSpan.setTag(AHESnapshotModel.KEY_ERROR_MSG, str);
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public static void o(FalcoContainerSpan falcoContainerSpan, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208449839")) {
            iSurgeon.surgeon$dispatch("208449839", new Object[]{falcoContainerSpan, "onBindEnd", Long.valueOf(j10)});
        } else {
            if (falcoContainerSpan == null) {
                return;
            }
            try {
                falcoContainerSpan.setTag("onBindEnd", Long.valueOf(j10));
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public static void p(FalcoSpan falcoSpan, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844596033")) {
            iSurgeon.surgeon$dispatch("-1844596033", new Object[]{falcoSpan, str, str2});
        } else {
            if (falcoSpan == null) {
                return;
            }
            try {
                falcoSpan.setTag(str, str2);
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public static void q(FalcoStage falcoStage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606364754")) {
            iSurgeon.surgeon$dispatch("-606364754", new Object[]{falcoStage});
            return;
        }
        if (falcoStage == null) {
            return;
        }
        try {
            b5.a.f("AHEOpenTracerUtil", "startStage： " + falcoStage.name());
            falcoStage.start(Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }
}
