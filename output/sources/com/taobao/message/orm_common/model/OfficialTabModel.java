package com.taobao.message.orm_common.model;

import android.taobao.windvane.webview.c;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialTabModel extends ChangeSenseableModel implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int accountType;
    private String dbCodeId;
    private Map<String, String> ext;
    private String icon;
    private Long id;
    private String name;
    private int namespace;
    private int order;
    private String parentSessionId;
    private String publicAccountId;
    private String sessionId;
    private int sessionType;
    private int status;
    private int subscribeBindPush;
    private String subscribeLevel;

    public OfficialTabModel(Long l12, int i12, String str, int i13, String str2, String str3, String str4, String str5, String str6, int i14, String str7, int i15, Map<String, String> map, int i16, int i17) {
        this.id = l12;
        this.namespace = i12;
        this.sessionId = str;
        this.sessionType = i13;
        this.parentSessionId = str2;
        this.dbCodeId = str3;
        this.name = str4;
        this.icon = str5;
        this.publicAccountId = str6;
        this.accountType = i14;
        this.subscribeLevel = str7;
        this.subscribeBindPush = i15;
        this.ext = map;
        this.order = i16;
        this.status = i17;
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-16860722") ? ((Integer) iSurgeon.surgeon$dispatch("-16860722", new Object[]{this})).intValue() : this.accountType;
    }

    public String getDbCodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "365787358") ? (String) iSurgeon.surgeon$dispatch("365787358", new Object[]{this}) : this.dbCodeId;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-778712586") ? (Map) iSurgeon.surgeon$dispatch("-778712586", new Object[]{this}) : this.ext;
    }

    public String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1096680879") ? (String) iSurgeon.surgeon$dispatch("-1096680879", new Object[]{this}) : this.icon;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-47549848") ? (Long) iSurgeon.surgeon$dispatch("-47549848", new Object[]{this}) : this.id;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1747289245") ? (String) iSurgeon.surgeon$dispatch("-1747289245", new Object[]{this}) : this.name;
    }

    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "561238586") ? ((Integer) iSurgeon.surgeon$dispatch("561238586", new Object[]{this})).intValue() : this.namespace;
    }

    public int getOrder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1215986201") ? ((Integer) iSurgeon.surgeon$dispatch("-1215986201", new Object[]{this})).intValue() : this.order;
    }

    public String getParentSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2022272923") ? (String) iSurgeon.surgeon$dispatch("-2022272923", new Object[]{this}) : this.parentSessionId;
    }

    public String getPublicAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1132052317") ? (String) iSurgeon.surgeon$dispatch("1132052317", new Object[]{this}) : this.publicAccountId;
    }

    public String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-131536081") ? (String) iSurgeon.surgeon$dispatch("-131536081", new Object[]{this}) : this.sessionId;
    }

    public int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1037445445") ? ((Integer) iSurgeon.surgeon$dispatch("1037445445", new Object[]{this})).intValue() : this.sessionType;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-718167223") ? ((Integer) iSurgeon.surgeon$dispatch("-718167223", new Object[]{this})).intValue() : this.status;
    }

    public int getSubscribeBindPush() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1944884108") ? ((Integer) iSurgeon.surgeon$dispatch("-1944884108", new Object[]{this})).intValue() : this.subscribeBindPush;
    }

    public String getSubscribeLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "659456882") ? (String) iSurgeon.surgeon$dispatch("659456882", new Object[]{this}) : this.subscribeLevel;
    }

    @Override // com.taobao.message.orm_common.model.ChangeSenseableModel
    public void restoreSenseableData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828376797")) {
            iSurgeon.surgeon$dispatch("828376797", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey(OfficialTabModelKey.NAMESPACE)) {
            Object obj = map.get(OfficialTabModelKey.NAMESPACE);
            if (obj instanceof Integer) {
                setNamespace(((Integer) obj).intValue());
            }
        }
        if (map.containsKey("sessionId")) {
            Object obj2 = map.get("sessionId");
            if (obj2 instanceof String) {
                setSessionId((String) obj2);
            }
        }
        if (map.containsKey(OfficialTabModelKey.SESSION_TYPE)) {
            Object obj3 = map.get(OfficialTabModelKey.SESSION_TYPE);
            if (obj3 instanceof Integer) {
                setSessionType(((Integer) obj3).intValue());
            }
        }
        if (map.containsKey("parentSessionId")) {
            Object obj4 = map.get("parentSessionId");
            if (obj4 instanceof String) {
                setParentSessionId((String) obj4);
            }
        }
        if (map.containsKey("name")) {
            Object obj5 = map.get("name");
            if (obj5 instanceof String) {
                setName((String) obj5);
            }
        }
        if (map.containsKey("icon")) {
            Object obj6 = map.get("icon");
            if (obj6 instanceof String) {
                setIcon((String) obj6);
            }
        }
        if (map.containsKey(OfficialTabModelKey.PUBLIC_ACCOUNT_ID)) {
            Object obj7 = map.get(OfficialTabModelKey.PUBLIC_ACCOUNT_ID);
            if (obj7 instanceof String) {
                setPublicAccountId((String) obj7);
            }
        }
        if (map.containsKey("accountType")) {
            Object obj8 = map.get("accountType");
            if (obj8 instanceof Integer) {
                setAccountType(((Integer) obj8).intValue());
            }
        }
        if (map.containsKey(OfficialTabModelKey.SUBSCRIBE_LEVEL)) {
            Object obj9 = map.get(OfficialTabModelKey.SUBSCRIBE_LEVEL);
            if (obj9 instanceof String) {
                setSubscribeLevel((String) obj9);
            }
        }
        if (map.containsKey(OfficialTabModelKey.SUBSCRIBE_BIND_PUSH)) {
            Object obj10 = map.get(OfficialTabModelKey.SUBSCRIBE_BIND_PUSH);
            if (obj10 instanceof Integer) {
                setSubscribeBindPush(((Integer) obj10).intValue());
            }
        }
        if (map.containsKey("ext")) {
            Object obj11 = map.get("ext");
            if (obj11 instanceof Map) {
                setExt((Map) obj11);
            }
        }
        if (map.containsKey("order")) {
            Object obj12 = map.get("order");
            if (obj12 instanceof Integer) {
                setOrder(((Integer) obj12).intValue());
            }
        }
        if (map.containsKey("status")) {
            Object obj13 = map.get("status");
            if (obj13 instanceof Integer) {
                setStatus(((Integer) obj13).intValue());
            }
        }
    }

    public void setAccountType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397381116")) {
            iSurgeon.surgeon$dispatch("397381116", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.accountType = i12;
        }
    }

    public void setDbCodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427821632")) {
            iSurgeon.surgeon$dispatch("-1427821632", new Object[]{this, str});
        } else {
            this.dbCodeId = str;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "687328856")) {
            iSurgeon.surgeon$dispatch("687328856", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setIcon(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "69874349")) {
            iSurgeon.surgeon$dispatch("69874349", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public void setId(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778228160")) {
            iSurgeon.surgeon$dispatch("1778228160", new Object[]{this, l12});
        } else {
            this.id = l12;
        }
    }

    public void setName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1375851483")) {
            iSurgeon.surgeon$dispatch("1375851483", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public void setNamespace(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612886000")) {
            iSurgeon.surgeon$dispatch("-1612886000", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.namespace = i12;
        }
    }

    public void setOrder(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786811389")) {
            iSurgeon.surgeon$dispatch("-1786811389", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.order = i12;
        }
    }

    public void setParentSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015862193")) {
            iSurgeon.surgeon$dispatch("2015862193", new Object[]{this, str});
        } else {
            this.parentSessionId = str;
        }
    }

    public void setPublicAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015696825")) {
            iSurgeon.surgeon$dispatch("1015696825", new Object[]{this, str});
        } else {
            this.publicAccountId = str;
        }
    }

    public void setSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1747856089")) {
            iSurgeon.surgeon$dispatch("-1747856089", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }

    public void setSessionType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278866075")) {
            iSurgeon.surgeon$dispatch("-1278866075", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sessionType = i12;
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14186375")) {
            iSurgeon.surgeon$dispatch("-14186375", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public void setSubscribeBindPush(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965916394")) {
            iSurgeon.surgeon$dispatch("-965916394", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.subscribeBindPush = i12;
        }
    }

    public void setSubscribeLevel(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-148779860")) {
            iSurgeon.surgeon$dispatch("-148779860", new Object[]{this, str});
        } else {
            this.subscribeLevel = str;
        }
    }

    @NonNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179505152")) {
            return (String) iSurgeon.surgeon$dispatch("179505152", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("OfficialTabModel{id=");
        sb2.append(this.id);
        sb2.append(", namespace=");
        sb2.append(this.namespace);
        sb2.append(", sessionId='");
        sb2.append(this.sessionId);
        sb2.append("', sessionType=");
        sb2.append(this.sessionType);
        sb2.append(", parentSessionId='");
        sb2.append(this.parentSessionId);
        sb2.append("', dbCodeId='");
        sb2.append(this.dbCodeId);
        sb2.append("', name='");
        sb2.append(this.name);
        sb2.append("', icon='");
        sb2.append(this.icon);
        sb2.append("', publicAccountId='");
        sb2.append(this.publicAccountId);
        sb2.append("', accountType=");
        sb2.append(this.accountType);
        sb2.append(", subscribeLevel='");
        sb2.append(this.subscribeLevel);
        sb2.append("', order=");
        sb2.append(this.order);
        sb2.append(", status=");
        return c.a(sb2, this.status, '}');
    }

    public OfficialTabModel() {
        this.sessionId = "";
    }
}
