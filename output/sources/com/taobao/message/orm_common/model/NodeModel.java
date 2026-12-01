package com.taobao.message.orm_common.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int childSortType;
    private long createTime;
    private String data;
    private String dataId;
    private Map<String, Object> ext;
    private Long id;
    private boolean isVirtual;
    private long modifyTime;
    private Boolean needInit;
    private String noMeans;
    private String nodeId;
    private String parentId;
    private long serverTime;
    private int sortType;
    private int status;
    private int syncMode;
    private String tag;
    private int type;
    private String version;

    public NodeModel(Long l12, String str, String str2, String str3, int i12, boolean z12, int i13, int i14, String str4, int i15, int i16, String str5, String str6, long j12, long j13, long j14, Map<String, Object> map, Boolean bool, String str7) {
        this.id = l12;
        this.nodeId = str;
        this.parentId = str2;
        this.version = str3;
        this.type = i12;
        this.isVirtual = z12;
        this.syncMode = i13;
        this.sortType = i14;
        this.data = str4;
        this.childSortType = i15;
        this.status = i16;
        this.tag = str5;
        this.dataId = str6;
        this.createTime = j12;
        this.modifyTime = j13;
        this.serverTime = j14;
        this.ext = map;
        this.needInit = bool;
        this.noMeans = str7;
    }

    public int getChildSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2140228821") ? ((Integer) iSurgeon.surgeon$dispatch("-2140228821", new Object[]{this})).intValue() : this.childSortType;
    }

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1329488695") ? ((Long) iSurgeon.surgeon$dispatch("-1329488695", new Object[]{this})).longValue() : this.createTime;
    }

    public String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-948343572") ? (String) iSurgeon.surgeon$dispatch("-948343572", new Object[]{this}) : this.data;
    }

    public String getDataId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-835631513") ? (String) iSurgeon.surgeon$dispatch("-835631513", new Object[]{this}) : this.dataId;
    }

    public Map<String, Object> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1349619936") ? (Map) iSurgeon.surgeon$dispatch("1349619936", new Object[]{this}) : this.ext;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2080782674") ? (Long) iSurgeon.surgeon$dispatch("2080782674", new Object[]{this}) : this.id;
    }

    public boolean getIsVirtual() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1927723087") ? ((Boolean) iSurgeon.surgeon$dispatch("1927723087", new Object[]{this})).booleanValue() : this.isVirtual;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-99929269") ? ((Long) iSurgeon.surgeon$dispatch("-99929269", new Object[]{this})).longValue() : this.modifyTime;
    }

    public boolean getNeedInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097456924")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1097456924", new Object[]{this})).booleanValue();
        }
        Boolean bool = this.needInit;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public String getNoMeans() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1744901505") ? (String) iSurgeon.surgeon$dispatch("1744901505", new Object[]{this}) : this.noMeans;
    }

    public String getNodeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2080361793") ? (String) iSurgeon.surgeon$dispatch("-2080361793", new Object[]{this}) : this.nodeId;
    }

    public String getParentId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1820773799") ? (String) iSurgeon.surgeon$dispatch("1820773799", new Object[]{this}) : this.parentId;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1694285986") ? ((Long) iSurgeon.surgeon$dispatch("1694285986", new Object[]{this})).longValue() : this.serverTime;
    }

    public int getSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "324134041") ? ((Integer) iSurgeon.surgeon$dispatch("324134041", new Object[]{this})).intValue() : this.sortType;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1163064673") ? ((Integer) iSurgeon.surgeon$dispatch("-1163064673", new Object[]{this})).intValue() : this.status;
    }

    public int getSyncMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484087309") ? ((Integer) iSurgeon.surgeon$dispatch("-484087309", new Object[]{this})).intValue() : this.syncMode;
    }

    public String getTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-623955698") ? (String) iSurgeon.surgeon$dispatch("-623955698", new Object[]{this}) : this.tag;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "752266391") ? ((Integer) iSurgeon.surgeon$dispatch("752266391", new Object[]{this})).intValue() : this.type;
    }

    public String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1674377524") ? (String) iSurgeon.surgeon$dispatch("-1674377524", new Object[]{this}) : this.version;
    }

    public boolean isNeedInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1887335382")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1887335382", new Object[]{this})).booleanValue();
        }
        Boolean bool = this.needInit;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isVirtual() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "700728439") ? ((Boolean) iSurgeon.surgeon$dispatch("700728439", new Object[]{this})).booleanValue() : this.isVirtual;
    }

    public void setChildSortType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1761489727")) {
            iSurgeon.surgeon$dispatch("1761489727", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.childSortType = i12;
        }
    }

    public void setCreateTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795401371")) {
            iSurgeon.surgeon$dispatch("795401371", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.createTime = j12;
        }
    }

    public void setData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "373363570")) {
            iSurgeon.surgeon$dispatch("373363570", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public void setDataId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529865129")) {
            iSurgeon.surgeon$dispatch("-1529865129", new Object[]{this, str});
        } else {
            this.dataId = str;
        }
    }

    public void setExt(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053839698")) {
            iSurgeon.surgeon$dispatch("-2053839698", new Object[]{this, map});
        } else {
            this.ext = map;
        }
    }

    public void setId(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962940394")) {
            iSurgeon.surgeon$dispatch("-962940394", new Object[]{this, l12});
        } else {
            this.id = l12;
        }
    }

    public void setIsVirtual(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2093443677")) {
            iSurgeon.surgeon$dispatch("2093443677", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isVirtual = z12;
        }
    }

    public void setModifyTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257037913")) {
            iSurgeon.surgeon$dispatch("257037913", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.modifyTime = j12;
        }
    }

    public void setNeedInit(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572224456")) {
            iSurgeon.surgeon$dispatch("572224456", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.needInit = Boolean.valueOf(z12);
        }
    }

    public void setNoMeans(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936085525")) {
            iSurgeon.surgeon$dispatch("936085525", new Object[]{this, str});
        } else {
            this.noMeans = str;
        }
    }

    public void setNodeId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461798145")) {
            iSurgeon.surgeon$dispatch("-1461798145", new Object[]{this, str});
        } else {
            this.nodeId = str;
        }
    }

    public void setParentId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727085079")) {
            iSurgeon.surgeon$dispatch("727085079", new Object[]{this, str});
        } else {
            this.parentId = str;
        }
    }

    public void setServerTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43135970")) {
            iSurgeon.surgeon$dispatch("43135970", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.serverTime = j12;
        }
    }

    public void setSortType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925964247")) {
            iSurgeon.surgeon$dispatch("-1925964247", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.sortType = i12;
        }
    }

    public void setStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921105437")) {
            iSurgeon.surgeon$dispatch("-921105437", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.status = i12;
        }
    }

    public void setSyncMode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211022321")) {
            iSurgeon.surgeon$dispatch("-1211022321", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.syncMode = i12;
        }
    }

    public void setTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744209368")) {
            iSurgeon.surgeon$dispatch("-744209368", new Object[]{this, str});
        } else {
            this.tag = str;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756871659")) {
            iSurgeon.surgeon$dispatch("1756871659", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }

    public void setVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1982349270")) {
            iSurgeon.surgeon$dispatch("-1982349270", new Object[]{this, str});
        } else {
            this.version = str;
        }
    }

    public void setVirtual(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460846887")) {
            iSurgeon.surgeon$dispatch("1460846887", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isVirtual = z12;
        }
    }

    public void setNeedInit(Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1852816193")) {
            iSurgeon.surgeon$dispatch("1852816193", new Object[]{this, bool});
        } else {
            this.needInit = bool;
        }
    }

    public NodeModel() {
        this.nodeId = "";
        this.parentId = "";
        this.type = -1;
        this.syncMode = -1;
        this.sortType = -1;
        this.childSortType = -1;
        this.status = -1;
        this.dataId = "";
        this.needInit = Boolean.FALSE;
    }
}
