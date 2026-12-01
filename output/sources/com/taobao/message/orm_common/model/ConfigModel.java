package com.taobao.message.orm_common.model;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.ConfigModelKey;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConfigModel extends ChangeSenseableModel implements Serializable, Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private long cacheTime;
    private String content;
    private String country;
    private Long id;
    private String settingType;
    private String subType;
    private String type;
    private int updateVersion;
    private int version;

    public ConfigModel(Long l12, String str, String str2, String str3, int i12, int i13, String str4, long j12, String str5) {
        this.id = l12;
        this.settingType = str;
        this.type = str2;
        this.subType = str3;
        this.version = i12;
        this.updateVersion = i13;
        this.content = str4;
        this.cacheTime = j12;
        this.country = str5;
    }

    public long getCacheTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "233211281") ? ((Long) iSurgeon.surgeon$dispatch("233211281", new Object[]{this})).longValue() : this.cacheTime;
    }

    public String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-621688595") ? (String) iSurgeon.surgeon$dispatch("-621688595", new Object[]{this}) : this.content;
    }

    public String getCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1110850442") ? (String) iSurgeon.surgeon$dispatch("1110850442", new Object[]{this}) : this.country;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2043548754") ? (Long) iSurgeon.surgeon$dispatch("2043548754", new Object[]{this}) : this.id;
    }

    public String getSettingType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1846952162") ? (String) iSurgeon.surgeon$dispatch("-1846952162", new Object[]{this}) : this.settingType;
    }

    public String getSubType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-459646066") ? (String) iSurgeon.surgeon$dispatch("-459646066", new Object[]{this}) : this.subType;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1692925820") ? (String) iSurgeon.surgeon$dispatch("1692925820", new Object[]{this}) : this.type;
    }

    public int getUpdateVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1238582192") ? ((Integer) iSurgeon.surgeon$dispatch("1238582192", new Object[]{this})).intValue() : this.updateVersion;
    }

    public int getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102153031") ? ((Integer) iSurgeon.surgeon$dispatch("102153031", new Object[]{this})).intValue() : this.version;
    }

    @Override // com.taobao.message.orm_common.model.ChangeSenseableModel
    public void restoreSenseableData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715147699")) {
            iSurgeon.surgeon$dispatch("1715147699", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey(ConfigModelKey.CACHETIME)) {
            Object obj = map.get(ConfigModelKey.CACHETIME);
            if (obj instanceof Long) {
                setCacheTime(((Long) obj).longValue());
            }
        }
        if (map.containsKey("content")) {
            Object obj2 = map.get("content");
            if (obj2 instanceof String) {
                setContent((String) obj2);
            }
        }
        if (map.containsKey("country")) {
            Object obj3 = map.get("country");
            if (obj3 instanceof String) {
                setCountry((String) obj3);
            }
        }
        if (map.containsKey(ConfigModelKey.SETTING_TYPE)) {
            Object obj4 = map.get(ConfigModelKey.SETTING_TYPE);
            if (obj4 instanceof String) {
                setSettingType((String) obj4);
            }
        }
        if (map.containsKey("subType")) {
            Object obj5 = map.get("subType");
            if (obj5 instanceof String) {
                setSubType((String) obj5);
            }
        }
        if (map.containsKey("type")) {
            Object obj6 = map.get("type");
            if (obj6 instanceof String) {
                setType((String) obj6);
            }
        }
        if (map.containsKey(ConfigModelKey.UPDATEVERSION)) {
            Object obj7 = map.get(ConfigModelKey.UPDATEVERSION);
            if (obj7 instanceof Integer) {
                setUpdateVersion(((Integer) obj7).intValue());
            }
        }
        if (map.containsKey("version")) {
            Object obj8 = map.get("version");
            if (obj8 instanceof Integer) {
                setVersion(((Integer) obj8).intValue());
            }
        }
    }

    public void setCacheTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1103170363")) {
            iSurgeon.surgeon$dispatch("1103170363", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.cacheTime = j12;
        }
    }

    public void setContent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586236457")) {
            iSurgeon.surgeon$dispatch("586236457", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public void setCountry(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539628244")) {
            iSurgeon.surgeon$dispatch("-1539628244", new Object[]{this, str});
        } else {
            this.country = str;
        }
    }

    public void setId(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117191914")) {
            iSurgeon.surgeon$dispatch("-2117191914", new Object[]{this, l12});
        } else {
            this.id = l12;
        }
    }

    public void setSettingType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574073880")) {
            iSurgeon.surgeon$dispatch("574073880", new Object[]{this, str});
        } else {
            this.settingType = str;
        }
    }

    public void setSubType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314587560")) {
            iSurgeon.surgeon$dispatch("1314587560", new Object[]{this, str});
        } else {
            this.subType = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648336098")) {
            iSurgeon.surgeon$dispatch("648336098", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setUpdateVersion(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-869551270")) {
            iSurgeon.surgeon$dispatch("-869551270", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.updateVersion = i12;
        }
    }

    public void setVersion(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395037603")) {
            iSurgeon.surgeon$dispatch("1395037603", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.version = i12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199179862")) {
            return (String) iSurgeon.surgeon$dispatch("1199179862", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ConfigModel{id=");
        sb2.append(this.id);
        sb2.append(", settingType='");
        sb2.append(this.settingType);
        sb2.append("', type='");
        sb2.append(this.type);
        sb2.append("', subType='");
        sb2.append(this.subType);
        sb2.append("', version=");
        sb2.append(this.version);
        sb2.append(", updateVersion=");
        sb2.append(this.updateVersion);
        sb2.append(", content='");
        sb2.append(this.content);
        sb2.append("', cacheTime=");
        sb2.append(this.cacheTime);
        sb2.append(", country='");
        return a0.b(sb2, this.country, "'}");
    }

    public ConfigModel() {
        this.version = 0;
        this.updateVersion = 0;
        this.cacheTime = 0L;
    }
}
