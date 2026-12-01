package com.taobao.tao.powermsg.model;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.powermsg.common.protocol.DataProtocol;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.utils.ProtocolKIt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class P2P extends BaseMessage {
    public BodyV1.P2p body;
    public byte[] content;

    public P2P() {
    }

    public static P2P create() {
        P2P p2p = new P2P();
        p2p.assemble();
        p2p.msgType = 3;
        p2p.sysCode = 1;
        p2p.type = 5;
        p2p.body = new BodyV1.P2p();
        return p2p;
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bizToProtocol() {
        return new byte[0];
    }

    @Override // com.taobao.tao.messagekit.core.model.BaseMessage
    public byte[] bodyToProtocol() {
        BodyV1.P2p p2p = this.body;
        return p2p != null ? c.toByteArray(p2p) : new byte[0];
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.nano.InvalidProtocolBufferNanoException */
    @Override // com.taobao.tao.messagekit.core.model.BaseMessage, com.taobao.tao.messagekit.core.model.IProtocol
    public void fromProtocol(DataProtocol dataProtocol) throws InvalidProtocolBufferNanoException {
        super.fromProtocol(dataProtocol);
        this.body = BodyV1.P2p.parseFrom(ProtocolKIt.getBodyBytes(dataProtocol));
        this.content = ProtocolKIt.getBizBytes(dataProtocol);
        this.routerId = this.body.traceId;
    }

    public P2P(BaseMessage baseMessage) {
        super(baseMessage);
        this.msgType = 3;
        this.sysCode = 1;
        this.type = 5;
        BodyV1.P2p p2p = new BodyV1.P2p();
        this.body = p2p;
        p2p.traceId = this.routerId;
    }
}
