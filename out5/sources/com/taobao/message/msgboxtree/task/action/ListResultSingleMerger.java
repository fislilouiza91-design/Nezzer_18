package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher;
import com.taobao.message.msgboxtree.task.action.data.ListResult;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ListResultSingleMerger extends BaseDispatcher.SingleMerger<ListResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean mReplaceFlag;
    private Set<Code> mUniqueCodeSet;

    public ListResultSingleMerger() {
        this.mUniqueCodeSet = new HashSet();
        this.mReplaceFlag = false;
    }

    private void mergeList(List<ContentNode> list, ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305783790")) {
            iSurgeon.surgeon$dispatch("-305783790", new Object[]{this, list, contentNode});
            return;
        }
        if (!this.mUniqueCodeSet.contains(contentNode.getNodeCode())) {
            list.add(contentNode);
            this.mUniqueCodeSet.add(contentNode.getNodeCode());
        } else if (this.mReplaceFlag) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getNodeCode().equals(contentNode.getNodeCode())) {
                    list.set(i, contentNode);
                }
            }
        }
    }

    public void replace(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1245093302")) {
            iSurgeon.surgeon$dispatch("-1245093302", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mReplaceFlag = z;
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher.SingleMerger
    public Pair<ListResult, DataInfo> merge(Object obj, DataInfo dataInfo, ListResult listResult, DataInfo dataInfo2) {
        Long l;
        Long l2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131557664")) {
            return (Pair) iSurgeon.surgeon$dispatch("131557664", new Object[]{this, obj, dataInfo, listResult, dataInfo2});
        }
        if (listResult == null) {
            listResult = new ListResult();
            listResult.setType(0);
        }
        if (listResult.getCursorMap() == null) {
            listResult.setCursorMap(new HashMap(2));
        }
        if (listResult.getData() == null) {
            listResult.setData(new ArrayList());
        }
        if (obj instanceof ContentNode) {
            mergeList(listResult.getData(), (ContentNode) obj);
        }
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                if (obj2 instanceof ContentNode) {
                    mergeList(listResult.getData(), (ContentNode) obj2);
                }
            }
        }
        if (obj instanceof ListResult) {
            ListResult listResult2 = (ListResult) obj;
            Iterator<ContentNode> it = listResult2.getContentNode().iterator();
            while (it.hasNext()) {
                mergeList(listResult.getData(), it.next());
            }
            Map<Integer, Object> cursorMap = listResult.getCursorMap();
            Long lValueOf = null;
            if (cursorMap.containsKey(1)) {
                l = (Long) cursorMap.get(1);
                l.longValue();
            } else {
                l = null;
            }
            Map<Integer, Object> cursorMap2 = listResult2.getCursorMap();
            if (cursorMap2.containsKey(1)) {
                l2 = (Long) cursorMap2.get(1);
                l2.longValue();
            } else {
                l2 = null;
            }
            if (l == null) {
                lValueOf = l2;
            } else if (l.longValue() != -1) {
                lValueOf = l;
            } else if (l2 != null) {
                lValueOf = Long.valueOf(Math.max(l.longValue(), l2.longValue()));
            }
            if (lValueOf != null) {
                listResult.getCursorMap().put(1, lValueOf);
            }
        }
        return new Pair<>(listResult, new DataInfo());
    }

    public ListResultSingleMerger(ListResult listResult, DataInfo dataInfo) {
        super(listResult, dataInfo);
        this.mUniqueCodeSet = new HashSet();
        this.mReplaceFlag = false;
    }
}
