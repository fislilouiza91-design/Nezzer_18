package com.taobao.analysis.v3;

import com.taobao.opentracing.impl.Reference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class AbilitySpanImpl extends FalcoSpanImpl implements FalcoAbilitySpan {
    public static final String INVOKE = "invoke";
    public static final String POST_PROCESS = "postProcess";
    public static final String PRE_PROCESS = "preProcess";

    public AbilitySpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        this(tracer, str, str2, j, map, list, FalcoSpanLayer.ABILITY);
    }

    @Override // com.taobao.analysis.v3.FalcoAbilitySpan
    public void invokeStart(Long l) {
        finishLastStandardStage(l);
        standardStage(INVOKE).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoAbilitySpan
    public void postProcessEnd(Long l) {
        standardStage(POST_PROCESS).finish(l);
    }

    @Override // com.taobao.analysis.v3.FalcoAbilitySpan
    public void postProcessStart(Long l) {
        finishLastStandardStage(l);
        standardStage(POST_PROCESS).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoAbilitySpan
    public void preProcessStart(Long l) {
        standardStage(PRE_PROCESS).start(l);
    }

    public AbilitySpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list, String str3) {
        super(tracer, str, str2, j, map, list, str3);
    }
}
