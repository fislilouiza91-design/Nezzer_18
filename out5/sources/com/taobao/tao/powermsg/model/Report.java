package com.taobao.tao.powermsg.model;

import android.text.TextUtils;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.powermsg.common.protocol.DataProtocol;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.utils.ProtocolKIt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Report extends BaseMessage {
    public BodyV1.Report body;

    public Report() {
    }

    public static Report create() {
        Report report = new Report();
        report.assemble();
        report.type = 6;
        report.msgType = 3;
        report.sysCode = 1;
        report.body = new BodyV1.Report();
        return report;
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bizToProtocol() {
        return new byte[0];
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bodyToProtocol() {
        BodyV1.Report report = this.body;
        return report != null ? c.toByteArray(report) : new byte[0];
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.nano.InvalidProtocolBufferNanoException */
    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public void fromProtocol(DataProtocol dataProtocol) throws InvalidProtocolBufferNanoException {
        super.fromProtocol(dataProtocol);
        this.body = BodyV1.Report.parseFrom(ProtocolKIt.getBodyBytes(dataProtocol));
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
        map.put(OfficialTabModelKey.NAMESPACE, Integer.valueOf(this.bizCode));
        map.put("topic", this.header.topic);
        map.put("biztag", this.body.bizTag);
        map.put("messageid", this.header.messageId);
        map.put("subtype", Integer.valueOf(this.header.subType));
        map.put("presubtype", Integer.valueOf(this.body.preSubType));
        map.put("source", Integer.valueOf(this.body.source));
        map.put("sdkversion", Constant.VERSION.SDK);
        map.put("timestamp", Long.valueOf(this.createTime));
        return map;
    }

    public Report(BaseMessage baseMessage, int i, String str, int i2) {
        super(baseMessage);
        this.msgType = 3;
        this.sysCode = 1;
        this.type = 6;
        BodyV1.Report report = new BodyV1.Report();
        this.body = report;
        report.preSubType = baseMessage.header.subType;
        report.source = i2;
        this.header.subType = i;
        this.needACK = false;
        setBizTag(str);
        this.version = 1;
        this.serializeType = (byte) 1;
        this.typeVersion = (byte) 1;
        this.header.appVersion = MsgEnvironment.getVersionName();
        HeaderV1.Header header = this.header;
        header.sdkVersion = Constant.VERSION.SDK;
        header.userId = MsgEnvironment.getUserId();
        this.header.token = MsgEnvironment.getToken();
        this.body.timestamp = System.currentTimeMillis();
    }
}
