package com.taobao.analysis.v3;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import aq0.a0;
import com.taobao.analysis.util.Switcher;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.tag.IntTag;
import com.taobao.opentracing.api.tag.ListTag;
import com.taobao.opentracing.api.tag.StringTag;
import com.taobao.opentracing.impl.OTSpan;
import com.taobao.opentracing.impl.Reference;
import com.taobao.opentracing.impl.Utils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class FalcoSpanImpl extends OTSpan implements FalcoSpan {
    private static final String DEFAULT_SCENE_NAME = "unknownScene";
    private boolean allowLogMetric;
    private StageList customStages;
    private Tracer falcoTracer;
    private boolean isReportMetrics;
    private int logSize;
    private StageList standardStages;
    public String status;
    private int traceSize;
    static final StringTag MODULE = new StringTag("_module");
    static final IntTag STATUS = new IntTag("_status");
    static final StringTag LAYER = new StringTag("_layer");
    static final ListTag STAGES = new ListTag("_stages");
    static final StringTag PARENT_STAGE = new StringTag("_pStage");
    private static CopyOnWriteArrayList<String> spanWhiteList = new CopyOnWriteArrayList<>();

    public FalcoSpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list, String str3) {
        super(tracer, str2, j, map, list);
        this.standardStages = new StageList();
        this.customStages = new StageList();
        boolean z = false;
        this.traceSize = 0;
        this.logSize = 0;
        this.status = FalcoSpanStatus.UNFINISHED;
        this.falcoTracer = tracer;
        MODULE.set(this, str2);
        STATUS.set(this, 0);
        LAYER.set(this, str3);
        if (isRootSpan()) {
            if (TextUtils.isEmpty(str)) {
                setBaggageItem(SpanField.SCENE, DEFAULT_SCENE_NAME);
            } else {
                setBaggageItem(SpanField.SCENE, str);
            }
        }
        String baggageItem = getBaggageItem(SpanField.STAGE);
        if (!TextUtils.isEmpty(baggageItem)) {
            PARENT_STAGE.set(this, baggageItem);
            setBaggageItem(SpanField.STAGE, (String) null);
        }
        if (isAllowLogAndMetric() && !isFinished()) {
            z = true;
        }
        this.allowLogMetric = z;
        this.isReportMetrics = this.falcoTracer.isAllowMetricsReport(getBaggageItem(SpanField.SCENE));
        if (this.allowLogMetric) {
            this.falcoTracer.logger().startSpan(this);
        }
    }

    private String formatLog(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context().toTraceId());
        sb.append(Constants.Symbol.COMMA);
        sb.append(context().toSpanId());
        sb.append(Constants.Symbol.COMMA);
        sb.append(operationName());
        sb.append(Constants.Symbol.COMMA);
        Object tagItem = getTagItem(STAGES.getKey());
        if (tagItem != null) {
            sb.append(tagItem);
        }
        return a0.b(sb, "|", str);
    }

    private int getStatusCodeMap(String str) {
        if (FalcoSpanStatus.SUCCEED.equals(str)) {
            return 1;
        }
        if (FalcoSpanStatus.FAILED.equals(str)) {
            return 2;
        }
        return FalcoSpanStatus.CANCEL.equals(str) ? 3 : 0;
    }

    private boolean isAllowLogAndMetric() {
        if (Switcher.isLocalFullTraceV3Enable() || this.falcoTracer.isInSceneWhiteList(getScene())) {
            return true;
        }
        if (!this.falcoTracer.isInModuleWhiteList(getModule()) || !isRootSpan()) {
            return spanWhiteList.contains(context().toTraceId());
        }
        spanWhiteList.add(context().toTraceId());
        return true;
    }

    private void setStages() {
        finishLastStandardStage(Long.valueOf(OTSpan.nowMicros()));
        StageList stageList = this.customStages.size() > 0 ? this.customStages : this.standardStages;
        if (stageList.isEmpty()) {
            return;
        }
        STAGES.set(this, stageList);
    }

    @Override // com.taobao.analysis.v3.FalcoSpan
    public FalcoStage customStage(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (FalcoStageImpl falcoStageImpl : this.customStages) {
            if (str.equals(falcoStageImpl.name())) {
                return falcoStageImpl;
            }
        }
        CustomStage customStage = new CustomStage(str);
        this.customStages.add(customStage);
        setBaggageItem(SpanField.STAGE, str);
        return customStage;
    }

    @Override // com.taobao.analysis.v3.FalcoSpan
    public void debugLog(String str) {
        if (this.allowLogMetric) {
            this.falcoTracer.logger().debugLog(this, formatLog(str));
        }
    }

    @Override // com.taobao.analysis.v3.FalcoSpan
    public void finish(String str) {
        finish(OTSpan.nowMicros(), str);
    }

    public void finishLastStandardStage(Long l) {
        int size = this.standardStages.size();
        if (size <= 0) {
            return;
        }
        for (int i = size - 1; i >= 0; i--) {
            FalcoStageImpl falcoStageImpl = this.standardStages.get(i);
            if (falcoStageImpl.finishTime <= 0) {
                falcoStageImpl.finish(l);
                return;
            }
        }
    }

    @Override // com.taobao.analysis.v3.FalcoSpan
    public String getLayer() {
        return String.valueOf(getTagItem(LAYER.getKey()));
    }

    public int getLogSize() {
        return this.logSize;
    }

    @Override // com.taobao.analysis.v3.FalcoSpan
    public String getModule() {
        return String.valueOf(getTagItem(MODULE.getKey()));
    }

    public String getParentStage() {
        Object tagItem = getTagItem(PARENT_STAGE.getKey());
        return tagItem != null ? String.valueOf(tagItem) : "";
    }

    @Override // com.taobao.analysis.v3.FalcoSpan
    public String getScene() {
        return getBaggageItem(SpanField.SCENE);
    }

    public int getTraceSize() {
        return this.traceSize;
    }

    @Override // com.taobao.analysis.v3.FalcoSpan
    public void releaseLog(String str) {
        if (this.allowLogMetric) {
            this.logSize = str.length() + this.logSize;
            this.falcoTracer.logger().releaseLog(this, formatLog(str));
        }
    }

    public FalcoStageImpl standardStage(@NonNull String str) {
        for (FalcoStageImpl falcoStageImpl : this.standardStages) {
            if (str.equals(falcoStageImpl.name())) {
                return falcoStageImpl;
            }
        }
        StandardStage standardStage = new StandardStage(str);
        this.standardStages.add(standardStage);
        if (this.customStages.size() <= 0) {
            setBaggageItem(SpanField.STAGE, str);
        }
        return standardStage;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(context().toTraceId());
        sb.append(Constants.Symbol.COMMA);
        sb.append(context().toSpanId());
        sb.append(Constants.Symbol.COMMA);
        sb.append(Utils.urlEncode(operationName()));
        sb.append(Constants.Symbol.COMMA);
        sb.append(startTime());
        sb.append(Constants.Symbol.COMMA);
        sb.append(getDurationMicroseconds());
        sb.append(Constants.Symbol.COMMA);
        sb.append(Utils.urlEncode(getLayer()));
        sb.append(Constants.Symbol.COMMA);
        sb.append(Utils.urlEncode(getScene()));
        sb.append(Constants.Symbol.COMMA);
        sb.append(Utils.urlEncode(getParentStage()));
        sb.append(Constants.Symbol.COMMA);
        sb.append(Utils.urlEncode(getModule()));
        sb.append(Constants.Symbol.COMMA);
        sb.append(getStatusCodeMap(this.status));
        sb.append("|");
        boolean z = false;
        boolean z2 = false;
        for (Map.Entry entry : context().baggageItems()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !SpanField.SCENE.equals(str) && !SpanField.STAGE.equals(str)) {
                if (z2) {
                    sb.append(Constants.Symbol.COMMA);
                }
                sb.append(Utils.urlEncode(str));
                sb.append("=");
                sb.append(Utils.urlEncode(str2));
                z2 = true;
            }
        }
        sb.append("|");
        for (Map.Entry entry2 : tags().entrySet()) {
            String str3 = (String) entry2.getKey();
            Object value = entry2.getValue();
            if (!TextUtils.isEmpty(str3) && value != null && !LAYER.getKey().equals(str3) && !MODULE.getKey().equals(str3) && !STATUS.getKey().equals(str3) && !STAGES.getKey().equals(str3) && !PARENT_STAGE.getKey().equals(str3)) {
                if (z) {
                    sb.append(Constants.Symbol.COMMA);
                }
                sb.append(Utils.urlEncode(str3));
                sb.append("=");
                sb.append(Utils.urlEncode(String.valueOf(value)));
                z = true;
            }
        }
        sb.append("|");
        Object tagItem = getTagItem(STAGES.getKey());
        if (tagItem != null) {
            sb.append(tagItem);
        }
        String string = sb.toString();
        this.traceSize = string.length() + this.traceSize;
        return string;
    }

    public void finish() {
        finish(FalcoSpanStatus.SUCCEED);
    }

    /* JADX INFO: renamed from: log, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Span m109log(long j, Map map) {
        return log(j, (Map<String, ?>) map);
    }

    public void finish(long j) {
        finish(j, FalcoSpanStatus.SUCCEED);
    }

    @Override // com.taobao.analysis.v3.FalcoSpan
    public void finish(long j, String str) {
        if (isFinished()) {
            return;
        }
        this.status = str;
        STATUS.set(this, Integer.valueOf(getStatusCodeMap(str)));
        setStages();
        super.finish(j);
        if (this.allowLogMetric) {
            this.falcoTracer.logger().finishSpan(this);
            if (this.isReportMetrics) {
                this.falcoTracer.metricsFactory().commit(this);
            }
            if (isRootSpan()) {
                spanWhiteList.remove(context().toTraceId());
            }
        }
    }

    /* JADX INFO: renamed from: log, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Span m111log(Map map) {
        return log((Map<String, ?>) map);
    }

    public FalcoSpan log(Map<String, ?> map) {
        return (!this.allowLogMetric || map == null) ? this : m110log(map.toString());
    }

    /* JADX INFO: renamed from: log, reason: merged with bridge method [inline-methods] */
    public FalcoSpan m110log(String str) {
        if (this.allowLogMetric && !TextUtils.isEmpty(str)) {
            this.logSize = str.length() + this.logSize;
            this.falcoTracer.logger().releaseLog(this, formatLog(str));
        }
        return this;
    }

    public FalcoSpan log(long j, Map<String, ?> map) {
        if (!this.allowLogMetric || map == null) {
            return this;
        }
        return m110log(j + Constants.Symbol.COMMA + map.toString());
    }

    /* JADX INFO: renamed from: log, reason: merged with bridge method [inline-methods] */
    public FalcoSpan m108log(long j, String str) {
        return (!this.allowLogMetric || TextUtils.isEmpty(str)) ? this : m110log(str);
    }
}
