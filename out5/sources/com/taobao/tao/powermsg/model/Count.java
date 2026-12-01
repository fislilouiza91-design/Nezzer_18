package com.taobao.tao.powermsg.model;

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
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Count extends BaseMessage {
    public BodyV1.Count body;

    public Count() {
    }

    public static Count create() {
        Count count = new Count();
        count.assemble();
        count.msgType = 3;
        count.sysCode = 1;
        count.type = 2;
        count.body = new BodyV1.Count();
        return count;
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bizToProtocol() {
        return new byte[0];
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bodyToProtocol() {
        BodyV1.Count count = this.body;
        return count != null ? c.toByteArray(count) : new byte[0];
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.nano.InvalidProtocolBufferNanoException */
    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public void fromProtocol(DataProtocol dataProtocol) throws InvalidProtocolBufferNanoException {
        super.fromProtocol(dataProtocol);
        this.body = BodyV1.Count.parseFrom(ProtocolKIt.getBodyBytes(dataProtocol));
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        try {
            map.put(OfficialTabModelKey.NAMESPACE, Integer.valueOf(this.bizCode));
            map.put("topic", this.header.topic);
            map.put("countMap", new JSONObject(this.body.expression).toString());
            map.put("sdkVersion", Constant.VERSION.SDK);
            return map;
        } catch (Exception e) {
            MsgLog.e("Count", e, new Object[0]);
            return map;
        }
    }

    public Count(BaseMessage baseMessage) {
        super(baseMessage);
        this.msgType = 3;
        this.sysCode = 1;
        this.type = 2;
        this.body = new BodyV1.Count();
    }
}
