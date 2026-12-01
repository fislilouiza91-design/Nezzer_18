package com.taobao.message.ripple.protocol;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.procotol.ProtocolTypeMapping;
import com.taobao.message.ripple.protocol.handler.MessageBodyHandler;
import com.taobao.message.ripple.protocol.handler.SessionBodyHandler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class RippleProtocolRegister {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void registerRippleBodyHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757884462")) {
            iSurgeon.surgeon$dispatch("757884462", new Object[0]);
            return;
        }
        ProtocolTypeMapping.registerProtocolBodyHandler(1, MessageBodyHandler.class);
        ProtocolTypeMapping.registerProtocolBodyHandler(2, MessageBodyHandler.class);
        ProtocolTypeMapping.registerProtocolBodyHandler(12, SessionBodyHandler.class);
    }
}
