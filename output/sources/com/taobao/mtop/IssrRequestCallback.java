package com.taobao.mtop;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IssrRequestCallback {
    void onError(SsrRequest ssrRequest, SsrResponse ssrResponse);

    void onFinish(SsrRequest ssrRequest);

    void onReceiveData(SsrRequest ssrRequest, byte[] bArr);

    void onResponse(SsrRequest ssrRequest, int i12, Map<String, List<String>> map);
}
