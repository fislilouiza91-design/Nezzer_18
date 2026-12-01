package com.taobao.message.ripple.network.fetchofficialProfile;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialProfileRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String publicAccountId;
    private String API_NAME = "mtop.global.imba.app.buyer.publicaccount.query";
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private long startTime = 0;
    private String lang = "en";
    private int direction = 1;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();

    public FetchOfficialProfileRequest(String str) {
        this.publicAccountId = str;
    }

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "205852795") ? (String) iSurgeon.surgeon$dispatch("205852795", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "718884742") ? (String) iSurgeon.surgeon$dispatch("718884742", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2093536032") ? (String) iSurgeon.surgeon$dispatch("2093536032", new Object[]{this}) : this.accessToken;
    }

    public int getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1299046231") ? ((Integer) iSurgeon.surgeon$dispatch("-1299046231", new Object[]{this})).intValue() : this.direction;
    }

    public int getFetchCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-366379085")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-366379085", new Object[]{this})).intValue();
        }
        return 100;
    }

    public String getLang() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1188306471") ? (String) iSurgeon.surgeon$dispatch("-1188306471", new Object[]{this}) : this.lang;
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "594799578") ? ((Long) iSurgeon.surgeon$dispatch("594799578", new Object[]{this})).longValue() : this.startTime;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1517768317") ? (String) iSurgeon.surgeon$dispatch("-1517768317", new Object[]{this}) : this.VERSION;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1771083312") ? ((Boolean) iSurgeon.surgeon$dispatch("-1771083312", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-19627444") ? ((Boolean) iSurgeon.surgeon$dispatch("-19627444", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090825789")) {
            iSurgeon.surgeon$dispatch("-2090825789", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154614352")) {
            iSurgeon.surgeon$dispatch("-1154614352", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824843690")) {
            iSurgeon.surgeon$dispatch("-1824843690", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setDirection(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847826817")) {
            iSurgeon.surgeon$dispatch("847826817", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.direction = i12;
        }
    }

    public void setLang(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524448293")) {
            iSurgeon.surgeon$dispatch("1524448293", new Object[]{this, str});
        } else {
            this.lang = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2096261804")) {
            iSurgeon.surgeon$dispatch("-2096261804", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144471384")) {
            iSurgeon.surgeon$dispatch("2144471384", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-572494318")) {
            iSurgeon.surgeon$dispatch("-572494318", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startTime = j12;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422431149")) {
            iSurgeon.surgeon$dispatch("-1422431149", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }
}
