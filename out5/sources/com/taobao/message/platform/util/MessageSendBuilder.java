package com.taobao.message.platform.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSendBuilder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MessageDO messageDO = new MessageDO();

    public MessageDO build() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1241577150") ? (MessageDO) iSurgeon.surgeon$dispatch("1241577150", new Object[]{this}) : this.messageDO;
    }

    public MessageSendBuilder conversationCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288276439")) {
            return (MessageSendBuilder) iSurgeon.surgeon$dispatch("288276439", new Object[]{this, code});
        }
        this.messageDO.conversationCode = code;
        return this;
    }

    public MessageSendBuilder data(int i, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000796866")) {
            return (MessageSendBuilder) iSurgeon.surgeon$dispatch("-2000796866", new Object[]{this, Integer.valueOf(i), map});
        }
        MessageDO messageDO = this.messageDO;
        messageDO.messageDataType = i;
        messageDO.messageData = map;
        messageDO.templateData = JSON.toJSONString(map);
        return this;
    }

    public MessageSendBuilder ext(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "669045474")) {
            return (MessageSendBuilder) iSurgeon.surgeon$dispatch("669045474", new Object[]{this, map});
        }
        this.messageDO.extendData = map;
        return this;
    }

    public MessageSendBuilder layoutCardType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655841667")) {
            return (MessageSendBuilder) iSurgeon.surgeon$dispatch("1655841667", new Object[]{this, Integer.valueOf(i)});
        }
        MessageDO messageDO = this.messageDO;
        messageDO.messageLayoutType = 0;
        messageDO.layoutData = new HashMap(1);
        this.messageDO.layoutData.put("card", String.valueOf(i));
        return this;
    }

    public MessageSendBuilder receiver(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122293176")) {
            return (MessageSendBuilder) iSurgeon.surgeon$dispatch("-122293176", new Object[]{this, Integer.valueOf(i), str});
        }
        MessageDO messageDO = this.messageDO;
        messageDO.receiverAccountType = i;
        messageDO.receiverId = str;
        return this;
    }

    public MessageSendBuilder sender(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211085070")) {
            return (MessageSendBuilder) iSurgeon.surgeon$dispatch("211085070", new Object[]{this, Integer.valueOf(i), str});
        }
        MessageDO messageDO = this.messageDO;
        messageDO.senderAccountType = i;
        messageDO.senderId = str;
        return this;
    }
}
