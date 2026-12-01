package com.alibaba.aliexpress.gundam.ocean.mtop.stream.response;

import com.taobao.tao.stream.MtopStreamFinishEvent;
import ec.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmMtopStreamFinishResponse {
    public final MtopStreamFinishEvent event;
    public final Object requestContext;
    public final int requestType;
    public final l statisticData;

    public GdmMtopStreamFinishResponse(MtopStreamFinishEvent mtopStreamFinishEvent, int i10, Object obj, l lVar) {
        this.event = mtopStreamFinishEvent;
        this.requestType = i10;
        this.requestContext = obj;
        this.statisticData = lVar;
    }
}
