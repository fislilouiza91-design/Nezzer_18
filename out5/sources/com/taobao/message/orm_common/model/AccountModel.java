package com.taobao.message.orm_common.model;

import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.AccountModelKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccountModel extends ChangeSenseableModel implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accountId;
    private int accountType;
    private long createTime;
    private String data;
    private Map<String, String> ext;
    private Long id;
    private long modifyTime;
    private long serverTime;
    private int subType;
    private int type;

    public AccountModel(Long l, String str, int i, int i2, int i3, String str2, Map<String, String> map, long j, long j2, long j3) {
        this.id = l;
        this.accountId = str;
        this.accountType = i;
        this.type = i2;
        this.subType = i3;
        this.data = str2;
        this.ext = map;
        this.createTime = j;
        this.modifyTime = j2;
        this.serverTime = j3;
    }

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1307718947") ? (String) iSurgeon.surgeon$dispatch("1307718947", new Object[]{this}) : this.accountId;
    }

    public int getAccountType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "48805329") ? ((Integer) iSurgeon.surgeon$dispatch("48805329", new Object[]{this})).intValue() : this.accountType;
    }

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1555380208") ? ((Long) iSurgeon.surgeon$dispatch("-1555380208", new Object[]{this})).longValue() : this.createTime;
    }

    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "240926533") ? (String) iSurgeon.surgeon$dispatch("240926533", new Object[]{this}) : this.data;
    }

    public Map<String, String> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1010468935") ? (Map) iSurgeon.surgeon$dispatch("-1010468935", new Object[]{this}) : this.ext;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-279306197") ? (Long) iSurgeon.surgeon$dispatch("-279306197", new Object[]{this}) : this.id;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-325820782") ? ((Long) iSurgeon.surgeon$dispatch("-325820782", new Object[]{this})).longValue() : this.modifyTime;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1468394473") ? ((Long) iSurgeon.surgeon$dispatch("1468394473", new Object[]{this})).longValue() : this.serverTime;
    }

    public int getSubType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "773602910") ? ((Integer) iSurgeon.surgeon$dispatch("773602910", new Object[]{this})).intValue() : this.subType;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-615016162") ? ((Integer) iSurgeon.surgeon$dispatch("-615016162", new Object[]{this})).intValue() : this.type;
    }

    @Override // com.taobao.message.orm_common.model.ChangeSenseableModel
    public void restoreSenseableData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542948026")) {
            iSurgeon.surgeon$dispatch("542948026", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey("createTime")) {
            Object obj = map.get("createTime");
            if (obj instanceof Long) {
                setCreateTime(((Long) obj).longValue());
            }
        }
        if (map.containsKey("modifyTime")) {
            Object obj2 = map.get("modifyTime");
            if (obj2 instanceof Long) {
                setModifyTime(((Long) obj2).longValue());
            }
        }
        if (map.containsKey("serverTime")) {
            Object obj3 = map.get("serverTime");
            if (obj3 instanceof Long) {
                setServerTime(((Long) obj3).longValue());
            }
        }
        if (map.containsKey("id")) {
            Object obj4 = map.get("id");
            if (obj4 instanceof Long) {
                setId((Long) obj4);
            }
        }
        if (map.containsKey(AccountModelKey.ACCOUNT_ID)) {
            Object obj5 = map.get(AccountModelKey.ACCOUNT_ID);
            if (obj5 instanceof String) {
                setAccountId((String) obj5);
            }
        }
        if (map.containsKey("accountType")) {
            Object obj6 = map.get("accountType");
            if (obj6 instanceof Integer) {
                setAccountType(((Integer) obj6).intValue());
            }
        }
        if (map.containsKey("type")) {
            Object obj7 = map.get("type");
            if (obj7 instanceof Integer) {
                setType(((Integer) obj7).intValue());
            }
        }
        if (map.containsKey("subType")) {
            Object obj8 = map.get("subType");
            if (obj8 instanceof Integer) {
                setSubType(((Integer) obj8).intValue());
            }
        }
        if (map.containsKey("data")) {
            Object obj9 = map.get("data");
            if (obj9 instanceof String) {
                setData((String) obj9);
            }
        }
        if (map.containsKey("ext")) {
            Object obj10 = map.get("ext");
            if (obj10 instanceof Map) {
                setExt((Map) obj10);
            }
        }
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80623181")) {
            iSurgeon.surgeon$dispatch("-80623181", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setAccountType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861938599")) {
            iSurgeon.surgeon$dispatch("-1861938599", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.accountType = i;
        }
    }

    public void setCreateTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912268236")) {
            iSurgeon.surgeon$dispatch("-1912268236", new Object[]{this, Long.valueOf(j)});
        } else {
            this.createTime = j;
        }
    }

    public void setData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413968839")) {
            iSurgeon.surgeon$dispatch("-1413968839", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setExt(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092816629")) {
            iSurgeon.surgeon$dispatch("2092816629", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setId(Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111251363")) {
            iSurgeon.surgeon$dispatch("-1111251363", new Object[]{this, l});
        } else {
            this.id = l;
        }
    }

    public void setModifyTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844335602")) {
            iSurgeon.surgeon$dispatch("1844335602", new Object[]{this, Long.valueOf(j)});
        } else {
            this.modifyTime = j;
        }
    }

    public void setServerTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630433659")) {
            iSurgeon.surgeon$dispatch("1630433659", new Object[]{this, Long.valueOf(j)});
        } else {
            this.serverTime = j;
        }
    }

    public void setSubType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735147372")) {
            iSurgeon.surgeon$dispatch("735147372", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.subType = i;
        }
    }

    public void setType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974181820")) {
            iSurgeon.surgeon$dispatch("-1974181820", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.type = i;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593279459")) {
            return (String) iSurgeon.surgeon$dispatch("-1593279459", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AccountModel{id=");
        sb.append(this.id);
        sb.append(", accountId='");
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

    public AccountModel() {
    }
}
