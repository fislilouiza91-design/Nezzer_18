package com.taobao.message.msgboxtree.engine.operator;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher;
import com.taobao.message.msgboxtree.helper.PathSelector;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class SplitDispatchHandler<TD, CD, V> implements TaskHandler<TD, CD> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    BaseDispatcher<TD, CD> mDispatcher = new BaseDispatcher<TD, CD>() { // from class: com.taobao.message.msgboxtree.engine.operator.SplitDispatchHandler.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
        public BaseDispatcher.Merger<CD> getMerger(Task task) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "724546807") ? (BaseDispatcher.Merger) iSurgeon.surgeon$dispatch("724546807", new Object[]{this, task}) : new BaseDispatcher.AutoListMerger();
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
        @Nullable
        public List<Node> getNodeList(Task<TD> task) {
            int iIndexOf;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1310751145")) {
                return (List) iSurgeon.surgeon$dispatch("1310751145", new Object[]{this, task});
            }
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            Node node = task.getTree().getNode(task.getTarget());
            SplitDispatchHandler splitDispatchHandler = SplitDispatchHandler.this;
            Iterator it = splitDispatchHandler.transformDataCodeSet(splitDispatchHandler.getContentList(task)).iterator();
            while (it.hasNext()) {
                Set<List<Node>> setAllLinkPath = PathSelector.allLinkPath(task.getTree(), SplitDispatchHandler.this.getNodeDataType(task), (Code) it.next());
                if (setAllLinkPath != null) {
                    for (List<Node> list : setAllLinkPath) {
                        if (list != null && (iIndexOf = list.indexOf(node) - 1) >= 0) {
                            Node node2 = list.get(iIndexOf);
                            if (!hashSet.contains(node2.getNodeCode())) {
                                arrayList.add(node2);
                                hashSet.add(node2.getNodeCode());
                            }
                        }
                    }
                }
            }
            return arrayList;
        }

        @Override // com.taobao.message.msgboxtree.engine.dispatch.BaseDispatcher
        public Task getTask(Task<TD> task, Node node) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-931639838")) {
                return (Task) iSurgeon.surgeon$dispatch("-931639838", new Object[]{this, task, node});
            }
            EventNodeData eventNodeData = new EventNodeData();
            eventNodeData.setType(SplitDispatchHandler.this.getContentType(task));
            SplitDispatchHandler splitDispatchHandler = SplitDispatchHandler.this;
            eventNodeData.setContentList(splitDispatchHandler.filterMessageByNodeCode(splitDispatchHandler.getNodeDataType(task), SplitDispatchHandler.this.getContentList(task), task.getTree(), node.getNodeCode()));
            return Task.obtain(task.getType(), task.getTree(), node.getNodeCode(), eventNodeData);
        }
    };

    private boolean contains(List<Node> list, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137411945")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1137411945", new Object[]{this, list, code})).booleanValue();
        }
        Iterator<Node> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getNodeCode().equals(code)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<V> filterMessageByNodeCode(int i, List<V> list, Tree tree, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081490681")) {
            return (List) iSurgeon.surgeon$dispatch("-2081490681", new Object[]{this, Integer.valueOf(i), list, tree, code});
        }
        Set<Code> setTransformDataCodeSet = transformDataCodeSet(list);
        HashSet hashSet = new HashSet();
        for (Code code2 : setTransformDataCodeSet) {
            List<Node> listListLinkNode = tree.listLinkNode(i, code2);
            if (listListLinkNode != null) {
                Iterator<Node> it = listListLinkNode.iterator();
                while (it.hasNext()) {
                    if (contains(tree.listRootPathNode(it.next().getNodeCode()), code)) {
                        hashSet.add(code2);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (V v : list) {
                if (hashSet.contains(getNodeDataCode(v))) {
                    arrayList.add(v);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<Code> transformDataCodeSet(List<V> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200994875")) {
            return (Set) iSurgeon.surgeon$dispatch("-200994875", new Object[]{this, list});
        }
        HashSet hashSet = new HashSet(4);
        if (list != null) {
            Iterator<V> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(getNodeDataCode(it.next()));
            }
        }
        return hashSet;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public final void execute(Task<TD> task, TaskObserver<CD> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114582977")) {
            iSurgeon.surgeon$dispatch("2114582977", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            this.mDispatcher.execute(task, taskObserver, executeContext, callContext);
        }
    }

    public abstract List<V> getContentList(Task<TD> task);

    public abstract int getContentType(Task<TD> task);

    public abstract Code getNodeDataCode(V v);

    public abstract int getNodeDataType(Task<TD> task);
}
