package com.taobao.tao.powermsg.common;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.tao.powermsg.common.protocol.sysData.nano.SysBizV1;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class JoinPowerMessage extends PowerMessage {
    public Map<String, String> addUsers;
    protected byte[] data;
    public int onlineCount;
    public long pageViewCount;
    public int totalCount;
    protected int type;

    public JoinPowerMessage() {
        super.type = 103;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.nano.InvalidProtocolBufferNanoException */
    @Override // com.taobao.tao.powermsg.common.PowerMessage
    public void fromData() {
        try {
            SysBizV1.JoinNotify from = SysBizV1.JoinNotify.parseFrom(super.data);
            this.totalCount = from.totalCount;
            this.onlineCount = from.onlineCount;
            this.addUsers = from.addUsers;
            this.pageViewCount = from.pageViewCount;
        } catch (InvalidProtocolBufferNanoException e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.tao.powermsg.common.PowerMessage
    public void toData() {
        super.type = 103;
        SysBizV1.JoinNotify joinNotify = new SysBizV1.JoinNotify();
        joinNotify.totalCount = this.totalCount;
        joinNotify.onlineCount = this.onlineCount;
        joinNotify.addUsers = this.addUsers;
        joinNotify.pageViewCount = this.pageViewCount;
        super.data = c.toByteArray(joinNotify);
    }
}
