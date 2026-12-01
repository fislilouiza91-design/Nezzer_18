package com.taobao.tao.powermsg.model;

import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.fastjson.JSONArray;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.powermsg.common.protocol.DataProtocol;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.ProtocolKIt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Message extends BaseMessage {
    public BodyV1.Msg body;
    public byte[] content;

    public Message() {
    }

    public static Message create() {
        Message message = new Message();
        message.assemble();
        message.msgType = 3;
        message.sysCode = 1;
        message.type = 1;
        message.body = new BodyV1.Msg();
        return message;
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bizToProtocol() {
        byte[] bArr = this.content;
        return bArr != null ? bArr : new byte[0];
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bodyToProtocol() {
        BodyV1.Msg msg = this.body;
        return msg != null ? c.toByteArray(msg) : new byte[0];
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.nano.InvalidProtocolBufferNanoException */
    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public void fromProtocol(DataProtocol dataProtocol) throws InvalidProtocolBufferNanoException {
        super.fromProtocol(dataProtocol);
        this.body = BodyV1.Msg.parseFrom(ProtocolKIt.getBodyBytes(dataProtocol));
        this.content = ProtocolKIt.getBizBytes(dataProtocol);
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        try {
            map.put(OfficialTabModelKey.NAMESPACE, Integer.valueOf(this.bizCode));
            map.put("topic", this.header.topic);
            map.put("sendAll", Boolean.valueOf(this.body.sendFullTags));
            JSONArray jSONArray = new JSONArray();
            for (String str : this.body.sendTags) {
                if (!TextUtils.isEmpty(str)) {
                    jSONArray.add(str);
                }
            }
            map.put("tagList", jSONArray.toString());
            map.put("subType", Integer.valueOf(this.header.subType));
            map.put("msgId", this.header.messageId);
            map.put("qos", Integer.valueOf(this.qosLevel));
            map.put("sdkVersion", Constant.VERSION.SDK);
            byte[] bArr = this.content;
            if (bArr != null) {
                map.put("bizData", Base64.encodeToString(bArr, 0));
                return map;
            }
        } catch (Exception e) {
            MsgLog.e("Message", e, new Object[0]);
        }
        return map;
    }

    public Message(BaseMessage baseMessage) {
        super(baseMessage);
        this.msgType = 3;
        this.sysCode = 1;
        this.type = 1;
        this.body = new BodyV1.Msg();
    }
}
