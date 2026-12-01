package com.taobao.message.msgboxtree.helper.selector;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RootPathSelector extends BaseTreeSelector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.helper.selector.BaseTreeSelector
    public List<Node> queryTree(Tree tree, Code code, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-314043431") ? (List) iSurgeon.surgeon$dispatch("-314043431", new Object[]{this, tree, code, callContext}) : tree.listRootPathNode(code);
    }
}
