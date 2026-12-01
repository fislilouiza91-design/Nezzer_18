package com.taobao.message.opensdk.component.msgflow.message;

import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface OnContentLongClickHookListener<T extends Serializable> {
    void onContentLongClickAfter(MessageDO<T> messageDO);

    boolean onContentLongClickBefore(MessageDO<T> messageDO);
}
