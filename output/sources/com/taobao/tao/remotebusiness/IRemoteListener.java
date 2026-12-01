package com.taobao.tao.remotebusiness;

import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public interface IRemoteListener extends b {
    void onError(int i12, MtopResponse mtopResponse, Object obj);

    void onSuccess(int i12, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj);
}
