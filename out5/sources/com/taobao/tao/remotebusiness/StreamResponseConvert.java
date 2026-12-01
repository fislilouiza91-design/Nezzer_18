package com.taobao.tao.remotebusiness;

import by1.f;
import com.taobao.tao.stream.MtopStreamErrorEvent;
import com.taobao.tao.stream.MtopStreamFinishEvent;
import com.taobao.tao.stream.MtopStreamResponse;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StreamResponseConvert {
    public static MtopStreamErrorEvent convertStreamErrorEvent(MtopResponse mtopResponse) {
        MtopStreamErrorEvent mtopStreamErrorEvent = new MtopStreamErrorEvent();
        if (mtopResponse != null) {
            mtopStreamErrorEvent.headerFields = mtopResponse.getHeaderFields();
            mtopStreamErrorEvent.retCode = mtopResponse.getRetCode();
            mtopStreamErrorEvent.retMsg = mtopResponse.getRetMsg();
            mtopStreamErrorEvent.mappingCode = mtopResponse.mappingCode;
            mtopStreamErrorEvent.responseCode = mtopResponse.getResponseCode();
            mtopStreamErrorEvent.netErrorCode = mtopResponse.getNetErrorCode();
            mtopStreamErrorEvent.mtopStat = mtopResponse.getMtopStat();
            f streamModeData = mtopResponse.getStreamModeData();
            if (streamModeData != null) {
                mtopStreamErrorEvent.receivedDataCounts = streamModeData.b;
            }
        }
        return mtopStreamErrorEvent;
    }

    public static MtopStreamFinishEvent convertStreamFinishEvent(MtopResponse mtopResponse) {
        MtopStreamFinishEvent mtopStreamFinishEvent = new MtopStreamFinishEvent();
        if (mtopResponse != null) {
            mtopStreamFinishEvent.headerFields = mtopResponse.getHeaderFields();
            mtopStreamFinishEvent.retCode = mtopResponse.getRetCode();
            mtopStreamFinishEvent.retMsg = "SUCCESS";
            mtopStreamFinishEvent.mappingCode = mtopResponse.mappingCode;
            mtopStreamFinishEvent.responseCode = mtopResponse.getResponseCode();
            mtopStreamFinishEvent.netErrorCode = mtopResponse.getNetErrorCode();
            mtopStreamFinishEvent.mtopStat = mtopResponse.getMtopStat();
            f streamModeData = mtopResponse.getStreamModeData();
            if (streamModeData != null) {
                mtopStreamFinishEvent.receivedDataCounts = streamModeData.b;
            }
        }
        return mtopStreamFinishEvent;
    }

    public static MtopStreamResponse convertStreamResponse(MtopResponse mtopResponse) {
        MtopStreamResponse mtopStreamResponse = new MtopStreamResponse();
        if (mtopResponse != null) {
            mtopStreamResponse.api = mtopResponse.getApi();
            mtopStreamResponse.v = mtopResponse.getV();
            mtopStreamResponse.bytedata = mtopResponse.getBytedata();
            mtopStreamResponse.retMsg = mtopResponse.getRetMsg();
            mtopStreamResponse.retCode = mtopResponse.getRetCode();
            mtopStreamResponse.responseCode = mtopResponse.getResponseCode();
            mtopStreamResponse.netErrorCode = mtopResponse.getNetErrorCode();
            mtopStreamResponse.headerFields = mtopResponse.getHeaderFields();
            mtopStreamResponse.ret = mtopResponse.getRet();
            mtopStreamResponse.mtopStat = mtopResponse.getMtopStat();
            f streamModeData = mtopResponse.getStreamModeData();
            if (streamModeData != null) {
                mtopStreamResponse.currentId = streamModeData.c;
            }
        }
        return mtopStreamResponse;
    }
}
