package com.taobao.message.msgboxtree.engine;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ChainConfigSupport {
    void setHandlerList(int i12, String str, Map<TaskHandler, Config> map, List<TaskHandler> list);

    @Deprecated
    void setHandlerList(int i12, Map<TaskHandler, Config> map, List<TaskHandler> list);
}
