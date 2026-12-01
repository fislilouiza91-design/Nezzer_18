package com.taobao.message.platform.mtop.pushswitch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PushSwitchListRequest implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String API_NAME;
    private String VERSION = "1.0";
    private boolean NEED_ECODE = true;
    private boolean NEED_SESSION = true;
    private String switchType = null;
    private String accessKey = Env.getMtopAccessKey();
    private String accessToken = Env.getMtopAccessToken();
    private long pushStatus = 0;
    private long version = 0;

    public String getAPI_NAME() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1020793336") ? (String) iSurgeon.surgeon$dispatch("1020793336", new Object[]{this}) : this.API_NAME;
    }

    public String getAccessKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "212237737") ? (String) iSurgeon.surgeon$dispatch("212237737", new Object[]{this}) : this.accessKey;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "537068675") ? (String) iSurgeon.surgeon$dispatch("537068675", new Object[]{this}) : this.accessToken;
    }

    public long getPushStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1103428800") ? ((Long) iSurgeon.surgeon$dispatch("-1103428800", new Object[]{this})).longValue() : this.pushStatus;
    }

    public String getSwitchType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1456996022") ? (String) iSurgeon.surgeon$dispatch("1456996022", new Object[]{this}) : this.switchType;
    }

    public String getVERSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1140919398") ? (String) iSurgeon.surgeon$dispatch("1140919398", new Object[]{this}) : this.VERSION;
    }

    public long getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1142783854") ? ((Long) iSurgeon.surgeon$dispatch("1142783854", new Object[]{this})).longValue() : this.version;
    }

    public boolean isNEED_ECODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660142771") ? ((Boolean) iSurgeon.surgeon$dispatch("-660142771", new Object[]{this})).booleanValue() : this.NEED_ECODE;
    }

    public boolean isNEED_SESSION() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1852624247") ? ((Boolean) iSurgeon.surgeon$dispatch("-1852624247", new Object[]{this})).booleanValue() : this.NEED_SESSION;
    }

    public void setAPI_NAME(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697494502")) {
            iSurgeon.surgeon$dispatch("1697494502", new Object[]{this, str});
        } else {
            this.API_NAME = str;
        }
    }

    public void setAccessKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319197677")) {
            iSurgeon.surgeon$dispatch("319197677", new Object[]{this, str});
        } else {
            this.accessKey = str;
        }
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464275795")) {
            iSurgeon.surgeon$dispatch("1464275795", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setNEED_ECODE(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "365708689")) {
            iSurgeon.surgeon$dispatch("365708689", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_ECODE = z12;
        }
    }

    public void setNEED_SESSION(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1571135061")) {
            iSurgeon.surgeon$dispatch("1571135061", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.NEED_SESSION = z12;
        }
    }

    public void setPushStatus(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786676476")) {
            iSurgeon.surgeon$dispatch("-786676476", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.pushStatus = j12;
        }
    }

    public void setSwitchType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107320296")) {
            iSurgeon.surgeon$dispatch("107320296", new Object[]{this, str});
        } else {
            this.switchType = str;
        }
    }

    public void setVERSION(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607490608")) {
            iSurgeon.surgeon$dispatch("-607490608", new Object[]{this, str});
        } else {
            this.VERSION = str;
        }
    }

    public void setVersion(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705144322")) {
            iSurgeon.surgeon$dispatch("-705144322", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.version = j12;
        }
    }
}
