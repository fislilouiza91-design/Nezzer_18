package com.taobao.message.msgboxtree.remote.mtop.querySessionList;

import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.JsonObjectConvert;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.kit.sessionid.SessionIdWireProtocol;
import com.taobao.message.msgboxtree.remote.SyncItem;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.message.orm_common.constant.SessionModelKey;
import com.taobao.message.ripple.constant.ChannelConstants;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionObjectConvert implements JsonObjectConvert<SessionListData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private void checkMap(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449092139")) {
            iSurgeon.surgeon$dispatch("1449092139", new Object[]{this, map});
        } else {
            if (map.containsKey(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY) || !map.containsKey("nonReadDisplayType")) {
                return;
            }
            map.put(SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY, map.get("nonReadDisplayType"));
        }
    }

    private SessionListData convertPage(JSONObject jSONObject, boolean z) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293812752")) {
            return (SessionListData) iSurgeon.surgeon$dispatch("-293812752", new Object[]{this, jSONObject, Boolean.valueOf(z)});
        }
        SessionListData sessionListData = new SessionListData();
        sessionListData.setHasMore(jSONObject.optBoolean("hasMore"));
        sessionListData.setNextStartTime(jSONObject.optLong("nextStartTime"));
        sessionListData.setSyncId(jSONObject.optLong("syncId"));
        sessionListData.setNextFromSessionList(jSONObject.optString("nextFromSessionList"));
        sessionListData.setUserAccountId(jSONObject.optString("userAccountId"));
        sessionListData.setUserAccountType(jSONObject.optInt("userAccountType"));
        ArrayList arrayList = new ArrayList();
        sessionListData.setSessionViewDTOList(arrayList);
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ChannelConstants.SYNC_DATA_INTENT_KEY);
        if (jSONObjectOptJSONObject != null) {
            SyncItem syncItem = new SyncItem();
            syncItem.setSyncId(jSONObjectOptJSONObject.optLong("syncId"));
            syncItem.setSyncNamespace(jSONObjectOptJSONObject.optInt("syncNamespace"));
            syncItem.setSyncDataType(jSONObjectOptJSONObject.optString("syncDataType"));
            arrayList2.add(syncItem);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sessionViewDTOList");
        ArrayList arrayList3 = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            while (i < length) {
                SyncItem syncItem2 = new SyncItem();
                SessionDO sessionDO = new SessionDO();
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    Object objSelectIdentifier = z ? SessionIdWireProtocol.selectIdentifier(jSONObjectOptJSONObject2.opt("sessionId"), jSONObjectOptJSONObject2.opt("secSessionId"), SessionIdPolicy.Mode.CIPHER) : jSONObjectOptJSONObject2.optString("sessionId");
                    Object objSelectIdentifier2 = z ? SessionIdWireProtocol.selectIdentifier(jSONObjectOptJSONObject2.opt(SessionModelKey.ENTITY_ID), jSONObjectOptJSONObject2.opt("secEntityId"), SessionIdPolicy.Mode.CIPHER) : jSONObjectOptJSONObject2.optString(SessionModelKey.ENTITY_ID);
                    if (z && (!(objSelectIdentifier instanceof String) || ((String) objSelectIdentifier).length() == 0 || (objSelectIdentifier2 != null && objSelectIdentifier2 != JSONObject.NULL && !(objSelectIdentifier2 instanceof String)))) {
                        return invalidSessionId();
                    }
                    String str = (String) objSelectIdentifier;
                    sessionDO.setSessionId(str);
                    sessionDO.setTag(jSONObjectOptJSONObject2.optString("tag"));
                    sessionDO.setCreateTime(jSONObjectOptJSONObject2.optLong("createTime"));
                    sessionDO.setEntityId(objSelectIdentifier2 instanceof String ? (String) objSelectIdentifier2 : "");
                    sessionDO.setModifyTime(jSONObjectOptJSONObject2.optLong("modifyTime"));
                    sessionDO.setServerTime(jSONObjectOptJSONObject2.optLong("serverTime"));
                    sessionDO.setStatus(jSONObjectOptJSONObject2.optInt("status"));
                    sessionDO.setType(jSONObjectOptJSONObject2.optInt("type"));
                    Map<String, String> map = toMap(jSONObjectOptJSONObject2.optJSONObject(SessionModelKey.SESSION_DATA));
                    if (z && map == null) {
                        map = new HashMap<>();
                    }
                    checkMap(map);
                    sessionDO.setSessionData(map);
                    sessionDO.setMergedAccount(getMergeAccount(map));
                    sessionDO.setParentSessionId(getParentSessionId(map));
                    sessionDO.setTarget(toMap(jSONObjectOptJSONObject2.optJSONObject("target")));
                    sessionDO.setExt(toMap(jSONObjectOptJSONObject2.optJSONObject("ext")));
                    arrayList.add(sessionDO);
                    syncItem2.setSyncId(jSONObject.optLong("syncId"));
                    syncItem2.setSyncNamespace(jSONObjectOptJSONObject2.optInt(OfficialTabModelKey.NAMESPACE));
                    syncItem2.setSyncDataType("im");
                    sessionDO.setSessionId(str);
                    arrayList3.add(syncItem2);
                } else {
                    if (z) {
                        return invalidSessionId();
                    }
                    i = i;
                }
                i++;
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(arrayList3);
        } else {
            arrayList3.clear();
        }
        sessionListData.setSyncDatas(arrayList2);
        return sessionListData;
    }

    private int getMergeAccount(Map<String, String> map) {
        Boolean boolCastToBoolean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043971975")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1043971975", new Object[]{this, map})).intValue();
        }
        return (map == null || !map.containsKey("isMergedAccount") || (boolCastToBoolean = TypeUtils.castToBoolean(map.get("isMergedAccount"))) == null || !boolCastToBoolean.booleanValue()) ? 0 : 1;
    }

    private String getParentSessionId(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531924504")) {
            return (String) iSurgeon.surgeon$dispatch("1531924504", new Object[]{this, map});
        }
        if (map == null || !map.containsKey("schemaParentSession")) {
            return null;
        }
        return map.get("schemaParentSession");
    }

    private SessionListData invalidSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486743212")) {
            return (SessionListData) iSurgeon.surgeon$dispatch("486743212", new Object[]{this});
        }
        SessionIdDiagnostics.record("session_list_fields", "ERROR");
        return null;
    }

    private Map<String, String> toMap(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968043944")) {
            return (Map) iSurgeon.surgeon$dispatch("-1968043944", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, String.valueOf(jSONObject.opt(next)));
            }
        }
        return map;
    }

    public SessionListData convert(JSONObject jSONObject, SessionIdPolicy.Mode mode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930570282")) {
            return (SessionListData) iSurgeon.surgeon$dispatch("1930570282", new Object[]{this, jSONObject, mode});
        }
        if (mode == SessionIdPolicy.Mode.PLAIN) {
            return m0convert(jSONObject);
        }
        try {
            if (mode == null || jSONObject == null) {
                return invalidSessionId();
            }
            return jSONObject.optJSONArray("sessionViewDTOList") == null ? invalidSessionId() : convertPage(jSONObject, true);
        } catch (Exception e) {
            SessionIdDiagnostics.exception("session_list_parse", e, true);
            return null;
        }
    }

    /* JADX INFO: renamed from: convert, reason: merged with bridge method [inline-methods] */
    public SessionListData m0convert(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "760274059") ? (SessionListData) iSurgeon.surgeon$dispatch("760274059", new Object[]{this, jSONObject}) : convertPage(jSONObject, false);
    }
}
