package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuPanelFragment$registerEventBus$2 extends FunctionReferenceImpl implements kv1.l<JSONObject, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuPanelFragment$registerEventBus$2(Object obj) {
        super(1, obj, AISkuPanelFragment.class, "navToEvaluation", "navToEvaluation(Lcom/alibaba/fastjson/JSONObject;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((JSONObject) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1222249401")) {
            iSurgeon.surgeon$dispatch("1222249401", new Object[]{this, jSONObject});
        } else {
            kotlin.jvm.internal.i.f(jSONObject, "p0");
            AISkuPanelFragment.m3((AISkuPanelFragment) ((CallableReference) this).receiver, jSONObject);
        }
    }
}
