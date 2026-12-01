package com.taobao.phenix.intf.event;

import com.taobao.phenix.intf.event.PhenixEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IPhenixListener<T extends PhenixEvent> {
    boolean onHappen(T t7);
}
