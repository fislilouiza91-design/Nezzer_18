package com.taobao.message.msgboxtree.helper.selector;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.helper.Selector;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeIdDedupeSelector implements Selector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.helper.Selector
    public List<Node> select(Tree tree, List<Node> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054273920")) {
            return (List) iSurgeon.surgeon$dispatch("1054273920", new Object[]{this, tree, list, callContext});
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Node node : list) {
                if (!hashSet.contains(node.getNodeCode())) {
                    hashSet.add(node.getNodeCode());
                    arrayList.add(node);
                }
            }
        }
        return arrayList;
    }
}
