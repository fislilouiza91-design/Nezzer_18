package com.taobao.message.msgboxtree.tree;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.tree.sort.SortData;
import com.taobao.message.msgboxtree.tree.sort.linear.LinearChildSortData;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.PropertyKey;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class NodeImpl<DATA> implements ContentNode<DATA> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "NodeImpl";
    private ChildDefaultValue childDefault;
    private int configNode;
    private Code dataId;
    private DATA entityData;
    private boolean isNeedInit;
    private boolean isVirtual;
    private String mergeTag;
    private Code nodeCode;
    private Code parentCode;
    private int status;
    private int syncMode;
    private int type;
    private String version;
    private int childSortType = 0;
    private Object childSortData = new LinearChildSortData();
    private int sortType = 0;
    private SortData sortData = new SortData();
    private Map<String, Computed> computedMap = new HashMap(2);
    private Map<String, Object> ext = new HashMap();

    public NodeImpl() {
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public ChildDefaultValue getChildDefault() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1613102125") ? (ChildDefaultValue) iSurgeon.surgeon$dispatch("1613102125", new Object[]{this}) : this.childDefault;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public Object getChildSortData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1978471198") ? iSurgeon.surgeon$dispatch("-1978471198", new Object[]{this}) : this.childSortData;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public int getChildSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "49203891") ? ((Integer) iSurgeon.surgeon$dispatch("49203891", new Object[]{this})).intValue() : this.childSortType;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public Map<String, Computed> getComputedMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1461240378") ? (Map) iSurgeon.surgeon$dispatch("1461240378", new Object[]{this}) : this.computedMap;
    }

    public int getConfigNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1905593883") ? ((Integer) iSurgeon.surgeon$dispatch("-1905593883", new Object[]{this})).intValue() : this.configNode;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public Code getDataCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-161696918") ? (Code) iSurgeon.surgeon$dispatch("-161696918", new Object[]{this}) : this.dataId;
    }

    @Override // com.taobao.message.msgboxtree.tree.ContentNode
    public DATA getEntityData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "686076617") ? (DATA) iSurgeon.surgeon$dispatch("686076617", new Object[]{this}) : this.entityData;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public Map<String, Object> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-561339288") ? (Map) iSurgeon.surgeon$dispatch("-561339288", new Object[]{this}) : this.ext;
    }

    @Override // com.taobao.message.msgboxtree.tree.ContentNode
    public Map<String, String> getLocalPropertyMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223958639")) {
            return (Map) iSurgeon.surgeon$dispatch("1223958639", new Object[]{this});
        }
        if (isMessageNode()) {
            return null;
        }
        if (isSessionNode()) {
            if (getEntityData() instanceof Session) {
                Session session = (Session) getEntityData();
                if (session.getLocalData() == null) {
                    session.setLocalData(new HashMap(4));
                }
                return Collections.synchronizedMap(session.getLocalData());
            }
        } else if (isFolderNode() && (getEntityData() instanceof Folder)) {
            Folder folder = (Folder) getEntityData();
            if (folder.getLocalData() == null) {
                folder.setLocalData(new HashMap(4));
            }
            return Collections.synchronizedMap(folder.getLocalData());
        }
        return null;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public String getMergeTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1702678924") ? (String) iSurgeon.surgeon$dispatch("1702678924", new Object[]{this}) : this.mergeTag;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public Code getNodeCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "324103698") ? (Code) iSurgeon.surgeon$dispatch("324103698", new Object[]{this}) : this.nodeCode;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public Code getParentCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2048931370") ? (Code) iSurgeon.surgeon$dispatch("2048931370", new Object[]{this}) : this.parentCode;
    }

    @Override // com.taobao.message.msgboxtree.tree.ContentNode
    @Nullable
    public Map<String, String> getPropertyMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683545342")) {
            return (Map) iSurgeon.surgeon$dispatch("-683545342", new Object[]{this});
        }
        if (isMessageNode()) {
            return null;
        }
        if (isSessionNode()) {
            if (getEntityData() instanceof Session) {
                return Collections.synchronizedMap(((Session) getEntityData()).getSessionData());
            }
        } else if (isFolderNode() && (getEntityData() instanceof Folder)) {
            return Collections.synchronizedMap(((Folder) getEntityData()).getViewData());
        }
        return null;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public SortData getSortData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "987066531") ? (SortData) iSurgeon.surgeon$dispatch("987066531", new Object[]{this}) : this.sortData;
    }

    @Override // com.taobao.message.msgboxtree.tree.ContentNode
    public long getSortKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601203751")) {
            return ((Long) iSurgeon.surgeon$dispatch("1601203751", new Object[]{this})).longValue();
        }
        if (isMessageNode()) {
            if (getEntityData() instanceof Message) {
                return ((Message) getEntityData()).getSendTime();
            }
            return -1L;
        }
        if (isSessionNode()) {
            if (!(getEntityData() instanceof Session) || ((Session) getEntityData()).getSessionData() == null) {
                return -1L;
            }
            return ContentNodeValueUtil.getLong(this, new PropertyKey(getSortData().getSortParam()));
        }
        if (isFolderNode() && (getEntityData() instanceof Folder) && ((Folder) getEntityData()).getViewData() != null) {
            return ContentNodeValueUtil.getLong(this, new PropertyKey(getSortData().getSortParam()));
        }
        return -1L;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public int getSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1938606063") ? ((Integer) iSurgeon.surgeon$dispatch("-1938606063", new Object[]{this})).intValue() : this.sortType;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1753013271") ? ((Integer) iSurgeon.surgeon$dispatch("1753013271", new Object[]{this})).intValue() : this.status;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public int getSyncMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1548139883") ? ((Integer) iSurgeon.surgeon$dispatch("1548139883", new Object[]{this})).intValue() : this.syncMode;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-992183281") ? ((Integer) iSurgeon.surgeon$dispatch("-992183281", new Object[]{this})).intValue() : this.type;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1779537340") ? (String) iSurgeon.surgeon$dispatch("-1779537340", new Object[]{this}) : this.version;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isFolderNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995843352")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1995843352", new Object[]{this})).booleanValue();
        }
        return this.type == 0;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isMessageNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-911259375")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-911259375", new Object[]{this})).booleanValue();
        }
        return this.type == 2;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isMirrorNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2071864201")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2071864201", new Object[]{this})).booleanValue();
        }
        return this.type == 3;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isNeedInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1683232334") ? ((Boolean) iSurgeon.surgeon$dispatch("-1683232334", new Object[]{this})).booleanValue() : this.isNeedInit;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isOfficialMessageNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324566492")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1324566492", new Object[]{this})).booleanValue();
        }
        return this.type == 5;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isSessionNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3905442")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("3905442", new Object[]{this})).booleanValue();
        }
        return this.type == 1;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904468382")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("904468382", new Object[]{this})).booleanValue();
        }
        return this.status == 0;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isVirtual() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-678160913") ? ((Boolean) iSurgeon.surgeon$dispatch("-678160913", new Object[]{this})).booleanValue() : this.isVirtual;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public boolean isVisible() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641960152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-641960152", new Object[]{this})).booleanValue();
        }
        return this.status != 2;
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setChildDefault(ChildDefaultValue childDefaultValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233334349")) {
            iSurgeon.surgeon$dispatch("1233334349", new Object[]{this, childDefaultValue});
        } else {
            this.childDefault = childDefaultValue;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setChildSortData(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627437624")) {
            iSurgeon.surgeon$dispatch("1627437624", new Object[]{this, obj});
        } else {
            this.childSortData = obj;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setChildSortType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914427063")) {
            iSurgeon.surgeon$dispatch("914427063", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.childSortType = i;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setComputedMap(Map<String, Computed> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435934572")) {
            iSurgeon.surgeon$dispatch("-435934572", new Object[]{this, map});
        } else {
            if (map == null) {
                return;
            }
            this.computedMap = map;
        }
    }

    public void setConfigNode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116008797")) {
            iSurgeon.surgeon$dispatch("116008797", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.configNode = i;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setDataCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922872088")) {
            iSurgeon.surgeon$dispatch("-1922872088", new Object[]{this, code});
        } else {
            this.dataId = code;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.ContentNode
    public void setEntityData(DATA data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912145767")) {
            iSurgeon.surgeon$dispatch("-1912145767", new Object[]{this, data});
        } else {
            this.entityData = data;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setExt(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164033498")) {
            iSurgeon.surgeon$dispatch("-1164033498", new Object[]{this, map});
        } else {
            if (map == null) {
                return;
            }
            this.ext = map;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setMergeTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361111250")) {
            iSurgeon.surgeon$dispatch("1361111250", new Object[]{this, str});
        } else {
            this.mergeTag = str;
        }
    }

    public void setNeedInit(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853242032")) {
            iSurgeon.surgeon$dispatch("-853242032", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isNeedInit = z;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setNodeCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252045120")) {
            iSurgeon.surgeon$dispatch("252045120", new Object[]{this, code});
        } else {
            this.nodeCode = code;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setParentCode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162853080")) {
            iSurgeon.surgeon$dispatch("-162853080", new Object[]{this, code});
        } else {
            this.parentCode = code;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setSortData(SortData sortData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377707037")) {
            iSurgeon.surgeon$dispatch("377707037", new Object[]{this, sortData});
        } else {
            this.sortData = sortData;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setSortType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943536561")) {
            iSurgeon.surgeon$dispatch("943536561", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.sortType = i;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setStatus(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717002389")) {
            iSurgeon.surgeon$dispatch("-717002389", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.status = i;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setSyncMode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658478487")) {
            iSurgeon.surgeon$dispatch("1658478487", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.syncMode = i;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781460621")) {
            iSurgeon.surgeon$dispatch("-781460621", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.type = i;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947336270")) {
            iSurgeon.surgeon$dispatch("-947336270", new Object[]{this, str});
        } else {
            this.version = str;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    public void setVirtual(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-801893217")) {
            iSurgeon.surgeon$dispatch("-801893217", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isVirtual = z;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1187060530")) {
            return (String) iSurgeon.surgeon$dispatch("-1187060530", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("Node{version='");
        sb.append(this.version);
        sb.append("', nodeId='");
        sb.append(this.nodeCode);
        sb.append("', parentId='");
        sb.append(this.parentCode);
        sb.append("', isVirtual=");
        sb.append(this.isVirtual);
        sb.append(", childSortType=");
        sb.append(this.childSortType);
        sb.append(", childSortData=");
        sb.append(this.childSortData);
        sb.append(", sortType=");
        sb.append(this.sortType);
        sb.append(", sortData=");
        sb.append(this.sortData);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", dataId='");
        sb.append(this.dataId);
        sb.append("', entityData=");
        return h.c(sb, this.entityData, '}');
    }

    @Override // com.taobao.message.msgboxtree.tree.Node
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Node m4clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1638262393")) {
            return (Node) iSurgeon.surgeon$dispatch("1638262393", new Object[]{this});
        }
        try {
            return (Node) super.clone();
        } catch (CloneNotSupportedException unused) {
            MessageLog.e(TAG, "clone error");
            return null;
        }
    }

    public NodeImpl(Code code, Code code2, boolean z, int i, Code code3, DATA data) {
        this.nodeCode = code;
        this.parentCode = code2;
        this.isVirtual = z;
        this.type = i;
        this.dataId = code3;
        this.entityData = data;
    }

    public <T> NodeImpl(Code code, Code code2, boolean z, Map<String, Computed> map, int i, Code code3, DATA data) {
        this.nodeCode = code;
        this.parentCode = code2;
        this.isVirtual = z;
        setComputedMap(map);
        this.type = i;
        this.dataId = code3;
        this.entityData = data;
    }
}
