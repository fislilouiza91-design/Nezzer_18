package com.alibaba.aliexpress.gundam.ocean.mtop.stream.response;

import com.alibaba.fastjson.JSONObject;
import com.taobao.tao.stream.MtopStreamResponse;
import ec.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmMtopStreamResponse {
    public boolean isSuccess;
    public JSONObject jsonObject;
    public Object requestContext;
    public int requestType;
    public MtopStreamResponse response;
    public l statisticData;

    public GdmMtopStreamResponse(MtopStreamResponse mtopStreamResponse, int i12, Object obj, boolean z12, JSONObject jSONObject, l lVar) {
        this.response = mtopStreamResponse;
        this.requestType = i12;
        this.requestContext = obj;
        this.isSuccess = z12;
        this.jsonObject = jSONObject;
        this.statisticData = lVar;
    }
}
