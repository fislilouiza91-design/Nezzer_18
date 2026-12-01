package com.taobao.tao.remotebusiness;

import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IRemoteParserListener extends b {
    void parseResponse(MtopResponse mtopResponse);
}
