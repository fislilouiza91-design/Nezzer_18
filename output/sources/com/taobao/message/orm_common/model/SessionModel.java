package com.taobao.message.orm_common.model;

import aa0.z0;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.SessionModelKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionModel extends ChangeSenseableModel implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int INVALD_INT_VALUE = -1;
    private static final long serialVersionUID = 1;
    private long createTime;
    private String entityId;
    private Map<String, String> ext;
    private Long id;
    private Map<String, String> localData;
    private String mergeTag;
    private int mergedAccount;
    private long modifyTime;

    @Nullable
    private String parentSessionId;
    private long serverTime;
    private Map<String, String> sessionData;
    private String sessionExt;
    private String sessionId;
    private String sessionTag;
    private Long sortTime;
    private int status;
    private Map<String, String> target;
    private String targetAccountId;
    private int targetAccountType;
    private int type;

    public SessionModel(Long l12, String str, int i12, int i13, String str2, Map<String, String> map, String str3, Map<String, String> map2, long j12, long j13, long j14, String str4, int i14, Map<String, String> map3, Map<String, String> map4, Long l13, String str5, String str6, int i15, String str7) {
        this.sessionId = "";
        this.type = -1;
        this.entityId = "";
        this.targetAccountType = -1;
        this.id = l12;
        this.sessionId = str;
        this.type = i12;
        this.status = i13;
        this.entityId = str2;
        this.sessionData = map;
        this.mergeTag = str3;
        this.ext = map2;
        this.createTime = j12;
        this.modifyTime = j13;
        this.serverTime = j14;
        this.targetAccountId = str4;
        this.targetAccountType = i14;
        this.target = map3;
        this.localData = map4;
        this.sortTime = l13;
        this.sessionTag = str5;
        this.sessionExt = str6;
        this.mergedAccount = i15;
        this.parentSessionId = str7;
    }

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2052745607") ? ((Long) iSurgeon.surgeon$dispatch("2052745607", new Object[]{this})).longValue() : this.createTime;
    }

    public String getEntityId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-426317918") ? (String) iSurgeon.surgeon$dispatch("-426317918", new Object[]{this}) : this.entityId;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1799712158") ? (Map) iSurgeon.surgeon$dispatch("-1799712158", new Object[]{this}) : this.ext;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1068549420") ? (Long) iSurgeon.surgeon$dispatch("-1068549420", new Object[]{this}) : this.id;
    }

    public Map<String, String> getLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1990910606") ? (Map) iSurgeon.surgeon$dispatch("1990910606", new Object[]{this}) : this.localData;
    }

    public String getMergeTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1572592250") ? (String) iSurgeon.surgeon$dispatch("-1572592250", new Object[]{this}) : this.mergeTag;
    }

    public int getMergedAccount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1805755296") ? ((Integer) iSurgeon.surgeon$dispatch("-1805755296", new Object[]{this})).intValue() : this.mergedAccount;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1012662263") ? ((Long) iSurgeon.surgeon$dispatch("-1012662263", new Object[]{this})).longValue() : this.modifyTime;
    }

    public String getParentSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1229823367") ? (String) iSurgeon.surgeon$dispatch("-1229823367", new Object[]{this}) : this.parentSessionId;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "781552992") ? ((Long) iSurgeon.surgeon$dispatch("781552992", new Object[]{this})).longValue() : this.serverTime;
    }

    public Map<String, String> getSessionData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1212764669") ? (Map) iSurgeon.surgeon$dispatch("-1212764669", new Object[]{this}) : this.sessionData;
    }

    public String getSessionExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "737281071") ? (String) iSurgeon.surgeon$dispatch("737281071", new Object[]{this}) : this.sessionExt;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-320807869") ? (String) iSurgeon.surgeon$dispatch("-320807869", new Object[]{this}) : this.sessionId;
    }

    public String getSessionTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-888028376") ? (String) iSurgeon.surgeon$dispatch("-888028376", new Object[]{this}) : this.sessionTag;
    }

    public Long getSortTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "46067844") ? (Long) iSurgeon.surgeon$dispatch("46067844", new Object[]{this}) : this.sortTime;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "800450141") ? ((Integer) iSurgeon.surgeon$dispatch("800450141", new Object[]{this})).intValue() : this.status;
    }

    public Map<String, String> getTarget() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639133536") ? (Map) iSurgeon.surgeon$dispatch("639133536", new Object[]{this}) : this.target;
    }

    public String getTargetAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "872153929") ? (String) iSurgeon.surgeon$dispatch("872153929", new Object[]{this}) : this.targetAccountId;
    }

    public int getTargetAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1443028885") ? ((Integer) iSurgeon.surgeon$dispatch("-1443028885", new Object[]{this})).intValue() : this.targetAccountType;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "423583701") ? ((Integer) iSurgeon.surgeon$dispatch("423583701", new Object[]{this})).intValue() : this.type;
    }

    @Override // com.taobao.message.orm_common.model.ChangeSenseableModel
    public void restoreSenseableData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1620826353")) {
            iSurgeon.surgeon$dispatch("1620826353", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey("createTime")) {
            Object obj = map.get("createTime");
            if (obj instanceof Long) {
                setCreateTime(((Long) obj).longValue());
            }
        }
        if (map.containsKey("modifyTime")) {
            Object obj2 = map.get("modifyTime");
            if (obj2 instanceof Long) {
                setModifyTime(((Long) obj2).longValue());
            }
        }
        if (map.containsKey("serverTime")) {
            Object obj3 = map.get("serverTime");
            if (obj3 instanceof Long) {
                setServerTime(((Long) obj3).longValue());
            }
        }
        if (map.containsKey(SessionModelKey.SORT_TIME)) {
            Object obj4 = map.get(SessionModelKey.SORT_TIME);
            if (obj4 instanceof Long) {
                setSortTime((Long) obj4);
            }
        }
        if (map.containsKey("id")) {
            Object obj5 = map.get("id");
            if (obj5 instanceof Long) {
                setId((Long) obj5);
            }
        }
        if (map.containsKey("sessionId")) {
            Object obj6 = map.get("sessionId");
            if (obj6 instanceof String) {
                setSessionId((String) obj6);
            }
        }
        if (map.containsKey("type")) {
            Object obj7 = map.get("type");
            if (obj7 instanceof Integer) {
                setType(((Integer) obj7).intValue());
            }
        }
        if (map.containsKey("status")) {
            Object obj8 = map.get("status");
            if (obj8 instanceof Integer) {
                setStatus(((Integer) obj8).intValue());
            }
        }
        if (map.containsKey(SessionModelKey.ENTITY_ID)) {
            Object obj9 = map.get(SessionModelKey.ENTITY_ID);
            if (obj9 instanceof String) {
                setEntityId((String) obj9);
            }
        }
        if (map.containsKey(SessionModelKey.SESSION_DATA)) {
            Object obj10 = map.get(SessionModelKey.SESSION_DATA);
            if (obj10 instanceof Map) {
                setSessionData((Map) obj10);
            }
        }
        if (map.containsKey(SessionModelKey.MERGE_TAG)) {
            Object obj11 = map.get(SessionModelKey.MERGE_TAG);
            if (obj11 instanceof String) {
                setMergeTag((String) obj11);
            }
        }
        if (map.containsKey(SessionModelKey.MERGED_ACCOUNT)) {
            Object obj12 = map.get(SessionModelKey.MERGED_ACCOUNT);
            if (obj12 instanceof Integer) {
                setMergedAccount(((Integer) obj12).intValue());
            }
        }
        if (map.containsKey("parentSessionId")) {
            Object obj13 = map.get("parentSessionId");
            if (obj13 instanceof String) {
                setParentSessionId((String) obj13);
            }
        }
        if (map.containsKey("ext")) {
            Object obj14 = map.get("ext");
            if (obj14 instanceof Map) {
                setExt((Map) obj14);
            }
        }
        if (map.containsKey("target")) {
            Object obj15 = map.get("target");
            if (obj15 instanceof Map) {
                setTarget((Map) obj15);
            }
        }
        if (map.containsKey("localData")) {
            Object obj16 = map.get("localData");
            if (obj16 instanceof Map) {
                setLocalData((Map) obj16);
            }
        }
        if (map.containsKey(SessionModelKey.TARGET_ACCOUNT_ID)) {
            Object obj17 = map.get(SessionModelKey.TARGET_ACCOUNT_ID);
            if (obj17 instanceof String) {
                setTargetAccountId((String) obj17);
            }
        }
        if (map.containsKey(SessionModelKey.TARGET_ACCOUNT_TYPE)) {
            Object obj18 = map.get(SessionModelKey.TARGET_ACCOUNT_TYPE);
            if (obj18 instanceof Integer) {
                setTargetAccountType(((Integer) obj18).intValue());
            }
        }
    }

    public void setCreateTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729517667")) {
            iSurgeon.surgeon$dispatch("-1729517667", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.createTime = j12;
        }
    }

    public void setEntityId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213281412")) {
            iSurgeon.surgeon$dispatch("-213281412", new Object[]{this, str});
        } else {
            this.entityId = str;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898886804")) {
            iSurgeon.surgeon$dispatch("-898886804", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setId(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192012500")) {
            iSurgeon.surgeon$dispatch("192012500", new Object[]{this, l12});
        } else {
            this.id = l12;
        }
    }

    public void setLocalData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586176448")) {
            iSurgeon.surgeon$dispatch("1586176448", new Object[]{this, map});
        } else {
            this.localData = map;
        }
    }

    public void setMergeTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388047336")) {
            iSurgeon.surgeon$dispatch("-1388047336", new Object[]{this, str});
        } else {
            this.mergeTag = str;
        }
    }

    public void setMergedAccount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754732886")) {
            iSurgeon.surgeon$dispatch("-754732886", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.mergedAccount = i12;
        }
    }

    public void setModifyTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027086171")) {
            iSurgeon.surgeon$dispatch("2027086171", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.modifyTime = j12;
        }
    }

    public void setParentSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811994653")) {
            iSurgeon.surgeon$dispatch("811994653", new Object[]{this, str});
        } else {
            this.parentSessionId = str;
        }
    }

    public void setServerTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813184228")) {
            iSurgeon.surgeon$dispatch("1813184228", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.serverTime = j12;
        }
    }

    public void setSessionData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725712405")) {
            iSurgeon.surgeon$dispatch("-1725712405", new Object[]{this, map});
        } else {
            this.sessionData = map;
        }
    }

    public void setSessionExt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729006705")) {
            iSurgeon.surgeon$dispatch("-729006705", new Object[]{this, str});
        } else {
            this.sessionExt = str;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974653075")) {
            iSurgeon.surgeon$dispatch("974653075", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setSessionTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426007990")) {
            iSurgeon.surgeon$dispatch("426007990", new Object[]{this, str});
        } else {
            this.sessionTag = str;
        }
    }

    public void setSortTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416788097")) {
            iSurgeon.surgeon$dispatch("-1416788097", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.sortTime = Long.valueOf(j12);
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181688347")) {
            iSurgeon.surgeon$dispatch("-181688347", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public void setTarget(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1149433030")) {
            iSurgeon.surgeon$dispatch("1149433030", new Object[]{this, map});
        } else {
            this.target = map;
        }
    }

    public void setTargetAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548781389")) {
            iSurgeon.surgeon$dispatch("1548781389", new Object[]{this, str});
        } else {
            this.targetAccountId = str;
        }
    }

    public void setTargetAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706693631")) {
            iSurgeon.surgeon$dispatch("1706693631", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.targetAccountType = i12;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157642861")) {
            iSurgeon.surgeon$dispatch("157642861", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617517804")) {
            return (String) iSurgeon.surgeon$dispatch("-1617517804", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SessionModel{id=");
        sb2.append(this.id);
        sb2.append(", sessionId='");
        sb2.append(this.sessionId);
        sb2.append("', type=");
        sb2.append(this.type);
        sb2.append(", status=");
        sb2.append(this.status);
        sb2.append(", entityId='");
        sb2.append(this.entityId);
        sb2.append("', sessionData='");
        sb2.append(this.sessionData);
        sb2.append("', mergeTag='");
        sb2.append(this.mergeTag);
        sb2.append("', ext=");
        sb2.append(this.ext);
        sb2.append(", createTime=");
        sb2.append(this.createTime);
        sb2.append(", modifyTime=");
        sb2.append(this.modifyTime);
        sb2.append(", serverTime=");
        sb2.append(this.serverTime);
        sb2.append(", target=");
        sb2.append(this.target);
        sb2.append(", localData=");
        sb2.append(this.localData);
        sb2.append(", sessionTag=");
        return z0.b(sb2, this.sessionTag, '}');
    }

    public void setSortTime(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325283876")) {
            iSurgeon.surgeon$dispatch("1325283876", new Object[]{this, l12});
        } else {
            this.sortTime = l12;
        }
    }

    public SessionModel() {
        this.sessionId = "";
        this.type = -1;
        this.entityId = "";
        this.targetAccountType = -1;
        this.sortTime = 0L;
        this.mergedAccount = -1;
    }
}
