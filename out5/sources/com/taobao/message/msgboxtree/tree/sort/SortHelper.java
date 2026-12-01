package com.taobao.message.msgboxtree.tree.sort;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.sort.linear.LinearChildSortData;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SortHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private void linearSort(Node node, List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156062210")) {
            iSurgeon.surgeon$dispatch("1156062210", new Object[]{this, node, list});
            return;
        }
        Collections.sort(list, new Comparator<ContentNode>() { // from class: com.taobao.message.msgboxtree.tree.sort.SortHelper.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // java.util.Comparator
            public int compare(ContentNode contentNode, ContentNode contentNode2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-876376725")) {
                    return ((Integer) iSurgeon2.surgeon$dispatch("-876376725", new Object[]{this, contentNode, contentNode2})).intValue();
                }
                long sortKey = contentNode.getSortKey();
                long sortKey2 = contentNode2.getSortKey();
                if (sortKey < sortKey2) {
                    return -1;
                }
                return sortKey > sortKey2 ? 1 : 0;
            }
        });
        if ((node.getChildSortData() instanceof LinearChildSortData) && ((LinearChildSortData) node.getChildSortData()).getDirection() == 1) {
            Collections.reverse(list);
        }
    }

    public void sort(Node node, List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876370813")) {
            iSurgeon.surgeon$dispatch("876370813", new Object[]{this, node, list});
            return;
        }
        if (node == null || list == null) {
            return;
        }
        if (node.getChildSortType() == 0) {
            linearSort(node, list);
        } else {
            linearSort(node, list);
        }
    }
}
