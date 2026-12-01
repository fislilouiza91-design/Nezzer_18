package com.taobao.analysis.v3;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import anet.channel.util.ALog;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.NWFullTracePlugin;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;
import com.taobao.opentracing.impl.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class MetricsFactory {
    private static String MONITOR_FULL_TRACE_POINT = "full_trace_v3_";
    private static String MONITOR_MODULE = "networkAnalysis";
    private static String MONITOR_SUFFIX_POINT = "_monitor";
    private static final String TAG = "falco.Metrics";
    private FalcoTracer falcoTracer;
    private List<String> moduleList = new ArrayList();
    private Map<String, String> spanMetricMap = new HashMap();
    private Set<String> dimensionKeys = new HashSet();
    private Set<String> measureKeys = new HashSet();

    public MetricsFactory(FalcoTracer falcoTracer) {
        this.falcoTracer = falcoTracer;
        initSpanMetricMap();
        fillDimension();
        fillMeasure();
    }

    private void commitMetrics(String str, FalcoSpanImpl falcoSpanImpl) throws Exception {
        double dDoubleValue;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put(SpanField.TRACE_SIZE, Double.valueOf(falcoSpanImpl.getTraceSize()));
        map2.put(SpanField.LOG_SIZE, Double.valueOf(falcoSpanImpl.getLogSize()));
        map.put(SpanField.TRACE_ID, falcoSpanImpl.context().toTraceId());
        map.put(SpanField.SPAN_ID, falcoSpanImpl.context().toSpanId());
        map.put(SpanField.OPERATION_NAME, falcoSpanImpl.operationName());
        map.put(SpanField.START_TIME, String.valueOf(falcoSpanImpl.startTime()));
        map.put(SpanField.FINISH_TIME, String.valueOf(falcoSpanImpl.finishTime()));
        map.put(convertToMetricFiled(SpanField.SCENE), falcoSpanImpl.getScene());
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : falcoSpanImpl.tags().entrySet()) {
            String strConvertToMetricFiled = convertToMetricFiled((String) entry.getKey());
            String strValueOf = String.valueOf(entry.getValue() != null ? entry.getValue() : "");
            if (this.dimensionKeys.contains(strConvertToMetricFiled)) {
                map.put(strConvertToMetricFiled, strValueOf);
            } else if (this.measureKeys.contains(strConvertToMetricFiled)) {
                try {
                    dDoubleValue = Double.valueOf(strValueOf).doubleValue();
                } catch (Exception unused) {
                    dDoubleValue = 0.0d;
                }
                map2.put(strConvertToMetricFiled, Double.valueOf(dDoubleValue));
            } else {
                if (sb.length() > 0) {
                    sb.append(Constants.Symbol.COMMA);
                }
                sb.append(Utils.urlEncode(strConvertToMetricFiled));
                sb.append("=");
                sb.append(Utils.urlEncode(strValueOf));
            }
        }
        if (sb.length() > 0) {
            map.put(SpanField.TAGS, sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry2 : falcoSpanImpl.context().baggageItems()) {
            String str2 = (String) entry2.getKey();
            String str3 = (String) entry2.getValue();
            if (!SpanField.SCENE.equals(str2)) {
                if (sb2.length() > 0) {
                    sb2.append(Constants.Symbol.COMMA);
                }
                sb2.append(Utils.urlEncode(str2));
                sb2.append("=");
                sb2.append(Utils.urlEncode(str3));
            }
        }
        if (sb2.length() > 0) {
            map.put(SpanField.BAGGAGE, sb2.toString());
        }
        ALog.c(TAG, "[commitMetrics]", (String) null, new Object[]{AppMonitorUtils.P_KEY_POINT, str, "dimension", map, "measure", map2});
        if (this.falcoTracer.metrics() != null) {
            this.falcoTracer.metrics().onCommit(MONITOR_MODULE, str, map2, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitSpanToFullSamplingTable(FalcoSpanImpl falcoSpanImpl) {
        String module = falcoSpanImpl.getModule();
        if (TextUtils.isEmpty(module)) {
            return;
        }
        String str = MONITOR_FULL_TRACE_POINT + module.trim() + MONITOR_SUFFIX_POINT;
        if (!this.moduleList.contains(str)) {
            this.moduleList.add(str);
            if (this.falcoTracer.metrics() != null) {
                this.falcoTracer.metrics().onRegister(MONITOR_MODULE, str, this.measureKeys, this.dimensionKeys);
            }
        }
        try {
            if (FullTraceAnalysis.getInstance().isImportantMtopApi("mtop".equals(module) ? (String) falcoSpanImpl.getTagItem(FalcoNetworkAbilitySpan.API_NAME.getKey()) : null) || FullTraceAnalysis.getInstance().isImportantUser()) {
                ALog.e(TAG, "[commitSpanToFullSamplingTable].", (String) null, new Object[0]);
                commitMetrics(str, falcoSpanImpl);
            }
        } catch (Exception e) {
            ALog.d(TAG, "[commitSpanToSamplingTable] error.", (String) null, e, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitSpanToSamplingTable(FalcoSpanImpl falcoSpanImpl) {
        String module = falcoSpanImpl.getModule();
        if (TextUtils.isEmpty(module)) {
            return;
        }
        String str = MONITOR_FULL_TRACE_POINT + module.trim();
        if (!this.moduleList.contains(str)) {
            this.moduleList.add(str);
            if (this.falcoTracer.metrics() != null) {
                this.falcoTracer.metrics().onRegister(MONITOR_MODULE, str, this.measureKeys, this.dimensionKeys);
            }
        }
        try {
            commitMetrics(str, falcoSpanImpl);
        } catch (Exception e) {
            ALog.d(TAG, "[commitSpanToSamplingTable] error.", (String) null, e, new Object[0]);
        }
    }

    private String convertToMetricFiled(String str) {
        String str2 = this.spanMetricMap.get(str);
        return TextUtils.isEmpty(str2) ? str : str2;
    }

    private void fillDimension() {
        this.dimensionKeys.add(SpanField.TRACE_ID);
        this.dimensionKeys.add(SpanField.SPAN_ID);
        this.dimensionKeys.add(SpanField.OPERATION_NAME);
        this.dimensionKeys.add(SpanField.START_TIME);
        this.dimensionKeys.add(SpanField.FINISH_TIME);
        this.dimensionKeys.add(SpanField.TAGS);
        this.dimensionKeys.add(SpanField.BAGGAGE);
        this.dimensionKeys.add(SpanField.TRACE_SIZE);
        this.dimensionKeys.add(SpanField.LOG_SIZE);
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.MODULE.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.LAYER.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.STATUS.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.STAGES.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(FalcoSpanImpl.PARENT_STAGE.getKey()));
        this.dimensionKeys.add(convertToMetricFiled(SpanField.SCENE));
        this.dimensionKeys.add(FalcoSpan.ERROR_CODE.getKey());
    }

    private void fillMeasure() {
        this.measureKeys.add(FalcoNetworkAbilitySpan.REQ_INFLATE_SIZE.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.REQ_DEFLATE_SIZE.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.RSP_INFLATE_SIZE.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.RSP_DEFLATE_SIZE.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.DESERIALIZE_TIME.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.MTOP_SIGN_TIME.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.FIRST_DATA_TIME.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.SEND_DATA_TIME.getKey());
        this.measureKeys.add(FalcoNetworkAbilitySpan.DISK_CACHE_LOOKUP_TIME.getKey());
    }

    private void initSpanMetricMap() {
        this.spanMetricMap.put(FalcoSpanImpl.MODULE.getKey(), "module");
        this.spanMetricMap.put(FalcoSpanImpl.LAYER.getKey(), "layer");
        this.spanMetricMap.put(FalcoSpanImpl.STATUS.getKey(), CommonConstant.KEY_STATUS);
        this.spanMetricMap.put(FalcoSpanImpl.STAGES.getKey(), NWFullTracePlugin.FullTraceJSParam.STAGES);
        this.spanMetricMap.put(FalcoSpanImpl.PARENT_STAGE.getKey(), "pStage");
        this.spanMetricMap.put(SpanField.SCENE, "scene");
    }

    public void commit(@NonNull final FalcoSpanImpl falcoSpanImpl) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.v3.MetricsFactory.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MetricsFactory.this.commitSpanToSamplingTable(falcoSpanImpl);
                    MetricsFactory.this.commitSpanToFullSamplingTable(falcoSpanImpl);
                } catch (Exception unused) {
                }
            }
        });
    }
}
