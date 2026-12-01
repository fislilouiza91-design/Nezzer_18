package com.taobao.message.msgboxtree.task.action.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.tree.ContentNode;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ListResult implements ContentListResult, Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int CURSOR_MESSAGE_MAX_NODE = 2;
    public static final int CURSOR_NET_NODE = 1;
    public static final int DELETE_CONVERSATION_NODE = 3;
    public static final int TYPE_LOCAL = 0;
    public static final int TYPE_REMOTE = 1;
    public static final int TYPE_UPDATE = 2;
    private Map<Integer, Object> cursorMap;
    private List<ContentNode> data;
    private int type;

    @Override // com.taobao.message.msgboxtree.task.action.data.ContentListResult
    public final List<ContentNode> getContentNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2048001332") ? (List) iSurgeon.surgeon$dispatch("-2048001332", new Object[]{this}) : this.data;
    }

    public Map<Integer, Object> getCursorMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-802430811") ? (Map) iSurgeon.surgeon$dispatch("-802430811", new Object[]{this}) : this.cursorMap;
    }

    public List<ContentNode> getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1890743549") ? (List) iSurgeon.surgeon$dispatch("1890743549", new Object[]{this}) : this.data;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "553025133") ? ((Integer) iSurgeon.surgeon$dispatch("553025133", new Object[]{this})).intValue() : this.type;
    }

    @Override // com.taobao.message.msgboxtree.task.action.data.ContentListResult
    public void setContentNode(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123189992")) {
            iSurgeon.surgeon$dispatch("-123189992", new Object[]{this, list});
        } else {
            this.data = list;
        }
    }

    public void setCursorMap(Map<Integer, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891938441")) {
            iSurgeon.surgeon$dispatch("891938441", new Object[]{this, map});
        } else {
            this.cursorMap = map;
        }
    }

    public void setData(List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769593233")) {
            iSurgeon.surgeon$dispatch("-1769593233", new Object[]{this, list});
        } else {
            this.data = list;
        }
    }

    public void setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124640043")) {
            iSurgeon.surgeon$dispatch("-124640043", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.type = i12;
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ListResult m187clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254892967")) {
            return (ListResult) iSurgeon.surgeon$dispatch("-1254892967", new Object[]{this});
        }
        try {
            return (ListResult) super.clone();
        } catch (CloneNotSupportedException unused) {
            ListResult listResult = new ListResult();
            listResult.setContentNode(this.data);
            listResult.setType(this.type);
            listResult.setCursorMap(this.cursorMap);
            return listResult;
        }
    }
}
