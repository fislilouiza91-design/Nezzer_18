package com.taobao.message.ripple.datasource.impl.sendmessage;

import androidx.annotation.NonNull;
import androidx.collection.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class RippleMessageSendHookManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static RippleMessageSendHookManager instance;
    private i<ISendMessageHook<List<Message>, CallContext>> sendMessageHooks = new i<>();

    private RippleMessageSendHookManager() {
    }

    public static RippleMessageSendHookManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043129059")) {
            return (RippleMessageSendHookManager) iSurgeon.surgeon$dispatch("2043129059", new Object[0]);
        }
        if (instance == null) {
            synchronized (RippleMessageSendHookManager.class) {
                instance = new RippleMessageSendHookManager();
            }
        }
        return instance;
    }

    public ISendMessageHook<List<Message>, CallContext> getSendMessageHook(@NonNull Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-573172591") ? (ISendMessageHook) iSurgeon.surgeon$dispatch("-573172591", new Object[]{this, num}) : (ISendMessageHook) this.sendMessageHooks.e(num.intValue(), (Integer) null);
    }

    public void registerSendMessageHook(@NonNull Integer num, @NonNull ISendMessageHook<List<Message>, CallContext> iSendMessageHook) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450364778")) {
            iSurgeon.surgeon$dispatch("450364778", new Object[]{this, num, iSendMessageHook});
        } else {
            this.sendMessageHooks.g(num.intValue(), iSendMessageHook);
        }
    }
}
