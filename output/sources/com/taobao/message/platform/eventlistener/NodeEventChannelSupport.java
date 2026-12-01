package com.taobao.message.platform.eventlistener;

import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface NodeEventChannelSupport {
    void addEventListener(Code code, int i12, EventListener eventListener);

    void postEvent(Code code, Event event);

    void removeEventListener(Code code, EventListener eventListener);
}
