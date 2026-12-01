package com.aliexpress.android.aesearch.category.page;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.s0;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o implements s0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.category.usecase.s0
    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190871526")) {
            iSurgeon.surgeon$dispatch("1190871526", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "streamId");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("streamId", str);
            EventCenter.b().d(EventBean.build(EventType.build("category_recommend_stream_id", 0), jSONObject));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
