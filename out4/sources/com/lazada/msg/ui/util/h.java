package com.lazada.msg.ui.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public static HashMap<String, String> a(@Nullable ConversationDO conversationDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858150553")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1858150553", new Object[]{conversationDO});
        }
        HashMap<String, String> map = new HashMap<>();
        b(conversationDO, map);
        return map;
    }

    @NonNull
    public static void b(@Nullable ConversationDO conversationDO, @NonNull Map map) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298087306")) {
            return;
        }
        if (conversationDO != null) {
            String strF = f(conversationDO);
            if (strF != null) {
                map.put("conversationId", strF);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1011027097")) {
                str = (String) iSurgeon2.surgeon$dispatch("-1011027097", new Object[]{conversationDO});
            } else {
                Map<String, String> map2 = conversationDO.target;
                str = map2 != null ? map2.get("targetId") : null;
            }
            if (str != null) {
                map.put("sellerId", str);
            }
        }
    }

    public static ConversationDO c(ConversationDO conversationDO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798518001")) {
            return (ConversationDO) iSurgeon.surgeon$dispatch("798518001", new Object[]{conversationDO});
        }
        if (conversationDO == null) {
            return null;
        }
        ConversationDO conversationDO2 = new ConversationDO();
        conversationDO2.code = conversationDO.code;
        conversationDO2.sessionCode = conversationDO.sessionCode;
        conversationDO2.sessionType = conversationDO.sessionType;
        conversationDO2.entityId = conversationDO.entityId;
        conversationDO2.status = conversationDO.status;
        conversationDO2.title = conversationDO.title;
        conversationDO2.isPush = conversationDO.isPush;
        conversationDO2.nonReadNumber = conversationDO.nonReadNumber;
        conversationDO2.remindType = conversationDO.remindType;
        conversationDO2.latestMessageId = conversationDO.latestMessageId;
        conversationDO2.latestMessageContent = conversationDO.latestMessageContent;
        conversationDO2.latestMessageTime = conversationDO.latestMessageTime;
        conversationDO2.iconUrl = conversationDO.iconUrl;
        conversationDO2.serverTime = conversationDO.serverTime;
        if (conversationDO.sessionData != null) {
            HashMap map = new HashMap();
            conversationDO2.sessionData = map;
            map.putAll(conversationDO.sessionData);
        }
        if (conversationDO.extendData != null) {
            HashMap map2 = new HashMap();
            conversationDO2.extendData = map2;
            map2.putAll(conversationDO.extendData);
        }
        if (conversationDO.localData != null) {
            HashMap map3 = new HashMap();
            conversationDO2.localData = map3;
            map3.putAll(conversationDO.localData);
        }
        if (conversationDO.target != null) {
            HashMap map4 = new HashMap();
            conversationDO2.target = map4;
            map4.putAll(conversationDO.target);
        }
        return conversationDO2;
    }

    @Nullable
    public static String d(@Nullable ConversationDO conversationDO) {
        Map<String, Object> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1181830723")) {
            return (String) iSurgeon.surgeon$dispatch("-1181830723", new Object[]{conversationDO});
        }
        if (conversationDO != null && (map = conversationDO.sessionData) != null) {
            Object obj = map.get("buyerAppUrl");
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    @Nullable
    public static String e(@Nullable Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533242284")) {
            return (String) iSurgeon.surgeon$dispatch("-1533242284", new Object[]{code});
        }
        if (code == null) {
            return null;
        }
        return code.getId();
    }

    @Nullable
    public static String f(@Nullable ConversationDO conversationDO) {
        Code code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891550344")) {
            return (String) iSurgeon.surgeon$dispatch("-1891550344", new Object[]{conversationDO});
        }
        if (conversationDO == null || (code = conversationDO.sessionCode) == null) {
            return null;
        }
        String id = code.getId();
        if (TextUtils.isEmpty(id)) {
            return null;
        }
        return !id.startsWith("session-") ? "session-".concat(id) : id;
    }

    public static String g(ConversationDO conversationDO) {
        Map<String, String> map;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528669870")) {
            return (String) iSurgeon.surgeon$dispatch("-528669870", new Object[]{conversationDO});
        }
        if (conversationDO == null || (map = conversationDO.extendData) == null || !map.containsKey("account")) {
            return "";
        }
        try {
            jSONObject = new JSONObject(conversationDO.extendData.get("account"));
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObject = null;
        }
        return jSONObject == null ? "" : jSONObject.optString("userId");
    }
}
