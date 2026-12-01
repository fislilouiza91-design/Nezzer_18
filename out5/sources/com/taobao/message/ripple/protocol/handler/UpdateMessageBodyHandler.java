package com.taobao.message.ripple.protocol.handler;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.procotol.ProtocolBodyHandler;
import com.taobao.message.kit.util.Env;
import com.taobao.message.ripple.protocol.body.UpdateMessageBody;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateMessageBodyHandler implements ProtocolBodyHandler<UpdateMessageBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: process, reason: merged with bridge method [inline-methods] */
    public UpdateMessageBody m14process(@NonNull String str) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059024076")) {
            return (UpdateMessageBody) iSurgeon.surgeon$dispatch("1059024076", new Object[]{this, str});
        }
        try {
            return (UpdateMessageBody) JSON.parseObject(str, UpdateMessageBody.class);
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw e;
            }
            return null;
        }
    }
}
