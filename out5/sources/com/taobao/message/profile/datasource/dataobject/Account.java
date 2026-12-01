package com.taobao.message.profile.datasource.dataobject;

import androidx.appcompat.view.menu.a;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Account implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "userId")
    private String accountId;

    @JSONField(name = "userType")
    private int accountType;
    private long createTime;
    private String data;
    private Map<String, String> ext;
    private long modifyTime;
    private long serverTime;
    private int subType;
    private int type;

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1687483296") ? (String) iSurgeon.surgeon$dispatch("1687483296", new Object[]{this}) : this.accountId;
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-38638348") ? ((Integer) iSurgeon.surgeon$dispatch("-38638348", new Object[]{this})).intValue() : this.accountType;
    }

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-726916979") ? ((Long) iSurgeon.surgeon$dispatch("-726916979", new Object[]{this})).longValue() : this.createTime;
    }

    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1192122712") ? (String) iSurgeon.surgeon$dispatch("-1192122712", new Object[]{this}) : this.data;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1817966436") ? (Map) iSurgeon.surgeon$dispatch("-1817966436", new Object[]{this}) : this.ext;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "502642447") ? ((Long) iSurgeon.surgeon$dispatch("502642447", new Object[]{this})).longValue() : this.modifyTime;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1998109594") ? ((Long) iSurgeon.surgeon$dispatch("-1998109594", new Object[]{this})).longValue() : this.serverTime;
    }

    public int getSubType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "642580225") ? ((Integer) iSurgeon.surgeon$dispatch("642580225", new Object[]{this})).intValue() : this.subType;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "617632603") ? ((Integer) iSurgeon.surgeon$dispatch("617632603", new Object[]{this})).intValue() : this.type;
    }

    public boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780683030")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1780683030", new Object[]{this})).booleanValue();
        }
        return ConfigManager.getInstance().getTimeProvider().getCurrentTimeStamp() - this.modifyTime <= 86400000;
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192830250")) {
            iSurgeon.surgeon$dispatch("-1192830250", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setAccountType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277725290")) {
            iSurgeon.surgeon$dispatch("-277725290", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.accountType = i;
        }
    }

    public void setCreateTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999711913")) {
            iSurgeon.surgeon$dispatch("-1999711913", new Object[]{this, Long.valueOf(j)});
        } else {
            this.createTime = j;
        }
    }

    public void setData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406144822")) {
            iSurgeon.surgeon$dispatch("1406144822", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464769422")) {
            iSurgeon.surgeon$dispatch("-1464769422", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setModifyTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756891925")) {
            iSurgeon.surgeon$dispatch("1756891925", new Object[]{this, Long.valueOf(j)});
        } else {
            this.modifyTime = j;
        }
    }

    public void setServerTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542989982")) {
            iSurgeon.surgeon$dispatch("1542989982", new Object[]{this, Long.valueOf(j)});
        } else {
            this.serverTime = j;
        }
    }

    public void setSubType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968411433")) {
            iSurgeon.surgeon$dispatch("968411433", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.subType = i;
        }
    }

    public void setType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878191527")) {
            iSurgeon.surgeon$dispatch("1878191527", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.type = i;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226834202")) {
            return (String) iSurgeon.surgeon$dispatch("1226834202", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("Account{accountId='");
        sb.append(this.accountId);
        sb.append("', accountType=");
        sb.append(this.accountType);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", subType=");
        sb.append(this.subType);
        sb.append(", data='");
        sb.append(this.data);
        sb.append("', ext=");
        sb.append(this.ext);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", modifyTime=");
        sb.append(this.modifyTime);
        sb.append(", serverTime=");
        return a.b(sb, this.serverTime, '}');
    }
}
