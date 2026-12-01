package com.taobao.message.platform.eventlistener.message;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.platform.service.impl.action.messagearrive.MessageArriveAction;
import com.taobao.message.ripple.constant.ChannelConstants;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NewMessageArriveFromAgooHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;
    private MessageBoxTree mMessageBoxTree;

    public NewMessageArriveFromAgooHandler(String str, MessageBoxTree messageBoxTree) {
        this.mIdentifier = str;
        this.mMessageBoxTree = messageBoxTree;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postMessageArriveEvent(@NonNull Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984271033")) {
            iSurgeon.surgeon$dispatch("-984271033", new Object[]{this, code});
            return;
        }
        Event event = new Event();
        event.type = EventType.MessageChangedTypeNewOnlyCode.name();
        event.name = "newMessageFromAgoo";
        event.content = code;
        ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier)).postEvent(event);
    }

    public void handle(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954924234")) {
            iSurgeon.surgeon$dispatch("1954924234", new Object[]{this, event});
            return;
        }
        Map map = (Map) event.content;
        String str = (String) map.get("identifier");
        Code code = (Code) map.get(ChannelConstants.SESSION_VIEW_ID_INTENT_KEY);
        Code code2 = (Code) map.get("messageId");
        if (this.mIdentifier.equals(str)) {
            new MessageArriveAction(this.mMessageBoxTree).execute(code, code2, new GetResultListener<Code, Object>() { // from class: com.taobao.message.platform.eventlistener.message.NewMessageArriveFromAgooHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str2, String str3, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1146937678")) {
                        iSurgeon2.surgeon$dispatch("1146937678", new Object[]{this, str2, str3, obj});
                    }
                }

                public void onSuccess(Code code3, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1397769588")) {
                        iSurgeon2.surgeon$dispatch("1397769588", new Object[]{this, code3, obj});
                    } else if (code3 != null) {
                        NewMessageArriveFromAgooHandler.this.postMessageArriveEvent(code3);
                    }
                }
            }, null);
        } else if (Env.isDebug()) {
            throw new IllegalArgumentException("MessageArrive identifier checkout failure.");
        }
    }
}
