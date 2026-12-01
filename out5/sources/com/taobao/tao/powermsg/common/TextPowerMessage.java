package com.taobao.tao.powermsg.common;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.tao.powermsg.common.protocol.sysData.nano.SysBizV1;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TextPowerMessage extends PowerMessage {
    protected byte[] data;
    public String text;
    protected int type;
    public Map<String, String> value;

    public TextPowerMessage() {
        super.type = 101;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.nano.InvalidProtocolBufferNanoException */
    @Override // com.taobao.tao.powermsg.common.PowerMessage
    public void fromData() {
        try {
            SysBizV1.TextMessage from = SysBizV1.TextMessage.parseFrom(super.data);
            this.text = from.message;
            this.value = from.params;
        } catch (InvalidProtocolBufferNanoException e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.tao.powermsg.common.PowerMessage
    public void toData() {
        super.type = 101;
        SysBizV1.TextMessage textMessage = new SysBizV1.TextMessage();
        textMessage.message = this.text;
        Map<String, String> map = this.value;
        if (map != null) {
            textMessage.params = map;
        }
        super.data = c.toByteArray(textMessage);
    }
}
