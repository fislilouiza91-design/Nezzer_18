package com.taobao.tao.messagekit.core.model;

import android.text.TextUtils;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.powermsg.common.protocol.DataProtocol;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.utils.ProtocolKIt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseMessage implements IProtocol {
    public int bizCode;
    public long createTime;
    public String ext;
    public HeaderV1.Header header;
    public int msgType;
    public boolean needACK;
    public byte qosLevel;
    public byte retain;
    public String routerId;
    public byte serializeType;
    public int sysCode;
    public int type;
    public byte typeVersion;
    public int version;

    public BaseMessage() {
        this.routerId = "";
        this.ext = "";
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public void assemble() {
        this.createTime = System.currentTimeMillis();
        this.version = 1;
        this.serializeType = (byte) 1;
        this.typeVersion = (byte) 1;
        HeaderV1.Header header = new HeaderV1.Header();
        this.header = header;
        header.messageId = MsgEnvironment.generateDataId();
        this.header.appVersion = MsgEnvironment.getVersionName();
        HeaderV1.Header header2 = this.header;
        header2.sdkVersion = Constant.VERSION.SDK;
        header2.userId = MsgEnvironment.getUserId();
        this.header.token = MsgEnvironment.getToken();
        this.header.platform = 1;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public int bizCode() {
        return this.bizCode;
    }

    public abstract byte[] bizToProtocol();

    public abstract byte[] bodyToProtocol();

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public long createTime() {
        return this.createTime;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public void fromProtocol(DataProtocol dataProtocol) throws InvalidProtocolBufferNanoException {
        this.msgType = dataProtocol.mqttMsgType;
        this.needACK = dataProtocol.dupFlag != 0;
        this.qosLevel = dataProtocol.qosLevel;
        this.retain = dataProtocol.retain;
        this.version = dataProtocol.version;
        this.serializeType = dataProtocol.serializeType;
        this.sysCode = dataProtocol.sysCode;
        this.type = dataProtocol.type;
        this.typeVersion = dataProtocol.typeVersion;
        this.bizCode = dataProtocol.namespace;
        this.header = HeaderV1.Header.parseFrom(ProtocolKIt.getHeadBytes(dataProtocol));
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public String getID() {
        return this.header.messageId;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public int monitorTag() {
        return this.header.monitorTag;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public int msgType() {
        return this.msgType;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public boolean needACK() {
        return this.needACK;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public byte qosLevel() {
        return this.qosLevel;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public String routerId() {
        return this.routerId;
    }

    public void setID(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.header.messageId = str;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public int statusCode() {
        return this.header.statusCode;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public int subType() {
        return this.header.subType;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public int sysCode() {
        return this.sysCode;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public Map<String, Object> toMap() {
        return new HashMap();
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public byte[] toProtocol() {
        int i12 = this.msgType;
        boolean z12 = this.needACK;
        return new DataProtocol(i12, z12 ? 1 : 0, this.qosLevel, this.retain, this.version, this.serializeType, this.sysCode, this.type, this.typeVersion, this.bizCode).write(c.toByteArray(this.header), bodyToProtocol(), bizToProtocol());
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public String topic() {
        return this.header.topic;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public int type() {
        return this.type;
    }

    @Override // com.taobao.tao.messagekit.core.model.IProtocol
    public String userId() {
        return this.header.userId;
    }

    public BaseMessage(BaseMessage baseMessage) {
        this.routerId = "";
        this.ext = "";
        this.msgType = baseMessage.msgType;
        this.needACK = baseMessage.needACK;
        this.qosLevel = baseMessage.qosLevel;
        this.retain = baseMessage.retain;
        this.version = baseMessage.version;
        this.serializeType = baseMessage.serializeType;
        this.sysCode = baseMessage.sysCode;
        this.type = baseMessage.type;
        this.typeVersion = baseMessage.typeVersion;
        this.bizCode = baseMessage.bizCode;
        this.header = baseMessage.header;
        this.routerId = baseMessage.routerId;
    }
}
