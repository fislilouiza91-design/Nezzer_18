package com.taobao.analysis.v3;

import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.opentracing.impl.OTSpan;
import com.taobao.opentracing.impl.Reference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class NetworkAbilitySpanImpl extends AbilitySpanImpl implements FalcoNetworkAbilitySpan {
    public static final String CALL_BACK = "cb";
    public static final String CALL_BACK_DISPATCH = "cbDispatch";
    public static final String REQUEST_PROCESS = "reqProcess";
    public static final String REQUEST_SEND = "reqSend";
    public static final String REQUEST_START = "reqStart";
    public static final String RESPONSE_PROCESS = "resProcess";
    public static final String RESPONSE_RECEIVE = "resReceive";
    public static final String SERVER_RT = "serverRT";

    public NetworkAbilitySpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        super(tracer, str, str2, j, map, list, FalcoSpanLayer.NETWORK_ABILITY);
        FalcoNetworkAbilitySpan.LAUNCH_TYPE.set(this, Integer.valueOf(SceneIdentifier.getStartType()));
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void callbackDispatch(Long l) {
        finishLastStandardStage(l);
        standardStage(CALL_BACK_DISPATCH).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void callbackEnd(Long l) {
        standardStage(CALL_BACK).finish(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void callbackStart(Long l) {
        finishLastStandardStage(l);
        standardStage(CALL_BACK).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void requestProcessStart(Long l) {
        finishLastStandardStage(l);
        standardStage(REQUEST_PROCESS).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void requestSendStart(Long l) {
        finishLastStandardStage(l);
        standardStage(REQUEST_SEND).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void requestStart(Long l) {
        standardStage(REQUEST_START).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void responseProcessStart(Long l) {
        finishLastStandardStage(l);
        standardStage(RESPONSE_PROCESS).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void responseReceiveEnd(Long l) {
        finishLastStandardStage(l);
        standardStage(RESPONSE_RECEIVE).finish(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void responseReceiveStart(Long l) {
        finishLastStandardStage(l);
        standardStage(RESPONSE_RECEIVE).start(l);
    }

    @Override // com.taobao.analysis.v3.FalcoNetworkAbilitySpan
    public void serverRT(long j) {
        if (j <= 0) {
            return;
        }
        long jNowMicros = OTSpan.nowMicros();
        FalcoStageImpl falcoStageImplStandardStage = standardStage(SERVER_RT);
        falcoStageImplStandardStage.start(Long.valueOf(jNowMicros - j));
        falcoStageImplStandardStage.finish(Long.valueOf(jNowMicros));
    }
}
