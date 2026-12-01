package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import android.text.TextUtils;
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
public class AHEImMsgItemExpEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_IMMSGITEMEXP = -8999116667163599163L;
    private String mTargetAccountId;
    private o0 mTrackHelper;

    public AHEImMsgItemExpEventHandler(o0 o0Var, String str) {
        this.mTrackHelper = o0Var;
        this.mTargetAccountId = str;
    }

    private MessageVO parseMessage(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755990807")) {
            return (MessageVO) iSurgeon.surgeon$dispatch("1755990807", new Object[]{this, aHERuntimeContext});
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

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        MessageVO message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433650175")) {
            iSurgeon.surgeon$dispatch("433650175", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (this.mTrackHelper == null || objArr == null || objArr.length < 3) {
            return;
        }
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object obj3 = objArr[2];
        boolean z = obj instanceof String ? Boolean.parseBoolean((String) obj) : false;
        String str = obj2 instanceof String ? (String) obj2 : null;
        JSONObject jSONObject = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
        if (!z || TextUtils.isEmpty(str) || (message = parseMessage(aHERuntimeContext)) == null) {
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
        n0.c cVar2 = new n0.c(this.mTrackHelper.a(), map, "Page_IM_ChatDetail_Msg_Item_Exp", 2201);
        this.mTrackHelper.b(messageDO.messageCode.getId() + "_item_exp_" + str, cVar2);
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848021603")) {
            iSurgeon.surgeon$dispatch("1848021603", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
