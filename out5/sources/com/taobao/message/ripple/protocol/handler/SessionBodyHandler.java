package com.taobao.message.ripple.protocol.handler;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.procotol.ProtocolBodyHandler;
import com.taobao.message.kit.util.Env;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.protocol.body.ChatSessionBody;
import com.taobao.message.ripple.utils.ExceptionHelper;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionBodyHandler implements ProtocolBodyHandler<Session> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private void checkMap(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91355299")) {
            iSurgeon.surgeon$dispatch("-91355299", new Object[]{this, map});
        } else {
            if (map.containsKey(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY) || !map.containsKey("nonReadDisplayType")) {
                return;
            }
            map.put(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY, map.get("nonReadDisplayType"));
        }
    }

    private int getMergeAccount(Map<String, String> map) {
        Boolean boolCastToBoolean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740786155")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-740786155", new Object[]{this, map})).intValue();
        }
        return (map == null || !map.containsKey("isMergedAccount") || (boolCastToBoolean = TypeUtils.castToBoolean(map.get("isMergedAccount"))) == null || !boolCastToBoolean.booleanValue()) ? 0 : 1;
    }

    private String getParentSessionId(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427751514")) {
            return (String) iSurgeon.surgeon$dispatch("-1427751514", new Object[]{this, map});
        }
        if (map == null || !map.containsKey("schemaParentSession")) {
            return null;
        }
        return map.get("schemaParentSession");
    }

    /* JADX INFO: renamed from: process, reason: merged with bridge method [inline-methods] */
    public Session m13process(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1252326756")) {
            return (Session) iSurgeon.surgeon$dispatch("1252326756", new Object[]{this, str});
        }
        try {
            ChatSessionBody chatSessionBody = (ChatSessionBody) JSON.parseObject(str, ChatSessionBody.class);
            Session session = new Session();
            session.setSessionCode(new Code(chatSessionBody.typeData.sessionId));
            session.setType(chatSessionBody.typeData.type);
            session.setStatus(chatSessionBody.typeData.status);
            session.setEntityId(chatSessionBody.typeData.entityId);
            Map<String, String> map = (Map) JSON.parseObject(chatSessionBody.typeData.sessionData, new TypeReference<Map<String, String>>() { // from class: com.taobao.message.ripple.protocol.handler.SessionBodyHandler.1
            }, new Feature[0]);
            checkMap(map);
            session.setMergedAccount(getMergeAccount(map));
            session.setParentSessionId(getParentSessionId(map));
            session.setSessionData(map);
            session.setMergeTag(chatSessionBody.typeData.tag);
            session.setExt(chatSessionBody.typeData.ext);
            session.setServerTime(chatSessionBody.typeData.serverTime);
            session.setTarget(chatSessionBody.typeData.target);
            return session;
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw ExceptionHelper.wrapOrThrow(e);
            }
            return null;
        }
    }
}
