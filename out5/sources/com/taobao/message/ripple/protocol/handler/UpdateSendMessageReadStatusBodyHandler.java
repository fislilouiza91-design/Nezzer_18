package com.taobao.message.ripple.protocol.handler;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.procotol.ProtocolBodyHandler;
import com.taobao.message.kit.util.Env;
import com.taobao.message.ripple.protocol.body.UpdateSendMessageReadStatusBody;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateSendMessageReadStatusBodyHandler implements ProtocolBodyHandler<UpdateSendMessageReadStatusBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: process, reason: merged with bridge method [inline-methods] */
    public UpdateSendMessageReadStatusBody m16process(@NonNull String str) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722224820")) {
            return (UpdateSendMessageReadStatusBody) iSurgeon.surgeon$dispatch("-722224820", new Object[]{this, str});
        }
        try {
            return (UpdateSendMessageReadStatusBody) JSON.parseObject(str, UpdateSendMessageReadStatusBody.class);
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw e;
            }
            return null;
        }
    }
}
