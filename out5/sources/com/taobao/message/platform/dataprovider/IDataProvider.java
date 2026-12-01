package com.taobao.message.platform.dataprovider;

import com.taobao.message.msgboxtree.tree.ContentNode;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IDataProvider {
    List<ContentNode> getDataList();

    void notifyDataSetChanged(List<ContentNode> list);
}
