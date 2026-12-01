package com.taobao.message.common.inter.service;

import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IMessageUpdateCallback {
    List<MessageDO> update(List<MessageDO> list);
}
