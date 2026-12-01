package com.taobao.message.ripple.protocol.handler;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.procotol.ProtocolBodyHandler;
import com.taobao.message.kit.util.Env;
import com.taobao.message.ripple.protocol.body.UpdateReceiveMessageReadStatusBody;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateReceiveMessageReadStatusBodyHandler implements ProtocolBodyHandler<UpdateReceiveMessageReadStatusBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: process, reason: merged with bridge method [inline-methods] */
    public UpdateReceiveMessageReadStatusBody m15process(@NonNull String str) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2108219606")) {
            return (UpdateReceiveMessageReadStatusBody) iSurgeon.surgeon$dispatch("2108219606", new Object[]{this, str});
        }
        try {
            return (UpdateReceiveMessageReadStatusBody) JSON.parseObject(str, UpdateReceiveMessageReadStatusBody.class);
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw e;
            }
            return null;
        }
    }
}
