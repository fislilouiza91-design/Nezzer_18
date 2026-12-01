package com.taobao.message.ripple.datasource.impl;

import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.orm_common.model.MessageModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IGetMessageCheck {
    List<MessageModel> check(List<MessageModel> list, CallContext callContext);
}
