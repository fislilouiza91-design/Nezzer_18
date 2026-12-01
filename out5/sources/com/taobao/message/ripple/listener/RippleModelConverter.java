package com.taobao.message.ripple.listener;

import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface RippleModelConverter {
    MessageModel messageModelConvert(Message message, MessageModel messageModel);

    SessionModel sessionModelConvert(Session session, SessionModel sessionModel);
}
