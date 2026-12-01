package com.taobao.android.trade.event;

import com.taobao.android.trade.event.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface EventSubscriber<T extends Event> {
    ThreadMode getThreadMode();

    EventResult handleEvent(T t7);
}
