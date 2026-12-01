package com.taobao.message.platform.convert;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static List<ConversationDO> convert(List<Session> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170154437")) {
            return (List) iSurgeon.surgeon$dispatch("1170154437", new Object[]{list, callContext});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Session> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(convert(it.next(), callContext));
        }
        return arrayList;
    }

    private static void modifyByAccount(ConversationDO conversationDO, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-218002883")) {
            iSurgeon.surgeon$dispatch("-218002883", new Object[]{conversationDO, jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        conversationDO.officialAccount = showOfficialIcon(jSONObject);
        try {
            String strOptString = jSONObject.optString("nickName");
            String strOptString2 = jSONObject.optString("headUrl");
            if (!TextUtils.isEmpty(strOptString)) {
                conversationDO.title = strOptString;
            }
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            conversationDO.iconUrl = strOptString2;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Nullable
    private static JSONObject parseAccountObject(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865775182")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1865775182", new Object[]{map});
        }
        if (map == null) {
            return null;
        }
        String str = map.get("account");
        if (!TextUtils.isEmpty(str)) {
            try {
                String strOptString = new JSONObject(str).optString("data");
                if (!TextUtils.isEmpty(strOptString)) {
                    return new JSONObject(strOptString);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private static boolean showOfficialIcon(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917595365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("917595365", new Object[]{jSONObject})).booleanValue();
        }
        if (jSONObject == null) {
            return false;
        }
        try {
            String strOptString = jSONObject.optString("tags");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONArray jSONArray = new JSONArray(strOptString);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getString(i);
                    if (!TextUtils.isEmpty(string) && "official".equals(string)) {
                        return true;
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static ConversationDO convert(Session session, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142731309")) {
            return (ConversationDO) iSurgeon.surgeon$dispatch("2142731309", new Object[]{session, callContext});
        }
        ConversationDO conversationDO = new ConversationDO();
        conversationDO.sessionCode = session.getSessionCode();
        conversationDO.sessionType = session.getType();
        conversationDO.entityId = session.getEntityId();
        conversationDO.status = session.getStatus();
        conversationDO.mergeAccount = session.getMergedAccount();
        conversationDO.parentSessionId = session.getParentSessionId();
        conversationDO.target = session.getTarget();
        conversationDO.officialAccount = session.getIsOfficialAccount();
        if (session.getSessionData() != null) {
            try {
                Map<String, String> sessionData = session.getSessionData();
                HashMap map = new HashMap();
                conversationDO.sessionData = map;
                map.putAll(sessionData);
                conversationDO.title = ValueUtil.getString(sessionData, SessionViewMappingKey.VIEW_ATTR_TITLE);
                if (sessionData.containsKey("isPush")) {
                    conversationDO.isPush = ValueUtil.getBoolean(sessionData, "isPush");
                } else {
                    conversationDO.isPush = true;
                }
                conversationDO.nonReadNumber = ValueUtil.getInteger(sessionData, "nonReadNumber");
                conversationDO.remindType = ValueUtil.getInteger(sessionData, SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY);
                conversationDO.latestMessageId = ValueUtil.getString(sessionData, SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_ID_KEY);
                conversationDO.latestMessageContent = ValueUtil.getString(sessionData, "content");
                conversationDO.latestMessageTitle = ValueUtil.getString(sessionData, "lastMessageTitle");
                conversationDO.latestMessageFullContent = ValueUtil.getString(sessionData, "lastMessageContent");
                conversationDO.latestMessageIcon = ValueUtil.getString(sessionData, "lastMessageIcon");
                conversationDO.lastMessageStyle = ValueUtil.getInteger(sessionData, "lastMessageStyle");
                conversationDO.lastMessageUrl = ValueUtil.getString(sessionData, "lastMessageUrl");
                conversationDO.iconUrl = ValueUtil.getString(sessionData, "iconUrl");
                conversationDO.latestMessageTime = ValueUtil.getLong(sessionData, SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_KEY);
                conversationDO.latestMessageTimeFormat = DateFormatHelper.getInstance().getConversationConvertor().convert(conversationDO.latestMessageTime);
                modifyByAccount(conversationDO, parseAccountObject(session.getExt()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        conversationDO.extendData = session.getExt();
        conversationDO.localData = session.getLocalData();
        return conversationDO;
    }
}
