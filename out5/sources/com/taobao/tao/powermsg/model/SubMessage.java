package com.taobao.tao.powermsg.model;

import android.text.TextUtils;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.orange.OConstant;
import com.taobao.powermsg.common.protocol.DataProtocol;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.ProtocolKIt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SubMessage extends BaseMessage {
    public BodyV1.Subscribe body;

    public SubMessage() {
    }

    public static SubMessage create() {
        SubMessage subMessage = new SubMessage();
        subMessage.assemble();
        subMessage.msgType = 8;
        subMessage.sysCode = 1;
        subMessage.body = new BodyV1.Subscribe();
        subMessage.needACK = true;
        return subMessage;
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bizToProtocol() {
        return new byte[0];
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bodyToProtocol() {
        BodyV1.Subscribe subscribe = this.body;
        if (subscribe == null) {
            return new byte[0];
        }
        subscribe.timestamp = this.createTime;
        subscribe.ext = this.ext;
        return c.toByteArray(subscribe);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.nano.InvalidProtocolBufferNanoException */
    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public void fromProtocol(DataProtocol dataProtocol) throws InvalidProtocolBufferNanoException {
        super.fromProtocol(dataProtocol);
        this.body = BodyV1.Subscribe.parseFrom(ProtocolKIt.getBodyBytes(dataProtocol));
    }

    public void setBizTag(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.body.bizTag = str;
    }

    public void setFrom(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.body.from = str;
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        try {
            map.put(OfficialTabModelKey.NAMESPACE, Integer.valueOf(this.bizCode));
            map.put("topic", this.header.topic);
            map.put("role", Integer.valueOf(this.body.role));
            map.put("tag", this.body.bizTag);
            map.put("from", this.body.from);
            map.put("id", this.header.userId);
            map.put("sdkVersion", Constant.VERSION.SDK);
            map.put("timestamp", Long.valueOf(this.createTime));
            map.put("utdId", MsgEnvironment.deviceID);
            map.put(OConstant.KEY_APPKEY, MsgEnvironment.appKey);
            map.put("ext", this.ext);
            return map;
        } catch (Exception e) {
            MsgLog.e("SubMessage", e, new Object[0]);
            return map;
        }
    }

    public SubMessage(BaseMessage baseMessage) {
        super(baseMessage);
        this.msgType = 8;
        this.sysCode = 1;
        this.needACK = true;
        this.body = new BodyV1.Subscribe();
    }
}
