package com.aliexpress.android.tracking.ui.render;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.ui.ahe.jscall.AHETrackingListJSCall;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements AHETrackingListJSCall.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TrackingRenderContext a;

    public c(TrackingRenderContext trackingRenderContext) {
        this.a = trackingRenderContext;
    }

    @Override // com.aliexpress.android.tracking.ui.ahe.jscall.AHETrackingListJSCall.b
    public final void a(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1161395563")) {
            iSurgeon.surgeon$dispatch("-1161395563", new Object[]{this, jSONObject});
        } else {
            this.a.b.d(jSONObject);
        }
    }
}
