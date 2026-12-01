package com.taobao.tao.stream;

import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IMtopStreamListener extends b {
    void onError(MtopStreamErrorEvent mtopStreamErrorEvent, int i, Object obj);

    void onFinish(MtopStreamFinishEvent mtopStreamFinishEvent, int i, Object obj);

    void onReceiveData(MtopStreamResponse mtopStreamResponse, BaseOutDo baseOutDo, int i, Object obj);
}
