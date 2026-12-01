package com.taobao.tao.remotebusiness;

import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IRemoteBaseListener extends IRemoteListener {
    void onSystemError(int i12, MtopResponse mtopResponse, Object obj);
}
