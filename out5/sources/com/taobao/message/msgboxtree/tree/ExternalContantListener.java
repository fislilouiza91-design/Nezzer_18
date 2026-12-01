package com.taobao.message.msgboxtree.tree;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ExternalContantListener {
    void onExternalCache(List<ContentNode> list);

    void onExternalResult(List<ContentNode> list);
}
