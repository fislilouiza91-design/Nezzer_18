package com.taobao.message.ripple.datasource.dataobject;

import aa0.z0;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.sync.util.SyncContext;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Session {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String DEFALUT_SORT_PARAM = "viewModifyTime";
    private long createTime;
    private String entityId;
    private Map<String, String> ext;
    private String fromTaskId;
    private boolean isOfficialAccount;
    private Map<String, String> localData;
    private String mergeTag;
    private int mergedAccount;
    private long modifyTime;

    @Nullable
    private String parentSessionId;
    private long serverTime;
    private Code sessionCode;
    private Map<String, String> sessionData;
    private String sessionExt;
    private String sessionTag;
    private int status;
    private SyncContext syncContext;
    private Map<String, String> target;
    private int type;

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2129211471") ? ((Long) iSurgeon.surgeon$dispatch("-2129211471", new Object[]{this})).longValue() : this.createTime;
    }

    public String getEntityId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "816851000") ? (String) iSurgeon.surgeon$dispatch("816851000", new Object[]{this}) : this.entityId;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2058303240") ? (Map) iSurgeon.surgeon$dispatch("-2058303240", new Object[]{this}) : this.ext;
    }

    public String getFromTaskId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1538047972") ? (String) iSurgeon.surgeon$dispatch("1538047972", new Object[]{this}) : this.fromTaskId;
    }

    public boolean getIsOfficialAccount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1663555152") ? ((Boolean) iSurgeon.surgeon$dispatch("1663555152", new Object[]{this})).booleanValue() : this.isOfficialAccount;
    }

    public Map<String, String> getLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1373155164") ? (Map) iSurgeon.surgeon$dispatch("-1373155164", new Object[]{this}) : this.localData;
    }

    public String getMergeTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-329423332") ? (String) iSurgeon.surgeon$dispatch("-329423332", new Object[]{this}) : this.mergeTag;
    }

    public int getMergedAccount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1922256374") ? ((Integer) iSurgeon.surgeon$dispatch("1922256374", new Object[]{this})).intValue() : this.mergedAccount;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-899652045") ? ((Long) iSurgeon.surgeon$dispatch("-899652045", new Object[]{this})).longValue() : this.modifyTime;
    }

    public String getParentSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1214157533") ? (String) iSurgeon.surgeon$dispatch("-1214157533", new Object[]{this}) : this.parentSessionId;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "894563210") ? ((Long) iSurgeon.surgeon$dispatch("894563210", new Object[]{this})).longValue() : this.serverTime;
    }

    public Code getSessionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1601352620") ? (Code) iSurgeon.surgeon$dispatch("1601352620", new Object[]{this}) : this.sessionCode;
    }

    public Map<String, String> getSessionData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "30404249") ? (Map) iSurgeon.surgeon$dispatch("30404249", new Object[]{this}) : this.sessionData;
    }

    public String getSessionExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1421702981") ? (String) iSurgeon.surgeon$dispatch("1421702981", new Object[]{this}) : this.sessionExt;
    }

    public String getSessionTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-203606466") ? (String) iSurgeon.surgeon$dispatch("-203606466", new Object[]{this}) : this.sessionTag;
    }

    public long getSortTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "170844431") ? ((Long) iSurgeon.surgeon$dispatch("170844431", new Object[]{this})).longValue() : ValueUtil.getLong(this.sessionData, "viewModifyTime", 0L);
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-568331897") ? ((Integer) iSurgeon.surgeon$dispatch("-568331897", new Object[]{this})).intValue() : this.status;
    }

    public SyncContext getSyncContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-807119915") ? (SyncContext) iSurgeon.surgeon$dispatch("-807119915", new Object[]{this}) : this.syncContext;
    }

    public Map<String, String> getTarget() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2123538698") ? (Map) iSurgeon.surgeon$dispatch("2123538698", new Object[]{this}) : this.target;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1713778047") ? ((Integer) iSurgeon.surgeon$dispatch("1713778047", new Object[]{this})).intValue() : this.type;
    }

    public void setCreateTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773799091")) {
            iSurgeon.surgeon$dispatch("1773799091", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.createTime = j12;
        }
    }

    public void setEntityId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329750618")) {
            iSurgeon.surgeon$dispatch("-329750618", new Object[]{this, str});
        } else {
            this.entityId = str;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325275754")) {
            iSurgeon.surgeon$dispatch("-325275754", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setFromTaskId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675036550")) {
            iSurgeon.surgeon$dispatch("-1675036550", new Object[]{this, str});
        } else {
            this.fromTaskId = str;
        }
    }

    public void setIsOfficialAccount(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773433220")) {
            iSurgeon.surgeon$dispatch("-773433220", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isOfficialAccount = z12;
        }
    }

    public void setLocalData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "379352682")) {
            iSurgeon.surgeon$dispatch("379352682", new Object[]{this, map});
        } else {
            this.localData = map;
        }
    }

    public void setMergeTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504516542")) {
            iSurgeon.surgeon$dispatch("-1504516542", new Object[]{this, str});
        } else {
            this.mergeTag = str;
        }
    }

    public void setMergedAccount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150488108")) {
            iSurgeon.surgeon$dispatch("-1150488108", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.mergedAccount = i12;
        }
    }

    public void setModifyTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235435633")) {
            iSurgeon.surgeon$dispatch("1235435633", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.modifyTime = j12;
        }
    }

    public void setParentSessionId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1297635507")) {
            iSurgeon.surgeon$dispatch("1297635507", new Object[]{this, str});
        } else {
            this.parentSessionId = str;
        }
    }

    public void setServerTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021533690")) {
            iSurgeon.surgeon$dispatch("1021533690", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.serverTime = j12;
        }
    }

    public void setSessionCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439817550")) {
            iSurgeon.surgeon$dispatch("1439817550", new Object[]{this, code});
        } else {
            this.sessionCode = code;
        }
    }

    public void setSessionData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842181611")) {
            iSurgeon.surgeon$dispatch("-1842181611", new Object[]{this, map});
        } else {
            this.sessionData = map;
        }
    }

    public void setSessionExt(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986763975")) {
            iSurgeon.surgeon$dispatch("-986763975", new Object[]{this, str});
        } else {
            this.sessionExt = str;
        }
    }

    public void setSessionTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168250720")) {
            iSurgeon.surgeon$dispatch("168250720", new Object[]{this, str});
        } else {
            this.sessionTag = str;
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "335741435")) {
            iSurgeon.surgeon$dispatch("335741435", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public void setSyncContext(SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129310933")) {
            iSurgeon.surgeon$dispatch("-2129310933", new Object[]{this, syncContext});
        } else {
            this.syncContext = syncContext;
        }
    }

    public void setTarget(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-78647204")) {
            iSurgeon.surgeon$dispatch("-78647204", new Object[]{this, map});
        } else {
            this.target = map;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498961923")) {
            iSurgeon.surgeon$dispatch("1498961923", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033299394")) {
            return (String) iSurgeon.surgeon$dispatch("-1033299394", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Session{conversationCode=");
        sb2.append(this.sessionCode);
        sb2.append(", type=");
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
        sb2.append(", sessionTag= ");
        return z0.b(sb2, this.sessionTag, '}');
    }
}
