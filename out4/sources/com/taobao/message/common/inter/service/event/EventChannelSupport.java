package com.taobao.message.common.inter.service.event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface EventChannelSupport {
    void addEventListener(EventListener eventListener);

    void postEvent(Event event);

    void removeEventListener(EventListener eventListener);
}
