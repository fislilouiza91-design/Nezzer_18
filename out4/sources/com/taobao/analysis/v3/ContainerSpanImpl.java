package com.taobao.analysis.v3;

import com.taobao.opentracing.impl.Reference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ContainerSpanImpl extends FalcoSpanImpl implements FalcoContainerSpan {
    public static String DATA_PARSE = "dataParse";
    public static String NETWORK_REQUEST = "netRequest";
    public static String PRE_PROCESS = "preProcess";
    public static String VIEW_RENDER = "viewRender";

    public ContainerSpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        super(tracer, str, str2, j, map, list, FalcoSpanLayer.FRAMEWORK_CONTAINER);
    }

    @Override // com.taobao.analysis.v3.FalcoContainerSpan
    public void dataParseStart(Long l) {
        finishLastStandardStage(l);
        standardStage(DATA_PARSE).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoContainerSpan
    public void networkRequestStart(Long l) {
        finishLastStandardStage(l);
        standardStage(NETWORK_REQUEST).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoContainerSpan
    public void preProcessStart(Long l) {
        standardStage(PRE_PROCESS).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoContainerSpan
    public void viewRenderEnd(Long l) {
        standardStage(VIEW_RENDER).finish(l);
    }

    @Override // com.taobao.analysis.v3.FalcoContainerSpan
    public void viewRenderStart(Long l) {
        finishLastStandardStage(l);
        standardStage(VIEW_RENDER).start(l);
    }
}
