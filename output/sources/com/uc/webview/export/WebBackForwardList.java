package com.uc.webview.export;

import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class WebBackForwardList {
    protected android.webkit.WebBackForwardList mList = null;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public synchronized WebBackForwardList m191clone() {
        return null;
    }

    public WebHistoryItem createItem(android.webkit.WebHistoryItem webHistoryItem) {
        return null;
    }

    public synchronized int getCurrentIndex() {
        return this.mList.getCurrentIndex();
    }

    public synchronized WebHistoryItem getCurrentItem() {
        android.webkit.WebHistoryItem currentItem = this.mList.getCurrentItem();
        if (currentItem == null) {
            return null;
        }
        return createItem(currentItem);
    }

    public synchronized WebHistoryItem getItemAtIndex(int i12) {
        android.webkit.WebHistoryItem itemAtIndex = this.mList.getItemAtIndex(i12);
        if (itemAtIndex == null) {
            return null;
        }
        return createItem(itemAtIndex);
    }

    public synchronized int getSize() {
        return this.mList.getSize();
    }
}
