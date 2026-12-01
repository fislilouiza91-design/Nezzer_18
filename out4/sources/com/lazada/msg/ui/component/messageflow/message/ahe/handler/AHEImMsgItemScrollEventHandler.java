package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import android.view.View;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.util.n0;
import com.lazada.msg.ui.util.o0;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.HashMap;
import java.util.Map;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEImMsgItemScrollEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_IMMSGITEMSCROLL = 6295424809366851082L;
    private String mTargetAccountId;
    private o0 mTrackHelper;

    public AHEImMsgItemScrollEventHandler(o0 o0Var, String str) {
        this.mTrackHelper = o0Var;
        this.mTargetAccountId = str;
    }

    private MessageVO parseMessage(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294638319")) {
            return (MessageVO) iSurgeon.surgeon$dispatch("1294638319", new Object[]{this, aHERuntimeContext});
        }
        if (aHERuntimeContext.T() == null || aHERuntimeContext.T().getParent() == null) {
            return null;
        }
        Object tag = ((View) aHERuntimeContext.T().getParent()).getTag();
        if (tag instanceof MessageVO) {
            return (MessageVO) tag;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780384215")) {
            iSurgeon.surgeon$dispatch("1780384215", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (this.mTrackHelper == null) {
            return;
        }
        if (objArr == null || objArr.length < 1) {
            jSONObject = null;
        } else {
            Object obj = objArr[0];
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
            } else {
                jSONObject = null;
            }
        }
        MessageVO message = parseMessage(aHERuntimeContext);
        if (message == null) {
            return;
        }
        MessageDO messageDO = (MessageDO) message.tag;
        HashMap map = new HashMap();
        map.put("cid", messageDO.conversationCode.getId());
        map.put("sellerId", this.mTargetAccountId);
        map.put(RemoteMessageConst.MSGID, messageDO.messageCode.getId());
        map.put("tempId", String.valueOf(messageDO.messageDataType));
        map.put("cardType", message.type);
        map.put("renderType", "ahe");
        if (jSONObject != null && !jSONObject.isEmpty()) {
            for (Map.Entry entry : jSONObject.entrySet()) {
                if (entry.getValue() != null) {
                    map.put((String) entry.getKey(), entry.getValue().toString());
                }
            }
        }
        n0.c cVar2 = new n0.c(this.mTrackHelper.a(), map, "Msg_Item_Scroll", 2101);
        this.mTrackHelper.b(messageDO.messageCode.getId() + "_item_scroll", cVar2);
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256778635")) {
            iSurgeon.surgeon$dispatch("256778635", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
