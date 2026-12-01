package com.taobao.message.ripple.network.getconfig;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.orm_common.constant.ConfigModelKey;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopImSettingServiceGetSettingsRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String accessKey = Env.getMtopAccessKey();
    private long subtype = 0;
    private String accessToken = Env.getMtopAccessToken();
    private long type = 0;
    private String settingType = null;
    private long version = 0;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-971101377") ? (String) iSurgeon.surgeon$dispatch("-971101377", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1406956222") ? (String) iSurgeon.surgeon$dispatch("-1406956222", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-730164772") ? (String) iSurgeon.surgeon$dispatch("-730164772", new Object[]{this}) : this.accessToken;
    }

    public String getSettingType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2099856367") ? (String) iSurgeon.surgeon$dispatch("-2099856367", new Object[]{this}) : this.settingType;
    }

    public long getSubtype() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "717340819") ? ((Long) iSurgeon.surgeon$dispatch("717340819", new Object[]{this})).longValue() : this.subtype;
    }

    public long getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2023348107") ? ((Long) iSurgeon.surgeon$dispatch("2023348107", new Object[]{this})).longValue() : this.type;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1971376577") ? (String) iSurgeon.surgeon$dispatch("-1971376577", new Object[]{this}) : this.VERSION;
    }

    public long getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248763275") ? ((Long) iSurgeon.surgeon$dispatch("-248763275", new Object[]{this})).longValue() : this.version;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2092862612") ? ((Boolean) iSurgeon.surgeon$dispatch("2092862612", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1914305520") ? ((Boolean) iSurgeon.surgeon$dispatch("-1914305520", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "78300543")) {
            iSurgeon.surgeon$dispatch("78300543", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1663792500")) {
            iSurgeon.surgeon$dispatch("1663792500", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834744602")) {
            iSurgeon.surgeon$dispatch("834744602", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304027416")) {
            iSurgeon.surgeon$dispatch("304027416", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869993444")) {
            iSurgeon.surgeon$dispatch("-1869993444", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setSettingType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323978117")) {
            iSurgeon.surgeon$dispatch("1323978117", new Object[]{this, str});
        } else {
            this.settingType = str;
        }
    }

    public void setSubtype(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1008976519")) {
            iSurgeon.surgeon$dispatch("-1008976519", new Object[]{this, Long.valueOf(j)});
        } else {
            this.subtype = j;
        }
    }

    public void setType(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789267175")) {
            iSurgeon.surgeon$dispatch("-1789267175", new Object[]{this, Long.valueOf(j)});
        } else {
            this.type = j;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1695581975")) {
            iSurgeon.surgeon$dispatch("1695581975", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public void setVersion(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-893432361")) {
            iSurgeon.surgeon$dispatch("-893432361", new Object[]{this, Long.valueOf(j)});
        } else {
            this.version = j;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135399344")) {
            return (Map) iSurgeon.surgeon$dispatch("1135399344", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put(MonitorContants.MonitorConstantsCallName, this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accessKey", this.accessKey);
        jSONObject.put("accessToken", this.accessToken);
        jSONObject.put("subtype", Long.valueOf(this.subtype));
        jSONObject.put("type", Long.valueOf(this.type));
        jSONObject.put(ConfigModelKey.SETTING_TYPE, this.settingType);
        jSONObject.put("version", Long.valueOf(this.version));
        map.put("requestData", jSONObject.toJSONString());
        return map;
    }
}
