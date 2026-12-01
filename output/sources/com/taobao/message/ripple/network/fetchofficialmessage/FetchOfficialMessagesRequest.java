package com.taobao.message.ripple.network.fetchofficialmessage;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.message.kit.network.IMMtopRequest;
import com.taobao.message.kit.util.Env;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialMessagesRequest extends IMMtopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accessKey;
    private String accessToken;

    @Deprecated
    private String accountType;
    private int direction;
    private int fetchCount;

    @Deprecated
    private String lang;
    private String language;
    private long lastMsgTime;

    @Deprecated
    private String mIdentifier;
    private int namespace;
    private int sessionType;
    private String sessionViewId;

    @Deprecated
    private long startTime;

    @Deprecated
    private String userAccountId;
    private String userAccountType;

    public FetchOfficialMessagesRequest(@NonNull String str, String str2, String str3, int i12, String str4) {
        super(str);
        this.accessKey = Env.getMtopAccessKey();
        this.accessToken = Env.getMtopAccessToken();
        this.fetchCount = 20;
        this.startTime = 0L;
        this.lastMsgTime = 0L;
        this.direction = 1;
        this.accountType = str3;
        this.userAccountType = str3;
        this.namespace = i12;
        this.lang = str4;
        this.language = str4;
        this.sessionViewId = str2;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1559025305") ? (String) iSurgeon.surgeon$dispatch("-1559025305", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-839665471") ? (String) iSurgeon.surgeon$dispatch("-839665471", new Object[]{this}) : this.accessToken;
    }

    public int getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "694609064") ? ((Integer) iSurgeon.surgeon$dispatch("694609064", new Object[]{this})).intValue() : this.direction;
    }

    public int getFetchCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1307392916") ? ((Integer) iSurgeon.surgeon$dispatch("1307392916", new Object[]{this})).intValue() : this.fetchCount;
    }

    public String getIdentifier() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-271557805") ? (String) iSurgeon.surgeon$dispatch("-271557805", new Object[]{this}) : this.mIdentifier;
    }

    public String getLang() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-193487016") ? (String) iSurgeon.surgeon$dispatch("-193487016", new Object[]{this}) : this.lang;
    }

    public long getLastMsgTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-873546928") ? ((Long) iSurgeon.surgeon$dispatch("-873546928", new Object[]{this})).longValue() : this.lastMsgTime;
    }

    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1511491252") ? ((Integer) iSurgeon.surgeon$dispatch("-1511491252", new Object[]{this})).intValue() : this.namespace;
    }

    @Override // com.taobao.message.kit.network.IMMtopRequest
    @NonNull
    public Map<String, Object> getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067493285")) {
            return (Map) iSurgeon.surgeon$dispatch("2067493285", new Object[]{this});
        }
        Map<String, Object> params = super.getParams();
        String str = this.accessKey;
        if (str != null) {
            params.put("accessKey", str);
        }
        String str2 = this.accessToken;
        if (str2 != null) {
            params.put(CommonConstant.KEY_ACCESS_TOKEN, str2);
        }
        params.put("fetchCount", Integer.valueOf(this.fetchCount));
        params.put("startTime", Long.valueOf(this.startTime));
        params.put(SessionViewMappingKey.LOCAL_KEY_LAST_MSG_TIME, Long.valueOf(this.lastMsgTime));
        String str3 = this.lang;
        if (str3 != null) {
            params.put(com.huawei.hms.support.api.entity.common.CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, str3);
        }
        String str4 = this.language;
        if (str4 != null) {
            params.put("language", str4);
        }
        params.put("direction", Integer.valueOf(this.direction));
        params.put(OfficialTabModelKey.NAMESPACE, Integer.valueOf(this.namespace));
        String str5 = this.accountType;
        if (str5 != null) {
            params.put("accountType", str5);
        }
        String str6 = this.userAccountType;
        if (str6 != null) {
            params.put("userAccountType", str6);
        }
        String str7 = this.mIdentifier;
        if (str7 != null) {
            params.put("mIdentifier", str7);
        }
        String str8 = this.userAccountId;
        if (str8 != null) {
            params.put("userAccountId", str8);
        }
        params.put(OfficialTabModelKey.SESSION_TYPE, Integer.valueOf(this.sessionType));
        String str9 = this.sessionViewId;
        if (str9 != null) {
            params.put("sessionViewId", str9);
        }
        return params;
    }

    public int getSessionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2008896471") ? ((Integer) iSurgeon.surgeon$dispatch("2008896471", new Object[]{this})).intValue() : this.sessionType;
    }

    public String getSessionViewId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "936305634") ? (String) iSurgeon.surgeon$dispatch("936305634", new Object[]{this}) : this.sessionViewId;
    }

    public String getUserAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1444124119") ? (String) iSurgeon.surgeon$dispatch("-1444124119", new Object[]{this}) : this.userAccountId;
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244618223")) {
            iSurgeon.surgeon$dispatch("1244618223", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735190229")) {
            iSurgeon.surgeon$dispatch("1735190229", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setDirection(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773368478")) {
            iSurgeon.surgeon$dispatch("-1773368478", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.direction = i12;
        }
    }

    public void setFetchCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "934351758")) {
            iSurgeon.surgeon$dispatch("934351758", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.fetchCount = i12;
        }
    }

    public void setIdentifier(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938240789")) {
            iSurgeon.surgeon$dispatch("-1938240789", new Object[]{this, str});
        } else {
            this.mIdentifier = str;
        }
    }

    public void setLang(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995886970")) {
            iSurgeon.surgeon$dispatch("-1995886970", new Object[]{this, str});
        } else {
            this.lang = str;
            this.language = str;
        }
    }

    public void setLastMsgTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390086564")) {
            iSurgeon.surgeon$dispatch("-390086564", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.lastMsgTime = j12;
            this.startTime = j12;
        }
    }

    public void setNamespace(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443001538")) {
            iSurgeon.surgeon$dispatch("-1443001538", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.namespace = i12;
        }
    }

    public void setSessionType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228655341")) {
            iSurgeon.surgeon$dispatch("-1228655341", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sessionType = i12;
        }
    }

    public void setSessionViewId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387007188")) {
            iSurgeon.surgeon$dispatch("1387007188", new Object[]{this, str});
        } else {
            this.sessionViewId = str;
        }
    }

    public void setUserAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608128877")) {
            iSurgeon.surgeon$dispatch("608128877", new Object[]{this, str});
        } else {
            this.userAccountId = str;
        }
    }
}
