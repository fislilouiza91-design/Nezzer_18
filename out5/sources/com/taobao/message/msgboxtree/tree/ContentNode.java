package com.taobao.message.msgboxtree.tree;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ContentNode<DATA> extends Node {
    DATA getEntityData();

    @Nullable
    Map<String, String> getLocalPropertyMap();

    @Nullable
    Map<String, String> getPropertyMap();

    long getSortKey();

    void setEntityData(DATA data);
}
