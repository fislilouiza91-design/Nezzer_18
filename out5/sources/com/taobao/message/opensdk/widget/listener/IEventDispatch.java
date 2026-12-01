package com.taobao.message.opensdk.widget.listener;

import com.taobao.message.uicommon.model.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IEventDispatch {
    boolean dispatch(Event<?> event);

    IEventDispatch getDispatchParent();

    void setDispatchParent(IEventDispatch iEventDispatch);
}
