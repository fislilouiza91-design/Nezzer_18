package com.taobao.tao.powermsg.common;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.c;
import com.taobao.tao.powermsg.common.protocol.sysData.nano.SysBizV1;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CountPowerMessage extends PowerMessage {
    protected byte[] data;
    protected int type;
    public Map<String, Long> value;

    public CountPowerMessage() {
        super.type = 102;
    }

    @Override // com.taobao.tao.powermsg.common.PowerMessage
    public void fromData() {
        try {
            this.value = SysBizV1.CountInfo.parseFrom(super.data).value;
        } catch (InvalidProtocolBufferNanoException e12) {
            e12.printStackTrace();
        }
    }

    @Override // com.taobao.tao.powermsg.common.PowerMessage
    public void toData() {
        super.type = 102;
        SysBizV1.CountInfo countInfo = new SysBizV1.CountInfo();
        countInfo.value = this.value;
        super.data = c.toByteArray(countInfo);
    }
}
