package com.taobao.rxm.request;

import com.taobao.rxm.request.RequestContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface RequestCancelListener<CONTEXT extends RequestContext> {
    void onCancel(CONTEXT context);
}
