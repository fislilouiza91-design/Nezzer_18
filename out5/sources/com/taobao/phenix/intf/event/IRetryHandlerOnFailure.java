package com.taobao.phenix.intf.event;

import com.taobao.phenix.intf.PhenixCreator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IRetryHandlerOnFailure {
    String getRetryUrl(PhenixCreator phenixCreator, Throwable th);
}
