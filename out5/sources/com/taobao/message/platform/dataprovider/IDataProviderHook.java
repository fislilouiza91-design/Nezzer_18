package com.taobao.message.platform.dataprovider;

import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.tree.ContentNode;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IDataProviderHook {
    List<ContentNode> hookBeforePostToScreen(List<ContentNode> list, CallContext callContext);

    void onDestory();

    void onStart();
}
