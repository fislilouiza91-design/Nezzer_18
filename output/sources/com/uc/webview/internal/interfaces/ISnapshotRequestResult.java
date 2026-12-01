package com.uc.webview.internal.interfaces;

import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface ISnapshotRequestResult {
    void cancelRequest();

    boolean requestCanceled();

    boolean requestSucceed();
}
