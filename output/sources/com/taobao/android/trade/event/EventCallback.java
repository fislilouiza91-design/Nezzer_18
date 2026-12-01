package com.taobao.android.trade.event;

import com.taobao.android.trade.event.EventResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface EventCallback<T extends EventResult> {
    void onEventComplete(T t7, EventSubscriber eventSubscriber);

    void onEventException(EventSubscriber eventSubscriber);
}
