package com.taobao.message.msgboxtree.helper;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PathSelector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Set<List<Node>> allLinkPath(Tree tree, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264210966")) {
            return (Set) iSurgeon.surgeon$dispatch("-264210966", new Object[]{tree, code});
        }
        HashSet hashSet = new HashSet();
        List<Node> listListRootPathNode = tree.listRootPathNode(code);
        if (listListRootPathNode != null) {
            hashSet.add(listListRootPathNode);
            for (int i12 = 0; i12 < listListRootPathNode.size(); i12++) {
                List<Node> listListLinkNode = tree.listLinkNode(listListRootPathNode.get(i12).getNodeCode());
                if (listListLinkNode != null && !listListLinkNode.isEmpty()) {
                    for (Node node : listListLinkNode) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(listListRootPathNode.subList(0, i12));
                        List<Node> listListRootPathNode2 = tree.listRootPathNode(node.getNodeCode());
                        if (listListRootPathNode2 != null) {
                            arrayList.addAll(listListRootPathNode2);
                        }
                        hashSet.add(arrayList);
                    }
                }
            }
        }
        return hashSet;
    }

    public static Set<List<Node>> allLinkPath(Tree tree, int i12, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1794722439")) {
            return (Set) iSurgeon.surgeon$dispatch("1794722439", new Object[]{tree, Integer.valueOf(i12), code});
        }
        List<Node> listListDirectLinkNode = tree.listDirectLinkNode(i12, code);
        HashSet hashSet = new HashSet();
        Iterator<Node> it = listListDirectLinkNode.iterator();
        while (it.hasNext()) {
            hashSet.addAll(allLinkPath(tree, it.next().getNodeCode()));
        }
        return hashSet;
    }
}
