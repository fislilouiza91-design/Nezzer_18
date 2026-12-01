package com.alibaba.aliexpress.android.search.core.pop.feedback;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class t extends va0.a<RecommendFeedBackData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Object parseResponse(String str) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "850906462") ? (RecommendFeedBackData) iSurgeon.surgeon$dispatch("850906462", new Object[]{this, str}) : (RecommendFeedBackData) super/*com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene*/.parseResponse(str);
    }
}
