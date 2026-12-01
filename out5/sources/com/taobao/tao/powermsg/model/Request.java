package com.taobao.tao.powermsg.model;

import android.text.TextUtils;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.powermsg.common.protocol.DataProtocol;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.utils.ProtocolKIt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Request extends BaseMessage {
    public BodyV1.Request body;

    public Request() {
    }

    public static Request create() {
        Request request = new Request();
        request.assemble();
        request.msgType = 3;
        request.sysCode = 1;
        request.type = 4;
        request.needACK = true;
        request.body = new BodyV1.Request();
        return request;
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bizToProtocol() {
        return new byte[0];
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bodyToProtocol() {
        BodyV1.Request request = this.body;
        return request != null ? c.toByteArray(request) : new byte[0];
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.nano.InvalidProtocolBufferNanoException */
    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public void fromProtocol(DataProtocol dataProtocol) throws InvalidProtocolBufferNanoException {
        super.fromProtocol(dataProtocol);
        this.body = BodyV1.Request.parseFrom(ProtocolKIt.getBodyBytes(dataProtocol));
    }

    public void setBizTag(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.body.bizTag = str;
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("bizCode", Integer.valueOf(this.bizCode));
        map.put("topic", this.header.topic);
        map.put("role", Integer.valueOf(this.body.role));
        map.put(ReportInfo.COL_BTAG, this.body.bizTag);
        map.put("offset", Long.valueOf(this.body.index));
        map.put("pagesize", Integer.valueOf(this.body.pageSize));
        map.put("sdkversion", Constant.VERSION.SDK);
        map.put("timestamp", Long.valueOf(this.createTime));
        return map;
    }

    public Request(BaseMessage baseMessage) {
        super(baseMessage);
        this.msgType = 3;
        this.sysCode = 1;
        this.type = 4;
        this.needACK = true;
        this.body = new BodyV1.Request();
    }
}
