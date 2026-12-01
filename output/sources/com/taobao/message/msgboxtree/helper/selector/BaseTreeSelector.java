package com.taobao.message.msgboxtree.helper.selector;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.helper.Selector;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseTreeSelector implements Selector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract List<Node> queryTree(Tree tree, Code code, CallContext callContext);

    @Override // com.taobao.message.msgboxtree.helper.Selector
    public List<Node> select(Tree tree, List<Node> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67156843")) {
            return (List) iSurgeon.surgeon$dispatch("67156843", new Object[]{this, tree, list, callContext});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Node> it = list.iterator();
            while (it.hasNext()) {
                List<Node> listQueryTree = queryTree(tree, it.next().getNodeCode(), callContext);
                if (listQueryTree != null) {
                    arrayList.addAll(listQueryTree);
                }
            }
        }
        return arrayList;
    }
}
