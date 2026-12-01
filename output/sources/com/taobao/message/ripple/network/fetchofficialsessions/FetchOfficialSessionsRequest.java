package com.taobao.message.ripple.network.fetchofficialsessions;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialSessionsRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String accountId;
    private String accountType;
    private String lang;

    @Deprecated
    private String mIdentifier;
    private int namespace;
    private long startTime;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private int fetchCount = 100;
    private int direction = 1;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();

    public FetchOfficialSessionsRequest(String str, int i12, String str2, long j12) {
        this.startTime = 0L;
        this.lang = "en";
        this.accountType = str;
        this.namespace = i12;
        this.lang = str2;
        this.startTime = j12;
    }

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1218850691") ? (String) iSurgeon.surgeon$dispatch("1218850691", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2057048446") ? (String) iSurgeon.surgeon$dispatch("2057048446", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-421333224") ? (String) iSurgeon.surgeon$dispatch("-421333224", new Object[]{this}) : this.accessToken;
    }

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-868802869") ? (String) iSurgeon.surgeon$dispatch("-868802869", new Object[]{this}) : this.accountId;
    }

    public String getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "258283050") ? (String) iSurgeon.surgeon$dispatch("258283050", new Object[]{this}) : this.accountType;
    }

    public int getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-639479887") ? ((Integer) iSurgeon.surgeon$dispatch("-639479887", new Object[]{this})).intValue() : this.direction;
    }

    public int getFetchCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394658901")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1394658901", new Object[]{this})).intValue();
        }
        return 100;
    }

    @Deprecated
    public String getIdentifier() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "157578780") ? (String) iSurgeon.surgeon$dispatch("157578780", new Object[]{this}) : this.mIdentifier;
    }

    public String getLang() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-356137759") ? (String) iSurgeon.surgeon$dispatch("-356137759", new Object[]{this}) : this.lang;
    }

    public int getNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1449387093") ? ((Integer) iSurgeon.surgeon$dispatch("1449387093", new Object[]{this})).intValue() : this.namespace;
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1254365922") ? ((Long) iSurgeon.surgeon$dispatch("1254365922", new Object[]{this})).longValue() : this.startTime;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-930901637") ? (String) iSurgeon.surgeon$dispatch("-930901637", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1111516968") ? ((Boolean) iSurgeon.surgeon$dispatch("-1111516968", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1831530668") ? ((Boolean) iSurgeon.surgeon$dispatch("-1831530668", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-752662085")) {
            iSurgeon.surgeon$dispatch("-752662085", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673754808")) {
            iSurgeon.surgeon$dispatch("1673754808", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818587998")) {
            iSurgeon.surgeon$dispatch("1818587998", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166677259")) {
            iSurgeon.surgeon$dispatch("1166677259", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setAccountType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1411856012")) {
            iSurgeon.surgeon$dispatch("1411856012", new Object[]{this, str});
        } else {
            this.accountType = str;
        }
    }

    public void setDirection(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-180452999")) {
            iSurgeon.surgeon$dispatch("-180452999", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.direction = i12;
        }
    }

    public void setFetchCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224875945")) {
            iSurgeon.surgeon$dispatch("-1224875945", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.fetchCount = i12;
        }
    }

    @Deprecated
    public void setIdentifier(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519908542")) {
            iSurgeon.surgeon$dispatch("-1519908542", new Object[]{this, str});
        } else {
            this.mIdentifier = str;
        }
    }

    public void setLang(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551874589")) {
            iSurgeon.surgeon$dispatch("1551874589", new Object[]{this, str});
        } else {
            this.lang = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386802268")) {
            iSurgeon.surgeon$dispatch("386802268", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367228000")) {
            iSurgeon.surgeon$dispatch("367228000", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setNamespace(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149913941")) {
            iSurgeon.surgeon$dispatch("149913941", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.namespace = i12;
        }
    }

    public void setStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600774134")) {
            iSurgeon.surgeon$dispatch("-1600774134", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startTime = j12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409433253")) {
            iSurgeon.surgeon$dispatch("-409433253", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
