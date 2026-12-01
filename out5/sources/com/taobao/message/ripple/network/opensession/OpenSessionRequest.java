package com.taobao.message.ripple.network.opensession;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OpenSessionRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String digest;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private long toAccountType = 0;
    private String accessKey = Env.getMtopAccessKey();
    private String toAccountId = null;
    private long sessionType = 0;
    private String accessToken = Env.getMtopAccessToken();

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1205311159") ? (String) iSurgeon.surgeon$dispatch("1205311159", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1637322954") ? (String) iSurgeon.surgeon$dispatch("1637322954", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-50605212") ? (String) iSurgeon.surgeon$dispatch("-50605212", new Object[]{this}) : this.accessToken;
    }

    public long getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1310625067") ? ((Long) iSurgeon.surgeon$dispatch("-1310625067", new Object[]{this})).longValue() : this.sessionType;
    }

    public String getToAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "218283100") ? (String) iSurgeon.surgeon$dispatch("218283100", new Object[]{this}) : this.toAccountId;
    }

    public long getToAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "39568313") ? ((Long) iSurgeon.surgeon$dispatch("39568313", new Object[]{this})).longValue() : this.toAccountType;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901169721") ? (String) iSurgeon.surgeon$dispatch("-1901169721", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "183363596") ? ((Boolean) iSurgeon.surgeon$dispatch("183363596", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1303142792") ? ((Boolean) iSurgeon.surgeon$dispatch("1303142792", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172387577")) {
            iSurgeon.surgeon$dispatch("-1172387577", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547166444")) {
            iSurgeon.surgeon$dispatch("1547166444", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426254482")) {
            iSurgeon.surgeon$dispatch("426254482", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setDigest(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603686227")) {
            iSurgeon.surgeon$dispatch("1603686227", new Object[]{this, str});
        } else {
            this.digest = str;
        }
    }

    public void setNEED_ECODE(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773491568")) {
            iSurgeon.surgeon$dispatch("-773491568", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_ECODE = z;
        }
    }

    public void setNEED_SESSION(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016348564")) {
            iSurgeon.surgeon$dispatch("2016348564", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.NEED_SESSION = z;
        }
    }

    public void setSessionType(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054606985")) {
            iSurgeon.surgeon$dispatch("-1054606985", new Object[]{this, Long.valueOf(j)});
        } else {
            this.sessionType = j;
        }
    }

    public void setToAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171857562")) {
            iSurgeon.surgeon$dispatch("171857562", new Object[]{this, str});
        } else {
            this.toAccountId = str;
        }
    }

    public void setToAccountType(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615725075")) {
            iSurgeon.surgeon$dispatch("615725075", new Object[]{this, Long.valueOf(j)});
        } else {
            this.toAccountType = j;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422972785")) {
            iSurgeon.surgeon$dispatch("-422972785", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public Map<String, Object> toRequestMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247809240")) {
            return (Map) iSurgeon.surgeon$dispatch("-247809240", new Object[]{this});
        }
        HashMap map = new HashMap();
        map.put("apiVersion", this.VERSION);
        map.put(MonitorContants.MonitorConstantsCallName, this.API_NAME);
        map.put("needEcode", Boolean.valueOf(this.NEED_ECODE));
        map.put("needSession", Boolean.valueOf(this.NEED_SESSION));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accessKey", this.accessKey);
        jSONObject.put("accessToken", this.accessToken);
        jSONObject.put("toAccountType", Long.valueOf(this.toAccountType));
        String str = this.digest;
        if (str == null || str.length() <= 0) {
            jSONObject.put("toAccountId", this.toAccountId);
        } else {
            jSONObject.put("digest", this.digest);
        }
        jSONObject.put(OfficialTabModelKey.SESSION_TYPE, Long.valueOf(this.sessionType));
        map.put("requestData", jSONObject.toJSONString());
        return map;
    }
}
