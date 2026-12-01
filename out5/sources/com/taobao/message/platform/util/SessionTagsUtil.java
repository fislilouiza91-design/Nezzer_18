package com.taobao.message.platform.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.platform.convert.SessionConverter;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.db.dao.SessionDaoWrapper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionTagsUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static List<String> arrayList = Arrays.asList("star-rd", "star-yl", "star-gn", "star-bu", "star-pl", SessionDaoWrapper.SESSION_TAG_STAR);

    public static String curSessionColorTag(ConversationDO conversationDO) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657635394")) {
            return (String) iSurgeon.surgeon$dispatch("-1657635394", new Object[]{conversationDO});
        }
        if (conversationDO == null || (map = conversationDO.sessionData) == null) {
            return null;
        }
        return geConversationTagColorBySessionData(map);
    }

    public static boolean curSessionTagStar(ConversationDO conversationDO) {
        Map map;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506317525")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1506317525", new Object[]{conversationDO})).booleanValue();
        }
        if (conversationDO != null && (map = conversationDO.sessionData) != null && map != null) {
            try {
                if (map.get("tags") != null && (string = map.get("tags").toString()) != null && !TextUtils.isEmpty(string)) {
                    JSONArray jSONArray = new JSONArray(string);
                    if (jSONArray.length() > 0) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            if (arrayList.contains(jSONArray.optString(i))) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static String geConversationTagColorBySessionData(Map<String, Object> map) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847672696")) {
            return (String) iSurgeon.surgeon$dispatch("-847672696", new Object[]{map});
        }
        if (map == null) {
            return null;
        }
        try {
            if (map.get("tags") != null && (string = map.get("tags").toString()) != null && !TextUtils.isEmpty(string)) {
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() > 0) {
                    return jSONArray.toString();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean isStickyAccount(Session session) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "667465661")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("667465661", new Object[]{session})).booleanValue();
        }
        if (session == null) {
            return false;
        }
        Map<String, String> sessionData = session.getSessionData();
        HashMap map = new HashMap();
        if (sessionData != null) {
            map.put("tags", sessionData.get("tags"));
        }
        return isStickyAccount(map);
    }

    public static boolean isStickyAccount(ConversationDO conversationDO) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058174055")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1058174055", new Object[]{conversationDO})).booleanValue();
        }
        if (conversationDO == null || (map = conversationDO.sessionData) == null) {
            return false;
        }
        return isStickyAccount((Map<String, Object>) map);
    }

    private static boolean isStickyAccount(Map<String, Object> map) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93977929")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-93977929", new Object[]{map})).booleanValue();
        }
        if (map != null && map.size() != 0) {
            try {
                if (map.get("tags") != null && (string = map.get("tags").toString()) != null && !TextUtils.isEmpty(string)) {
                    JSONArray jSONArray = new JSONArray(string);
                    if (jSONArray.length() > 0) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            if (TextUtils.equals(SessionDaoWrapper.SESSION_TAG_STICKY, jSONArray.optString(i))) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static boolean curSessionTagStar(Session session) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732058745")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("732058745", new Object[]{session})).booleanValue();
        }
        if (session == null || session.getSessionData() == null) {
            return false;
        }
        return curSessionTagStar(SessionConverter.convert(session, (CallContext) null));
    }
}
