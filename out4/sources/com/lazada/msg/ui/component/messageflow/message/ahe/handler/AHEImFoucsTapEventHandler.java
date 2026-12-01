package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.r0;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p4.c;
import to1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEImFoucsTapEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_IMFOUCSTAP = 8134993072980512773L;
    public static final String HANDLER_NAME = "imFoucsTap";

    public AHEImFoucsTapEventHandler(String str) {
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1095304641")) {
            iSurgeon.surgeon$dispatch("1095304641", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        MessageVO<?> messageVOB = nn1.c.b(aHERuntimeContext);
        HashMap map = new HashMap();
        if (messageVOB != null) {
            map.put(EventConstants.EVENT_KEY_MESSAGE_CODE, messageVOB.code.getId());
            map.put("senderId", messageVOB.senderId);
            map.put("cardType", messageVOB.type);
            map.put("renderType", "ahe");
            Object obj = messageVOB.tag;
            if (obj instanceof MessageDO) {
                MessageDO messageDO = (MessageDO) obj;
                map.put("conversationId", messageDO.conversationCode.getId());
                map.put("tempId", String.valueOf(messageDO.messageDataType));
            }
            AHETemplateItem aHETemplateItemK = aHERuntimeContext.k();
            map.put("dxTemplateName", aHETemplateItemK.name);
            map.put("dxTemplateVersion", String.valueOf(aHETemplateItemK.version));
            r0.g(map);
        }
        if (objArr == null || objArr.length < 3) {
            nn1.c.f(messageVOB, HANDLER_NAME, "actionParamsError", "args is null or length < 3");
            MessageLog.e("DXImFoucsTapEventHandler", " check args " + objArr);
            return;
        }
        List<EventListener> listA = a.a();
        Event event = new Event(5);
        event.object = cVar;
        event.arg0 = objArr[0];
        event.arg1 = objArr[1];
        event.arg2 = String.valueOf(objArr[2]);
        event.trackData = map;
        if (aHERuntimeContext != null) {
            event.context = aHERuntimeContext.q();
            if (aHERuntimeContext.k() != null) {
                event.ext = "identifier=" + aHERuntimeContext.k().getIdentifier();
            }
        }
        nn1.c.g(messageVOB, HANDLER_NAME, objArr);
        Iterator<EventListener> it = listA.iterator();
        while (it.hasNext()) {
            it.next().onEvent(event);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1256047585")) {
            iSurgeon.surgeon$dispatch("1256047585", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
