package com.uc.webview.export.extension;

import com.uc.webview.base.annotations.Api;
import com.uc.webview.export.WebHistoryItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public interface IBackForwardListListener {
    void onIndexChanged(WebHistoryItem webHistoryItem, int i12);

    void onNewHistoryItem(WebHistoryItem webHistoryItem);
}
