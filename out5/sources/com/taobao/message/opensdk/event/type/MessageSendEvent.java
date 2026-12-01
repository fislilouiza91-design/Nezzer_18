package com.taobao.message.opensdk.event.type;

import com.taobao.message.common.inter.service.model.pdo.MessageDO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSendEvent {
    public String dataSourceType;
    public boolean localSaved = true;
    public MessageDO message;
    int progress;
    public Type type;

    public enum Type {
        PREPARE,
        UPLOAD_PROGRESS
    }

    public MessageSendEvent(Type type, MessageDO messageDO, boolean z, String str) {
        this.type = type;
        this.message = messageDO;
        this.dataSourceType = str;
    }

    public MessageSendEvent(Type type, MessageDO messageDO, int i, String str) {
        this.type = type;
        this.message = messageDO;
        this.progress = i;
        this.dataSourceType = str;
    }
}
