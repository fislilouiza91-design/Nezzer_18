package com.taobao.message.orm_common.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.tree.FolderModelKey;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FolderModel extends ChangeSenseableModel implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long createTime;
    private String folderId;
    private Long id;
    private Map<String, String> localData;
    private long modifyTime;
    private long serverTime;
    private Map<String, String> viewData;
    private int viewType;

    public FolderModel(Long l, String str, int i, Map<String, String> map, Map<String, String> map2, long j, long j2, long j3) {
        this.id = l;
        this.folderId = str;
        this.viewType = i;
        this.viewData = map;
        this.localData = map2;
        this.createTime = j;
        this.modifyTime = j2;
        this.serverTime = j3;
    }

    public long getCreateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1355483363") ? ((Long) iSurgeon.surgeon$dispatch("-1355483363", new Object[]{this})).longValue() : this.createTime;
    }

    public String getFolderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1612458391") ? (String) iSurgeon.surgeon$dispatch("1612458391", new Object[]{this}) : this.folderId;
    }

    public Long getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "635197566") ? (Long) iSurgeon.surgeon$dispatch("635197566", new Object[]{this}) : this.id;
    }

    public Map<String, String> getLocalData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200173384") ? (Map) iSurgeon.surgeon$dispatch("-200173384", new Object[]{this}) : this.localData;
    }

    public long getModifyTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-125923937") ? ((Long) iSurgeon.surgeon$dispatch("-125923937", new Object[]{this})).longValue() : this.modifyTime;
    }

    public long getServerTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1668291318") ? ((Long) iSurgeon.surgeon$dispatch("1668291318", new Object[]{this})).longValue() : this.serverTime;
    }

    public Map<String, String> getViewData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-358556776") ? (Map) iSurgeon.surgeon$dispatch("-358556776", new Object[]{this}) : this.viewData;
    }

    public int getViewType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1428219642") ? ((Integer) iSurgeon.surgeon$dispatch("-1428219642", new Object[]{this})).intValue() : this.viewType;
    }

    @Override // com.taobao.message.orm_common.model.ChangeSenseableModel
    public void restoreSenseableData(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529632761")) {
            iSurgeon.surgeon$dispatch("-529632761", new Object[]{this, map});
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
        if (map.containsKey(FolderModelKey.FOLDER_ID)) {
            Object obj5 = map.get(FolderModelKey.FOLDER_ID);
            if (obj5 instanceof String) {
                setFolderId((String) obj5);
            }
        }
        if (map.containsKey(FolderModelKey.VIEW_TYPE)) {
            Object obj6 = map.get(FolderModelKey.VIEW_TYPE);
            if (obj6 instanceof Integer) {
                setViewType(((Integer) obj6).intValue());
            }
        }
        if (map.containsKey(FolderModelKey.VIEW_DATA)) {
            Object obj7 = map.get(FolderModelKey.VIEW_DATA);
            if (obj7 instanceof Map) {
                setViewData((Map) obj7);
            }
        }
        if (map.containsKey("localData")) {
            Object obj8 = map.get("localData");
            if (obj8 instanceof Map) {
                setLocalData((Map) obj8);
            }
        }
    }

    public void setCreateTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10433337")) {
            iSurgeon.surgeon$dispatch("-10433337", new Object[]{this, Long.valueOf(j)});
        } else {
            this.createTime = j;
        }
    }

    public void setFolderId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435725273")) {
            iSurgeon.surgeon$dispatch("-1435725273", new Object[]{this, str});
        } else {
            this.folderId = str;
        }
    }

    public void setId(Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468561514")) {
            iSurgeon.surgeon$dispatch("1468561514", new Object[]{this, l});
        } else {
            this.id = l;
        }
    }

    public void setLocalData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912917802")) {
            iSurgeon.surgeon$dispatch("-1912917802", new Object[]{this, map});
        } else {
            this.localData = map;
        }
    }

    public void setModifyTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548796795")) {
            iSurgeon.surgeon$dispatch("-548796795", new Object[]{this, Long.valueOf(j)});
        } else {
            this.modifyTime = j;
        }
    }

    public void setServerTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762698738")) {
            iSurgeon.surgeon$dispatch("-762698738", new Object[]{this, Long.valueOf(j)});
        } else {
            this.serverTime = j;
        }
    }

    public void setViewData(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358623886")) {
            iSurgeon.surgeon$dispatch("1358623886", new Object[]{this, map});
        } else {
            this.viewData = map;
        }
    }

    public void setViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414353572")) {
            iSurgeon.surgeon$dispatch("-414353572", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.viewType = i;
        }
    }

    public FolderModel() {
        this.folderId = "";
    }
}
